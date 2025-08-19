package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0LDt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C543660LDt extends C543670LDu {

    @SerializedName("name")
    public String LIZIZ;

    @Override // X.C543670LDu
    public final boolean LIZ() {
        return !TextUtils.isEmpty(this.LIZIZ);
    }

    @Override // X.C543670LDu
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HashtagTitleMarker{name='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", start=");
        sb.append(this.LIZ);
        sb.append("} ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }
}
