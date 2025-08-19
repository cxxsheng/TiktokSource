package com.bytedance.android.live.broadcast.dialog;

import X.C1637570sbg;
import X.C945080aal;
import android.content.Context;
import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.ToggleButton;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.AutoReplyApi;
import com.bytedance.android.live.broadcast.dialog.AutoReplySettingDialog;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;

/* loaded from: classes34.dex */
public class AutoReplySettingDialog extends CommonBottomDialog {
    public static boolean codeCheck;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d393b;
    }

    public AutoReplySettingDialog(Context context) {
        super(context);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        boolean zBooleanValue = LivePluginProperties.RECEIVE_GIFT_AUTO_REPLY.LIZ().booleanValue();
        final ToggleButton toggleButton = (ToggleButton) findViewById(R.id._0sx_res_0x7f0aae70);
        toggleButton.setChecked(zBooleanValue);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(toggleButton, new CompoundButton.OnCheckedChangeListener() { // from class: X.07EK
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                AutoReplySettingDialog.lambda$onCreate$0(toggleButton, compoundButton, z);
            }
        });
    }

    public static void lambda$onCreate$0(final ToggleButton toggleButton, CompoundButton compoundButton, final boolean z) {
        String str;
        if (codeCheck) {
            return;
        }
        AutoReplyApi autoReplyApi = (AutoReplyApi) LiveBroadcastBaseClient.LIZ(AutoReplyApi.class);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        Observable<Object> observableEnableAutoReply = autoReplyApi.enableAutoReply(str);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableEnableAutoReply.compose(new C945080aal()).subscribe(new Consumer<Object>(z) { // from class: X.05yA
            public final boolean a;

            {
                this.a = z;
            }

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                if (this.a) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a950);
                }
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.RECEIVE_GIFT_AUTO_REPLY;
                Boolean boolValueOf = Boolean.valueOf(this.a);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, boolValueOf);
            }
        }, new Consumer<Throwable>(toggleButton) { // from class: X.07EJ
            public final WeakReference<ToggleButton> a;

            {
                this.a = new WeakReference<>(toggleButton);
            }

            @Override // io.reactivex.functions.Consumer
            public final void accept(Throwable th) {
                if (this.a.get() != null) {
                    AutoReplySettingDialog.codeCheck = true;
                    this.a.get().setChecked(false);
                    AutoReplySettingDialog.codeCheck = false;
                }
            }
        });
    }
}
