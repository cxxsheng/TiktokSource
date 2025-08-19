package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0LDs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C543650LDs extends C0LE0 {

    @SerializedName("name")
    public String LJIIIZ;

    public final boolean LIZIZ() {
        return LIZ() & true;
    }

    @Override // X.C0LE0
    public final boolean LIZ() {
        return !TextUtils.isEmpty(this.LJIIIZ);
    }

    @Override // X.C0LE0
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HashtagSticker{name='");
        sb.append(this.LJIIIZ);
        sb.append('\'');
        sb.append(", checkInvalid=");
        sb.append(LIZIZ());
        sb.append("} ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }
}
