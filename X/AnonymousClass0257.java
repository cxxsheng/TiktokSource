package X;

import android.net.Uri;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0257, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0257 {

    @SerializedName("show_confirm")
    public boolean LIZ = true;

    @SerializedName("white_list")
    public List<String> LIZIZ;

    public final boolean LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!this.LIZ) {
            return false;
        }
        if (TextUtils.isEmpty(url)) {
            return true;
        }
        Uri uri = Uri.parse(url);
        List<String> list = this.LIZIZ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                AnonymousClass0256.LIZ(uri.getHost(), (String) it.next());
            }
        }
        return true;
    }
}
