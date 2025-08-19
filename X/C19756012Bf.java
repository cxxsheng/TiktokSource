package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.gamecp.base.core.service.depend.GameOrientation;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.api.GiftPackage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.12Bf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19756012Bf extends ConstraintLayout {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f4004m = 0;
    public double a;
    public double b;
    public double c;
    public final double d;
    public final double e;
    public final double f;
    public final long g;
    public boolean h;
    public Function0<Boolean> i;
    public boolean j;
    public final RunnableC19756312Bi k;
    public final RunnableC19756412Bj l;

    public void D1() {
    }

    public void E1() {
    }

    public void H1() {
    }

    public void I1(GameOrientation orientation, Boolean bool) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
    }

    public void L1(double d) {
    }

    public void hideLoading() {
    }

    public void setCloudGameId(String cgId) {
        Intrinsics.checkNotNullParameter(cgId, "cgId");
    }

    public void setGameIcon(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    public void setGameName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
    }

    public void setLoadingBg(String str) {
    }

    public void setLoadingTips(List<? extends InterfaceC1830200xcN> list) {
    }

    public void setOnExitGameOnClick(Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
    }

    public void setPackageList(GiftPackage giftPackage) {
    }

    public void setStartTypeTip(String startType) {
        Intrinsics.checkNotNullParameter(startType, "startType");
    }

    public void showLoading() {
    }

    public final boolean getCanNetWorkDetect() {
        return this.h;
    }

    public final double getCurrentProgress() {
        return this.c;
    }

    public final double getFraction() {
        return this.a;
    }

    public final double getInputProgress() {
        return this.b;
    }

    public final boolean getNetworkDetectSuccess() {
        return this.j;
    }

    public final Function0<Boolean> getOnCheckArchive() {
        return this.i;
    }

    public final boolean isLoading() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void setCanNetWorkDetect(boolean z) {
        this.h = z;
    }

    public final void setCurrentProgress(double d) {
        this.c = d;
    }

    public final void setFraction(double d) {
        this.a = d;
    }

    public final void setInputProgress(double d) {
        this.b = d;
    }

    public final void setNetworkDetectSuccess(boolean z) {
        this.j = z;
    }

    public final void setOnCheckArchive(Function0<Boolean> function0) {
        this.i = function0;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.g.cl.v.CloudLoadingView", "com_bytedance_gamecp_cloudgame_impl_view_CloudLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.12Bi] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.12Bj] */
    public C19756012Bf(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudLoadingView ");
        sb.append(hashCode());
        StringBuilderCache.release(sb);
        this.a = 1.0d;
        this.c = 0.05d;
        this.d = 0.05d;
        this.e = 0.75d;
        this.f = 0.125d;
        this.g = 500L;
        this.k = new Runnable() { // from class: X.12Bi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                double currentProgress;
                C19756012Bf c19756012Bf = this.a;
                double d = 1;
                c19756012Bf.setFraction((Math.cos((c19756012Bf.getInputProgress() + d) * 3.141592653589793d) / 2.0f) + 0.5f);
                C19756012Bf c19756012Bf2 = this.a;
                c19756012Bf2.setCurrentProgress(c19756012Bf2.getCurrentProgress() + (this.a.getFraction() * (d - this.a.getCurrentProgress())));
                C19756012Bf c19756012Bf3 = this.a;
                c19756012Bf3.setInputProgress(c19756012Bf3.getInputProgress() + ((d - this.a.getInputProgress()) * this.a.d));
                if (!this.a.getCanNetWorkDetect()) {
                    currentProgress = this.a.getCurrentProgress();
                } else if (this.a.getNetworkDetectSuccess()) {
                    currentProgress = (this.a.getCurrentProgress() * 0.8d) + 0.2d;
                } else {
                    currentProgress = this.a.getCurrentProgress() * 0.2d;
                }
                this.a.L1(currentProgress);
                TimonTransmit.android_view_View_postDelayed(this.a, this, 500L);
            }
        };
        this.l = new Runnable() { // from class: X.12Bj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                double currentProgress = this.a.getCurrentProgress();
                C19756012Bf c19756012Bf = this.a;
                if (currentProgress < c19756012Bf.e) {
                    c19756012Bf.setCurrentProgress(c19756012Bf.getCurrentProgress() + this.a.f);
                    C19756012Bf c19756012Bf2 = this.a;
                    c19756012Bf2.L1(c19756012Bf2.getCurrentProgress());
                    C19756012Bf c19756012Bf3 = this.a;
                    TimonTransmit.android_view_View_postDelayed(c19756012Bf3, this, c19756012Bf3.g);
                    return;
                }
                TimonTransmit.android_view_View_removeCallbacks(c19756012Bf, this);
                C19756012Bf c19756012Bf4 = this.a;
                TimonTransmit.android_view_View_post(c19756012Bf4, c19756012Bf4.k);
            }
        };
    }
}
