package com.bytedance.android.live.broadcast.dialog;

import X.C1621630sBy;
import X.C2359291HGy;
import X.C286600B5b;
import X.InterfaceC1485280oe3;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.model.VideoInteractMode;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PreviewSelectPlayModeDialog extends CommonBottomDialog {
    public final BehaviorSubject<VideoInteractMode> mLiveSelectedMode;
    public final Function1<VideoInteractMode, Unit> onModeSelectCallback;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d4023;
    }

    public final Function1<VideoInteractMode, Unit> getOnModeSelectCallback() {
        return this.onModeSelectCallback;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        onPlayModeEnsureLog(this.mLiveSelectedMode.getValue());
    }

    public final void resetAllView() {
        ((TextView) findViewById(R.id.dtd)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B3FFFFFF"));
        findViewById(R.id.df9).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08662d));
        findViewById(R.id.n2j).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08662d));
        findViewById(R.id.dgc).setVisibility(8);
        findViewById(R.id.n2q).setVisibility(8);
    }

    private final void onPlayModeEnsureLog(VideoInteractMode videoInteractMode) {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
        if (interfaceC1485280oe3User != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchor_id", String.valueOf(currentUserIdStr)), TuplesKt.to("live_type", "video_live"));
        if (videoInteractMode == VideoInteractMode.CHATROOM || videoInteractMode == VideoInteractMode.KTV) {
            mapMutableMapOf.put("function_type", "radio");
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_takepage_play_method_show", mapMutableMapOf, null);
    }

    public final void modeSelected(View view) {
        if (view != null) {
            view.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086636));
            ((TextView) findViewById(R.id.dtd)).setTextColor(-1);
            VideoInteractMode value = this.mLiveSelectedMode.getValue();
            if (value != null) {
                int i = C286600B5b.LIZ[value.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        findViewById(R.id.n2q).setVisibility(0);
                    }
                } else {
                    findViewById(R.id.dgc).setVisibility(0);
                }
            }
        }
        VideoInteractMode value2 = this.mLiveSelectedMode.getValue();
        if (value2 != null) {
            this.onModeSelectCallback.invoke(value2);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        RxUtilKt.LIZIZ(this.mLiveSelectedMode.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 21), 8)), new CompositeDisposable());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.dtd), new ACListenerS43S0100000_6(this, 72));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.df9), new ACListenerS43S0100000_6(this, 73));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.n2j), new ACListenerS43S0100000_6(this, 74));
    }

    public final void onPlayModeClickLog(VideoInteractMode videoInteractMode) {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
        if (interfaceC1485280oe3User != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchor_id", String.valueOf(currentUserIdStr)), TuplesKt.to("live_type", "video_live"));
        if (videoInteractMode == VideoInteractMode.CHATROOM || videoInteractMode == VideoInteractMode.KTV) {
            mapMutableMapOf.put("function_type", "radio");
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_takepage_function_type_click", mapMutableMapOf, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PreviewSelectPlayModeDialog(Context ctx, VideoInteractMode initMode, Function1<? super VideoInteractMode, Unit> onModeSelectCallback) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(initMode, "initMode");
        Intrinsics.checkNotNullParameter(onModeSelectCallback, "onModeSelectCallback");
        this.onModeSelectCallback = onModeSelectCallback;
        BehaviorSubject<VideoInteractMode> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(initMode);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.mLiveSelectedMode = behaviorSubjectCreateDefault;
    }
}
