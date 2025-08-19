package X;

import com.bytedance.dux.theme.ForceDayNight;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.utils.UserVerify;
import kotlin.Pair;

/* renamed from: X.0YYS, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YYS implements InterfaceC880170YYa {
    @Override // X.InterfaceC880170YYa
    public final void LIZJ(AvatarImageWithVerify avatarImageWithVerify) {
        avatarImageWithVerify.g.setVisibility(8);
    }

    @Override // X.InterfaceC880170YYa
    public final void LIZ(AvatarImageWithVerify avatarImageWithVerify, boolean z) {
        avatarImageWithVerify.g.setVisibility(0);
    }

    @Override // X.InterfaceC880170YYa
    public final boolean LIZIZ(AvatarImageWithVerify avatarImageWithVerify, UserVerify userVerify) {
        boolean z;
        boolean z2;
        Integer num;
        ForceDayNight forceDayNight = avatarImageWithVerify.l;
        if (forceDayNight == ForceDayNight.DARK) {
            z = true;
        } else {
            z = false;
        }
        if (forceDayNight == ForceDayNight.LIGHT) {
            z2 = true;
        } else {
            z2 = false;
        }
        Pair pairLIZ = C880180YYb.LIZ(userVerify, true, z, z2);
        if (pairLIZ != null && (num = (Integer) pairLIZ.getFirst()) != null) {
            avatarImageWithVerify.g.setImageDrawable(avatarImageWithVerify.getResources().getDrawable(num.intValue()));
            return true;
        }
        avatarImageWithVerify.g.setImageDrawable(null);
        avatarImageWithVerify.g.setVisibility(8);
        return false;
    }
}
