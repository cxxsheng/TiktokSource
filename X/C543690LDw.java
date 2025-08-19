package X;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0LDw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C543690LDw extends C0LE0 {

    @SerializedName("sticker_id")
    public String LJIIIZ;

    @SerializedName("text_info")
    public String LJIIJ;

    @Override // X.C0LE0
    public final boolean LIZ() {
        if (!TextUtils.isEmpty(this.LJIIJ)) {
            return true;
        }
        return false;
    }
}
