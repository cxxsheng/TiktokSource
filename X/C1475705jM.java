package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05jM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1475705jM {

    @SerializedName("status_code")
    public Integer LIZ;

    @SerializedName("status_msg")
    public String LIZIZ;

    @SerializedName("bg_image_url")
    public UrlModel LIZJ;

    @SerializedName("notice_fold")
    public List<C05JK> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1475705jM)) {
            return false;
        }
        C1475705jM c1475705jM = (C1475705jM) obj;
        return Intrinsics.areEqual(this.LIZ, c1475705jM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1475705jM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1475705jM.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1475705jM.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        UrlModel urlModel = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        List<C05JK> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeFoldGuideStruct(code=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", bgImgUrl=");
        sb.append(this.LIZJ);
        sb.append(", list=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final List<C05JK> LIZJ() {
        return this.LIZLLL;
    }

    public C1475705jM() {
        this(null, null, null, null);
    }

    public C1475705jM(Integer num, String str, UrlModel urlModel, List<C05JK> list) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = urlModel;
        this.LIZLLL = list;
    }
}
