package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.port.in.publish.IMetadataCacheManager$MediaType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TVc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752010TVc {
    public String LIZ;
    public final IMetadataCacheManager$MediaType LIZIZ;
    public final String LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C752010TVc() {
        this((String) null, (IMetadataCacheManager$MediaType) (0 == true ? 1 : 0), 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C752010TVc)) {
            return false;
        }
        C752010TVc c752010TVc = (C752010TVc) obj;
        return Intrinsics.areEqual(this.LIZ, c752010TVc.LIZ) && this.LIZIZ == c752010TVc.LIZIZ && Intrinsics.areEqual(this.LIZJ, c752010TVc.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishCoverInfo(thumbnail=");
        sb.append(this.LIZ);
        sb.append(", mediaType=");
        sb.append(this.LIZIZ);
        sb.append(", packUuid=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C752010TVc(String str, IMetadataCacheManager$MediaType iMetadataCacheManager$MediaType, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? IMetadataCacheManager$MediaType.UNKNOWN : iMetadataCacheManager$MediaType, (String) null);
    }

    public C752010TVc(String str, IMetadataCacheManager$MediaType mediaType, String str2) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        this.LIZ = str;
        this.LIZIZ = mediaType;
        this.LIZJ = str2;
    }
}
