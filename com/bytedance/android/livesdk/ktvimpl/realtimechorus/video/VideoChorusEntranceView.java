package com.bytedance.android.livesdk.ktvimpl.realtimechorus.video;

import X.C05F3;
import X.C0CCE;
import X.C0XNL;
import X.C12M5;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C2585809y1;
import X.C268680AYd;
import X.C269730Aau;
import X.C270180Abd;
import X.C270760AcZ;
import X.C309430Bxq;
import X.C309490Bxw;
import X.C310600Bzj;
import X.C313670CBe;
import X.C650330PWa;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.api.KtvComponentApi;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS25S0010000_15;
import kotlin.jvm.internal.ALambdaS76S0110000_5;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class VideoChorusEntranceView extends ConstraintLayout {
    public final TextView a;
    public final ImageView b;
    public Disposable c;
    public final CompositeDisposable d;

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean E1() {
        C269730Aau c269730Aau;
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ != null && (c269730Aau = (C269730Aau) mutableLiveDataLIZIZ.getValue()) != null && c269730Aau.LJ) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Disposable disposable;
        super.onDetachedFromWindow();
        Disposable disposable2 = this.c;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.c) != null) {
            disposable.dispose();
        }
        this.d.clear();
    }

    public final boolean D1() {
        DataCenter value;
        if (!E1()) {
            InterfaceC1702406ep<DataCenter> interfaceC1702406epKb = C313670CBe.LJ().Kb();
            if (interfaceC1702406epKb != null) {
                value = interfaceC1702406epKb.getValue();
            } else {
                value = null;
            }
            if (!H1(value)) {
                if (KtvUtilsKt.LJI() && !C310600Bzj.LIZJ()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        C0CCE value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe;
        super.onAttachedToWindow();
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C313670CBe.LIZJ().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null && (disposableSubscribe = behaviorSubjectLJJIIJ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 714), 309))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.d);
        }
    }

    public final String getVideoChorusUnsupportedReasonTitle() {
        DataCenter value;
        Integer numLJI;
        Integer numLJI2;
        InterfaceC1702406ep<DataCenter> interfaceC1702406epKb = C313670CBe.LJ().Kb();
        if (interfaceC1702406epKb != null) {
            value = interfaceC1702406epKb.getValue();
        } else {
            value = null;
        }
        if (H1(value)) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119e9d);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            return strLJJIII;
        }
        if (C309430Bxq.LJ() == 8 && ((numLJI2 = C309430Bxq.LJI()) == null || numLJI2.intValue() != 63)) {
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119d6c);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            return strLJJIII2;
        }
        if (C309430Bxq.LJ() == 12 && ((numLJI = C309430Bxq.LJI()) == null || numLJI.intValue() != 63)) {
            String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f119f2a);
            Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
            return strLJJIII3;
        }
        String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f119d6c);
        Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
        return strLJJIII4;
    }

    public final void setRedDotVisibility(int i) {
        TextView textView = this.a;
        if (textView != null) {
            textView.setVisibility(i);
        }
    }

    public final void setVideoChorusEnabled(boolean z) {
        if (z) {
            ImageView imageView = this.b;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f087261);
                return;
            }
            return;
        }
        ImageView imageView2 = this.b;
        if (imageView2 == null) {
            return;
        }
        imageView2.setImageResource(R.drawable.__res_0x7f087260);
    }

    public final boolean H1(DataCenter dataCenter) {
        Integer num;
        if (dataCenter == null || (num = (Integer) dataCenter.get("data_link_state", (String) 0)) == null) {
            return false;
        }
        int iIntValue = num.intValue();
        boolean zLIZ = C270180Abd.LIZ(iIntValue, 4);
        boolean zLIZ2 = C270180Abd.LIZ(iIntValue, 64);
        if (!zLIZ && !zLIZ2) {
            return false;
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.rea5.vi.VideoChorusEntranceView", "com_bytedance_android_livesdk_ktvimpl_realtimechorus_video_VideoChorusEntranceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void I1(boolean z) {
        Disposable disposable;
        Disposable disposable2 = this.c;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.c) != null) {
            disposable.dispose();
        }
        Observable<C12M5<C2585809y1>> observableUpdateRealTimeChorusSwitch = ((KtvComponentApi) LiveClient.get().getService(KtvComponentApi.class)).updateRealTimeChorusSwitch(C309490Bxw.LIZ().getRoomId(), z);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.c = observableUpdateRealTimeChorusSwitch.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS76S0110000_5(this, z, 2), 309), new AConsumerS102S0100000_15((Function1) new ALambdaS25S0010000_15(z, 3), 309));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoChorusEntranceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoChorusEntranceView(Context context, AttributeSet attributeSet, int i) {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new CompositeDisposable();
        ViewGroup.inflate(context, R.layout.__res_0x7f0d41e3, this);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4df_res_0x7f0ac534);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4de_res_0x7f0ac533);
        this.b = imageView;
        setRedDotVisibility(8);
        setVideoChorusEnabled(E1());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 713)));
        if (!KtvCommonSettingHelper.LIZIZ() || !C270760AcZ.LJIIIIZZ() || ((room = C313670CBe.LJ().getRoom()) != null && (value = room.getValue()) != null && value.isLiveTypeAudio())) {
            setVisibility(8);
        } else {
            setVisibility(0);
        }
        if (D1()) {
            if (imageView != null) {
                imageView.setAlpha(0.5f);
            }
        } else {
            if (imageView == null) {
                return;
            }
            imageView.setAlpha(1.0f);
        }
    }
}
