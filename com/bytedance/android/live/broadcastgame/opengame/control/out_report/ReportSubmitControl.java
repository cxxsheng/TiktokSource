package com.bytedance.android.live.broadcastgame.opengame.control.out_report;

import X.C1459240ny3;
import X.C1480860oWv;
import X.C302520Bmh;
import X.InterfaceC1459190nxy;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.live.base.model.user.UploadResult;
import com.bytedance.android.live.broadcastgame.opengame.control.report.UploadAssister;
import com.bytedance.bpea.cert.token.TokenCert;
import kotlin.jvm.internal.ALambdaS967S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ReportSubmitControl {
    public static final TokenCert LJIIIIZZ = TokenCert.Companion.with("bpea-live_reportsubmitcontrol_open_gallery");
    public final FragmentActivity LIZ;
    public final C1459240ny3 LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final C302520Bmh LJ;
    public InterfaceC1459190nxy LJFF;
    public final UploadAssister LJI;
    public UploadResult LJII;

    public final void LIZ() {
        FragmentManager supportFragmentManager = this.LIZ.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.findFragmentByTag(com.bytedance.android.live.broadcastgame.opengame.dialog.OpenGameReportSubmitDialog.class.getName()) == null) {
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(this.LJ, com.bytedance.android.live.broadcastgame.opengame.dialog.OpenGameReportSubmitDialog.class.getName());
            fragmentTransactionBeginTransaction.commitNow();
        }
        C1480860oWv.LJIIJJI(this.LIZ, this.LJ, 40003, LJIIIIZZ, null);
    }

    public ReportSubmitControl(FragmentActivity activity, C1459240ny3 reasonInfo, String appId, String appName) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(reasonInfo, "reasonInfo");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appName, "appName");
        this.LIZ = activity;
        this.LIZIZ = reasonInfo;
        this.LIZJ = appId;
        this.LIZLLL = appName;
        C302520Bmh c302520Bmh = new C302520Bmh();
        this.LJ = c302520Bmh;
        this.LJI = new UploadAssister();
        c302520Bmh.c = new ALambdaS967S0100000_30(this, 37);
    }
}
