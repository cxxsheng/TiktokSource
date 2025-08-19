package X;

import android.os.Build;
import android.os.Trace;
import android.text.Layout;
import android.text.TextUtils;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e1h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1077100e1h {
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0e1g, android.view.ViewTreeObserver$OnPreDrawListener] */
    public static ViewTreeObserverOnPreDrawListenerC1077090e1g LIZ(final TextView textView, final String str, String str2, int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            str = null;
        }
        if ((i3 & 4) != 0) {
            str2 = null;
        }
        boolean z = false;
        if ((i3 & 8) != 0) {
            i = 0;
        }
        if ((i3 & 16) != 0) {
            i2 = 0;
        }
        if ((i3 & 32) != 0) {
            z = true;
        }
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (str == null) {
            return null;
        }
        if (StringExtKt.isNotNullOrEmpty(str2)) {
            textView.setText(str2);
        }
        if (z) {
            textView.setMaxLines(1);
        }
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (Build.VERSION.SDK_INT >= 26 && i2 > 0 && i > i2) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i2, i, 1, 2);
        }
        ?? r3 = new ViewTreeObserver.OnPreDrawListener(textView, str) { // from class: X.0e1g
            public final TextView a;
            public final String b;

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                boolean z2;
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.getViewTreeObserver(), this);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.rep79", "com_ss_android_ugc_aweme_utils_ReplaceTextPreDrawListener__onPreDraw$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                int iMax = Math.max(this.a.getLineCount() - 1, 0);
                Layout layout = this.a.getLayout();
                if (layout != null && layout.getEllipsisCount(iMax) > 0) {
                    z2 = true;
                    this.a.setText(this.b);
                    if (Build.VERSION.SDK_INT >= 26) {
                        this.a.setAutoSizeTextTypeWithDefaults(0);
                    } else {
                        TextViewCompat.setAutoSizeTextTypeWithDefaults(this.a, 0);
                    }
                } else {
                    z2 = false;
                }
                boolean z3 = !z2;
                if (!z3) {
                    String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1077090e1g.class.getName());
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
                        int i4 = OnPreDrawLancet.reportCount;
                        OnPreDrawLancet.reportCount = i4 + 1;
                        if (i4 % ReportExperiment.MASK_REPORT == 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("OnPreDrawLancet ");
                            sb3.append(strCheckClassName);
                            Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                            FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                        }
                    }
                    Trace.endSection();
                    return z3;
                }
                OnPreDrawLancet.cancelCount = 0;
                return z3;
            }

            {
                Intrinsics.checkNotNullParameter(textView, "textView");
                Intrinsics.checkNotNullParameter(str, "defaultText");
                this.a = textView;
                this.b = str;
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(textView.getViewTreeObserver(), r3);
        return r3;
    }
}
