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
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S1100100_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LinkmicOnlineFloatWindowRetainDialog extends BaseLinkmicFloatWindowRetainDialog {
    public final Function1<Boolean, Unit> windowShowHandler;

    @Override // com.bytedance.android.live.liveinteract.floatwindow.dialog.BaseLinkmicFloatWindowRetainDialog
    public int getMessageText() {
        return R.string.__res_0x7f119bb8;
    }

    @Override // com.bytedance.android.live.liveinteract.floatwindow.dialog.BaseLinkmicFloatWindowRetainDialog
    public int getTitle() {
        return R.string.__res_0x7f119bbc;
    }

    public final Function1<Boolean, Unit> getWindowShowHandler() {
        return this.windowShowHandler;
    }

    @Override // com.bytedance.android.live.liveinteract.floatwindow.dialog.BaseLinkmicFloatWindowRetainDialog
    public String getHeaderImage() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_linkmic_online_float_window_retain_dialog_head.png");
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.live.liveinteract.floatwindow.dialog.BaseLinkmicFloatWindowRetainDialog
    public void onCancelClick() {
        super.onCancelClick();
        PluginProperty<Long> pluginProperty = LiveInfraPluginProperties.LIVE_PART_SCENE_FLOAT_WINDOW_RETAIN_DIALOG_SHOW_TIME;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, lValueOf);
        leave(new C0CGE() { // from class: X.0CGA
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

    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0CG8] */
    @Override // com.bytedance.android.live.liveinteract.floatwindow.dialog.BaseLinkmicFloatWindowRetainDialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onConfirmClick() {
        /*
            r4 = this;
            super.onConfirmClick()
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Long> r2 = com.bytedance.android.live.core.setting.LiveInfraPluginProperties.LIVE_PART_SCENE_FLOAT_WINDOW_RETAIN_DIALOG_SHOW_TIME
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.getClass()
            X.C289910BHu.LJ(r2, r0)
            android.content.Context r0 = r4.getContext()
            boolean r0 = com.bytedance.android.livesdk.floatwindow.PermissionUtil.hasOverlayPermission(r0)
            if (r0 != 0) goto L25
            android.content.Context r0 = r4.getContext()
            com.bytedance.android.livesdk.floatwindow.PermissionUtil.jumpOverlayPermissionPage(r0)
            return
        L25:
            X.0C7v r0 = X.InterfaceC309940Byf.o2
            r0.getClass()
            X.0Byf r0 = X.C312800C7v.LIZ()
            if (r0 == 0) goto L53
            X.0CAc r0 = r0.R3()
            if (r0 == 0) goto L53
            boolean r0 = r0.LJJJLL()
            r3 = 1
            if (r0 != r3) goto L53
        L3d:
            X.0CG8 r1 = new X.0CG8
            r1.<init>()
            kotlin.jvm.internal.ALambdaS74S0210000_6 r2 = new kotlin.jvm.internal.ALambdaS74S0210000_6
            r0 = 0
            r2.<init>(r3, r1, r4, r0)
            kotlin.jvm.internal.ALambdaS890S0100000_6 r1 = new kotlin.jvm.internal.ALambdaS890S0100000_6
            r0 = 128(0x80, float:1.794E-43)
            r1.<init>(r4, r0)
            r4.applyStash(r2, r1)
            return
        L53:
            r3 = 0
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.floatwindow.dialog.LinkmicOnlineFloatWindowRetainDialog.onConfirmClick():void");
    }

    private final void applyStash(Function0<Unit> function0, Function1<? super Throwable, Unit> function1) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single<AbstractC19783912Ly> singleApplyStash = ((LinkApi) LiveClient.get().getService(LinkApi.class)).applyStash(getRoom().getRoomId(), 0, LinkApi.ApplyStashType.ONLINE_WINDOW.ordinal());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(singleApplyStash.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(function0, (Function0<Unit>) jCurrentTimeMillis, 10), 61), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(function1, (Function1<? super Throwable, Unit>) jCurrentTimeMillis, 11), 61)), getCompositeDisposable());
    }

    public final void leave(C0CGE c0cge, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single<C12M5<ILeaveChannelResponse>> singleLeave = ((LinkApi) LiveClient.get().getService(LinkApi.class)).leave(getRoom().getRoomId(), str);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(singleLeave.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(c0cge, str, jCurrentTimeMillis, 4), 61), new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(c0cge, str, jCurrentTimeMillis, 5), 61)), getCompositeDisposable());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LinkmicOnlineFloatWindowRetainDialog(Context context, IRoom room, Runnable runnable, Function1<? super Boolean, Unit> windowShowHandler) {
        super(context, room, runnable);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(windowShowHandler, "windowShowHandler");
        this.windowShowHandler = windowShowHandler;
    }
}
