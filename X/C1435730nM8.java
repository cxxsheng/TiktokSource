package X;

import com.bytedance.android.live.effect.composer.LiveComposerNodeListCache;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nM8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1435730nM8 {
    public final LiveComposerNodeListCache LIZ;
    public final Map<String, List<Sticker>> LIZIZ;

    public C1435730nM8(String dbName) {
        Intrinsics.checkNotNullParameter(dbName, "dbName");
        this.LIZ = new LiveComposerNodeListCache(dbName);
        this.LIZIZ = new HashMap();
    }

    public final C1435700nM5 LIZJ(Sticker sticker) {
        Object next;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        LiveComposerNodeListCache liveComposerNodeListCache = this.LIZ;
        liveComposerNodeListCache.getClass();
        Iterator it = ((ArrayList) liveComposerNodeListCache.LIZIZ).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C1435700nM5 c1435700nM5 = (C1435700nM5) next;
                if (c1435700nM5.LJIIJ && Intrinsics.areEqual(c1435700nM5.LIZIZ, sticker.getEffectId())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (C1435700nM5) next;
    }

    public final List<C1435700nM5> LIZLLL(String panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        LiveComposerNodeListCache liveComposerNodeListCache = this.LIZ;
        liveComposerNodeListCache.getClass();
        List<C1435700nM5> list = liveComposerNodeListCache.LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C1435700nM5 c1435700nM5 = (C1435700nM5) next;
            if (Intrinsics.areEqual(c1435700nM5.LIZ, panel) && c1435700nM5.LJIIJ && c1435700nM5.LJIIIZ) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public final void LIZ(C1435700nM5 node) {
        Object next;
        Intrinsics.checkNotNullParameter(node, "node");
        LiveComposerNodeListCache liveComposerNodeListCache = this.LIZ;
        liveComposerNodeListCache.getClass();
        Iterator it = ((ArrayList) liveComposerNodeListCache.LIZIZ).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C1435700nM5) next).LIZIZ, node.LIZIZ)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1435700nM5 c1435700nM5 = (C1435700nM5) next;
        if (c1435700nM5 == null) {
            node.LJIIJ = true;
            ((ArrayList) liveComposerNodeListCache.LIZIZ).add(node);
            if (((ArrayList) liveComposerNodeListCache.LIZJ).contains(node.LIZ)) {
                C1435750nMA c1435750nMA = (C1435750nMA) liveComposerNodeListCache.LIZ.getValue();
                c1435750nMA.getClass();
                c1435750nMA.LJFF();
                ((ArrayList) c1435750nMA.a).add(new C1435800nMF(node, 10001));
                return;
            }
            return;
        }
        c1435700nM5.LJIIJ = true;
    }

    public final void LIZIZ(Sticker sticker, String panel) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(panel, "panel");
        if (!((HashMap) this.LIZIZ).containsKey(panel)) {
            ((HashMap) this.LIZIZ).put(panel, new ArrayList());
        }
        List list = (List) ((HashMap) this.LIZIZ).get(panel);
        if (list != null && !list.contains(sticker)) {
            list.add(sticker);
        }
    }
}
