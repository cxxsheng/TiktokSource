package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.room.api.visibilitycontrol.LiveVisibilityControl;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.ss.android.ugc.aweme.R;

@PlayerViewControl(key = PlayerViewControl.KEY.LandscapeBlockComment, type = PlayerViewControl.Type.BOTTOM)
@LiveVisibilityControl(key = LiveVisibilityControl.KEY.LandscapeBlockComment, type = LiveVisibilityControl.Type.BOTTOM)
/* renamed from: X.06Xe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1665106Xe extends RoomRecyclableWidget {
    public static final /* synthetic */ int b = 0;
    public LottieAnimationView a;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d437e;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r5) {
        /*
            r4 = this;
            android.view.View r1 = r4.contentView
            r0 = 2131384459(0x7f0a588b, float:1.838932E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.airbnb.lottie.LottieAnimationView r1 = (com.airbnb.lottie.LottieAnimationView) r1
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r4.a = r1
            boolean r0 = r4.isScreenLandscape()
            java.lang.String r3 = "ivLandscapeBlock"
            r2 = 0
            if (r0 == 0) goto L68
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r4.getDataContext()
            if (r0 == 0) goto L66
            X.06eo r0 = r0.isAnchor()
            if (r0 == 0) goto L66
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 1
            if (r0 != r1) goto L66
        L34:
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r4.getDataContext()
            if (r0 == 0) goto L64
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L64
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
        L46:
            boolean r0 = com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils.isSpiltMode(r1, r0)
            if (r0 == 0) goto L68
            com.airbnb.lottie.LottieAnimationView r0 = r4.a
            if (r0 != 0) goto L54
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r0 = r2
        L54:
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIL(r0)
            com.airbnb.lottie.LottieAnimationView r0 = r4.a
            if (r0 == 0) goto L60
            r2 = r0
        L5c:
            X.C05X8.LIZIZ(r2)
            return
        L60:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            goto L5c
        L64:
            r0 = r2
            goto L46
        L66:
            r1 = 0
            goto L34
        L68:
            com.airbnb.lottie.LottieAnimationView r0 = r4.a
            if (r0 == 0) goto L71
            r2 = r0
        L6d:
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJI(r2)
            return
        L71:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            goto L6d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1665106Xe.onLoad(java.lang.Object[]):void");
    }
}
