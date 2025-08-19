package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWS, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CWS implements C0CWR {
    public final C0CWT LIZ;
    public final String LIZIZ;

    @Override // X.C0CWR
    public final ECUrlModel LIZ() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CWS)) {
            return false;
        }
        C0CWS c0cws = (C0CWS) obj;
        return Intrinsics.areEqual(this.LIZ, c0cws.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cws.LIZIZ);
    }

    public final int hashCode() {
        C0CWT c0cwt = this.LIZ;
        int iHashCode = (c0cwt == null ? 0 : c0cwt.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeaturedShowVO(featuredShow=");
        sb.append(this.LIZ);
        sb.append(", contentDescription=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0CWR
    public final String getDescription() {
        return this.LIZIZ;
    }

    public C0CWS() {
        this(null, null);
    }

    @Override // X.C0CWR
    public final List<ECUrlModel> LIZIZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public C0CWS(C0CWT c0cwt, String str) {
        this.LIZ = c0cwt;
        this.LIZIZ = str;
    }
}
