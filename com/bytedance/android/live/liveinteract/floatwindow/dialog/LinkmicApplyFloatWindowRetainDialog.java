package com.bytedance.android.live.liveinteract.floatwindow.dialog;

import X.AbstractC19783912Ly;
import X.C0CGE;
import X.C12M5;
import X.C1637570sbg;
import X.C289910BHu;
import X.C945080aal;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.floatwindow.PermissionUtil;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.Single;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S1100100_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LinkmicApplyFloatWindowRetainDialog extends BaseLinkmicFloatWindowRetainDialog {
    @Override // com.bytedance.android.live.liveinteract.floatwindow.dialog.BaseLinkmicFloatWindowRetainDialog
    public int getMessageText() {
        return R.string.__res_0x7f119bb8;
    }

    @Override // com.bytedance.android.live.liveinteract.floatwindow.dialog.BaseLinkmicFloatWindowRetainDialog
    public int getTitle() {
        return R.string.__res_0x7f119bb6;
    }

    @Override // com.bytedance.android.live.liveinteract.floatwindow.dialog.BaseLinkmicFloatWindowRetainDialog
    public String getHeaderImage() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_linkmic_apply_float_window_retain_dialog_head.png");
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.live.liveinteract.floatwindow.dialog.BaseLinkmicFloatWindowRetainDialog
    public void onCancelClick() {
        super.onCancelClick();
        PluginProperty<Long> pluginProperty = LiveInfraPluginProperties.LIVE_PART_SCENE_FLOAT_WINDOW_RETAIN_DIALOG_SHOW_TIME;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, lValueOf);
        leave(new C0CGE() { // from class: X.0CG9
            @Override // X.C0CGE
            public final void onFailure() {
                Runnable runnable = this.LIZ.getRunnable();
                if (runnable != null) {
                    runnable.run();
                }
                this.LIZ.dismiss();
            }

            @Override // X.C0CGE
            public final void onSuccess() {
                Runnable runnable = this.LIZ.getRunnable();
                if (runnable != null) {
                    runnable.run();
                }
                this.LIZ.dismiss();
            }
        }, "linkmic_float_window_cancel_click");
    }

    @Override // com.bytedance.android.live.liveinteract.floatwindow.dialog.BaseLinkmicFloatWindowRetainDialog
    public void onConfirmClick() {
        super.onConfirmClick();
        PluginProperty<Long> pluginProperty = LiveInfraPluginProperties.LIVE_PART_SCENE_FLOAT_WINDOW_RETAIN_DIALOG_SHOW_TIME;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, lValueOf);
        if (!PermissionUtil.hasOverlayPermission(getContext())) {
            PermissionUtil.jumpOverlayPermissionPage(getContext());
        } else {
            applyStash(new ALambdaS837S0100000_6(this, 78), new ALambdaS890S0100000_6(this, NitaOptAB.OPEN_ALL));
        }
    }

    private final void applyStash(Function0<Unit> function0, Function1<? super Throwable, Unit> function1) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single<AbstractC19783912Ly> singleApplyStash = ((LinkApi) LiveClient.get().getService(LinkApi.class)).applyStash(getRoom().getRoomId(), 0, LinkApi.ApplyStashType.APPLY_WINDOW.ordinal());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(singleApplyStash.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(function0, (Function0<Unit>) jCurrentTimeMillis, 8), 60), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(function1, (Function1<? super Throwable, Unit>) jCurrentTimeMillis, 9), 60)), getCompositeDisposable());
    }

    public final void leave(C0CGE c0cge, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single<C12M5<ILeaveChannelResponse>> singleLeave = ((LinkApi) LiveClient.get().getService(LinkApi.class)).leave(getRoom().getRoomId(), str);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(singleLeave.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(c0cge, str, jCurrentTimeMillis, 2), 60), new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(c0cge, str, jCurrentTimeMillis, 3), 60)), getCompositeDisposable());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkmicApplyFloatWindowRetainDialog(Context context, IRoom room, Runnable runnable) {
        super(context, room, runnable);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
    }
}
