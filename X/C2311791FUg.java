package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.services.composer.feature.settings.CameraSettingsPage;
import com.ss.android.ugc.aweme.services.composer.feature.settings.DefaultSettingsStorage;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ICameraSettingsItemService;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1FUg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2311791FUg {
    public static C2311801FUh LIZ;
    public static C2311811FUi LIZIZ;

    public static C2311801FUh LIZIZ() {
        C2311801FUh c2311801FUh = LIZ;
        if (c2311801FUh == null) {
            return null;
        }
        return c2311801FUh;
    }

    public static C2311801FUh LIZJ(String str, DefaultSettingsStorage storage, Function2 addItem) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(addItem, "addItem");
        C2311801FUh c2311801FUh = new C2311801FUh(LIZ(str, CameraSettingsPage.RECORD, storage, addItem));
        LIZ = c2311801FUh;
        return c2311801FUh;
    }

    public static Map LIZ(String str, CameraSettingsPage cameraSettingsPage, DefaultSettingsStorage defaultSettingsStorage, Function2 function2) {
        Object next;
        Function2<List<ISettingsItem<? extends Object, ? extends Object>>, ISettingsStorage, Unit> function2Items;
        String strTag;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (str != null) {
            ServiceManager.get();
            Set setCom_ss_android_ugc_aweme_services_composer_feature_settings_ICameraSettingsItemService = MonsterSingleTon.com_ss_android_ugc_aweme_services_composer_feature_settings_ICameraSettingsItemService(false);
            if (setCom_ss_android_ugc_aweme_services_composer_feature_settings_ICameraSettingsItemService != null) {
                Iterator it = setCom_ss_android_ugc_aweme_services_composer_feature_settings_ICameraSettingsItemService.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        ICameraSettingsItemService iCameraSettingsItemService = (ICameraSettingsItemService) next;
                        if (iCameraSettingsItemService != null) {
                            strTag = iCameraSettingsItemService.tag();
                        } else {
                            strTag = null;
                        }
                        if (Intrinsics.areEqual(strTag, str)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ICameraSettingsItemService iCameraSettingsItemService2 = (ICameraSettingsItemService) next;
                if (iCameraSettingsItemService2 != null && (function2Items = iCameraSettingsItemService2.items()) != null) {
                    function2Items.invoke(arrayList2, defaultSettingsStorage);
                }
            }
        }
        function2.invoke(arrayList, defaultSettingsStorage);
        ALambdaS934S0100000_50 aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(arrayList2, 196);
        ListIterator listIterator = arrayList.listIterator();
        while (listIterator.hasNext()) {
            listIterator.set(aLambdaS934S0100000_50.invoke(listIterator.next()));
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (((ISettingsItem) next2).page() == cameraSettingsPage) {
                arrayList3.add(next2);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10)), 16));
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            Object next3 = it3.next();
            linkedHashMap.put(((ISettingsItem) next3).key(), next3);
        }
        return linkedHashMap;
    }
}
