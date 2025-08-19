package Y;

import X.C124W;
import X.C12P2;
import X.C19572211b3;
import X.C197349123c;
import X.C19818112Zc;
import X.InterfaceC197421125w;
import X.RunnableC19572311b4;
import android.app.Dialog;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostLiveService;
import com.bytedance.android.gamecp.host_api.service.OrientationType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.dsp.download.DownloadFallbackReason;
import com.ss.android.ugc.aweme.dsp.luna.LunaDownloadButton;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ACListenerS260S0200000_39 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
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
        }
    }

    public ACListenerS260S0200000_39(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l0 = obj2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS260S0200000_39(com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper r2, com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper r3, kotlin.jvm.internal.Ref.ObjectRef<android.app.Dialog> r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 2 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS260S0200000_39.<init>(com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper, kotlin.jvm.internal.Ref$ObjectRef, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$3(ACListenerS260S0200000_39 aCListenerS260S0200000_39, DialogInterface dialogInterface, int i) {
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS260S0200000_39.l0).element;
        if (dialog != null) {
            ((CloudGameDialogHelper) aCListenerS260S0200000_39.l1).LJIIJ(dialog);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$4(ACListenerS260S0200000_39 aCListenerS260S0200000_39, DialogInterface dialogInterface, int i) {
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS260S0200000_39.l0).element;
        if (dialog != null) {
            ((CloudGameDialogHelper) aCListenerS260S0200000_39.l1).LJIIJ(dialog);
        }
    }

    public static final void onClick$5(ACListenerS260S0200000_39 aCListenerS260S0200000_39, DialogInterface dialogInterface, int i) {
        LunaDownloadButton lunaDownloadButton = (LunaDownloadButton) aCListenerS260S0200000_39.l0;
        boolean z = ((Ref.BooleanRef) aCListenerS260S0200000_39.l1).element;
        DownloadFallbackReason downloadFallbackReason = DownloadFallbackReason.FREQUENT_RETRY;
        String str = C12P2.LIZ;
        lunaDownloadButton.LJIILJJIL(z, downloadFallbackReason, C12P2.LIZLLL());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$1(ACListenerS260S0200000_39 aCListenerS260S0200000_39, DialogInterface dialogInterface, int i) {
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS260S0200000_39.l0).element;
        if (dialog != null) {
            dialog.dismiss();
        }
        IHostLiveService liveService = HostProxy.getHostService().getLiveService();
        OrientationType.LIZ.getClass();
        liveService.setOrientation(OrientationType.LIZIZ);
        ((Function0) aCListenerS260S0200000_39.l1).invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$2(ACListenerS260S0200000_39 aCListenerS260S0200000_39, DialogInterface dialogInterface, int i) {
        C124W c124wLIZJ;
        InterfaceC197421125w interfaceC197421125w = ((CloudGameDialogHelper) aCListenerS260S0200000_39.l0).a.LIZ;
        if (interfaceC197421125w != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w)) != null) {
            c124wLIZJ.LJLI("normal_quit_window", "cancel");
        }
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS260S0200000_39.l1).element;
        if (dialog != null) {
            ((CloudGameDialogHelper) aCListenerS260S0200000_39.l0).LJIIJ(dialog);
        }
    }

    public static final void onClick$0(ACListenerS260S0200000_39 aCListenerS260S0200000_39, DialogInterface dialogInterface, int i) throws JSONException {
        JSONObject jSONObject;
        RunnableC19572311b4 runnableC19572311b4 = (RunnableC19572311b4) aCListenerS260S0200000_39.l1;
        C19572211b3 c19572211b3 = runnableC19572311b4.b;
        DownloadInfo downloadInfo = runnableC19572311b4.a;
        NativeDownloadModel nativeDownloadModel = (NativeDownloadModel) aCListenerS260S0200000_39.l0;
        c19572211b3.getClass();
        Downloader.getInstance(ApplicationHolder.getApplication()).resume(downloadInfo.getId());
        long id = nativeDownloadModel.getId();
        String logExtra = nativeDownloadModel.getLogExtra();
        AdLogService.LJI().LIZ("feed_download_ad", "click", Long.toString(id), logExtra, Long.toString(0L), null).LJIIIZ();
        C19818112Zc c19818112ZcLIZJ = AdLogService.LJI().LIZJ("feed_download_ad", "click_start", String.valueOf(id), null, String.valueOf(0L), "umeng", Boolean.FALSE, null);
        if (TextUtils.isEmpty(logExtra)) {
            jSONObject = null;
        } else {
            jSONObject = new JSONObject();
            try {
                jSONObject.put("log_extra", logExtra);
                jSONObject.put("is_ad_event", ProfileManager.VERSION);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.do.man.glo7", "makexj", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        c19818112ZcLIZJ.LJIIJ(jSONObject);
        c19818112ZcLIZJ.LJIIIZ();
        ((RunnableC19572311b4) aCListenerS260S0200000_39.l1).b.LIZIZ = false;
    }
}
