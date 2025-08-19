package com.bytedance.android.live.broadcastgame.opengame.control.report;

import X.C1458540nwv;
import X.C1459240ny3;
import X.C1480860oWv;
import X.C2359291HGy;
import X.C302520Bmh;
import X.InterfaceC1459190nxy;
import Y.AConsumerS117S0100000_30;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.live.base.model.user.UploadResult;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.opengame.dialog.OpenGameReportDialog;
import com.bytedance.android.live.broadcastgame.opengame.dialog.OpenGameReportSubmitDialog;
import com.bytedance.android.live.broadcastgame.opengame.network.GameReportApi;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS967S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes25.dex */
public final class ReportSubmitControl {
    public static final TokenCert LJIILIIL = TokenCert.Companion.with("bpea-live_reportsubmitcontrol_open_gallery");
    public final FragmentActivity LIZ;
    public final C1459240ny3 LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final int LJI;
    public final boolean LJII;
    public final OpenGameReportDialog.InnerPageParams LJIIIIZZ;
    public final C302520Bmh LJIIIZ;
    public InterfaceC1459190nxy LJIIJ;
    public final UploadAssister LJIIJJI;
    public UploadResult LJIIL;

    public final void LIZIZ() {
        FragmentManager supportFragmentManager = this.LIZ.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.findFragmentByTag(OpenGameReportSubmitDialog.class.getName()) == null) {
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(this.LJIIIZ, OpenGameReportSubmitDialog.class.getName());
            fragmentTransactionBeginTransaction.commitNow();
        }
        C1480860oWv.LJIIJJI(this.LIZ, this.LJIIIZ, 40003, LJIILIIL, null);
    }

    public final void LIZ() {
        Object obj;
        String reportDesc;
        String str;
        String reportDesc2;
        String strLIZ;
        String path;
        String reportDesc3;
        HashMap map = new HashMap();
        map.put("user_id", String.valueOf(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString()));
        map.put("room_id", String.valueOf(this.LIZLLL));
        map.put("program_id", this.LIZJ);
        map.put("program_name", this.LJ);
        String str2 = "anchor";
        if (this.LJFF) {
            obj = "anchor";
        } else {
            obj = "user";
        }
        map.put("user_type", obj);
        map.put(MiPushCommandMessage.KEY_REASON, this.LIZIZ.LIZIZ);
        InterfaceC1459190nxy interfaceC1459190nxy = this.LJIIJ;
        String str3 = "";
        if (interfaceC1459190nxy == null || (reportDesc = interfaceC1459190nxy.getReportDesc()) == null) {
            reportDesc = "";
        }
        map.put("detail", reportDesc);
        C2359291HGy.LIZLLL().sendLog("livesdk_open_platform_report_submit", map, new Object[0]);
        HashMap map2 = new HashMap();
        map2.put("user_id", String.valueOf(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString()));
        map2.put("room_id", String.valueOf(this.LIZLLL));
        map2.put("program_id", this.LIZJ);
        map2.put("program_name", this.LJ);
        if (!this.LJFF) {
            str2 = "user";
        }
        map2.put("user_type", str2);
        if (this.LJI != PluginType.MINI_APP.getValue()) {
            str = "";
        } else {
            str = "little_program";
        }
        map2.put("program_type", str);
        map2.put("submit_status", ProfileManager.VERSION);
        map2.put("submit_reason", this.LIZIZ.LIZIZ);
        InterfaceC1459190nxy interfaceC1459190nxy2 = this.LJIIJ;
        if (interfaceC1459190nxy2 == null || (reportDesc2 = interfaceC1459190nxy2.getReportDesc()) == null) {
            reportDesc2 = "";
        }
        map2.put("detail", reportDesc2);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_small_program_more_panel_report_click", map2, new Object[0]);
        JSONArray jSONArray = new JSONArray();
        UploadResult uploadResult = this.LJIIL;
        String query = null;
        if (uploadResult != null) {
            strLIZ = uploadResult.LIZ();
        } else {
            strLIZ = null;
        }
        jSONArray.put(strLIZ);
        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
        GameReportApi gameReportApi = (GameReportApi) C1458540nwv.LIZ().LIZ(GameReportApi.class);
        String str4 = this.LIZJ;
        String strValueOf = String.valueOf(this.LIZIZ.LIZ);
        InterfaceC1459190nxy interfaceC1459190nxy3 = this.LJIIJ;
        if (interfaceC1459190nxy3 != null && (reportDesc3 = interfaceC1459190nxy3.getReportDesc()) != null) {
            str3 = reportDesc3;
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        long j = this.LIZLLL;
        String str5 = this.LIZIZ.LIZIZ;
        Boolean boolValueOf = Boolean.valueOf(!this.LJII);
        OpenGameReportDialog.InnerPageParams innerPageParams = this.LJIIIIZZ;
        if (innerPageParams != null) {
            path = innerPageParams.getPath();
        } else {
            path = null;
        }
        OpenGameReportDialog.InnerPageParams innerPageParams2 = this.LJIIIIZZ;
        if (innerPageParams2 != null) {
            query = innerPageParams2.getQuery();
        }
        gameReportApi.submitReportBaseInfoRequest(str4, strValueOf, str3, string, j, str5, boolValueOf, path, query).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 536), 241), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 537), 241));
    }

    public ReportSubmitControl(FragmentActivity activity, C1459240ny3 reasonInfo, String appId, long j, String appName, boolean z, int i, boolean z2, OpenGameReportDialog.InnerPageParams innerPageParams) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(reasonInfo, "reasonInfo");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appName, "appName");
        this.LIZ = activity;
        this.LIZIZ = reasonInfo;
        this.LIZJ = appId;
        this.LIZLLL = j;
        this.LJ = appName;
        this.LJFF = z;
        this.LJI = i;
        this.LJII = z2;
        this.LJIIIIZZ = innerPageParams;
        C302520Bmh c302520Bmh = new C302520Bmh();
        this.LJIIIZ = c302520Bmh;
        this.LJIIJJI = new UploadAssister();
        c302520Bmh.c = new ALambdaS967S0100000_30(this, 38);
    }
}
