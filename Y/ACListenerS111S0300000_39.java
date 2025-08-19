package Y;

import X.C11WX;
import X.C124W;
import X.C1758030vjy;
import X.C19555911Wg;
import X.C19613611hj;
import X.C19693911ug;
import X.C19694011uh;
import X.C197349123c;
import X.InterfaceC197421125w;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.im.TeamPlayTeamInfoMessage;
import com.bytedance.android.gamecp.host_api.service.IHostLogService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.CreateGameRoomMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadlib.TTDownloader;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes35.dex */
public class ACListenerS111S0300000_39 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$2(ACListenerS111S0300000_39 aCListenerS111S0300000_39, DialogInterface dialogInterface, int i) {
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS111S0300000_39.l0).element;
        if (dialog != null) {
            ((CloudGameDialogHelper) aCListenerS111S0300000_39.l1).LJIIJ(dialog);
        }
        ((C1758030vjy) aCListenerS111S0300000_39.l2).LIZIZ.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$4(ACListenerS111S0300000_39 aCListenerS111S0300000_39, DialogInterface dialogInterface, int i) {
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS111S0300000_39.l0).element;
        if (dialog != null) {
            ((CloudGameDialogHelper) aCListenerS111S0300000_39.l1).LJIIJ(dialog);
        }
        ((Function0) aCListenerS111S0300000_39.l2).invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$6(ACListenerS111S0300000_39 aCListenerS111S0300000_39, DialogInterface dialogInterface, int i) {
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS111S0300000_39.l0).element;
        if (dialog != null) {
            ((CloudGameDialogHelper) aCListenerS111S0300000_39.l1).LJIIJ(dialog);
        }
        ((Function0) aCListenerS111S0300000_39.l2).invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$1(ACListenerS111S0300000_39 aCListenerS111S0300000_39, DialogInterface dialogInterface, int i) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS111S0300000_39.l0).element;
        if (dialog != null) {
            dialog.dismiss();
        }
        CreateGameRoomMethod createGameRoomMethod = (CreateGameRoomMethod) aCListenerS111S0300000_39.l1;
        Context context = (Context) aCListenerS111S0300000_39.l2;
        Dialog dialog2 = (Dialog) ((Ref.ObjectRef) aCListenerS111S0300000_39.l0).element;
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        createGameRoomMethod.LJIIIIZZ(context, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$3(ACListenerS111S0300000_39 aCListenerS111S0300000_39, DialogInterface dialogInterface, int i) {
        C124W c124wLIZJ;
        InterfaceC197421125w interfaceC197421125w = ((CloudGameDialogHelper) aCListenerS111S0300000_39.l0).a.LIZ;
        if (interfaceC197421125w != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w)) != null) {
            c124wLIZJ.LJLIL("restart");
        }
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS111S0300000_39.l1).element;
        if (dialog != null) {
            ((CloudGameDialogHelper) aCListenerS111S0300000_39.l0).LJIIJ(dialog);
        }
        ((Function0) aCListenerS111S0300000_39.l2).invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$5(ACListenerS111S0300000_39 aCListenerS111S0300000_39, DialogInterface dialogInterface, int i) {
        C124W c124wLIZJ;
        InterfaceC197421125w interfaceC197421125w = ((CloudGameDialogHelper) aCListenerS111S0300000_39.l0).a.LIZ;
        if (interfaceC197421125w != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w)) != null) {
            c124wLIZJ.LJLJJL("restart");
        }
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS111S0300000_39.l1).element;
        if (dialog != null) {
            ((CloudGameDialogHelper) aCListenerS111S0300000_39.l0).LJIIJ(dialog);
        }
        ((Function0) aCListenerS111S0300000_39.l2).invoke();
    }

    public static final void onClick$7(ACListenerS111S0300000_39 aCListenerS111S0300000_39, DialogInterface dialogInterface, int i) {
        C19555911Wg this$0 = (C19555911Wg) aCListenerS111S0300000_39.l0;
        AdDownloadEventConfig adDownloadEventConfig = (AdDownloadEventConfig) aCListenerS111S0300000_39.l1;
        AdDownloadController adDownloadController = (AdDownloadController) aCListenerS111S0300000_39.l2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adDownloadEventConfig, "$adDownloadEventConfig");
        Intrinsics.checkNotNullParameter(adDownloadController, "$adDownloadController");
        Context contextLIZLLL = this$0.LIZLLL();
        if (contextLIZLLL != null) {
            TTDownloader tTDownloaderInst = TTDownloader.inst(contextLIZLLL.getApplicationContext());
            C11WX c11wx = this$0.LJIIJ;
            tTDownloaderInst.action(c11wx.LJIIJ, c11wx.LIZ, 2, adDownloadEventConfig, adDownloadController);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$0(ACListenerS111S0300000_39 aCListenerS111S0300000_39, DialogInterface dialogInterface, int i) {
        Object objCreateFailure;
        Integer num = null;
        try {
            Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS111S0300000_39.l2).element;
            if (dialog != null) {
                dialog.dismiss();
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.ins2.InstantPlayContext$showTeamInfoDialog$btnClick$1", "ocl", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C19613611hj.LIZ("TeamPlayContext", "showTeamInfoDialog dismiss err, " + thM1869exceptionOrNullimpl);
        }
        C19693911ug commonParams = (C19693911ug) aCListenerS111S0300000_39.l0;
        TeamPlayTeamInfoMessage teamPlayTeamInfoMessage = (TeamPlayTeamInfoMessage) aCListenerS111S0300000_39.l1;
        if (teamPlayTeamInfoMessage != null) {
            num = teamPlayTeamInfoMessage.LJ;
        }
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        IHostLogService logService = HostProxy.getHostService().getLogService();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(C19694011uh.LIZIZ(commonParams));
        linkedHashMap.put("teamplay_status", C19694011uh.LIZJ(num));
        linkedHashMap.put(MiPushMessage.KEY_CONTENT, "iknow");
        logService.logV3("livesdk_cg_teamplay_attendance_failed_btn_click", linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS111S0300000_39(Object obj, C19693911ug c19693911ug, TeamPlayTeamInfoMessage teamPlayTeamInfoMessage, Ref.ObjectRef<Dialog> objectRef) {
        this.$t = objectRef;
        this.l0 = obj;
        this.l1 = c19693911ug;
        this.l2 = teamPlayTeamInfoMessage;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS111S0300000_39(com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper r2, kotlin.jvm.functions.Function0 r3, kotlin.jvm.internal.Ref.ObjectRef r4, int r5) {
        /*
            r1 = this;
            r1.$t = r5
            switch(r5) {
                case 3: goto L10;
                case 4: goto L5;
                case 5: goto L10;
                default: goto L5;
            }
        L5:
            r0 = r1
            r0.l0 = r4
            r0.l1 = r2
            r0.l2 = r3
        Lc:
            r0.<init>()
            return
        L10:
            r0 = r1
            r0.l0 = r2
            r0.l1 = r4
            r0.l2 = r3
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS111S0300000_39.<init>(com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper, kotlin.jvm.functions.Function0, kotlin.jvm.internal.Ref$ObjectRef, int):void");
    }
}
