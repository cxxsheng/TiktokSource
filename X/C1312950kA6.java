package X;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenScrollMentionTextView;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.longdesc.base.TeenLongDescContext;
import com.ss.android.ugc.aweme.views.MentionTextView;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0kA6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1312950kA6 {
    public static final /* synthetic */ C1312950kA6 LIZ = new C1312950kA6();
    public static final List<InterfaceC1312940kA5> LIZIZ;
    public static final List<InterfaceC1312940kA5> LIZJ;
    public static final List<InterfaceC1312940kA5> LIZLLL;

    static {
        C1313110kAM c1313110kAM = C1313110kAM.LIZIZ;
        C1313080kAJ c1313080kAJ = C1313080kAJ.LIZIZ;
        LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1312940kA5[]{c1313110kAM, new InterfaceC1312940kA5() { // from class: X.0kAQ
            @Override // X.InterfaceC1312940kA5
            public final void LIZ(Fragment fragment, TeenLongDescContext context) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1312940kA5
            public final boolean LIZJ(Aweme aweme, TeenLongDescContext context) {
                boolean z;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(context, "context");
                List<TextExtraStruct> textExtra = aweme.getTextExtra();
                if (textExtra != null && !textExtra.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                return !z;
            }

            @Override // X.InterfaceC1312940kA5
            public final void LIZIZ(Aweme aweme, TeenLongDescContext context) {
                List<TextExtraStruct> textExtra;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(context, "context");
                TeenScrollMentionTextView teenScrollMentionTextView = context.LIZJ().LIZIZ;
                if (teenScrollMentionTextView != null && (textExtra = aweme.getTextExtra()) != null && !textExtra.isEmpty()) {
                    context.LIZLLL(MentionTextView.LJJII(context.LIZIZ().LIZLLL, textExtra, new C861070XjS(true), teenScrollMentionTextView.getCustomSpanBuilder()));
                }
            }
        }, c1313080kAJ});
        C1313120kAN c1313120kAN = C1313120kAN.LIZIZ;
        LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1312940kA5[]{c1313120kAN, new InterfaceC1312940kA5() { // from class: X.0kAO
            @Override // X.InterfaceC1312940kA5
            public final void LIZ(Fragment fragment, TeenLongDescContext context) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1312940kA5
            public final boolean LIZJ(Aweme aweme, TeenLongDescContext context) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(context, "context");
                return true;
            }

            @Override // X.InterfaceC1312940kA5
            public final void LIZIZ(Aweme aweme, TeenLongDescContext context) {
                Layout layout;
                CharSequence charSequenceLIZIZ;
                CharSequence charSequence;
                int lineCount;
                int i;
                boolean z;
                float lineWidth;
                Layout layout2;
                int lineCount2;
                int iLIZIZ;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(context, "context");
                TeenScrollMentionTextView teenScrollMentionTextView = context.LIZJ().LIZIZ;
                if (teenScrollMentionTextView == null || (layout = teenScrollMentionTextView.getLayout()) == null || (charSequenceLIZIZ = context.LIZIZ().LJFF) == null || (charSequence = context.LIZIZ().LJ) == null || (i = context.LIZIZ().LJIIL) > (lineCount = layout.getLineCount())) {
                    return;
                }
                if (i == lineCount) {
                    z = true;
                } else {
                    z = false;
                }
                int iIntValue = ((Number) context.LJFF.getValue()).intValue();
                int i2 = context.LIZIZ().LJI;
                if (z) {
                    lineWidth = layout.getWidth();
                } else {
                    lineWidth = layout.getLineWidth(i);
                }
                float width = layout.getWidth() - lineWidth;
                SpannableStringBuilder spannableStringBuilderLIZ = C1313160kAR.LIZ(charSequenceLIZIZ);
                float f = iIntValue;
                if (width < f) {
                    TeenScrollMentionTextView teenScrollMentionTextView2 = context.LIZJ().LIZIZ;
                    if (teenScrollMentionTextView2 != null && (layout2 = teenScrollMentionTextView2.getLayout()) != null && (lineCount2 = layout2.getLineCount()) != 0 && lineCount2 >= lineCount) {
                        int i3 = lineCount - 1;
                        int lineEnd = layout2.getLineEnd(i3);
                        int lineStart = lineEnd - layout2.getLineStart(i3);
                        if (f > width) {
                            iLIZIZ = C1313140kAP.LIZIZ(teenScrollMentionTextView2, charSequence, lineEnd, lineStart, MathKt__MathJVMKt.roundToInt(((Number) context.LJFF.getValue()).intValue() - width));
                        } else {
                            iLIZIZ = 0;
                        }
                        int i4 = lineEnd - iLIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("preciselyTransform: newEndInx: ");
                        sb.append(i4);
                        CrashlyticsWrapper.log(4, "TeenFeedDescPresenter", StringBuilderCache.release(sb));
                        charSequenceLIZIZ = C1313160kAR.LIZIZ(charSequenceLIZIZ, 0, i4);
                    }
                    spannableStringBuilderLIZ = C1313160kAR.LIZ(charSequenceLIZIZ);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preciselyTransform: oldEndInx: ");
                sb2.append(i2);
                CrashlyticsWrapper.log(4, "TeenFeedDescPresenter", StringBuilderCache.release(sb2));
                context.LIZIZ().LJFF = spannableStringBuilderLIZ;
                context.LIZLLL(C1313160kAR.LIZ(spannableStringBuilderLIZ).append((CharSequence) "..."));
            }
        }});
        LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1312940kA5[]{c1313110kAM, c1313120kAN, c1313080kAJ});
    }
}
