package com.bytedance.android.livesdk.interactivity.medialink.intercomment;

import X.C05F3;
import X.C1631590sS2;
import X.C1637570sbg;
import X.C17GR;
import X.C17GW;
import X.C21042717Gc;
import X.C945080aal;
import X.InterfaceC21042617Gb;
import Y.AConsumerS130S0100000_43;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class MediaInteractCommentBeInviteDialog extends CommonBottomDialog {
    public static final C21042717Gc Companion = new Object() { // from class: X.17Gc
    };
    public InterfaceC21042617Gb callback;
    public String interUrl;
    public Disposable timeoutDispose;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3a26;
    }

    public final InterfaceC21042617Gb getCallback() {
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
        ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).sendEventToAllJsBridges("H5_webcastNotification", jSONObject);
    }

    public final void setCallback(InterfaceC21042617Gb interfaceC21042617Gb) {
        Intrinsics.checkNotNullParameter(interfaceC21042617Gb, "<set-?>");
        this.callback = interfaceC21042617Gb;
    }

    public final void onTimeoutTick(long j) {
        ((TextView) findViewById(R.id.cc2)).setText(getContext().getString(R.string.__res_0x7f11a5fa, Long.valueOf(j)));
        if (j <= 0) {
            this.callback.LIZIZ(3, ((CompoundButton) findViewById(R.id.bmo)).isChecked());
            dismiss();
            sendEndNotification();
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C17GW c17gw = C17GW.LIZ;
        C17GR value = c17gw.getValue();
        if (value != null) {
            String str = value.LJ;
            if (str != null && str.length() > 0) {
                ((TextView) findViewById(R.id._2hq_res_0x7f0ab93f)).setText(str);
            }
            String str2 = value.LJFF;
            if (str2 != null && str2.length() > 0) {
                ((TextView) findViewById(R.id._2hr_res_0x7f0ab940)).setText(str2);
            }
            String str3 = value.LJI;
            if (str3 != null && str3.length() > 0) {
                this.interUrl = str3;
            }
        }
        ImageLoader.LJIIJ((HSImageView) findViewById(R.id.m7f), this.interUrl);
        ((TextView) findViewById(R.id.cc2)).setText(getContext().getString(R.string.__res_0x7f11a5fa, 8L));
        Observable<Long> observableLJ = C1631590sS2.LJ(1L, 8L, 1200L, 1000L, TimeUnit.MILLISECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.timeoutDispose = observableLJ.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 369), 209));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cb6), C05F3.LIZ(500L, new ALambdaS927S0100000_43(this, 370)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cc2), C05F3.LIZ(500L, new ALambdaS927S0100000_43(this, 371)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.pc__res_0x7f0a6695), C05F3.LIZ(500L, new ALambdaS927S0100000_43(this, 367)));
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, new DialogInterface.OnCancelListener() { // from class: X.17GY
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.getCallback().LIZIZ(2, ((CompoundButton) this.a.findViewById(R.id.bmo)).isChecked());
                this.a.dismiss();
            }
        });
        if (Intrinsics.areEqual(c17gw.getValue().LJII, Boolean.TRUE)) {
            ((ImageView) findViewById(R.id.d_x_res_0x7f0a2063)).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.d_x_res_0x7f0a2063), C05F3.LIZ(500L, new ALambdaS927S0100000_43(this, 368)));
        } else {
            ((ImageView) findViewById(R.id.d_x_res_0x7f0a2063)).setVisibility(8);
        }
        setCanceledOnTouchOutside(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaInteractCommentBeInviteDialog(Context context, InterfaceC21042617Gb callback) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_inter_comment_caption.png");
        this.interUrl = StringBuilderCache.release(sb);
    }
}
