package X;

import android.os.Trace;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e1f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class ViewTreeObserverOnPreDrawListenerC1077080e1f implements ViewTreeObserver.OnPreDrawListener {
    public final TextView a;
    public final List<String> b;
    public final int c;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        String strRelease;
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.getViewTreeObserver(), this);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.MiddleEllipsisPreDrawListener", "com_ss_android_ugc_aweme_utils_MiddleEllipsisPreDrawListener__onPreDraw$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        int i = this.c;
        if (i >= 0 && i < this.b.size() - 1) {
            List<String> list = this.b;
            int i2 = this.c;
            int width = this.a.getWidth();
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list.subList(0, i2), "", null, null, 0, null, null, 62, null);
            String str = list.get(i2);
            String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(list.subList(i2 + 1, list.size()), "", null, null, 0, null, null, 62, null);
            TextPaint paint = this.a.getPaint();
            if (paint == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strJoinToString$default);
                sb.append(str);
                sb.append(strJoinToString$default2);
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strJoinToString$default);
                sb2.append(str);
                sb2.append(strJoinToString$default2);
                if (LIZ(paint, StringBuilderCache.release(sb2)) <= width) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strJoinToString$default);
                    sb3.append(str);
                    sb3.append(strJoinToString$default2);
                    strRelease = StringBuilderCache.release(sb3);
                } else {
                    int length = str.length();
                    int i3 = 0;
                    while (i3 <= length) {
                        int i4 = (i3 + length) / 2;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strJoinToString$default);
                        sb4.append((Object) str.subSequence(0, i4));
                        sb4.append("...");
                        sb4.append(strJoinToString$default2);
                        if (LIZ(paint, StringBuilderCache.release(sb4)) <= width) {
                            i3 = i4 + 1;
                        } else {
                            length = i4 - 1;
                        }
                    }
                    if (i3 < 1) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(strJoinToString$default);
                        sb5.append(str);
                        sb5.append(strJoinToString$default2);
                        strRelease = StringBuilderCache.release(sb5);
                    } else if (i3 > str.length()) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(strJoinToString$default);
                        sb6.append(str);
                        sb6.append(strJoinToString$default2);
                        strRelease = StringBuilderCache.release(sb6);
                    } else {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append(strJoinToString$default);
                        sb7.append((Object) str.subSequence(0, i3 - 1));
                        sb7.append("...");
                        sb7.append(strJoinToString$default2);
                        strRelease = StringBuilderCache.release(sb7);
                    }
                }
            }
            if (!Intrinsics.areEqual(strRelease, this.a.getText())) {
                this.a.setText(strRelease);
                this.a.requestLayout();
                this.a.invalidate();
                String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1077080e1f.class.getName());
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("predraw false ");
                sb8.append(strCheckClassName);
                Trace.beginSection(StringBuilderCache.release(sb8));
                OnPreDrawLancet.cancelCount++;
                C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("predraw false ");
                sb9.append(strCheckClassName);
                ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb9));
                if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                    OnPreDrawLancet.cancelCount = 0;
                    int i5 = OnPreDrawLancet.reportCount;
                    OnPreDrawLancet.reportCount = i5 + 1;
                    if (i5 % ReportExperiment.MASK_REPORT == 0) {
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("OnPreDrawLancet ");
                        sb10.append(strCheckClassName);
                        Ensure.ensureNotReachHere(StringBuilderCache.release(sb10));
                        FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                    }
                }
                Trace.endSection();
                return false;
            }
        }
        OnPreDrawLancet.cancelCount = 0;
        return true;
    }

    public static int LIZ(TextPaint textPaint, String str) {
        double dCeil;
        Intrinsics.checkNotNullExpressionValue(StaticLayout.Builder.obtain(str, 0, str.length(), textPaint, UserPublishActiveness.INVALID_VALUE).setMaxLines(1).build(), "build(...)");
        try {
            dCeil = Math.ceil(r1.getLineWidth(0));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.MiddleEllipsisPreDrawListener", "measureDisplayedWidth", "java/lang/Exception", ProfileManager.VERSION);
            dCeil = Math.ceil(textPaint.measureText(str));
        }
        return (int) dCeil;
    }

    public ViewTreeObserverOnPreDrawListenerC1077080e1f(TextView textView, List<String> textList, int i) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(textList, "textList");
        this.a = textView;
        this.b = textList;
        this.c = i;
    }
}
