package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.security.privicy.ExpireLinkList;
import com.ss.android.ugc.aweme.im.security.privicy.ImAbSendMessageCheckExperiment;
import com.ss.android.ugc.aweme.im.security.privicy.ImAbSendMessageCheckIgnoreSettings;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vNU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744090vNU {
    public static final C1744090vNU LIZ = new C1744090vNU();
    public static final ExpireLinkList<Integer, C1744100vNV> LIZIZ = new ExpireLinkList<>(new InterfaceC1633530sVA<Integer, C1744100vNV>() { // from class: X.0vNW
        @Override // X.InterfaceC1633530sVA
        public final void LIZ(Map.Entry<Integer, C1744100vNV> eldest) {
            Intrinsics.checkNotNullParameter(eldest, "eldest");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("link expired ");
            sb.append(eldest.getValue().LIZJ);
            sb.append(' ');
            sb.append(eldest.getValue().LIZLLL);
            IMLog.LIZJ(StringBuilderCache.release(sb));
            C1744090vNU.LIZJ(eldest.getValue(), 0);
        }
    });
    public static final ExpireLinkList<String, Integer> LIZJ = new ExpireLinkList<>(null);

    public final synchronized C1744100vNV LIZLLL(Object obj) {
        if (!ImAbSendMessageCheckExperiment.LIZ() || ImAbSendMessageCheckIgnoreSettings.LIZ()) {
            return null;
        }
        if (obj == null) {
            return null;
        }
        return LIZIZ.get(Integer.valueOf(obj.hashCode()));
    }

    public static void LIZJ(C1744100vNV c1744100vNV, int i) {
        if (i > 50) {
            return;
        }
        LIZIZ.remove(Integer.valueOf(c1744100vNV.LIZ));
        Iterator it = ((ArrayList) c1744100vNV.LJI).iterator();
        while (it.hasNext()) {
            C1744100vNV c1744100vNV2 = (C1744100vNV) it.next();
            ((ArrayList) c1744100vNV2.LJFF).remove(c1744100vNV);
            if (((ArrayList) c1744100vNV2.LJFF).isEmpty()) {
                LIZIZ.remove(Integer.valueOf(c1744100vNV2.LIZ));
                LIZJ(c1744100vNV2, i + 1);
            }
        }
    }

    public final synchronized void LIZIZ(Object obj, String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        if (ImAbSendMessageCheckExperiment.LIZ() && !ImAbSendMessageCheckIgnoreSettings.LIZ()) {
            if (obj == null) {
                return;
            }
            C1744100vNV c1744100vNV = LIZIZ.get(Integer.valueOf(obj.hashCode()));
            if (c1744100vNV == null) {
                return;
            }
            c1744100vNV.LIZLLL.remove(cid);
            if (c1744100vNV.LIZLLL.isEmpty()) {
                LIZJ(c1744100vNV, 0);
            }
        }
    }

    public static void LJ(C1744100vNV c1744100vNV, Object obj, LinkScene linkScene) {
        C1744100vNV c1744100vNV2 = new C1744100vNV(obj.hashCode(), linkScene, null, CollectionsKt___CollectionsKt.toMutableSet(c1744100vNV.LIZLLL), c1744100vNV.LJ);
        ((ArrayList) c1744100vNV.LJFF).add(c1744100vNV2);
        ((ArrayList) c1744100vNV2.LJI).add(c1744100vNV);
        LIZIZ.put(Integer.valueOf(c1744100vNV2.LIZ), c1744100vNV2);
        Iterator it = ((ArrayList) c1744100vNV.LJI).iterator();
        while (it.hasNext()) {
            LIZIZ.remove(Integer.valueOf(((C1744100vNV) it.next()).LIZ));
        }
    }

    public static void LJFF(C1744100vNV c1744100vNV, Object obj, LinkScene linkScene) {
        int iHashCode = obj.hashCode();
        ExpireLinkList<Integer, C1744100vNV> expireLinkList = LIZIZ;
        C1744100vNV c1744100vNV2 = expireLinkList.get(Integer.valueOf(iHashCode));
        if (c1744100vNV2 != null) {
            c1744100vNV2.LIZLLL.addAll(c1744100vNV.LIZLLL);
        } else {
            c1744100vNV2 = new C1744100vNV(iHashCode, linkScene, null, CollectionsKt___CollectionsKt.toMutableSet(c1744100vNV.LIZLLL), c1744100vNV.LJ);
            expireLinkList.put(Integer.valueOf(iHashCode), c1744100vNV2);
        }
        ((ArrayList) c1744100vNV.LJFF).add(c1744100vNV2);
        ((ArrayList) c1744100vNV2.LJI).add(c1744100vNV);
        Iterator it = ((ArrayList) c1744100vNV.LJI).iterator();
        while (it.hasNext()) {
            LIZIZ.remove(Integer.valueOf(((C1744100vNV) it.next()).LIZ));
        }
    }

    public final synchronized void LIZ(Object source, List<String> conversationIds, LinkScene scene) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(conversationIds, "conversationIds");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (ImAbSendMessageCheckExperiment.LIZ() && !ImAbSendMessageCheckIgnoreSettings.LIZ()) {
            int iHashCode = source.hashCode();
            ExpireLinkList<Integer, C1744100vNV> expireLinkList = LIZIZ;
            if (expireLinkList.get(Integer.valueOf(iHashCode)) != null) {
                return;
            }
            expireLinkList.put(Integer.valueOf(iHashCode), new C1744100vNV(iHashCode, scene, new WeakReference(source), CollectionsKt___CollectionsKt.toMutableSet(conversationIds), null));
        }
    }
}
