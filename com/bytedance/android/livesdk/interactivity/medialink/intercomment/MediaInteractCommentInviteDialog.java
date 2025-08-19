package com.bytedance.android.livesdk.interactivity.medialink.intercomment;

import X.C05F3;
import X.C17GR;
import X.C17GW;
import X.C17GX;
import android.content.Context;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MediaInteractCommentInviteDialog extends CommonBottomDialog {
    public C17GX callBack;
    public String interUrl;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3a27;
    }

    public final C17GX getCallBack() {
        return this.callBack;
    }

    public final void setCallBack(C17GX c17gx) {
        this.callBack = c17gx;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C17GW c17gw = C17GW.LIZ;
        C17GR value = c17gw.getValue();
        if (value != null) {
            String str = value.LIZIZ;
            if (str != null && str.length() > 0) {
                ((TextView) findViewById(R.id._2hq_res_0x7f0ab93f)).setText(str);
            }
            String str2 = value.LIZJ;
            if (str2 != null && str2.length() > 0) {
                ((TextView) findViewById(R.id._2hr_res_0x7f0ab940)).setText(str2);
            }
            String str3 = value.LIZLLL;
            if (str3 != null && str3.length() > 0) {
                this.interUrl = str3;
            }
        }
        ImageLoader.LJIIJ((HSImageView) findViewById(R.id.m7f), this.interUrl);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.pda), C05F3.LIZ(500L, new ALambdaS904S0100000_20(this, 36)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ccq), C05F3.LIZ(500L, new ALambdaS927S0100000_43(this, 378)));
        if (Intrinsics.areEqual(c17gw.getValue().LJII, Boolean.TRUE)) {
            ((ImageView) findViewById(R.id.d_x_res_0x7f0a2063)).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.d_x_res_0x7f0a2063), C05F3.LIZ(500L, new ALambdaS927S0100000_43(this, 379)));
        } else {
            ((ImageView) findViewById(R.id.d_x_res_0x7f0a2063)).setVisibility(8);
        }
        setCanceledOnTouchOutside(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaInteractCommentInviteDialog(Context context, C17GX c17gx) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.callBack = c17gx;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_inter_comment_caption.png");
        this.interUrl = StringBuilderCache.release(sb);
    }
}
