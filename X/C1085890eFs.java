package X;

import android.content.Context;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.ShareChannelImpl;
import com.ss.android.ugc.aweme.share.improve.strategy.GrDownloadForbiddenChannel;
import com.ss.android.ugc.aweme.sharer.ext.LarkChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;

/* renamed from: X.0eFs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085890eFs extends AbstractC1089880eMJ {
    public final Integer LJII = Integer.valueOf(R.drawable.__res_0x7f0830e2);

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return null;
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        return "飞书";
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
        return ShareFunctionKey.LARK.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZJ() {
        return this.LIZ.LIZ().getAwemeControl().canShare();
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (sharePackage != null && context != null) {
            GrDownloadForbiddenChannel grDownloadForbiddenChannelLJ = ShareChannelImpl.LJI().LJ(this.LIZ.LIZ());
            if (grDownloadForbiddenChannelLJ == null) {
                C559630LqQ.LJFF("LarkFunction channel is null", false, false, false, 14);
                return false;
            }
            AbstractC1089880eMJ.LJIIL(grDownloadForbiddenChannelLJ, sharePackage, context);
            return true;
        }
        C559630LqQ.LJFF("LarkFunction sharePackage or context is null", false, false, false, 14);
        return false;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        if (!new LarkChannel().isInstalled(AppContextManager.INSTANCE.getApplicationContext()) || C1390260mAn.LJII(C1390260mAn.LJI(this.LIZ.LIZ()), 32) || !C01Z8.LIZIZ.LIZ.getEnablePlatformShareLark()) {
            return false;
        }
        if (this.LIZ.LIZ().isAwemeFromXiGua()) {
            return C1085760eFf.LIZ();
        }
        return true;
    }
}
