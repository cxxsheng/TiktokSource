package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_BROADCAST_CUSTOM_TOAST;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n1C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422750n1C {
    public static void LIZ(int i, Context context) {
        if (context == null) {
            return;
        }
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (!TextUtils.isEmpty(string)) {
            UIToastUtil uIToastUtil = UIToastUtil.LIZ;
            Boolean value = LIVE_ENABLE_BROADCAST_CUSTOM_TOAST.INSTANCE.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            UIToastUtil.showTextToast$default(uIToastUtil, context, string, 0, value.booleanValue(), false, 16, (Object) null);
        }
    }
}
