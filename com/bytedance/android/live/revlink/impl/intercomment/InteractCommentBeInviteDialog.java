package com.bytedance.android.live.revlink.impl.intercomment;

import X.C05F3;
import X.C1486800ogV;
import X.C14OD;
import X.C1616000s2t;
import X.C1631590sS2;
import X.C1637570sbg;
import X.C17AI;
import X.C17GQ;
import X.C17GU;
import X.C17GV;
import X.C945080aal;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.revlink.impl.intercomment.InteractCommentBeInviteDialog;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class InteractCommentBeInviteDialog extends CommonBottomDialog {
    public static final C17GV Companion = new Object() { // from class: X.17GV
    };
    public C17GU callback;
    public String interUrl;
    public Disposable timeoutDispose;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public String getDegradeTag() {
        return "anchor_intercom_panel";
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39f4;
    }

    public final C17GU getCallback() {
        return this.callback;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.timeoutDispose;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private final void sendEndNotification() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("eventName", "intercom_intro_end_page");
        ((C17AI) C1486800ogV.LIZ(C17AI.class)).sendEventToAllJsBridges("H5_webcastNotification", jSONObject);
    }

    public final void setCallback(C17GU c17gu) {
        Intrinsics.checkNotNullParameter(c17gu, "<set-?>");
        this.callback = c17gu;
    }

    private final void onTimeoutTick(long j) throws JSONException {
        ((TextView) findViewById(R.id.cc2)).setText(getContext().getString(R.string.__res_0x7f119a99, Long.valueOf(j)));
        if (j <= 0) {
            this.callback.LIZIZ(3, ((CompoundButton) findViewById(R.id.bmo)).isChecked());
            dismiss();
            sendEndNotification();
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1616000s2t c1616000s2t = C1616000s2t.LIZ;
        C17GQ c17gqLIZ = c1616000s2t.LIZ();
        if (c17gqLIZ != null) {
            String strLJIIIZ = c17gqLIZ.LJIIIZ();
            if (strLJIIIZ != null && strLJIIIZ.length() > 0) {
                ((TextView) findViewById(R.id._2hq_res_0x7f0ab93f)).setText(strLJIIIZ);
            }
            String strLJIIIIZZ = c17gqLIZ.LJIIIIZZ();
            if (strLJIIIIZZ != null && strLJIIIIZZ.length() > 0) {
                ((TextView) findViewById(R.id._2hr_res_0x7f0ab940)).setText(strLJIIIIZZ);
            }
            String strLJII = c17gqLIZ.LJII();
            if (strLJII != null && strLJII.length() > 0) {
                this.interUrl = strLJII;
            }
        }
        ImageLoader.LJIIJ((HSImageView) findViewById(R.id.m7f), this.interUrl);
        ((TextView) findViewById(R.id.cc2)).setText(getContext().getString(R.string.__res_0x7f119a99, 8L));
        Observable<Long> observableLJ = C1631590sS2.LJ(1L, 8L, 1200L, 1000L, TimeUnit.MILLISECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.timeoutDispose = observableLJ.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 100), 258));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cb6), C05F3.LIZ(500L, new AObjectS332S0100000_43(this, 102)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cc2), C05F3.LIZ(500L, new AObjectS332S0100000_43(this, 103)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.pc__res_0x7f0a6695), C05F3.LIZ(500L, new AObjectS332S0100000_43(this, 104)));
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, new DialogInterface.OnCancelListener() { // from class: X.17GT
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                InteractCommentBeInviteDialog.onCreate$lambda$11(this.a, dialogInterface);
            }
        });
        if (c1616000s2t.LIZ().LIZIZ()) {
            ((ImageView) findViewById(R.id.d_x_res_0x7f0a2063)).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.d_x_res_0x7f0a2063), C05F3.LIZ(500L, new AObjectS332S0100000_43(this, 105)));
        } else {
            ((ImageView) findViewById(R.id.d_x_res_0x7f0a2063)).setVisibility(8);
        }
        setCanceledOnTouchOutside(true);
    }

    public static final Unit onCreate$lambda$12(InteractCommentBeInviteDialog interactCommentBeInviteDialog, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interactCommentBeInviteDialog.callback.LIZ();
        return Unit.INSTANCE;
    }

    public static final Unit onCreate$lambda$6(InteractCommentBeInviteDialog interactCommentBeInviteDialog, Long l) throws JSONException {
        Intrinsics.checkNotNull(l);
        interactCommentBeInviteDialog.onTimeoutTick(8 - l.longValue());
        return Unit.INSTANCE;
    }

    public static final Unit onCreate$lambda$10(InteractCommentBeInviteDialog interactCommentBeInviteDialog, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((CompoundButton) interactCommentBeInviteDialog.findViewById(R.id.bmo)).setChecked(!((CompoundButton) interactCommentBeInviteDialog.findViewById(R.id.bmo)).isChecked());
        return Unit.INSTANCE;
    }

    public static final void onCreate$lambda$11(InteractCommentBeInviteDialog interactCommentBeInviteDialog, DialogInterface dialogInterface) {
        interactCommentBeInviteDialog.callback.LIZIZ(2, ((CompoundButton) interactCommentBeInviteDialog.findViewById(R.id.bmo)).isChecked());
        interactCommentBeInviteDialog.dismiss();
    }

    public static final Unit onCreate$lambda$8(InteractCommentBeInviteDialog interactCommentBeInviteDialog, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interactCommentBeInviteDialog.callback.LIZIZ(1, ((CompoundButton) interactCommentBeInviteDialog.findViewById(R.id.bmo)).isChecked());
        interactCommentBeInviteDialog.dismiss();
        return Unit.INSTANCE;
    }

    public static final Unit onCreate$lambda$9(InteractCommentBeInviteDialog interactCommentBeInviteDialog, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interactCommentBeInviteDialog.callback.LIZIZ(2, ((CompoundButton) interactCommentBeInviteDialog.findViewById(R.id.bmo)).isChecked());
        interactCommentBeInviteDialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractCommentBeInviteDialog(Context context, C17GU callback) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        String str = C14OD.LIZ;
        sb.append(C14OD.LIZ);
        sb.append("/obj/live-android/ttlive_inter_comment_caption.png");
        this.interUrl = StringBuilderCache.release(sb);
    }
}
