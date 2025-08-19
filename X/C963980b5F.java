package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.R;

@SettingsKey("recent_share_collection_uiconfig")
/* renamed from: X.0b5F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963980b5F {
    public static final C964740b6T LIZ;

    static {
        C964740b6T c964740b6T = new C964740b6T(true, C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114741), C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114740));
        C964740b6T c964740b6T2 = (C964740b6T) SettingsManager.getInstance().getValueSafely("recent_share_collection_uiconfig", C964740b6T.class, c964740b6T);
        if (c964740b6T2 != null) {
            c964740b6T = c964740b6T2;
        }
        LIZ = c964740b6T;
    }
}
