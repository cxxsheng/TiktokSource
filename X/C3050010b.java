package X;

import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("is_open_alog_filter_opt")
/* renamed from: X.010b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3050010b {
    public static final boolean LIZ = !TextUtils.isEmpty(ABManager.getInstance().getStringValue(true, "is_open_alog_filter_opt", 31744, ""));
}
