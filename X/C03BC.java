package X;

import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03BC, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03BC {
    public static final HashMap<String, List<IExtendTrackExtension>> LIZ = new HashMap<>();

    public static ArrayList LIZIZ(InterfaceC1067450dm8 interfaceC1067450dm8) {
        ArrayList arrayList = new ArrayList();
        while (interfaceC1067450dm8 != null) {
            ITrackContext iTrackContextMh = interfaceC1067450dm8.mh();
            if (iTrackContextMh != null) {
                arrayList.add(iTrackContextMh);
            }
            interfaceC1067450dm8 = interfaceC1067450dm8.parentTrackNode();
        }
        return arrayList;
    }

    @JvmStatic
    public static final C03B7 LIZ(String eventName, InterfaceC1067450dm8 interfaceC1067450dm8, List<? extends ITrackContext> trackContexts) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(trackContexts, "trackContexts");
        HashMap<String, List<IExtendTrackExtension>> map = LIZ;
        List<IExtendTrackExtension> list = map.get(eventName);
        List<IExtendTrackExtension> list2 = list;
        if (list == null) {
            ServiceManager.get();
            Set setCom_bytedance_ies_ugc_aweme_track_extend_IExtendTrackExtension = MonsterSingleTon.com_bytedance_ies_ugc_aweme_track_extend_IExtendTrackExtension(true);
            Intrinsics.checkNotNullExpressionValue(setCom_bytedance_ies_ugc_aweme_track_extend_IExtendTrackExtension, "getServices(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : setCom_bytedance_ies_ugc_aweme_track_extend_IExtendTrackExtension) {
                if (((IExtendTrackExtension) obj).LIZIZ(eventName)) {
                    arrayList.add(obj);
                }
            }
            map.put(eventName, arrayList);
            list2 = arrayList;
        }
        List<IExtendTrackExtension> list3 = list2;
        if (list3.isEmpty()) {
            return null;
        }
        final ArrayList arrayList2 = new ArrayList(trackContexts);
        arrayList2.addAll(LIZIZ(interfaceC1067450dm8));
        C03B7 c03b7 = new C03B7();
        C03AH c03ah = new C03AH() { // from class: X.03AG
            @Override // X.C03AH
            public final <T extends ITrackContext> T get(Class<T> clazz) {
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                Iterator<ITrackContext> it = arrayList2.iterator();
                while (it.hasNext()) {
                    T t2 = (T) it.next();
                    if (Intrinsics.areEqual(t2.getClass(), clazz)) {
                        return t2;
                    }
                }
                return null;
            }
        };
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            ((IExtendTrackExtension) it.next()).LIZ(eventName, c03b7, c03ah);
        }
        return c03b7;
    }
}
