package X;

import android.content.Context;
import com.bd.im.model.share.ShareFunctionKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eEF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084880eEF extends AbstractC1089880eMJ {
    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return null;
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f082b46);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.SAVE_LOCAL.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1137f5);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        Map<String, String> map;
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (sharePackage != null && context != null) {
            ShareService shareService = ShareProxyService.shareService();
            C1089860eMH c1089860eMH = this.LIZ.LIZLLL;
            if (c1089860eMH != null) {
                map = c1089860eMH.LJIJ;
            } else {
                map = null;
            }
            SheetAction saveLocalSheetAction = shareService.getSaveLocalSheetAction(map);
            if (saveLocalSheetAction != null) {
                saveLocalSheetAction.execute(context, sharePackage);
                return true;
            }
            return true;
        }
        C559630LqQ.LJFF("SaveLocalFunction context or sharePackage is null", false, false, false, 14);
        return false;
    }
}
