package Y;

import android.content.DialogInterface;
import android.os.Bundle;
import com.bytedance.bdp.app.miniapp.se.permission.UserPrivacyAgreementServiceImpl;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpRegionPickerCallback;
import com.minigame.merge.miniapp.business.rank.RankServiceImpl;
import com.ss.android.ugc.aweme.miniapp.social.ProfileCardCallbackProcessor;
import com.ss.android.ugc.aweme.minigame.merge.views.MainProcessProxyActivity;
import com.tt.miniapphost.process.helper.AsyncIpcHandler;

/* loaded from: classes30.dex */
public class ADListenerS717S0100000_35 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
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
            case 3:
                onDismiss$3(this, dialogInterface);
                break;
            case 4:
                onDismiss$4(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$0(ADListenerS717S0100000_35 aDListenerS717S0100000_35, DialogInterface dialogInterface) {
        ((BdpRegionPickerCallback) aDListenerS717S0100000_35.l0).onCancel();
    }

    public ADListenerS717S0100000_35(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$1(ADListenerS717S0100000_35 aDListenerS717S0100000_35, DialogInterface dialogInterface) {
        UserPrivacyAgreementServiceImpl userPrivacyAgreementServiceImpl = (UserPrivacyAgreementServiceImpl) aDListenerS717S0100000_35.l0;
        userPrivacyAgreementServiceImpl.isOfficialPrivacyAuthorizeDialogShow = false;
        userPrivacyAgreementServiceImpl.privacyAuthorizeCallbacks.clear();
    }

    public static final void onDismiss$2(ADListenerS717S0100000_35 aDListenerS717S0100000_35, DialogInterface dialogInterface) {
        ((RankServiceImpl) aDListenerS717S0100000_35.l0).isRankListShowing.set(false);
    }

    public static final void onDismiss$3(ADListenerS717S0100000_35 aDListenerS717S0100000_35, DialogInterface dialogInterface) {
        MainProcessProxyActivity mainProcessProxyActivity = (MainProcessProxyActivity) aDListenerS717S0100000_35.l0;
        mainProcessProxyActivity.getClass();
        AsyncIpcHandler asyncIpcHandler = mainProcessProxyActivity.b;
        Bundle bundle = new Bundle();
        bundle.putString("result", "close");
        if (asyncIpcHandler != null) {
            asyncIpcHandler.callback(bundle);
        }
        mainProcessProxyActivity.finish();
    }

    public static final void onDismiss$4(ADListenerS717S0100000_35 aDListenerS717S0100000_35, DialogInterface dialogInterface) {
        com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity mainProcessProxyActivity = (com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity) aDListenerS717S0100000_35.l0;
        mainProcessProxyActivity.getClass();
        ProfileCardCallbackProcessor profileCardCallbackProcessor = ProfileCardCallbackProcessor.LIZ;
        AsyncIpcHandler asyncIpcHandler = mainProcessProxyActivity.c;
        profileCardCallbackProcessor.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("result", "close");
        if (asyncIpcHandler != null) {
            asyncIpcHandler.callback(bundle);
        }
        mainProcessProxyActivity.finish();
    }
}
