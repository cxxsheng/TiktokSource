package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

@ABKey("medium_chan_feed_aweme_type_white_list")
/* renamed from: X.019k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3293019k {
    public static final List<Integer> LIZ;
    public static final List<Integer> LIZIZ;

    static {
        List<Integer> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(0);
        LIZ = listMutableListOf;
        String value = ABManager.getInstance().getStringValue(true, "medium_chan_feed_aweme_type_white_list", 31744, "");
        if (StringUtilsKt.isNonNullOrEmpty(value)) {
            Intrinsics.checkNotNullExpressionValue(value, "value");
            Iterator it = StringsKt__StringsKt.split$default((CharSequence) value, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
            while (it.hasNext()) {
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) it.next());
                if (intOrNull != null) {
                    LIZ.add(Integer.valueOf(intOrNull.intValue()));
                }
            }
        }
        LIZIZ = listMutableListOf;
    }
}
