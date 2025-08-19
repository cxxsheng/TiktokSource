package X;

import android.content.Context;
import com.bd.im.model.share.ShareFunctionKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.share.qrcode.service.UgPublishShareServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eFd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085740eFd extends AbstractC1089880eMJ {
    public final Integer LJII = Integer.valueOf(R.color.__res_0x7f0610d8);
    public final Integer LJIIIIZZ = Integer.valueOf(R.drawable.im_share_function_green_bg);

    @Override // X.AbstractC1089880eMJ
    public final Integer LIZLLL() {
        return this.LJIIIIZZ;
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJ() {
        return this.LJII;
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.QR_CODE.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        UgPublishShareServiceImpl.LJFF().LIZ();
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1172bc);
        Intrinsics.checkNotNull(string);
        return string;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        String str;
        C1089860eMH c1089860eMH = this.LIZ.LIZLLL;
        if (c1089860eMH != null) {
            str = c1089860eMH.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, SharePanelScene.USER_CARD_SHARE_PANEL.getScene())) {
            return true;
        }
        return ShareActionImpl.LJJJLIIL().LJJIJIIJIL(this.LIZ.LIZJ(), this.LIZ.LIZIZ(), this.LIZ.LIZ());
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZJ() {
        String str;
        C1089860eMH c1089860eMH = this.LIZ.LIZLLL;
        if (c1089860eMH != null) {
            str = c1089860eMH.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, SharePanelScene.USER_CARD_SHARE_PANEL.getScene())) {
            return true;
        }
        return ShareActionImpl.LJJJLIIL().LJIIIZ(this.LIZ.LIZJ(), this.LIZ.LIZ());
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        String str;
        int i;
        C1089860eMH c1089860eMH = this.LIZ.LIZLLL;
        if (c1089860eMH != null) {
            str = c1089860eMH.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, SharePanelScene.USER_CARD_SHARE_PANEL.getScene())) {
            i = R.drawable.__res_0x7f082e6a;
        } else {
            i = R.drawable.__res_0x7f082d34;
        }
        return Integer.valueOf(i);
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        String str;
        int i;
        C1089860eMH c1089860eMH = this.LIZ.LIZLLL;
        if (c1089860eMH != null) {
            str = c1089860eMH.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, SharePanelScene.USER_CARD_SHARE_PANEL.getScene())) {
            i = R.drawable.__res_0x7f082e6a;
        } else {
            i = R.drawable.__res_0x7f082c29;
        }
        return Integer.valueOf(i);
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        String str;
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (sharePackage != null && context != null) {
            C1089860eMH c1089860eMH = c1088100eJR.LIZLLL;
            if (c1089860eMH != null) {
                str = c1089860eMH.LIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, SharePanelScene.USER_CARD_SHARE_PANEL.getScene())) {
                new QrCodeSharePlatformAction(4, sharePackage, null, null, 12).execute(context, sharePackage);
                return true;
            }
            if (Intrinsics.areEqual(str, SharePanelScene.TEMPLATE_SHARE_PANEL.getScene())) {
                new QrCodeSharePlatformAction(71, sharePackage, null, null, 12).execute(context, sharePackage);
                return true;
            }
            String str2 = "";
            String string = sharePackage.getExtras().getString(ExtraKey.enterFrom.getValue(), "");
            if (string != null) {
                str2 = string;
            }
            C1094140eTB c1094140eTBLJIL = ShareActionImpl.LJJJLIIL().LJIL(this.LIZ.LIZJ(), this.LIZ.LIZ(), sharePackage, str2);
            if (c1094140eTBLJIL != null) {
                c1094140eTBLJIL.execute(context, sharePackage);
            }
            return true;
        }
        C559630LqQ.LJFF("GenerateQrCodeFunction context or sharePackage is null", false, false, false, 14);
        return false;
    }
}
