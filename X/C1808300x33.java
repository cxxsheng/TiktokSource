package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.im.BdpImGroupService;
import com.ss.android.ugc.aweme.minigame.merge.views.MainProcessProxyActivity;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.util.ProcessIpcUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x33, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1808300x33 implements BdpImGroupService {
    @Override // com.byted.mgl.merge.service.api.im.BdpImGroupService
    public final void joinUnionGroup(Activity activity, String cid, String str, int i, String enterMethod, String enterFrom, int i2, final BdpImGroupService.JoinUnionGroupListener listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        intent.putExtra("cid", cid);
        intent.putExtra("mob_ext", str);
        intent.putExtra("secret_type", i);
        intent.putExtra("enter_method", enterMethod);
        intent.putExtra("enter_from", enterFrom);
        intent.putExtra("source_type", i2);
        intent.putExtra("proxy_type", 26);
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: X.0x2w
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcConnectError() {
                listener.onFailed(21001, 2, "F", "ipc connect error");
            }

            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) {
                if (bundle != null && bundle.getBoolean("proxy_result")) {
                    String string = bundle.getString("status");
                    if (string != null) {
                        int iHashCode = string.hashCode();
                        if (iHashCode != -1867169789) {
                            if (iHashCode != -1367724422) {
                                if (iHashCode == -1281977283 && string.equals("failed")) {
                                    BdpImGroupService.JoinUnionGroupListener joinUnionGroupListener = listener;
                                    int i3 = bundle.getInt("errorNo");
                                    int i4 = bundle.getInt("errorCode");
                                    String string2 = bundle.getString("errorType");
                                    if (string2 == null) {
                                        string2 = "";
                                    }
                                    joinUnionGroupListener.onFailed(i3, i4, string2, bundle.getString(BgAudioManagerClient.API_CALLBACK_ERRMSG));
                                    return;
                                }
                                return;
                            }
                            if (!string.equals("cancel")) {
                                return;
                            }
                            listener.onCancel();
                            return;
                        }
                        if (!string.equals("success")) {
                            return;
                        }
                        listener.onSuccess();
                        return;
                    }
                    return;
                }
                listener.onFailed(21001, 2, "F", "ipc callback fail");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }
}
