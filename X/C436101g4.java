package X;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01g4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C436101g4 {

    @SerializedName("open")
    public int LIZ;

    @SerializedName("white_list")
    public String[] LIZIZ;

    public final void LIZ(Map<String, Long> pageMap) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(pageMap, "pageMap");
        String[] strArr = this.LIZIZ;
        if (strArr != null) {
            for (String str : strArr) {
                if (str != null) {
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() == 2) {
                        String string = StringsKt__StringsKt.trim((CharSequence) listSplit$default.get(0)).toString();
                        if (!TextUtils.isEmpty(string)) {
                            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(StringsKt__StringsKt.trim((CharSequence) listSplit$default.get(1)).toString());
                            if (longOrNull != null) {
                                jLongValue = longOrNull.longValue();
                            } else {
                                jLongValue = 1000;
                            }
                            pageMap.put(string, Long.valueOf(jLongValue));
                        }
                    }
                }
            }
        }
    }
}
