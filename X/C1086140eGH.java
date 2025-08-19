package X;

import android.content.Context;
import android.os.Bundle;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.AllSceneShareChannelImpl;
import com.ss.android.ugc.aweme.share.LinkOutWrapChannel;
import com.ss.android.ugc.aweme.sharer.ext.WhatsappChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;

/* renamed from: X.0eGH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1086140eGH extends AbstractC1089880eMJ {
    public final Integer LJII = Integer.valueOf(R.drawable.__res_0x7f08342d);

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return null;
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        return "whatsapp";
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return null;
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIIZ() {
        return this.LJII;
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.WHATSAPP.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZJ() {
        if (this.LIZ.LIZJ() != 1) {
            return true;
        }
        return this.LIZ.LIZ().getAwemeControl().canShare();
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        if (!new WhatsappChannel().isInstalled(AppContextManager.INSTANCE.getApplicationContext())) {
            return false;
        }
        if (this.LIZ.LIZJ() == 1 && C1390260mAn.LJII(C1390260mAn.LJI(this.LIZ.LIZ()), 32)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        String string;
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (sharePackage != null && context != null) {
            Bundle extras = sharePackage.getExtras();
            String str = "";
            if (extras != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
                str = string;
            }
            LinkOutWrapChannel linkOutWrapChannelLJIIJ = AllSceneShareChannelImpl.LJIILLIIL().LJIIJ(new WhatsappChannel(), this.LIZ.LIZJ(), sharePackage, str);
            if (linkOutWrapChannelLJIIJ != null) {
                AbstractC1089880eMJ.LJIIL(linkOutWrapChannelLJIIJ, sharePackage, context);
                return true;
            }
            return true;
        }
        C559630LqQ.LJFF("WhatsAppFunction context or sharePackage is null", false, false, false, 14);
        return false;
    }
}
