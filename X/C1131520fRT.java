package X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant_base.view.gift.NewGiftPendant;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0fRT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131520fRT implements InterfaceC1130010fP2 {
    public final NewGiftPendant a;
    public final String b;
    public FrameLayout c;
    public RemoteImageView d;
    public TextView e;
    public TextView f;
    public ObjectAnimator g;

    @Override // X.InterfaceC1130010fP2
    public final void release() {
        ObjectAnimator objectAnimator = this.g;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    public final boolean LIZJ() {
        TextView textView;
        FrameLayout frameLayout = this.c;
        if (frameLayout != null && frameLayout.getVisibility() == 0 && (textView = this.e) != null && textView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1130010fP2
    public final void hide() {
        ObjectAnimator objectAnimator = this.g;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        FrameLayout frameLayout = this.c;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    public C1131520fRT(NewGiftPendant pendantView) {
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        this.a = pendantView;
        this.b = "AllowanceNewGiftBlock";
    }

    public final void LIZIZ(C1131540fRV allowanceInfo) {
        Intrinsics.checkNotNullParameter(allowanceInfo, "allowanceInfo");
        FrescoHelper.bindImage(this.d, allowanceInfo.LIZIZ());
        C1132920fTj.LIZIZ(allowanceInfo.LIZJ(), this.f);
        C1132920fTj.LIZIZ(allowanceInfo.LIZLLL(), this.e);
    }

    public final int LIZ(String numberStr) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(numberStr, "numberStr");
        int length = 0;
        try {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) numberStr, '.', 0, false, 6, (Object) null);
            if (iIndexOf$default > 0) {
                float f = Float.parseFloat(numberStr);
                String strSubstring = numberStr.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                if (f - Float.parseFloat(strSubstring) > 0.0f) {
                    length = (numberStr.length() - iIndexOf$default) - 1;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.v.gi.all6", "gdec6pla12", "java/lang/Exception", ProfileManager.VERSION);
            String str = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDecimalPlaces: Exception ");
            sb.append(e);
            ALog.i(str, StringBuilderCache.release(sb));
        }
        ALog.i(this.b, "getDecimalPlaces: numberStr " + numberStr + ", decimalPlaces " + length);
        return length;
    }

    public final void LJ(final C1131540fRV allowanceInfo) {
        String strLIZIZ;
        C1132940fTl c1132940fTlLIZLLL;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(allowanceInfo, "allowanceInfo");
        ALog.i(this.b, "playContainerInAnimation");
        if (this.c != null && (strLIZIZ = allowanceInfo.LIZIZ()) != null && strLIZIZ.length() != 0 && (c1132940fTlLIZLLL = allowanceInfo.LIZLLL()) != null && (strLIZJ = c1132940fTlLIZLLL.LIZJ()) != null && strLIZJ.length() != 0) {
            if (LIZJ()) {
                LIZIZ(allowanceInfo);
                return;
            }
            LIZIZ(allowanceInfo);
            ObjectAnimator objectAnimator = this.g;
            if (objectAnimator != null) {
                TimonTransmit.android_animation_Animator_addListener(objectAnimator, new Animator.AnimatorListener() { // from class: X.0fRU
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Float fValueOf;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C1132920fTj.LIZIZ(allowanceInfo.LIZLLL(), this.e);
                        String str = this.b;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("mAllowanceNumTv finish position  ");
                        TextView textView = this.e;
                        Float fValueOf2 = null;
                        if (textView != null) {
                            fValueOf = Float.valueOf(textView.getX());
                        } else {
                            fValueOf = null;
                        }
                        sb.append(fValueOf);
                        sb.append(' ');
                        TextView textView2 = this.e;
                        if (textView2 != null) {
                            fValueOf2 = Float.valueOf(textView2.getY());
                        }
                        sb.append(fValueOf2);
                        ALog.i(str, StringBuilderCache.release(sb));
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Float fValueOf;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C1132920fTj.LIZIZ(allowanceInfo.LIZLLL(), this.e);
                        String str = this.b;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("mAllowanceNumTv finish position  ");
                        TextView textView = this.e;
                        Float fValueOf2 = null;
                        if (textView != null) {
                            fValueOf = Float.valueOf(textView.getX());
                        } else {
                            fValueOf = null;
                        }
                        sb.append(fValueOf);
                        sb.append(' ');
                        TextView textView2 = this.e;
                        if (textView2 != null) {
                            fValueOf2 = Float.valueOf(textView2.getY());
                        }
                        sb.append(fValueOf2);
                        ALog.i(str, StringBuilderCache.release(sb));
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Float fValueOf;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        FrameLayout frameLayout = this.c;
                        if (frameLayout != null) {
                            frameLayout.setVisibility(0);
                        }
                        String str = this.b;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("mAllowanceNumTv position  ");
                        TextView textView = this.e;
                        Float fValueOf2 = null;
                        if (textView != null) {
                            fValueOf = Float.valueOf(textView.getX());
                        } else {
                            fValueOf = null;
                        }
                        sb.append(fValueOf);
                        sb.append(' ');
                        TextView textView2 = this.e;
                        if (textView2 != null) {
                            fValueOf2 = Float.valueOf(textView2.getY());
                        }
                        sb.append(fValueOf2);
                        ALog.i(str, StringBuilderCache.release(sb));
                    }
                });
            }
            ObjectAnimator objectAnimator2 = this.g;
            if (objectAnimator2 != null) {
                objectAnimator2.start();
                return;
            }
            return;
        }
        ALog.i(this.b, "playContainerInAnimation data not support");
    }

    @Override // X.InterfaceC1130010fP2
    public final void LJJIJL(InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        this.c = (FrameLayout) this.a.a(R.id.n_a_res_0x7f0a5f7e);
        this.d = (RemoteImageView) this.a.a(R.id.jyq);
        this.e = (TextView) this.a.a(R.id._1n2_res_0x7f0ab3f6);
        this.f = (TextView) this.a.a(R.id._1n3_res_0x7f0ab3f7);
        FrameLayout frameLayout = this.c;
        Intrinsics.checkNotNull(frameLayout);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(new C1138540fcn());
        this.g = objectAnimatorOfFloat;
    }
}
