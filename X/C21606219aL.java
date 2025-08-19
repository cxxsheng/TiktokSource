package X;

import com.bytedance.android.formatapi.FormatUtil;
import com.bytedance.android.formatapi.experiment.EnableFoldPadShowFormat;
import com.ss.android.ugc.aweme.profile.model.FormatData;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;

/* renamed from: X.19aL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21606219aL {
    public static final C21606219aL LIZ = new C21606219aL();

    @JvmStatic
    public static final boolean LIZ(User user) {
        FormatData data;
        LIZ.getClass();
        if (user != null && (data = user.formatData()) != null && data.getFormatId() != 0 && data.isShow()) {
            if (!((Boolean) FormatUtil.LIZ.getValue()).booleanValue() || ((Boolean) EnableFoldPadShowFormat.LIZ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
