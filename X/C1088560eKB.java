package X;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.DuetMobEventConfig;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eKB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088560eKB implements SheetAction {
    public static final String c = ChannelKey.duet.getValue();
    public final Aweme a;
    public final String b;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f1126b6;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return iconId();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        if (C1083510eC2.LIZ) {
            return R.drawable.__res_0x7f0859cb;
        }
        return R.drawable.__res_0x7f082769;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        if (!C1694890u68.LIZIZ(this.a) && !this.a.isPaidSeries() && !this.a.isLimitedFreeSeries()) {
            return true;
        }
        return false;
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

    public C1088560eKB(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.a = aweme;
        this.b = eventType;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("enter_method", "");
        String string2 = sharePackage.getExtras().getString("enter_from", "");
        Aweme aweme = this.a;
        String aid = aweme.duetOriginItemId;
        if (aid == null) {
            aid = aweme.getAid();
        }
        String aid2 = this.a.getAid();
        Integer num = this.a.duration;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        DuetMobEventConfig duetMobEventConfig = new DuetMobEventConfig("duet_entrance_click", aid, aid2, iIntValue, string, string2, null, null, null, null, "duet", null, Integer.valueOf(C21629519e6.LIZJ(this.a)));
        IExternalService.Companion companion = IExternalService.Companion;
        IExternalService.Companion.getOrDefault$default(companion, null, 1, null).duetAndDuetSingService().mobEvent(duetMobEventConfig);
        if (sharePackage.isFeedLiveShare()) {
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f11801d).show();
            return;
        }
        if (!C1085920eFv.LIZ(this, context, this.a, this.b)) {
            return;
        }
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            DmtToast.makeNeutralToast(context, context.getString(R.string.__res_0x7f1188ca)).show();
            return;
        }
        C1281390jLC c1281390jLC = new C1281390jLC(string2, string, "合拍");
        OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"m.l.plugin.tools_plugin"}, c1281390jLC);
        AsyncService<IExternalService> asyncServiceAsyncSpi = companion.asyncSpi(null);
        asyncServiceAsyncSpi.setSnapshot(c1281390jLC);
        asyncServiceAsyncSpi.loadingRoute("/plugin/tools/shoot");
        asyncServiceAsyncSpi.withDialog(C1280360jJX.LIZIZ(context));
        asyncServiceAsyncSpi.execute(new ALambdaS235S0300000_12(this, context, sharePackage, 64)).onFailure(new ALambdaS888S0100000_4(context, 663));
    }
}
