package X;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_group_share")
/* renamed from: X.043E, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C043E {

    @Group
    public static final AnonymousClass0300 LIZ;

    static {
        String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114131);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11412f);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        LIZ = new AnonymousClass0300(false, false, 8, string, string2, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 5, 5);
    }
}
