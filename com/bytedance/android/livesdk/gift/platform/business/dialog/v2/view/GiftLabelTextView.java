package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import X.C0XNL;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C1646450sq0;
import X.C21075617St;
import Y.AConsumerS130S0100000_43;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes39.dex */
public final class GiftLabelTextView extends AppCompatTextView {
    public Disposable a;
    public Function0<Unit> b;

    public GiftLabelTextView() {
        throw null;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v2.v.GiftLabelTextView", "com_bytedance_android_livesdk_gift_platform_business_dialog_v2_view_GiftLabelTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIJJ(long j) {
        long j2 = C21075617St.k.a;
        if (j > j2) {
            setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11995d, Integer.valueOf((int) (j / j2))));
            return;
        }
        long j3 = C21075617St.j.a;
        if (j <= j2 && j3 <= j) {
            setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11995e, Integer.valueOf((int) (j / j3))));
            return;
        }
        long j4 = C21075617St.i.a;
        if (j <= j3 && j4 <= j) {
            setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11995f, Integer.valueOf((int) (j / j4))));
            return;
        }
        long j5 = C21075617St.h.a;
        if (j <= j4 && j5 <= j) {
            setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119961, Integer.valueOf((int) (j / j5))));
        } else {
            setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11995c, 0));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftLabelTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean LJIL(long j, long j2) {
        long jCurrentTimeMillis = j - (System.currentTimeMillis() - j2);
        if (((Boolean) C1646450sq0.LJIJJ.getValue(null, C1646450sq0.LIZ[19])).booleanValue()) {
            String str = new SimpleDateFormat("MM/dd HH:mm", Locale.CHINA).format(new Date(j));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f118da4, str));
        } else {
            LJIJJ(jCurrentTimeMillis);
        }
        if (jCurrentTimeMillis <= 0) {
            return false;
        }
        return true;
    }

    public final void LJIJJLI(long j, String str, String str2) {
        String strValueOf;
        String strValueOf2;
        if (j <= 0) {
            setText(str);
            if (StringUtils.isEmpty(str)) {
                UtilityKotlinExtentionsKt.LJIJJ(this);
                return;
            }
            return;
        }
        long j2 = C21075617St.i.a;
        long j3 = j / j2;
        long j4 = j / C21075617St.h.a;
        long j5 = j2 / C21075617St.c;
        Long.signum(j3);
        long j6 = j4 - (j5 * j3);
        if (j3 < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(j3);
            strValueOf = StringBuilderCache.release(sb);
        } else {
            strValueOf = String.valueOf(j3);
        }
        if (j6 < 10) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('0');
            sb2.append(j6);
            strValueOf2 = StringBuilderCache.release(sb2);
        } else {
            strValueOf2 = String.valueOf(j6);
        }
        setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119960, strValueOf, strValueOf2, str2));
    }

    public final boolean LJJ(long j, long j2, Function0<Unit> onStopAction) {
        Intrinsics.checkNotNullParameter(onStopAction, "onStopAction");
        this.b = onStopAction;
        long jCurrentTimeMillis = j - (System.currentTimeMillis() - j2);
        if (((Boolean) C1646450sq0.LJIJJ.getValue(null, C1646450sq0.LIZ[19])).booleanValue()) {
            String str = new SimpleDateFormat("MM/dd HH:mm", Locale.CHINA).format(new Date(j));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f118da4, str));
        } else {
            LJIJJ(jCurrentTimeMillis);
            if (jCurrentTimeMillis > 0) {
                Ref.LongRef longRef = new Ref.LongRef();
                longRef.element = jCurrentTimeMillis;
                Disposable disposable = this.a;
                if (disposable != null) {
                    disposable.dispose();
                }
                ObservableCompat observableCompat = ObservableCompat.LIZ;
                TimeUnit timeUnit = TimeUnit.SECONDS;
                observableCompat.getClass();
                Observable observableSubscribeOn = ObservableCompat.LIZJ(1L, timeUnit).subscribeOn(Schedulers.io());
                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                this.a = RxUtilKt.LJ(observableSubscribeOn).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(longRef, this, 69), 163));
            }
        }
        if (jCurrentTimeMillis <= 0) {
            return false;
        }
        return true;
    }

    public final boolean LJJI(long j, long j2, final String displayText, final String suffixText) {
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        Intrinsics.checkNotNullParameter(suffixText, "suffixText");
        long jCurrentTimeMillis = j - (System.currentTimeMillis() - j2);
        LJIJJLI(jCurrentTimeMillis, displayText, suffixText);
        if (jCurrentTimeMillis > 0) {
            final Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = jCurrentTimeMillis;
            Disposable disposable = this.a;
            if (disposable != null) {
                disposable.dispose();
            }
            Observable<Long> observableSubscribeOn = C1631590sS2.LIZLLL(1L, TimeUnit.SECONDS).subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            this.a = RxUtilKt.LJ(observableSubscribeOn).subscribe(new AConsumerS130S0100000_43((Function1) new Function1<Long, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.GiftLabelTextView$startCountDownWithoutExpire$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                    Ref.LongRef longRef2 = longRef;
                    long j3 = longRef2.element;
                    if (j3 <= 0) {
                        this.LJIJJLI(j3, displayText, suffixText);
                        Disposable disposable2 = this.a;
                        if (disposable2 != null) {
                            disposable2.dispose();
                        }
                    } else {
                        long j4 = j3 - C21075617St.h.a;
                        longRef2.element = j4;
                        this.LJIJJLI(j4, displayText, suffixText);
                    }
                    return Unit.INSTANCE;
                }
            }, 163));
            return true;
        }
        return false;
    }
}
