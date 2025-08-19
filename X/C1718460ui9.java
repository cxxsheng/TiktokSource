package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.ImEmojiPanelLandingStrategySetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ui9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718460ui9 extends AbstractC1718440ui7 {
    public static int LJIIJJI;
    public boolean LJIIJ;

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return 0;
    }

    @Override // X.AbstractC1722200uoB
    public final boolean LJII(Context context, Fragment fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC1718440ui7
    public final int LJIIJ() {
        return R.drawable.im_selector_emoji_btn_ui_opt;
    }

    @Override // X.AbstractC1718440ui7
    public final boolean isEnable() {
        return this.LIZ.LJFF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1718460ui9(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJ = true;
        this.LJIIIIZZ = false;
    }

    @Override // X.AbstractC1718440ui7
    public final C1718500uiD LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ABIMExperienceOptPart1.LJFF()) {
            return new C1718500uiD(ZoomUtils.LJI(context, 32), ZoomUtils.LJI(context, 32), ZoomUtils.LJI(context, 1));
        }
        return null;
    }

    public final boolean LJIILL(int i) {
        int iLIZ;
        C1718470uiA c1718470uiA;
        int i2 = LJIIJJI;
        C1718510uiE c1718510uiE = (C1718510uiE) ImEmojiPanelLandingStrategySetting.LIZ.getValue();
        if (c1718510uiE != null) {
            iLIZ = c1718510uiE.LIZ();
        } else {
            iLIZ = 1;
        }
        if (i2 < iLIZ && this.LJIIJ) {
            SessionInfo sessionInfo = this.LIZ.LIZ;
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            if (i == 8) {
                c1718470uiA = new C1718480uiB(i, sessionInfo);
            } else {
                c1718470uiA = new C1718470uiA(i, sessionInfo);
            }
            if (c1718470uiA.LIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIILLIIL(int i) {
        C1718470uiA c1718470uiA;
        if (LJIIJJI == 0) {
            SessionInfo sessionInfo = this.LIZ.LIZ;
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            if (i == 8) {
                c1718470uiA = new C1718480uiB(i, sessionInfo);
            } else {
                c1718470uiA = new C1718470uiA(i, sessionInfo);
            }
            Keva.getRepo("im_landing_tab_repo_name").storeInt(c1718470uiA.LIZIZ(), Keva.getRepo("im_landing_tab_repo_name").getInt(c1718470uiA.LIZIZ(), 0) + 1);
        }
    }
}
