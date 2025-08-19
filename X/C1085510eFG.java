package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.compliance.api.services.experiment.VideoReportSchemaReplace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eFG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085510eFG extends AbstractC1085520eFH {
    public final Aweme b;
    public final InterfaceC2238708j8<C21629419e5> c;
    public final boolean d;
    public final SharePackage e;
    public String f;

    @Override // X.AbstractC1085520eFH, com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        if (this.e == null || !ShareFeedImpl.LJJI().LJIJJ(this.e)) {
            if (C1083510eC2.LIZ) {
                return R.drawable.__res_0x7f0859e7;
            }
            if (!TiktokSkinHelper.isNightMode()) {
                return R.drawable.__res_0x7f083370;
            }
        }
        return R.drawable.__res_0x7f083371;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        String aid;
        HashMap<String, String> mapHashMapOf;
        Serializable serializable;
        HashMap map;
        String string;
        Object orDefault;
        HashMap<String, String> mapHashMapOf2;
        String str;
        String uid;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!this.d) {
            if (this.b.getAwemeType() == 13 && !C1085550eFK.LIZIZ(context, this.b, true)) {
                return;
            }
        } else if (C1085550eFK.LIZJ(context, this.b)) {
            return;
        }
        if (!C1086910eHW.LIZ(this.b)) {
            return;
        }
        String string2 = sharePackage.getExtras().getString("enter_from");
        if (string2 == null) {
            string2 = "";
        }
        String string3 = sharePackage.getExtras().getString("enter_method");
        if (string3 == null) {
            string3 = "";
        }
        this.f = string3;
        int i = sharePackage.getExtras().getInt("page_type");
        String string4 = sharePackage.getExtras().getString("forward_page_type");
        if (string4 == null) {
            string4 = "";
        }
        EventJsonBuilder eventJsonBuilderLIZ = C1085550eFK.LIZ(this.b, string2, Integer.valueOf(i), string4, this.d);
        C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
        Aweme aweme = this.b;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        InterfaceC1067450dm8 interfaceC1067450dm8LIZIZ = C1079320e5H.LIZIZ(context, string2, aid);
        c1067490dmC.getClass();
        C1068800doJ.LJI(eventJsonBuilderLIZ, C1067490dmC.LIZJ(interfaceC1067450dm8LIZIZ));
        if (TextUtils.equals(this.f, "click_share_button")) {
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("share_video");
            mobClickObtain.setLabelName("report");
            mobClickObtain.setValue(C16EO.LIZIZ(this.b));
            mobClickObtain.setJsonObject(eventJsonBuilderLIZ.build());
            MobClickHelper.onEvent(mobClickObtain);
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            DmtToast.makeNegativeToast(context, R.string.network_unavailable).show();
            return;
        }
        if (this.b.getAuthor() == null) {
            return;
        }
        boolean zAreEqual = Intrinsics.areEqual(sharePackage.getExtras().getString("share_panel_type", "type_common"), "type_landscape");
        String string5 = sharePackage.getExtras().getString("btm_id", "");
        String strLJFF = AdAppendLogUtils.LJIIIIZZ().LJFF(this.b);
        String string6 = null;
        SplashAdServices.getSplashAdService().LJIIJ(this.b, "draw_ad", "topview_splash_report", null, null);
        if (this.b.isAd()) {
            Bundle extras = sharePackage.getExtras();
            if (extras == null || (string = extras.getString("tag")) == null) {
                Bundle extras2 = sharePackage.getExtras();
                if (extras2 != null) {
                    serializable = extras2.getSerializable(MiPushMessage.KEY_EXTRA);
                } else {
                    serializable = null;
                }
                if (serializable instanceof HashMap) {
                    map = (HashMap) serializable;
                } else {
                    map = null;
                }
                if (map == null || (orDefault = map.getOrDefault("tag", "draw_ad")) == null || (string = orDefault.toString()) == null) {
                    string = "draw_ad";
                }
            }
            ShareDependService.LIZ.getClass();
            ShareDependService shareDependServiceLIZ = C1081320e8V.LIZ();
            Aweme aweme2 = this.b;
            String str2 = this.f;
            if (VideoReportSchemaReplace.LIZ()) {
                mapHashMapOf2 = MapsKt__MapsKt.hashMapOf(TuplesKt.to("event_params", FormatExtensionKtKt.toJSONString(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action_type", "share")))), TuplesKt.to("btm_id", string5), TuplesKt.to("tag", string), TuplesKt.to("clue_is_biz_account", strLJFF));
            } else {
                mapHashMapOf2 = MapsKt__MapsKt.hashMapOf(TuplesKt.to("btm_id", string5), TuplesKt.to("tag", string), TuplesKt.to("clue_is_biz_account", strLJFF));
            }
            shareDependServiceLIZ.LJIJJ(aweme2, string2, context, str2, zAreEqual ? 1 : 0, mapHashMapOf2);
            if (TextUtils.equals(this.f, "click_share_button")) {
                str = "report_share";
            } else {
                str = "report_longpress";
            }
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ(string, AwemeRawAdExtensions.LIZIZ(this.b), "otherclick", null);
            c19818112ZcLJ.LIZLLL(str, "refer");
            User author = this.b.getAuthor();
            if (author != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            c19818112ZcLJ.LIZJ(uid, "author_id");
            Bundle extras3 = sharePackage.getExtras();
            if (extras3 != null) {
                string6 = extras3.getString("column_type");
            }
            c19818112ZcLJ.LIZJ(string6, "column_type");
            c19818112ZcLJ.LJIIIZ();
            return;
        }
        if (VideoReportSchemaReplace.LIZ() && CommonAdDataBaseUtils.LJJJJL(this.b)) {
            mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("event_params", FormatExtensionKtKt.toJSONString(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action_type", "share")))), TuplesKt.to("btm_id", string5), TuplesKt.to("clue_is_biz_account", strLJFF));
        } else {
            mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("btm_id", string5), TuplesKt.to("clue_is_biz_account", strLJFF));
        }
        ShareDependService.LIZ.getClass();
        C1081320e8V.LIZ().LJIJJ(this.b, string2, context, this.f, zAreEqual ? 1 : 0, mapHashMapOf);
    }

    public C1085510eFG(InterfaceC2238708j8 interfaceC2238708j8, Aweme aweme, SharePackage sharePackage, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.b = aweme;
        this.c = interfaceC2238708j8;
        this.d = z;
        this.e = sharePackage;
        this.f = "";
    }
}
