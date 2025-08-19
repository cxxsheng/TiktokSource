package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0An2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C277250An2 {
    public static String LIZ(Bundle bundle) {
        if (bundle == null) {
            return "-2";
        }
        String string = bundle.getString("live.intent.extra.item_id_for_view_pager", "");
        if (!TextUtils.isEmpty(string)) {
            Intrinsics.checkNotNull(string);
            return string;
        }
        long j = bundle.getLong("live.intent.extra.ROOM_ID", -1L);
        boolean z = bundle.getBoolean("live.intent.extra.IS_PSEUDO_LIVING", false);
        String strValueOf = String.valueOf(j);
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strValueOf);
            sb.append("_pseudo");
            strValueOf = StringBuilderCache.release(sb);
        }
        bundle.putString("live.intent.extra.item_id_for_view_pager", strValueOf);
        return strValueOf;
    }
}
