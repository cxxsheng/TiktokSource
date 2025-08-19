package com.bytedance.android.live.broadcastgame.opengame.dialog.control;

import X.C1456850nuC;
import X.C1456860nuD;
import X.InterfaceC1466430o9e;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenControlCenterDialog implements InterfaceC1466430o9e {
    public final RoomCenterDialog a;
    public Long b;
    public Function0<Unit> c;
    public String d;
    public Disposable e;

    @Override // X.InterfaceC1466430o9e
    public final void setJumpLink(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // X.InterfaceC1466430o9e
    public final boolean isShowing() {
        return this.a.isShowing();
    }

    @Override // X.InterfaceC1466430o9e
    public final void dismiss() {
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.a.dismiss();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    @Override // X.InterfaceC1466430o9e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void show() {
        /*
            r11 = this;
            io.reactivex.disposables.Disposable r0 = r11.e
            if (r0 == 0) goto L7
            r0.dispose()
        L7:
            com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog r5 = r11.a
            java.lang.String r4 = r11.d
            if (r4 == 0) goto L78
            java.lang.Long r0 = r11.b
            if (r0 == 0) goto L2c
            long r2 = r0.longValue()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 32
            r1.append(r0)
            r1.append(r2)
            r0 = 115(0x73, float:1.61E-43)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r0 != 0) goto L2e
        L2c:
            java.lang.String r0 = ""
        L2e:
            java.lang.String r0 = r4.concat(r0)
        L32:
            r5.updateCenterButton(r0)
            java.lang.Long r0 = r11.b
            if (r0 == 0) goto L72
            long r4 = r0.longValue()
            r2 = 0
            r6 = 1
            java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.SECONDS
            r8 = r6
            io.reactivex.Observable r1 = X.C1631590sS2.LJ(r2, r4, r6, r8, r10)
            X.0sbg r0 = com.bytedance.android.live.core.utils.rxutils.RxUtil.LIZ
            X.0aal r0 = new X.0aal
            r0.<init>()
            io.reactivex.Observable r2 = r1.compose(r0)
            Y.AActionS591S0100000_30 r1 = new Y.AActionS591S0100000_30
            r0 = 10
            r1.<init>(r11, r0)
            io.reactivex.Observable r3 = r2.doOnComplete(r1)
            kotlin.jvm.internal.ALambdaS56S0100100_30 r2 = new kotlin.jvm.internal.ALambdaS56S0100100_30
            r0 = 15
            r2.<init>(r11, r4, r0)
            Y.AConsumerS117S0100000_30 r1 = new Y.AConsumerS117S0100000_30
            r0 = 246(0xf6, float:3.45E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r3.subscribe(r1)
            r11.e = r0
        L72:
            com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog r0 = r11.a
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r0)
            return
        L78:
            r0 = 0
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.opengame.dialog.control.OpenControlCenterDialog.show():void");
    }

    @Override // X.InterfaceC1466430o9e
    public final void setBtnDesc(String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.d = desc;
    }

    @Override // X.InterfaceC1466430o9e
    public final void setContent(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.a.updateMessage(content);
    }

    @Override // X.InterfaceC1466430o9e
    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.a.updateTitle(title);
    }

    @Override // X.InterfaceC1466430o9e
    public final void setBtnClickListener(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a.setCenterButtonListener(new ACListenerS40S0100000_2(callback, 274));
    }

    @Override // X.InterfaceC1466430o9e
    public final void setIcon(Drawable icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.a.getTopImage().setImageDrawable(icon);
        this.a.getTopImage().setVisibility(0);
    }

    public OpenControlCenterDialog(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1456850nuC c1456850nuC = new C1456850nuC(context, 1);
        C1456860nuD c1456860nuD = c1456850nuC.LIZ;
        c1456860nuD.LIZJ = R.layout.__res_0x7f0d3a8f;
        c1456860nuD.LJIJI = false;
        c1456860nuD.LJII = 17;
        c1456860nuD.LJIJJ = false;
        RoomCenterDialog roomCenterDialogLIZ = c1456850nuC.LIZ();
        Intrinsics.checkNotNullExpressionValue(roomCenterDialogLIZ, "create(...)");
        this.a = roomCenterDialogLIZ;
        this.d = context.getString(R.string.__res_0x7f11a87e);
    }

    @Override // X.InterfaceC1466430o9e
    public final void setCountDown(long j, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b = Long.valueOf(j);
        this.c = callback;
    }
}
