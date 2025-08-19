package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Ba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19500711Ba {

    @SerializedName("content_html_light")
    public final String LIZ;

    @SerializedName("content_html_dark")
    public final String LIZIZ;

    @SerializedName("jump_url")
    public final String LIZJ;

    @SerializedName("icon_light")
    public final UrlModel LIZLLL;

    @SerializedName("icon_dark")
    public final UrlModel LJ;

    @SerializedName("task_info")
    public final C19501111Be LJFF;

    @SerializedName("event_tracking")
    public final String LJI;

    @SerializedName("event_key")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19500711Ba)) {
            return false;
        }
        C19500711Ba c19500711Ba = (C19500711Ba) obj;
        return Intrinsics.areEqual(this.LIZ, c19500711Ba.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19500711Ba.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19500711Ba.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19500711Ba.LIZLLL) && Intrinsics.areEqual(this.LJ, c19500711Ba.LJ) && Intrinsics.areEqual(this.LJFF, c19500711Ba.LJFF) && Intrinsics.areEqual(this.LJI, c19500711Ba.LJI) && Intrinsics.areEqual(this.LJII, c19500711Ba.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UrlModel urlModel = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        C19501111Be c19501111Be = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c19501111Be == null ? 0 : c19501111Be.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PushTip(contentHtmlLight=");
        sb.append(this.LIZ);
        sb.append(", contentHtmlDark=");
        sb.append(this.LIZIZ);
        sb.append(", jumpUrl=");
        sb.append(this.LIZJ);
        sb.append(", iconLightUrl=");
        sb.append(this.LIZLLL);
        sb.append(", iconDarkUrl=");
        sb.append(this.LJ);
        sb.append(", taskInfo=");
        sb.append(this.LJFF);
        sb.append(", eventTracking=");
        sb.append(this.LJI);
        sb.append(", eventKey=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LJII;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final UrlModel LJ() {
        return this.LJ;
    }

    public final UrlModel LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public final C19501111Be LJII() {
        return this.LJFF;
    }

    public C19500711Ba() {
        this(null, null, null, null, null, null, null, null);
    }

    public C19500711Ba(String str, String str2, String str3, UrlModel urlModel, UrlModel urlModel2, C19501111Be c19501111Be, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = urlModel;
        this.LJ = urlModel2;
        this.LJFF = c19501111Be;
        this.LJI = str4;
        this.LJII = str5;
    }
}
