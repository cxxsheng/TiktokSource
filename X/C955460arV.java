package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.base.model.user.UserProfileDataResp;
import com.bytedance.android.live.profile.ui.util.DressType;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0arV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C955460arV {
    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(C1430760nE7 response) {
        UserProfileDataResp userProfileDataResp;
        NewProfileUser newProfileUser;
        InterfaceC953550aoQ interfaceC953550aoQJo;
        String str;
        ProfileCustomSkin profileCustomSkin;
        Intrinsics.checkNotNullParameter(response, "response");
        if (C955110aqw.LIZ.getValue().LJIIJ() && (userProfileDataResp = (UserProfileDataResp) response.data) != null && (newProfileUser = userProfileDataResp.profileUser) != null) {
            InterfaceC21062317Nq interfaceC21062317NqLIZIZ = C1635900sYz.LIZIZ();
            C21097817aX c21097817aX = null;
            if (interfaceC21062317NqLIZIZ != null && (interfaceC953550aoQJo = interfaceC21062317NqLIZIZ.jo()) != null) {
                ProfileSkin profileSkin = newProfileUser.mProfileSkin;
                if (profileSkin == null || (profileCustomSkin = profileSkin.skin) == null || (str = profileCustomSkin.dressId) == null) {
                    str = "";
                }
                c21097817aX = (C21097817aX) interfaceC953550aoQJo.LIZ(str, Reflection.getOrCreateKotlinClass(C21097817aX.class));
            }
            IImageModel iImageModelLIZ = C956810atg.LIZ(newProfileUser, DressType.BorderEnterWebp, c21097817aX);
            if (iImageModelLIZ != null) {
                LiveImageUtils.LJJII(iImageModelLIZ);
            }
            IImageModel iImageModelLIZ2 = C956810atg.LIZ(newProfileUser, DressType.BorderLoopWebp, c21097817aX);
            if (iImageModelLIZ2 != null) {
                LiveImageUtils.LJJII(iImageModelLIZ2);
            }
            IImageModel iImageModelLIZ3 = C956810atg.LIZ(newProfileUser, DressType.PanelLoopWebp, c21097817aX);
            if (iImageModelLIZ3 != null) {
                LiveImageUtils.LJJII(iImageModelLIZ3);
            }
        }
    }
}
