package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.17wR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21233617wR {

    @SerializedName("left_time_second")
    public int LIZ;

    @SerializedName("popup_text")
    public String LIZIZ;

    @SerializedName("need_face_recognition")
    public boolean LIZJ;

    @SerializedName("two_elements_verified")
    public boolean LIZLLL;

    @SerializedName("verify_type")
    public int LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DSLimitCalmPeriod{leftTime=");
        sb.append(this.LIZ);
        sb.append(", popupText='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", needFaceDetect=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
