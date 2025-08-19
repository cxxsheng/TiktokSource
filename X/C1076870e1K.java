package X;

import android.os.Trace;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e1K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1076870e1K extends AppCompatTextView {
    public final Integer a;
    public final float b;
    public final Integer c;
    public final float d;
    public String e;
    public final int[] f;
    public final String g;
    public final boolean h;
    public int i;
    public int j;

    public final String getType() {
        return this.g;
    }

    @Override // android.widget.TextView, android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        LJIJJ(false);
        boolean zOnPreDraw = super.onPreDraw();
        if (!zOnPreDraw) {
            String strCheckClassName = OnPreDrawLancet.checkClassName(C1076870e1K.class.getName());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("predraw false ");
            sb.append(strCheckClassName);
            Trace.beginSection(StringBuilderCache.release(sb));
            OnPreDrawLancet.cancelCount++;
            C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("predraw false ");
            sb2.append(strCheckClassName);
            ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
            if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                OnPreDrawLancet.cancelCount = 0;
                int i = OnPreDrawLancet.reportCount;
                OnPreDrawLancet.reportCount = i + 1;
                if (i % ReportExperiment.MASK_REPORT == 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("OnPreDrawLancet ");
                    sb3.append(strCheckClassName);
                    Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                    FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                }
            }
            Trace.endSection();
            return zOnPreDraw;
        }
        OnPreDrawLancet.cancelCount = 0;
        return zOnPreDraw;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com4.v.CommentRelatedView", "com_ss_android_ugc_aweme_search_comment_view_CommentRelatedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIJJ(boolean z) {
        int i;
        int iDip2Px;
        int iDip2Px2;
        if (Intrinsics.areEqual(this.g, MiPushMessage.KEY_CONTENT) && (i = this.j) > 0) {
            if (i != this.i || z) {
                setMaxLines(1);
                setSingleLine();
                int iDip2Px3 = (int) ((this.j - UIUtils.dip2Px(getContext(), this.f[0])) - UIUtils.dip2Px(getContext(), this.f[2]));
                if (iDip2Px3 != getMaxWidth() || z) {
                    setMaxWidth(iDip2Px3);
                    String str = this.e;
                    if (str != null) {
                        if (this.a != null) {
                            iDip2Px = (int) UIUtils.dip2Px(getContext(), this.b);
                        } else {
                            iDip2Px = 0;
                        }
                        if (this.c != null) {
                            iDip2Px2 = (int) UIUtils.dip2Px(getContext(), this.d);
                        } else {
                            iDip2Px2 = 0;
                        }
                        float f = iDip2Px + iDip2Px2;
                        if (getPaint().measureText(str) + f > getMaxWidth()) {
                            float fMeasureText = getPaint().measureText("…");
                            int length = str.length();
                            String str2 = str;
                            int i2 = 0;
                            while (i2 < length) {
                                String strSubstring = str.substring(0, i2);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                if (getPaint().measureText(strSubstring) + f + fMeasureText > getMaxWidth()) {
                                    break;
                                }
                                i2++;
                                str2 = strSubstring;
                            }
                            setText(getContext().getString(R.string.__res_0x7f1178a3, str2));
                        } else {
                            setText(str);
                        }
                    }
                }
                this.i = this.j;
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.j = View.MeasureSpec.getSize(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1076870e1K(android.content.Context r22, X.C1076850e1I r23) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1076870e1K.<init>(android.content.Context, X.0e1I):void");
    }
}
