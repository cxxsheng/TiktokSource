package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcPromptStruct;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageCreateObjectAlbumData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GQg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419510GQg {

    @SerializedName("content_type")
    public final Integer LIZ;

    @SerializedName("model")
    public final String LIZIZ;

    @SerializedName("album")
    public final AIGCUgcFusionToolsPageCreateObjectAlbumData LIZJ;

    @SerializedName("prompt")
    public final String LIZLLL;

    @SerializedName("ref")
    public final AigcRefImageResource LJ;

    @SerializedName("format")
    public final String LJFF;

    @SerializedName("time")
    public final long LJI;

    @SerializedName("highlight_prompts")
    public final List<AigcPromptStruct> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C419510GQg)) {
            return false;
        }
        C419510GQg c419510GQg = (C419510GQg) obj;
        return Intrinsics.areEqual(this.LIZ, c419510GQg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c419510GQg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c419510GQg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c419510GQg.LIZLLL) && Intrinsics.areEqual(this.LJ, c419510GQg.LJ) && Intrinsics.areEqual(this.LJFF, c419510GQg.LJFF) && this.LJI == c419510GQg.LJI && Intrinsics.areEqual(this.LJII, c419510GQg.LJII);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        AIGCUgcFusionToolsPageCreateObjectAlbumData aIGCUgcFusionToolsPageCreateObjectAlbumData = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (aIGCUgcFusionToolsPageCreateObjectAlbumData == null ? 0 : aIGCUgcFusionToolsPageCreateObjectAlbumData.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        AigcRefImageResource aigcRefImageResource = this.LJ;
        int iHashCode5 = (((iHashCode4 + (aigcRefImageResource == null ? 0 : aigcRefImageResource.hashCode())) * 31) + this.LJFF.hashCode()) * 31;
        long j = this.LJI;
        int i = (iHashCode5 + ((int) (j ^ (j >>> 32)))) * 31;
        List<AigcPromptStruct> list = this.LJII;
        return i + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCUgcFusionToolsPageCacheData(contentType=");
        sb.append(this.LIZ);
        sb.append(", portraitModelId=");
        sb.append(this.LIZIZ);
        sb.append(", albumData=");
        sb.append(this.LIZJ);
        sb.append(", prompt=");
        sb.append(this.LIZLLL);
        sb.append(", refImageResource=");
        sb.append(this.LJ);
        sb.append(", generateResourceType=");
        sb.append(this.LJFF);
        sb.append(", time=");
        sb.append(this.LJI);
        sb.append(", highlightUgcPrompts=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AIGCUgcFusionToolsPageCreateObjectAlbumData LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final List<AigcPromptStruct> LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final AigcRefImageResource LJI() {
        return this.LJ;
    }

    public final long LJII() {
        return this.LJI;
    }

    public C419510GQg() {
        this(null, null, null, null, null, "", -1L, null);
    }

    public C419510GQg(Integer num, String str, AIGCUgcFusionToolsPageCreateObjectAlbumData aIGCUgcFusionToolsPageCreateObjectAlbumData, String str2, AigcRefImageResource aigcRefImageResource, String generateResourceType, long j, List<AigcPromptStruct> list) {
        Intrinsics.checkNotNullParameter(generateResourceType, "generateResourceType");
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = aIGCUgcFusionToolsPageCreateObjectAlbumData;
        this.LIZLLL = str2;
        this.LJ = aigcRefImageResource;
        this.LJFF = generateResourceType;
        this.LJI = j;
        this.LJII = list;
    }
}
