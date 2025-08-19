package X;

import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.DressSuitInfo;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.profile.NewProfileInfoViewModel;
import com.bytedance.android.live.profile.ui.util.DressType;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0arR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C955420arR {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(NewProfileUser user) {
        String name;
        Intrinsics.checkNotNullParameter(user, "user");
        DressSuitInfo dressSuitInfo = user.getDressSuitInfo();
        String schema = null;
        if (dressSuitInfo != null) {
            name = dressSuitInfo.getName();
        } else {
            name = null;
        }
        if (!TextUtils.isEmpty(name)) {
            DressSuitInfo dressSuitInfo2 = user.getDressSuitInfo();
            if (dressSuitInfo2 != null) {
                schema = dressSuitInfo2.getSchema();
            }
            if (!TextUtils.isEmpty(schema)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static String LIZIZ(NewProfileInfoViewModel newProfileInfoViewModel, DressType dressType) {
        IImageModel iImageModelNl = newProfileInfoViewModel.nl(dressType);
        if (iImageModelNl != null && iImageModelNl.isValid()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }
}
