package com.bytedance.android.livesdk.interactivity.comment.utils;

import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LiveCommentInterceptTipDialog extends DialogFragment {
    public Button cancel;
    public String source = "";
    public TextView text;

    public final Button getCancel() {
        return this.cancel;
    }

    public final String getSource() {
        return this.source;
    }

    public final TextView getText() {
        return this.text;
    }

    public final void setCancel(Button button) {
        this.cancel = button;
    }

    public final void setText(TextView textView) {
        this.text = textView;
    }

    public final void setSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.source = str;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = getView();
        Button button = null;
        if (view2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0k0_res_0x7f0aad20);
        } else {
            textView = null;
        }
        this.text = textView;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("通过jsb:");
            sb.append(this.source);
            sb.append("调用直播发评能力进行快捷发评时，该jsb请求缺失有效request_source参数，请联系zhangwen.wendyys或zhaofei.hym");
            textView.setText(StringBuilderCache.release(sb));
        }
        View view3 = getView();
        if (view3 != null) {
            button = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.b5b);
        }
        this.cancel = button;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2(this, 756));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d38e6, null, false);
    }
}
