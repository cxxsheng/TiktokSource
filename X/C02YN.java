package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02YN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02YN {

    @SerializedName("biz_tags")
    public final List<String> LIZ;

    @SerializedName("scene_tags")
    public final List<String> LIZIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZJ;

    @SerializedName("type")
    public final int LIZLLL = 1;

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ(String str, String str2, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        List<String> list = this.LIZ;
        if (list != null && !list.isEmpty() && (str == null || !this.LIZ.contains(str))) {
            return false;
        }
        List<String> list2 = this.LIZIZ;
        if (list2 != null && !list2.isEmpty() && (str2 == null || !this.LIZIZ.contains(str2))) {
            return false;
        }
        String str3 = this.LIZJ;
        if (str3 == null || StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) str3, false, 2, (Object) null)) {
            return true;
        }
        return false;
    }
}
