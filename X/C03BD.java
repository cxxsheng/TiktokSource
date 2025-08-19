package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03BD, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03BD {
    public static final HashMap<String, List<IExtendTrackExtension>> LIZ = new HashMap<>();

    @JvmStatic
    public static final C03B7 LIZ(String eventName, List trackContexts) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(trackContexts, "trackContexts");
        CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ(O.C("fillParams eventName: ", eventName));
        commentLoggerBuilderLIZIZ.LJ("ExtendTrackExtensionHelper", "fillParams");
        commentLoggerBuilderLIZIZ.LIZLLL();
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
        arrayList2.addAll(new ArrayList());
        C03B7 c03b7 = new C03B7();
        C03AH c03ah = new C03AH() { // from class: X.03AI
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
        for (IExtendTrackExtension iExtendTrackExtension : list3) {
            try {
                iExtendTrackExtension.LIZ(eventName, c03b7, c03ah);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.arc.h.CommentExtendTrackExtensionHelper", "fil1p", "java/lang/Exception", ProfileManager.VERSION);
                CommentLoggerBuilder commentLoggerBuilderLIZ = C1053070dOw.LIZ("append track params error");
                commentLoggerBuilderLIZ.LJ("ExtendTrackExtensionHelper", "fillParams");
                commentLoggerBuilderLIZ.LIZ("eventName", eventName);
                commentLoggerBuilderLIZ.LIZ("extension", iExtendTrackExtension.getClass().getSimpleName());
                commentLoggerBuilderLIZ.LIZLLL();
            }
        }
        return c03b7;
    }
}
