package X;

import android.content.Context;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.experiment.UgSharePanelAwemeWidgetExp;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fEN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1123400fEN extends AbstractC1089880eMJ {
    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.im_ic_s_s_phonearrowup_filled);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.AWEME_DESKTOP.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.im_ic_s_s_phonearrowup);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f117ff5);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (sharePackage != null && context != null) {
            ShareActionImpl.LJJJLIIL().LIZ(this.LIZ.LIZ()).execute(context, sharePackage);
            return true;
        }
        C559630LqQ.LJFF("AddDesktopFunction context or sharePackage is null", false, false, false, 14);
        return false;
    }

    @Override // X.AbstractC1089880eMJ
    public final void LJIILIIL() {
        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb.append(strTryGetDeviceId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        DesktopRequestData desktopRequestData = new DesktopRequestData("ug_aweme_desktop", "share_panel", "none_guide", "passAll", "0", StringBuilderCache.release(sb), null);
        desktopAppManager.getClass();
        DesktopAppManager.LIZ(desktopRequestData, null, true, null, null);
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        if (!((Boolean) UgSharePanelAwemeWidgetExp.LIZ.getValue()).booleanValue()) {
            return false;
        }
        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb.append(strTryGetDeviceId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        return DesktopAppManager.LIZIZ(desktopAppManager, new DesktopRequestData("ug_aweme_desktop", "share_panel", "none_guide", "passAll", "0", StringBuilderCache.release(sb), null));
    }
}
