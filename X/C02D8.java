package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02D8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02D8 {
    @JvmStatic
    public static String LIZ() throws NumberFormatException {
        if (SettingsManager.getInstance().getIntValue("enable_1080p_fast_import", 0) == 1) {
            return "2160*4096";
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) "2160*4096", new String[]{"*"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (((String) obj).length() != 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            int i = OpenOptimizeTakePhotoMaxW.OPTION_W;
            if (!zHasNext) {
                break;
            }
            try {
                i = Integer.parseInt((String) it.next());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.vid146", "minsiofcon31", "java/lang/Exception", ProfileManager.VERSION);
            }
            arrayList2.add(Integer.valueOf(i));
        }
        Integer num = (Integer) CollectionsKt___CollectionsKt.minOrNull((Iterable) arrayList2);
        if (num == null || num.intValue() < 1080) {
            return "2160*4096";
        }
        return "720*1280";
    }
}
