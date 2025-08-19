package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16yT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20991416yT {
    public final CopyOnWriteArrayList<C20991716yW> LIZ = new CopyOnWriteArrayList<>();

    public final List<C20991716yW> LJIIIZ() {
        return CollectionsKt___CollectionsKt.toList(this.LIZ);
    }

    public final List<String> LIZJ() {
        CopyOnWriteArrayList<C20991716yW> copyOnWriteArrayList = this.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
        Iterator<C20991716yW> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().LIZ);
        }
        return arrayList;
    }

    public final C406270Fpe LIZLLL() {
        HashMap map = new HashMap();
        Iterator<C20991716yW> it = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C20991716yW next = it.next();
            Object obj = next.LIZIZ;
            if (obj != null) {
                map.put(next.LIZ, obj);
            }
        }
        return new C406270Fpe(map);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RtcUserList{cnt=");
        sb.append(this.LIZ.size());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        CopyOnWriteArrayList<C20991716yW> copyOnWriteArrayList = this.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
        Iterator<C20991716yW> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toString());
        }
        sb.append(arrayList);
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void LIZ(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        this.LIZ.add(new C20991716yW(interactId, null, false, 8190));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add ");
        sb.append(interactId);
        sb.append(", current=");
        sb.append(this.LIZ);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.w("ttlive_anchor_link_rtc_user", msg);
    }

    public final void LIZIZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear rtc users ");
        sb.append(source);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.e("ttlive_anchor_link_rtc_user", msg);
        this.LIZ.clear();
    }

    public final void LJII(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        boolean zRemove = this.LIZ.remove(LJIIIIZZ(interactId));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove ");
        sb.append(interactId);
        sb.append(' ');
        sb.append(zRemove);
        sb.append(", current=");
        sb.append(this.LIZ);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.w("ttlive_anchor_link_rtc_user", msg);
    }

    public final C20991716yW LJIIIIZZ(String str) {
        C20991716yW c20991716yW = null;
        if (str == null) {
            return null;
        }
        Iterator<C20991716yW> it = this.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C20991716yW next = it.next();
            if (Intrinsics.areEqual(next.LIZ, str)) {
                c20991716yW = next;
                break;
            }
        }
        return c20991716yW;
    }

    public final void LJ(String interactId, boolean z) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        C20991716yW c20991716yWLJIIIIZZ = LJIIIIZZ(interactId);
        if (c20991716yWLJIIIIZZ != null) {
            c20991716yWLJIIIIZZ.LJ = z;
        }
    }

    public final void LJFF(String interactId, boolean z) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        C20991716yW c20991716yWLJIIIIZZ = LJIIIIZZ(interactId);
        if (c20991716yWLJIIIIZZ != null) {
            c20991716yWLJIIIIZZ.LIZLLL = z;
        }
    }

    public final void LJI(String interactId, Pair<Integer, Integer> videoSize) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        C20991716yW c20991716yWLJIIIIZZ = LJIIIIZZ(interactId);
        if (c20991716yWLJIIIIZZ != null) {
            c20991716yWLJIIIIZZ.LJII = videoSize;
        }
    }
}
