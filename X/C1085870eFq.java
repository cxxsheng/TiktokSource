package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.ShareChannelImpl;
import com.ss.android.ugc.aweme.share.improve.strategy.GrDownloadForbiddenChannel;
import com.ss.android.ugc.aweme.sharer.ext.ToutiaoChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.0eFq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085870eFq extends AbstractC1089880eMJ {
    public final Integer LJII = Integer.valueOf(R.drawable.__res_0x7f08337a);

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return null;
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        return "今日头条";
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
        return ShareFunctionKey.TOUTIAO.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZJ() {
        return this.LIZ.LIZ().getAwemeControl().canShare();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, java.lang.Boolean] */
    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        Aweme awemeLIZ = this.LIZ.LIZ();
        if (!new ToutiaoChannel().isInstalled(AppContextManager.INSTANCE.getApplicationContext()) || C21629519e6.LJJIJ(awemeLIZ)) {
            return false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue() || C1390260mAn.LJII(C1390260mAn.LJI(awemeLIZ), 32)) {
            return false;
        }
        if (awemeLIZ.isAwemeFromXiGua()) {
            return C1085760eFf.LIZ();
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
        if (sharePackage != null && context != null) {
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                Bundle extras = sharePackage.getExtras();
                String str = "";
                if (extras != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
                    str = string;
                }
                GrDownloadForbiddenChannel grDownloadForbiddenChannelLIZJ = ShareChannelImpl.LJI().LIZJ(activity, this.LIZ.LIZ(), sharePackage, str);
                if (grDownloadForbiddenChannelLIZJ == null) {
                    C559630LqQ.LJFF("TouTiaoFunction channel is null", false, false, false, 14);
                    return false;
                }
                AbstractC1089880eMJ.LJIIL(grDownloadForbiddenChannelLIZJ, sharePackage, context);
                return true;
            }
            C559630LqQ.LJFF("TouTiaoFunction context is not activity", false, false, false, 14);
            return false;
        }
        C559630LqQ.LJFF("TouTiaoFunction sharePackage or context is null", false, false, false, 14);
        return false;
    }
}
