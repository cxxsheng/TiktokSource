package Y;

import X.C19545211Sd;
import X.C2193121Alf;
import android.content.DialogInterface;
import com.bytedance.android.gamecp.business.GamePromoteTrack;
import com.bytedance.android.gamecp.business.download.DownloadView;
import com.bytedance.android.gamecp.business.download.FlowTipsDialog;
import com.bytedance.ttcjpaysdk.code.common.CJCodeCommon;
import com.bytedance.ttcjpaysdk.code.common.api.ResultCallback;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.cjpay.NfcRooterActivity;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.luna.LunaComplianceView;
import com.ss.android.ugc.aweme.miniluna.diversion.MiniLunaDiversionComplianceInfoDialog;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes35.dex */
public class ADListenerS437S0200000_39 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) throws JSONException {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
            case 2:
                onDismiss$2(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$1(ADListenerS437S0200000_39 aDListenerS437S0200000_39, DialogInterface dialogInterface) {
        if (CJCodeCommon.INSTANCE.isUserAgreePrivacyPolicy()) {
            ((NfcRooterActivity) aDListenerS437S0200000_39.l0).X3("handlePrivacyPolicy: agree privacy success");
            ((ResultCallback) aDListenerS437S0200000_39.l1).onSuccess();
        } else {
            ((NfcRooterActivity) aDListenerS437S0200000_39.l0).getClass();
            CJHelper.LIZJ().e("NfcRooterActivity", "handlePrivacyPolicy: agree privacy fail");
            ResultCallback.DefaultImpls.onFail$default((ResultCallback) aDListenerS437S0200000_39.l1, null, null, 3, null);
        }
    }

    public static final void onDismiss$0(ADListenerS437S0200000_39 aDListenerS437S0200000_39, DialogInterface dialogInterface) throws JSONException {
        if (((FlowTipsDialog) aDListenerS437S0200000_39.l0).getHasClickContinue()) {
            GamePromoteTrack.LJIILL(((DownloadView) aDListenerS437S0200000_39.l1).getMDownloadInfo(), "download_now");
            return;
        }
        if (((FlowTipsDialog) aDListenerS437S0200000_39.l0).getHasClickWait()) {
            GamePromoteTrack.LJIILL(((DownloadView) aDListenerS437S0200000_39.l1).getMDownloadInfo(), "wait_wifi");
            return;
        }
        ((DownloadView) aDListenerS437S0200000_39.l1).getClass();
        C19545211Sd mDownloadInfo = ((DownloadView) aDListenerS437S0200000_39.l1).getMDownloadInfo();
        if (mDownloadInfo != null) {
            mDownloadInfo.LJJZZI = false;
        }
        DownloadView downloadView = (DownloadView) aDListenerS437S0200000_39.l1;
        downloadView.D1(downloadView.getContext(), ((DownloadView) aDListenerS437S0200000_39.l1).getMDownloadInfo(), true);
        ((DownloadView) aDListenerS437S0200000_39.l1).X1(2);
        GamePromoteTrack.LJIILL(((DownloadView) aDListenerS437S0200000_39.l1).getMDownloadInfo(), "no_action");
    }

    public static final void onDismiss$2(ADListenerS437S0200000_39 aDListenerS437S0200000_39, DialogInterface dialogInterface) {
        Function0<Unit> onCancel;
        Disposable disposable;
        LunaComplianceView lunaComplianceView = ((MiniLunaDiversionComplianceInfoDialog) aDListenerS437S0200000_39.l0).mComplianceView;
        if (lunaComplianceView != null && (disposable = lunaComplianceView.n) != null) {
            disposable.dispose();
        }
        if (!Intrinsics.areEqual(((MiniLunaDiversionComplianceInfoDialog) aDListenerS437S0200000_39.l0).clickType, "download") && (onCancel = ((MiniLunaDiversionComplianceInfoDialog) aDListenerS437S0200000_39.l0).getOnCancel()) != null) {
            onCancel.invoke();
        }
        MiniLunaDiversionComplianceInfoDialog miniLunaDiversionComplianceInfoDialog = (MiniLunaDiversionComplianceInfoDialog) aDListenerS437S0200000_39.l0;
        MiniLunaCommonParams miniLunaCommonParams = miniLunaDiversionComplianceInfoDialog.commonParams;
        C2193121Alf c2193121Alf = miniLunaDiversionComplianceInfoDialog.diversionParams;
        HashMap<? extends String, ? extends String> map = new HashMap<>();
        map.put("click_area", ((MiniLunaDiversionComplianceInfoDialog) aDListenerS437S0200000_39.l0).clickType);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (miniLunaCommonParams != null) {
            MiniLunaLoggerUtil.LIZ(eventMapBuilder, miniLunaCommonParams);
        }
        if (c2193121Alf != null) {
            MiniLunaLoggerUtil.LIZLLL(eventMapBuilder, c2193121Alf);
        }
        eventMapBuilder.appendParam(map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("compliance_info_dialog_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logComplianceInfoDialogClickEvent", "(Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaDiversionParams;Ljava/util/HashMap;)V", "0");
        DialogInterface.OnDismissListener onDismissListener = (DialogInterface.OnDismissListener) aDListenerS437S0200000_39.l1;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public ADListenerS437S0200000_39(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
