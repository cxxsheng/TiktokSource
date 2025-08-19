package X;

import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x9y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1812590x9y implements InterfaceC1818620xJh {
    public final /* synthetic */ C1746180vQr LIZ;

    @Override // X.InterfaceC1818620xJh
    public final void onFail(String str) {
    }

    public C1812590x9y(C1746180vQr c1746180vQr) {
        this.LIZ = c1746180vQr;
    }

    @Override // X.InterfaceC1818620xJh
    public final void LIZ(C1824700xTV user) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(user, "user");
        int iDip2Px = (int) UIUtils.dip2Px(this.LIZ.LIZ, 24.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(this.LIZ.LIZ, 24.0f);
        AvatarImageView avatarImageView = this.LIZ.LJ;
        C20956082t c20956082tLIZ = user.LIZ();
        if (c20956082tLIZ != null) {
            strLIZ = c20956082tLIZ.LIZ();
        } else {
            strLIZ = null;
        }
        FrescoHelper.LJIILIIL(avatarImageView, strLIZ, iDip2Px, iDip2Px2);
    }
}
