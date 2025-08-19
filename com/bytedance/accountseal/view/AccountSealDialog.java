package com.bytedance.accountseal.view;

import X.C1261570ipE;
import X.C818860VxZ;
import X.C823480WBz;
import Y.ACListenerS19S0200000_6;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class AccountSealDialog extends Dialog {
    public final C823480WBz call;
    public final JSONObject config;

    public void com_bytedance_accountseal_view_AccountSealDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_accountseal_view_AccountSealDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_accountseal_view_AccountSealDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_accountseal_view_AccountSealDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_accountseal_view_AccountSealDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_accountseal_view_AccountSealDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_accountseal_view_AccountSealDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public static void INVOKESPECIAL_com_bytedance_accountseal_view_AccountSealDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_accountseal_view_AccountSealDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AccountSealDialog accountSealDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(accountSealDialog, false);
        }
        accountSealDialog.com_bytedance_accountseal_view_AccountSealDialog__hide$___twin___();
    }

    public static void com_bytedance_accountseal_view_AccountSealDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AccountSealDialog accountSealDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(accountSealDialog, true);
        }
        accountSealDialog.com_bytedance_accountseal_view_AccountSealDialog__onStart$___twin___();
    }

    public static void com_bytedance_accountseal_view_AccountSealDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AccountSealDialog accountSealDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(accountSealDialog, false);
        }
        accountSealDialog.com_bytedance_accountseal_view_AccountSealDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        boolean z;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0b63);
        int i = 0;
        setCancelable(false);
        ((TextView) findViewById(R.id.title)).setText(this.config.optString(MiPushMessage.KEY_TITLE));
        String strOptString = this.config.optString("message");
        if (strOptString != null && strOptString.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            findViewById(R.id.fv5).setVisibility(8);
        } else {
            ((TextView) findViewById(R.id.fv5)).setText(strOptString);
        }
        JSONArray jSONArrayOptJSONArray = this.config.optJSONArray("options");
        if (jSONArrayOptJSONArray != null) {
            ViewGroup viewGroup = (ViewGroup) findViewById(R.id.cgo);
            int childCount = viewGroup.getChildCount() - 1;
            if (childCount < 0) {
                return;
            }
            while (true) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt != null) {
                    TextView textView = (TextView) childAt;
                    if (i < viewGroup.getChildCount() - jSONArrayOptJSONArray.length()) {
                        textView.setText((CharSequence) null);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, null);
                    } else {
                        JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, (i - viewGroup.getChildCount()) + jSONArrayOptJSONArray.length());
                        textView.setText(jSONObject.optString(MiPushMessage.KEY_TITLE));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS19S0200000_6(this, jSONObject, 157));
                    }
                    if (i != childCount) {
                        i++;
                    } else {
                        return;
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountSealDialog(Activity activity, JSONObject config, C823480WBz call) {
        super(activity, R.style.__res_0x7f120289);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(call, "call");
        this.config = config;
        this.call = call;
    }

    /* renamed from: onCreate$lambda-1$lambda-0, reason: not valid java name */
    public static final void m256onCreate$lambda1$lambda0(AccountSealDialog this$0, JSONObject data, View view) throws JSONException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C823480WBz c823480WBz = this$0.call;
        Intrinsics.checkNotNullExpressionValue(data, "data");
        c823480WBz.LIZIZ(data);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("data:");
        sb.append(data);
        StringBuilderCache.release(sb);
        this$0.dismiss();
    }
}
