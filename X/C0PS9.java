package X;

import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.model.bean.ChallengeChangeType;
import com.bytedance.android.live.ktv.common.model.bean.SwitchStatus;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.model.CloseOrderSongDialogSource;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.model.MusicOperateType;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PS9, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PS9 extends C0PSA implements InterfaceC651410Pa4 {
    public final CompositeDisposable f;

    @Override // X.InterfaceC651410Pa4
    public final void LIZ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> c909610ZfY) {
    }

    @Override // X.InterfaceC651410Pa4
    public final void LJFF(int i) {
    }

    @Override // X.InterfaceC651410Pa4
    public final void LJIIIIZZ(long j) {
    }

    @Override // X.InterfaceC651410Pa4
    public final void LJIIIZ(int i, int i2) {
    }

    @Override // X.C0PSA, androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // X.C0PSA, X.C0PSB
    public final void onRelease() {
        this.f.clear();
        if (C668970Q5s.LJIILL()) {
            C0PR0.d.getClass();
            C0PSC c0pscLIZIZ = C0PR1.LIZIZ();
            if (c0pscLIZIZ != null) {
                c0pscLIZIZ.Wp(this);
            }
        }
    }

    @Override // X.C0PSA, X.C0PSB
    public final void LJ(int i) {
        if (C0PSE.LIZJ()) {
            super.LJ(i);
        } else {
            setVisibility(8);
        }
    }

    @Override // X.C0PSA, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv5.di.com.topcontrolbar.v.KSongChallengeItemView", "com_bytedance_android_livesdk_ktvimpl_ktvcomponent_dialog_common_topcontrolbar_view_KSongChallengeItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0PSB
    public final void LIZLLL(MusicOperateType musicOperateType) {
        InterfaceC1162204Zt<Object> interfaceC1162204ZtZk1;
        Intrinsics.checkNotNullParameter(musicOperateType, "musicOperateType");
        C0PR0.d.getClass();
        C0PSC c0pscLIZIZ = C0PR1.LIZIZ();
        if (c0pscLIZIZ != null && c0pscLIZIZ.ZV0()) {
            C651420Pa5 c651420Pa5Yc0 = c0pscLIZIZ.Yc0();
            KtvContext.L1.getClass();
            C0PWP.LJI().Bl1().LIZ(new C651400Pa3(c651420Pa5Yc0.LIZJ, c651420Pa5Yc0.LIZLLL, ChallengeChangeType.SWITCH_TURN_OFF, SwitchStatus.CLOSE.getValue(), getRequestPage(), "", c651420Pa5Yc0.LJFF, 256));
        } else {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            C0PSE.LJ(context, getRequestPage());
            KSongOrderSongUtilKt.LJIIIIZZ(context, CloseOrderSongDialogSource.OPEN_KTV_CHALLENGE_SETTING_DIALOG);
        }
        C0PR0 c0pr0LIZ = C0PR1.LIZ();
        if (c0pr0LIZ != null && (interfaceC1162204ZtZk1 = c0pr0LIZ.Zk1()) != null) {
            interfaceC1162204ZtZk1.setValue(new Object());
        }
    }

    @Override // X.C0PSA
    public final void LJII(MusicOperateType musicOperateType) {
        int i;
        InterfaceC1162204Zt<Object> interfaceC1162204ZtZk1;
        Observable<Object> observableOnValueChanged;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(musicOperateType, "musicOperateType");
        UtilityKotlinExtentionsKt.LJI(this);
        KtvLoggerHelper.LJJJLIIL(getRequestPage());
        C0PR0.d.getClass();
        C0PSC c0pscLIZIZ = C0PR1.LIZIZ();
        if (c0pscLIZIZ != null) {
            c0pscLIZIZ.ZM0(this);
        }
        if (C0C07.LJJIII.LIZ().booleanValue()) {
            LinearLayout linearLayout = this.c;
            if (linearLayout != null) {
                linearLayout.setPadding(C1621630sBy.LIZJ(3.0f), C1621630sBy.LIZJ(3.0f), C1621630sBy.LIZJ(3.0f), C1621630sBy.LIZJ(3.0f));
            }
            View view = this.e;
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            LJIIJ();
        }
        C0PSC c0pscLIZIZ2 = C0PR1.LIZIZ();
        if (c0pscLIZIZ2 != null && c0pscLIZIZ2.ZV0()) {
            i = R.drawable.__res_0x7f086dad;
        } else {
            i = R.drawable.__res_0x7f086da9;
        }
        HSImageView musicOperateIv = getMusicOperateIv();
        if (musicOperateIv != null) {
            musicOperateIv.setBackgroundResource(i);
        }
        C0PR0 c0pr0LIZ = C0PR1.LIZ();
        if (c0pr0LIZ != null && (interfaceC1162204ZtZk1 = c0pr0LIZ.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15(this, 230))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0PS9(MusicOperateType musicOperateType, Context context) {
        super(musicOperateType, context);
        Intrinsics.checkNotNullParameter(musicOperateType, "musicOperateType");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new CompositeDisposable();
    }

    @Override // X.InterfaceC651410Pa4
    public final void LJI(int i, boolean z) {
        int i2;
        if (z) {
            i2 = R.drawable.__res_0x7f086dad;
        } else {
            i2 = R.drawable.__res_0x7f086da9;
        }
        HSImageView musicOperateIv = getMusicOperateIv();
        if (musicOperateIv != null) {
            musicOperateIv.setBackgroundResource(i2);
        }
    }
}
