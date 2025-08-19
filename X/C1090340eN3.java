package X;

import android.content.Context;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.share.ShareActionService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ugc.aweme.MusicEditButton;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0eN3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1090340eN3 extends AbstractC1089880eMJ {
    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f082e6c);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.EDIT_MUSIC.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.__res_0x7f082e6e);
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        if (!C763740Tqr.LIZ()) {
            return false;
        }
        if (this.LIZ.LIZ().musicEditButton == null && !C1347480l3n.LJFF(this.LIZ.LIZ())) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f118096);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZJ() {
        MusicEditButton musicEditButton;
        if (!C763740Tqr.LIZ()) {
            return false;
        }
        if (!C1347480l3n.LJFF(this.LIZ.LIZ()) && ((musicEditButton = this.LIZ.LIZ().musicEditButton) == null || !musicEditButton.inMusicEditExpire)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        C1090350eN4 c1090350eN4LJJI;
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (sharePackage != null && context != null) {
            ServiceManager serviceManager = ServiceManager.get();
            Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
            ShareActionService shareActionService = (ShareActionService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ShareActionService.class));
            if (shareActionService != null && (c1090350eN4LJJI = shareActionService.LJJI(this.LIZ.LIZ())) != null) {
                c1090350eN4LJJI.execute(context, sharePackage);
                return true;
            }
            return true;
        }
        C559630LqQ.LJFF("EditMusicFunction context or sharePackage is null", false, false, false, 14);
        return false;
    }
}
