package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;

/* renamed from: X.0LDr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C543640LDr extends C0LE0 {

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String LJIIIZ;

    @SerializedName("start_time")
    public int LJIIJ;

    @SerializedName("end_time")
    public int LJIIJJI;
    public String LJIIL;

    @Override // X.C0LE0
    public final boolean LIZ() {
        return !TextUtils.isEmpty(this.LJIIIZ);
    }

    public final boolean LIZIZ() {
        if (LIZ() && !TextUtils.isEmpty(this.LJIIL)) {
            return true;
        }
        return false;
    }

    @Override // X.C0LE0
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomSticker{path='");
        sb.append(this.LJIIIZ);
        sb.append('\'');
        sb.append(", startTime=");
        sb.append(this.LJIIJ);
        sb.append(", endTime=");
        sb.append(this.LJIIJJI);
        sb.append(", finalPath='");
        sb.append(this.LJIIL);
        sb.append('\'');
        sb.append("} ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }
}
