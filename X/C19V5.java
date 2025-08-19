package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.os.Trace;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.chapter.ChapterAbstractViewHolder;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19V5, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19V5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ ChapterAbstractViewHolder a;
    public final /* synthetic */ C19UV b;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        int lineEnd;
        String strSubstring;
        int i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.f.getViewTreeObserver(), this);
        int lineCount = this.a.f.getLayout().getLineCount();
        if (lineCount > 0) {
            ChapterAbstractViewHolder chapterAbstractViewHolder = this.a;
            if (lineCount >= chapterAbstractViewHolder.e) {
                int i2 = lineCount - 1;
                int ellipsisCount = chapterAbstractViewHolder.f.getLayout().getEllipsisCount(i2);
                ChapterAbstractViewHolder chapterAbstractViewHolder2 = this.a;
                int i3 = chapterAbstractViewHolder2.e;
                if (lineCount == i3 && ellipsisCount > 0) {
                    lineEnd = (chapterAbstractViewHolder2.f.getLayout().getLineEnd(i2) - ellipsisCount) - 2;
                } else if (lineCount > i3) {
                    lineEnd = chapterAbstractViewHolder2.f.getLayout().getLineEnd(this.a.e - 1) - 5;
                }
                if (lineEnd > 0) {
                    ChapterAbstractViewHolder chapterAbstractViewHolder3 = this.a;
                    C19UV c19uv = this.b;
                    chapterAbstractViewHolder3.getClass();
                    String str = c19uv.LIZJ;
                    if (str != null) {
                        strSubstring = str.substring(0, lineEnd);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    } else {
                        strSubstring = null;
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strSubstring);
                    spannableStringBuilder.append((CharSequence) "... 展开");
                    Context context = chapterAbstractViewHolder3.itemView.getContext();
                    if (chapterAbstractViewHolder3.j2()) {
                        i = R.color.__res_0x7f060757;
                    } else {
                        i = R.color.__res_0x7f060198;
                    }
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i)), spannableStringBuilder.length() - 2, spannableStringBuilder.length(), 33);
                    chapterAbstractViewHolder3.f.setText(spannableStringBuilder);
                    View itemView = chapterAbstractViewHolder3.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS16S0200000_2(itemView, chapterAbstractViewHolder3.g, 503));
                    String strCheckClassName = OnPreDrawLancet.checkClassName(C19V5.class.getName());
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
                    return false;
                }
            }
        }
        OnPreDrawLancet.cancelCount = 0;
        return true;
    }

    public C19V5(ChapterAbstractViewHolder chapterAbstractViewHolder, C19UV c19uv) {
        this.a = chapterAbstractViewHolder;
        this.b = c19uv;
    }
}
