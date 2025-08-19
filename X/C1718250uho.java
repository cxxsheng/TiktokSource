package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718250uho extends AbstractC1718440ui7 {
    public final int LJIIJ;
    public boolean LJIIJJI;

    @Override // X.AbstractC1722200uoB
    public final boolean LJII(Context context, Fragment fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return this.LJIIJ;
    }

    @Override // X.AbstractC1718440ui7
    public final int LJIIJ() {
        if (ABIMExperienceOptPart1.LJFF()) {
            return R.drawable.__res_0x7f082830;
        }
        return R.drawable.__res_0x7f08282f;
    }

    @Override // X.AbstractC1718440ui7
    public final void LJIILIIL() {
        String str;
        if (this.LJIIJJI) {
            return;
        }
        this.LJIIJJI = true;
        if (this.LIZ.LIZ.getFromHalfScreen()) {
            str = "chat_half";
        } else {
            str = "chat";
        }
        C1712310uYE c1712310uYE = new C1712310uYE("im_input_game_module_show", this.LIZ.LIZ.getConversationId(), str);
        c1712310uYE.LIZJ("button_name", "default");
        c1712310uYE.report();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1718250uho(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJ = 58;
        this.LJIIIIZZ = false;
    }

    @Override // X.AbstractC1718440ui7
    public final C1718500uiD LJIIIZ(Context context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        int iLJI = ZoomUtils.LJI(context, 44);
        int iLJI2 = ZoomUtils.LJI(context, 44);
        if (ABIMExperienceOptPart1.LJFF()) {
            i = 7;
        } else {
            i = 12;
        }
        return new C1718500uiD(iLJI, iLJI2, ZoomUtils.LJI(context, i));
    }

    @Override // X.AbstractC1718440ui7
    public final boolean LJIIIIZZ(String str, Activity activity) {
        if (str != null && str.length() != 0) {
            return false;
        }
        return true;
    }
}
