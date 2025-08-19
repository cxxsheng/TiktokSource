package X;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService;
import kotlin.jvm.internal.ALambdaS251S0300000_28;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eP2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091570eP2 implements SheetAction {
    public final Aweme a;
    public final String b;
    public final boolean c;
    public final String d;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f117693;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return R.drawable.__res_0x7f083375;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return ChannelKey.reuseSticker.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        if (C1083510eC2.LIZ) {
            return R.drawable.__res_0x7f0859e8;
        }
        return R.drawable.__res_0x7f083374;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!C1085920eFv.LIZ(this, context, this.a, this.b)) {
            return;
        }
        ToolsDetailService toolsDetailServiceLJJIJIIJI = ToolsDetailServiceImpl.LJJIJIIJI();
        if (sharePackage.getExtras().containsKey("shoot_way")) {
            strValueOf = String.valueOf(sharePackage.getExtras().getString("shoot_way"));
        } else if (this.c) {
            strValueOf = "green_screen";
        } else {
            strValueOf = "prop_reuse";
        }
        if (toolsDetailServiceLJJIJIIJI.LJIILJJIL(context, strValueOf)) {
            return;
        }
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            DmtToast.makeNeutralToast(context, context.getString(R.string.__res_0x7f1188ca)).show();
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(C1280360jJX.LIZIZ(context), this.b, "click_share_button");
            return;
        }
        String string = sharePackage.getExtras().getString("enter_from");
        String str = "ReuseStickerAction";
        if (string == null) {
            string = "ReuseStickerAction";
        }
        String string2 = sharePackage.getExtras().getString("enter_method");
        if (string2 != null) {
            str = string2;
        }
        C1281390jLC c1281390jLC = new C1281390jLC(string, str, "同款特效/道具");
        OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"m.l.plugin.tools_plugin"}, c1281390jLC);
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.setSnapshot(c1281390jLC);
        asyncServiceAsyncSpi.loadingRoute("/plugin/tools/shoot");
        asyncServiceAsyncSpi.withDialog(C1280360jJX.LIZIZ(context));
        asyncServiceAsyncSpi.execute(new ALambdaS251S0300000_28(this, context, sharePackage, 18)).onFailure(new ALambdaS888S0100000_4(context, 664));
    }

    public C1091570eP2(Aweme aweme, String eventType, String str, int i) {
        str = (i & 8) != 0 ? null : str;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.a = aweme;
        this.b = eventType;
        this.c = false;
        this.d = str;
    }
}
