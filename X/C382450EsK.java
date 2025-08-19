package X;

import android.os.SystemClock;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0EsK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382450EsK {

    @SerializedName("index")
    public Integer LIZ;

    @SerializedName("aids")
    public String LIZIZ;

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        boolean z;
        String str;
        List listSplit$default;
        String str2 = this.LIZIZ;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (str = this.LIZIZ) == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null) {
            return "";
        }
        if (listSplit$default.size() == 1) {
            return (String) listSplit$default.get(0);
        }
        String str3 = (String) listSplit$default.get((int) (SystemClock.elapsedRealtime() % listSplit$default.size()));
        if (str3 == null) {
            return "";
        }
        return str3;
    }
}
