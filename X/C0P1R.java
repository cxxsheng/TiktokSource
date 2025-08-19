package X;

import com.bytedance.live.livelink.kmp.api.base.video.Status;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P1R, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P1R {
    public final Set<C0P1S> LIZ = new LinkedHashSet();
    public final Set<C0P1T> LIZIZ = new LinkedHashSet();
    public final CopyOnWriteArraySet<C0P1W> LIZJ = new CopyOnWriteArraySet<>();
    public Status LIZLLL = Status.UNDEFINED;

    public final void LJIIIZ() {
        this.LIZLLL = Status.UNDEFINED;
        Iterator<C0P1W> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().release();
        }
        this.LIZ.clear();
        this.LIZIZ.clear();
        this.LIZJ.clear();
    }

    public final C0P1W LIZIZ(String nodeName) {
        C0P1W next;
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        Iterator<C0P1W> it = this.LIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getName(), nodeName)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    public final void LIZJ(C0P1W c0p1w) {
        int i = C0P1V.LIZIZ[c0p1w.getType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                this.LIZJ.add(c0p1w);
                return;
            }
            Set<C0P1T> set = this.LIZIZ;
            Intrinsics.checkNotNull(c0p1w, "null cannot be cast to non-null type com.bytedance.live.livelink.kmp.api.core.video.pipeline.VideoOutputNode");
            set.add(c0p1w);
            this.LIZJ.add(c0p1w);
            return;
        }
        Set<C0P1S> set2 = this.LIZ;
        Intrinsics.checkNotNull(c0p1w, "null cannot be cast to non-null type com.bytedance.live.livelink.kmp.api.core.video.pipeline.VideoInputNode");
        set2.add(c0p1w);
        this.LIZJ.add(c0p1w);
    }

    public final void LJII(String pipeLineName) {
        Intrinsics.checkNotNullParameter(pipeLineName, "pipeLineName");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ.size());
        sb.append(" Relations:");
        C0P9S.LIZJ(pipeLineName, StringBuilderCache.release(sb));
        Iterator<C0P1W> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            C0P1W it2 = it.next();
            if (!linkedHashSet.contains(it2)) {
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                LJFF(it2, linkedHashSet, "", pipeLineName);
            }
        }
    }

    public final void LJIIIIZZ(String pipeLineName) {
        Intrinsics.checkNotNullParameter(pipeLineName, "pipeLineName");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ.size());
        sb.append(" RelationsReverse:");
        C0P9S.LIZJ(pipeLineName, StringBuilderCache.release(sb));
        for (C0P1W it : CollectionsKt___CollectionsKt.reversed(this.LIZJ)) {
            if (!linkedHashSet.contains(it)) {
                Intrinsics.checkNotNullExpressionValue(it, "it");
                LJI(it, linkedHashSet, "", pipeLineName);
            }
        }
    }

    public static void LIZ(C0P1W c0p1w, C0P1W c0p1w2) {
        c0p1w.LIZIZ().remove(c0p1w2);
        c0p1w2.LIZ().remove(c0p1w);
    }

    public static void LJ(C0P1W c0p1w, C0P1W c0p1w2) {
        c0p1w.LIZIZ().add(c0p1w2);
        c0p1w2.LIZ().add(c0p1w);
    }

    public final void LIZLLL(C0P1W insertNode, List<C0P1W> preNodes, List<C0P1W> nextNodes) {
        Intrinsics.checkNotNullParameter(insertNode, "insertNode");
        Intrinsics.checkNotNullParameter(preNodes, "preNodes");
        Intrinsics.checkNotNullParameter(nextNodes, "nextNodes");
        LIZJ(insertNode);
        for (C0P1W c0p1w : preNodes) {
            Iterator<C0P1W> it = nextNodes.iterator();
            while (it.hasNext()) {
                LIZ(c0p1w, it.next());
            }
        }
        for (C0P1W c0p1w2 : preNodes) {
            if (this.LIZJ.contains(c0p1w2)) {
                LJ(c0p1w2, insertNode);
            }
        }
        for (C0P1W c0p1w3 : nextNodes) {
            if (this.LIZJ.contains(c0p1w3)) {
                LJ(insertNode, c0p1w3);
            }
        }
    }

    public static void LJFF(C0P1W c0p1w, Set set, String str, String str2) {
        String strRelease;
        if (set.contains(c0p1w)) {
            Iterator<C0P1W> it = c0p1w.LIZ().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C0P1W next = it.next();
                if (!set.contains(c0p1w)) {
                    if (next != null) {
                        return;
                    }
                }
            }
        }
        set.add(c0p1w);
        if (str.length() == 0) {
            strRelease = c0p1w.getName();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" -> ");
            sb.append(c0p1w.getName());
            strRelease = StringBuilderCache.release(sb);
        }
        if (c0p1w.LIZIZ().isEmpty()) {
            C0P9S.LIZJ(str2, strRelease);
            return;
        }
        Iterator<C0P1W> it2 = c0p1w.LIZIZ().iterator();
        while (it2.hasNext()) {
            C0P1W next2 = it2.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next");
            LJFF(next2, set, strRelease, str2);
        }
    }

    public static void LJI(C0P1W c0p1w, Set set, String str, String str2) {
        String strRelease;
        if (set.contains(c0p1w)) {
            Iterator<C0P1W> it = c0p1w.LIZIZ().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C0P1W next = it.next();
                if (!set.contains(c0p1w)) {
                    if (next != null) {
                        return;
                    }
                }
            }
        }
        set.add(c0p1w);
        if (str.length() == 0) {
            strRelease = c0p1w.getName();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c0p1w.getName());
            sb.append(" -> ");
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        }
        if (c0p1w.LIZ().isEmpty()) {
            C0P9S.LIZJ(str2, strRelease);
            return;
        }
        Iterator<C0P1W> it2 = c0p1w.LIZ().iterator();
        while (it2.hasNext()) {
            C0P1W next2 = it2.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next");
            LJI(next2, set, strRelease, str2);
        }
    }
}
