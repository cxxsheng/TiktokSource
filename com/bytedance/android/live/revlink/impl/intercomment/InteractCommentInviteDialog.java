package com.bytedance.android.live.revlink.impl.intercomment;

import X.C05F3;
import X.C14OD;
import X.C1616000s2t;
import X.C17GQ;
import X.C17GS;
import Y.AObjectS332S0100000_43;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class InteractCommentInviteDialog extends CommonBottomDialog {
    public C17GS callBack;
    public Disposable disposable;
    public String interUrl;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public String getDegradeTag() {
        return "anchor_intercom_panel";
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39f5;
    }

    public final C17GS getCallBack() {
        return this.callBack;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void setCallBack(C17GS c17gs) {
        this.callBack = c17gs;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1616000s2t c1616000s2t = C1616000s2t.LIZ;
        C17GQ c17gqLIZ = c1616000s2t.LIZ();
        if (c17gqLIZ != null) {
            String strLJI = c17gqLIZ.LJI();
            if (strLJI != null && strLJI.length() > 0) {
                ((TextView) findViewById(R.id._2hq_res_0x7f0ab93f)).setText(strLJI);
            }
            String strLJFF = c17gqLIZ.LJFF();
            if (strLJFF != null && strLJFF.length() > 0) {
                ((TextView) findViewById(R.id._2hr_res_0x7f0ab940)).setText(strLJFF);
            }
            String strLJ = c17gqLIZ.LJ();
            if (strLJ != null && strLJ.length() > 0) {
                this.interUrl = strLJ;
            }
        }
        ImageLoader.LJIIJ((HSImageView) findViewById(R.id.m7f), this.interUrl);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.pda), C05F3.LIZ(500L, new AObjectS332S0100000_43(this, 98)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ccq), C05F3.LIZ(500L, new AObjectS332S0100000_43(this, 99)));
        if (c1616000s2t.LIZ().LIZIZ()) {
            ((ImageView) findViewById(R.id.d_x_res_0x7f0a2063)).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.d_x_res_0x7f0a2063), C05F3.LIZ(500L, new AObjectS332S0100000_43(this, 101)));
        } else {
            ((ImageView) findViewById(R.id.d_x_res_0x7f0a2063)).setVisibility(8);
        }
        setCanceledOnTouchOutside(true);
    }

    public static final Unit onCreate$lambda$8(InteractCommentInviteDialog interactCommentInviteDialog, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C17GS c17gs = interactCommentInviteDialog.callBack;
        if (c17gs != null) {
            c17gs.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static final Unit onCreate$lambda$7(InteractCommentInviteDialog interactCommentInviteDialog, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C17GS c17gs = interactCommentInviteDialog.callBack;
        if (c17gs != null) {
            c17gs.LIZIZ(((CompoundButton) interactCommentInviteDialog.findViewById(R.id.bmp)).isChecked());
        }
        interactCommentInviteDialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractCommentInviteDialog(Context context, C17GS c17gs) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.callBack = c17gs;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        String str = C14OD.LIZ;
        sb.append(C14OD.LIZ);
        sb.append("/obj/live-android/ttlive_inter_comment_caption.png");
        this.interUrl = StringBuilderCache.release(sb);
    }

    public static final Unit onCreate$lambda$6(InteractCommentInviteDialog interactCommentInviteDialog, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((CompoundButton) interactCommentInviteDialog.findViewById(R.id.bmp)).setChecked(!((CompoundButton) interactCommentInviteDialog.findViewById(R.id.bmp)).isChecked());
        if (((CompoundButton) interactCommentInviteDialog.findViewById(R.id.bmp)).isChecked()) {
            ((TextView) interactCommentInviteDialog.findViewById(R.id._1rh_res_0x7f0ab482)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000"));
        } else {
            ((TextView) interactCommentInviteDialog.findViewById(R.id._1rh_res_0x7f0ab482)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
        }
        return Unit.INSTANCE;
    }
}
