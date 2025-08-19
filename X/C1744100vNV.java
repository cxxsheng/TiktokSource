package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vNV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744100vNV {
    public final int LIZ;
    public final LinkScene LIZIZ;
    public final Object LIZJ;
    public final Set<String> LIZLLL;
    public final Throwable LJ;
    public final List<C1744100vNV> LJFF;
    public final List<C1744100vNV> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1744100vNV)) {
            return false;
        }
        C1744100vNV c1744100vNV = (C1744100vNV) obj;
        return this.LIZ == c1744100vNV.LIZ && this.LIZIZ == c1744100vNV.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1744100vNV.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1744100vNV.LIZLLL) && Intrinsics.areEqual(this.LJ, c1744100vNV.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        Object obj = this.LIZJ;
        int iHashCode2 = (((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        Throwable th = this.LJ;
        return iHashCode2 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("linkerNode: { ");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key: ");
        sb2.append(this.LIZ);
        sb2.append(", ");
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("node: ");
        sb3.append(this.LIZJ);
        sb3.append(", ");
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("scene: ");
        sb4.append(this.LIZIZ);
        sb4.append(", ");
        sb.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = new StringBuilder("link to : [");
        List<C1744100vNV> list = this.LJFF;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<C1744100vNV> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(it.next().LIZ));
        }
        sb5.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        sb5.append("], ");
        sb.append(sb5.toString());
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("trace: ");
        sb6.append((Object) null);
        sb6.append(" }");
        sb.append(StringBuilderCache.release(sb6));
        sb.append("\n");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public C1744100vNV(int i, LinkScene scene, Object obj, Set<String> conversationIds, Throwable th) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(conversationIds, "conversationIds");
        this.LIZ = i;
        this.LIZIZ = scene;
        this.LIZJ = obj;
        this.LIZLLL = conversationIds;
        this.LJ = th;
        this.LJFF = new ArrayList();
        this.LJI = new ArrayList();
        if (th == null) {
            this.LJ = new Throwable();
        }
    }
}
