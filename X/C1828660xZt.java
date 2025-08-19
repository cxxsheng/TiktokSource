package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("viewer_record_authorization_config")
/* renamed from: X.0xZt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1828660xZt {
    public static final String LIZIZ;

    @Group
    public static final C1828670xZu LIZ = (C1828670xZu) SettingsManager.getInstance().getValueSafely("viewer_record_authorization_config", C1828670xZu.class, LIZ);

    @Group
    public static final C1828670xZu LIZ = (C1828670xZu) SettingsManager.getInstance().getValueSafely("viewer_record_authorization_config", C1828670xZu.class, LIZ);

    static {
        String string = C817760Vvn.LJ().getString(R.string.__res_0x7f116d47);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZIZ = string;
    }
}
