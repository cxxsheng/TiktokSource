package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.model.ActionStatus;
import com.ss.android.ugc.aweme.share.AllSceneShareChannelImpl;
import com.ss.android.ugc.aweme.share.VideoOutWrapChannel;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ext.InstagramChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;

/* renamed from: X.0eK4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088490eK4 extends AbstractC1089880eMJ {
    public final Integer LJII = Integer.valueOf(R.drawable.__res_0x7f083429);

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return null;
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        return "instagram";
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
        return ShareFunctionKey.INSTAGRAM.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZJ() {
        if (this.LIZ.LIZJ() != 1 || C20722815wF.LIZIZ.LJ(this.LIZ.LIZ()).LIZ != ActionStatus.NORMAL) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        boolean z;
        if (!new InstagramChannel().isInstalled(AppContextManager.INSTANCE.getApplicationContext())) {
            return false;
        }
        Aweme awemeLIZ = this.LIZ.LIZ();
        if (awemeLIZ.getAwemeType() == 68) {
            return false;
        }
        InterfaceC1082590eAY interfaceC1082590eAYLIZIZ = this.LIZ.LIZIZ();
        if (!C1085300eEv.LIZ(C1088470eK2.LJII, interfaceC1082590eAYLIZIZ) || this.LIZ.LIZJ() != 1) {
            return false;
        }
        C20722815wF c20722815wF = C20722815wF.LIZIZ;
        C1088580eKD c1088580eKD = new C1088580eKD(awemeLIZ);
        if (interfaceC1082590eAYLIZIZ == SceneType.longVideo) {
            z = true;
        } else {
            z = false;
        }
        c1088580eKD.LIZJ = z;
        if (c20722815wF.LJII(new C1088590eKE(c1088580eKD)).LIZ == ActionStatus.HIDDEN) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        Activity activity;
        String string;
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (sharePackage != null && activity != null) {
            Bundle extras = sharePackage.getExtras();
            String str = "";
            if (extras != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
                str = string;
            }
            VideoOutWrapChannel videoOutWrapChannelLJI = AllSceneShareChannelImpl.LJIILLIIL().LJI(activity, new InstagramChannel(), sharePackage, this.LIZ.LIZ(), str);
            if (videoOutWrapChannelLJI != null) {
                AbstractC1089880eMJ.LJIIL(videoOutWrapChannelLJI, sharePackage, activity);
                return true;
            }
            return true;
        }
        C559630LqQ.LJFF("InstagramFunction sharePackage or context is null", false, false, false, 14);
        return false;
    }
}
