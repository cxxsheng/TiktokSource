package com.bytedance.android.gamecp.business.props;

import X.C0A9T;
import X.C826900WPd;
import X.RunnableC841660WtF;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS76S0100000_39;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class AccountInputDialog extends BaseGamePromoteDialogV2 {
    public List<C0A9T> accountList;
    public EditText inputEt;
    public final boolean isPortrait;
    public final PropDetailPresenter mPresenter;
    public final Map<String, Object> params;
    public TextView saveTv;

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int getLayoutId() {
        return R.layout.__res_0x7f0d13ae;
    }

    public final Map<String, Object> getParams() {
        return this.params;
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int[] initDialogSize() {
        return new int[]{-1, -1, C826900WPd.LIZIZ(393.0f), -1};
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public void initView() {
        this.inputEt = (EditText) findViewById(R.id.fpt);
        this.saveTv = (TextView) findViewById(R.id._4gq_res_0x7f0ac5b9);
        EditText editText = (EditText) findViewById(R.id.fpt);
        if (editText != null) {
            TimonTransmit.android_view_View_postDelayed(editText, new RunnableC841660WtF(editText), 250L);
        }
        View viewFindViewById = findViewById(R.id.tv_cancel);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 117));
        }
        View viewFindViewById2 = findViewById(R.id.mio);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS76S0100000_39(this, 6));
        }
        TextView textView = this.saveTv;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS76S0100000_39(this, 7));
        }
        TextView textView2 = (TextView) findViewById(R.id.fpt);
        if (textView2 != null) {
            textView2.addTextChangedListener(new TextWatcher() { // from class: X.11gt
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    if (editable != null && editable.length() > 0) {
                        TextView textView3 = this.a.saveTv;
                        if (textView3 != null) {
                            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#fe2c55"));
                            return;
                        }
                        return;
                    }
                    TextView textView4 = this.a.saveTv;
                    if (textView4 == null) {
                        return;
                    }
                    textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#34fe2c55"));
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> getTrackCommonParams() {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.props.AccountInputDialog.getTrackCommonParams():java.util.Map");
    }

    public final void setAccountList(List<C0A9T> accountList) {
        Intrinsics.checkNotNullParameter(accountList, "accountList");
        this.accountList = accountList;
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public void initTrack(View pageView) {
        Intrinsics.checkNotNullParameter(pageView, "pageView");
        super.initTrack(pageView);
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LJIJJLI(this, pageView, "roleid_input", MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), true, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountInputDialog(Context context, boolean z, PropDetailPresenter mPresenter, Map<String, Object> params) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mPresenter, "mPresenter");
        Intrinsics.checkNotNullParameter(params, "params");
        this.isPortrait = z;
        this.mPresenter = mPresenter;
        this.params = params;
    }
}
