package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0Jip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C503960Jip {

    @SerializedName("index")
    public final Integer LIZ;

    @SerializedName("effect_id")
    public String LIZIZ;

    @SerializedName("is_maya_only")
    public final Boolean LIZJ;

    @SerializedName("cover_pic")
    public UrlModel LIZLLL;

    @SerializedName("cover_video")
    public UrlModel LJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LJFF;

    @SerializedName("sub_title")
    public final String LJI;

    @SerializedName("effect_type")
    public final Integer LJII;

    @SerializedName("is_bind_async_task")
    public final Boolean LJIIIIZZ;

    @SerializedName("effect_extra_info")
    public C503950Jio LJIIIZ;

    @SerializedName("async_task")
    public final C2256361DDb LJIIJ;

    public final C2256361DDb LIZ() {
        return this.LJIIJ;
    }

    public final UrlModel LIZIZ() {
        return this.LIZLLL;
    }

    public final C503950Jio LIZJ() {
        return this.LJIIIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final Integer LJ() {
        return this.LJII;
    }

    public final String LJFF() {
        return this.LJI;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public final UrlModel LJII() {
        return this.LJ;
    }

    public final Boolean LJIIIIZZ() {
        return this.LIZJ;
    }

    public C503960Jip() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public final String toString() {
        String str;
        List<String> urlList;
        List<String> urlList2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("effectId=");
        sb.append(this.LIZIZ);
        sb.append(",title=");
        sb.append(this.LJFF);
        sb.append(",asyncTask=");
        sb.append(this.LJIIJ);
        sb.append(",cover ");
        UrlModel urlModel = this.LIZLLL;
        String str2 = null;
        if (urlModel != null && (urlList2 = urlModel.getUrlList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2);
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" video ");
        UrlModel urlModel2 = this.LJ;
        if (urlModel2 != null && (urlList = urlModel2.getUrlList()) != null) {
            str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        }
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public final void LJIIIZ(UrlModel urlModel) {
        this.LIZLLL = urlModel;
    }

    public final void LJIIJ(C503950Jio c503950Jio) {
        this.LJIIIZ = c503950Jio;
    }

    public final void LJIIJJI(String str) {
        this.LIZIZ = str;
    }

    public final void LJIIL(String str) {
        this.LJFF = str;
    }

    public final void LJIILIIL(UrlModel urlModel) {
        this.LJ = urlModel;
    }

    public C503960Jip(Integer num, String str, Boolean bool, UrlModel urlModel, UrlModel urlModel2, String str2, String str3, Integer num2, Boolean bool2, C503950Jio c503950Jio, C2256361DDb c2256361DDb) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = bool;
        this.LIZLLL = urlModel;
        this.LJ = urlModel2;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = num2;
        this.LJIIIIZZ = bool2;
        this.LJIIIZ = c503950Jio;
        this.LJIIJ = c2256361DDb;
    }
}
