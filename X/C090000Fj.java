package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("jingxuan_download_opt_setting")
/* renamed from: X.00Fj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C090000Fj {
    public static final String LIZ;

    static {
        String str = "{\"modify_force\":0,\"segment_config\":{\"segment_mode\":1,\"thread_count\":6,\"url_balance\":2,\"ratio_segment\":1}}";
        String stringValue = ABManager.getInstance().getStringValue(true, "jingxuan_download_opt_setting", 31744, "{\"modify_force\":0,\"segment_config\":{\"segment_mode\":1,\"thread_count\":6,\"url_balance\":2,\"ratio_segment\":1}}");
        if (stringValue != null) {
            str = stringValue;
        }
        LIZ = str;
    }
}
