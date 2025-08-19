package com.bytedance.android.livesdk.interactivity.pin.business.comment;

import X.C04YF;
import X.C0XNL;
import X.C1549205vD;
import X.C1594640rUR;
import X.C1594670rUU;
import X.C1594990rV0;
import X.C1606520rnb;
import X.C1674706aM;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1594190rTi;
import X.InterfaceC1595270rVS;
import X.InterfaceC1595330rVY;
import X.InterfaceC1702406ep;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PinCommentPSHighlightView extends FrameLayout implements InterfaceC1595330rVY {
    public final AutoEllipsesTextView a;
    public final TextView b;
    public final CompositeDisposable c;
    public Function0<Unit> d;
    public Disposable e;
    public boolean f;
    public final int g;
    public final int h;
    public final PinCommentPSHighlightView i;

    @Override // X.InterfaceC1595330rVY
    public View getView() {
        return this.i;
    }

    @Override // X.InterfaceC1595330rVY
    public int getMinHeight() {
        return UtilityKotlinExtentionsKt.LJIIJ(54);
    }

    @Override // X.InterfaceC1595330rVY
    public int getContentHeight() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content_layout).getHeight();
    }

    @Override // X.InterfaceC1595330rVY
    public final void LIZIZ(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public final void LJ(int i) {
        AutoEllipsesTextView autoEllipsesTextView;
        AutoEllipsesTextView autoEllipsesTextView2 = this.a;
        if ((autoEllipsesTextView2 != null && autoEllipsesTextView2.getMaxLines() == i) || i <= 0 || (autoEllipsesTextView = this.a) == null) {
            return;
        }
        autoEllipsesTextView.setMaxLines(i);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.com4.PinCommentPSHighlightView", "com_bytedance_android_livesdk_interactivity_pin_business_comment_PinCommentPSHighlightView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinCommentPSHighlightView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new CompositeDisposable();
        this.g = UtilityKotlinExtentionsKt.LJIIJ(8);
        this.h = UtilityKotlinExtentionsKt.LJIIJ(3);
        FrameLayout.inflate(context, R.layout.__res_0x7f0d3e8f, this);
        this.a = (AutoEllipsesTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1y4_res_0x7f0ab5b3);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._26p_res_0x7f0abd32);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -2));
        this.i = this;
    }

    @Override // X.InterfaceC1595330rVY
    public final void LIZ(InterfaceC1595270rVS pinContainer, HighlightItem highlightItem) {
        Intrinsics.checkNotNullParameter(pinContainer, "pinContainer");
        Intrinsics.checkNotNullParameter(highlightItem, "highlightItem");
        LJFF(pinContainer, highlightItem, DataCenterExtensionsKt.isAnchor(pinContainer.getDataCenter(), false));
    }

    @Override // X.InterfaceC1595330rVY
    public final void LIZLLL(InterfaceC1595270rVS pinContainer, HighlightItem item) {
        Intrinsics.checkNotNullParameter(pinContainer, "pinContainer");
        Intrinsics.checkNotNullParameter(item, "item");
        C1594990rV0.LIZ(pinContainer, item);
        this.d = null;
        this.c.clear();
        this.f = false;
    }

    @Override // X.InterfaceC1595330rVY
    public final void LIZJ(InterfaceC1595270rVS pinContainer, HighlightItem highlightItem) {
        InterfaceC1702406ep<InterfaceC1594190rTi> interfaceC1702406epGH;
        InterfaceC1594190rTi value;
        C1594670rUU c1594670rUUZl0;
        C1606520rnb<C1594640rUR> c1606520rnb;
        Observable<C1594640rUR> observableLIZIZ;
        Observable observableLJ;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(pinContainer, "pinContainer");
        Intrinsics.checkNotNullParameter(highlightItem, "highlightItem");
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C1549205vD.class).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 806), 359)), this.c);
        LJFF(pinContainer, highlightItem, DataCenterExtensionsKt.isAnchor(pinContainer.getDataCenter(), false));
        DataCenter dataCenter = pinContainer.getDataCenter();
        MiddlewareRoomContext.y8.getClass();
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(dataCenter, C04YF.LIZ(0L, dataCenter));
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epGH = interfaceC1583400rCJLIZ.GH()) != null && (value = interfaceC1702406epGH.getValue()) != null && (c1594670rUUZl0 = value.zl0()) != null && (c1606520rnb = c1594670rUUZl0.LIZ) != null && (observableLIZIZ = c1606520rnb.LIZIZ()) != null && (observableLJ = RxUtilKt.LJ(observableLIZIZ)) != null && (disposableSubscribe = observableLJ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 807), 359))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.c);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(final X.InterfaceC1595270rVS r14, com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem r15, final boolean r16) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.pin.business.comment.PinCommentPSHighlightView.LJFF(X.0rVS, com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem, boolean):void");
    }
}
