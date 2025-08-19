package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.larus.business.markdown.api.model.IMarkwonStruct;
import com.larus.business.markdown.api.model.MarkdownContent;
import com.larus.business.markdown.api.view.text.IMarkdownTextView;
import com.larus.business.markdown.impl.markwon.MarkwonContent;
import com.ss.android.ugc.aweme.im.sdk.widget.RichTextSpanInterceptNoTextView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import defpackage.v2;
import io.noties.markwon.Markwon;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1CRP, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CRP extends RichTextSpanInterceptNoTextView implements IMarkdownTextView {
    public MarkwonContent h;
    public int i;

    @Override // com.larus.business.markdown.api.view.text.IMarkdownTextView
    public final TextView asTextView() {
        return this;
    }

    @Override // com.larus.business.markdown.api.view.text.IMarkdownTextView
    public int getSelectedColor() {
        return 1719254015;
    }

    @Override // com.larus.business.markdown.api.view.text.IMarkdownTextView
    public final boolean isSelected(int i, int i2) {
        return false;
    }

    @Override // com.larus.business.markdown.api.view.text.IMarkdownTextView
    public MarkdownContent getMarkdownContent() {
        return this.h;
    }

    @Override // com.larus.business.markdown.api.view.text.IMarkdownTextView
    public int getMarkdownWidth() {
        return this.i;
    }

    @Override // com.larus.business.markdown.api.view.text.IMarkdownTextView
    public void setMarkdownWidth(int i) {
        this.i = i;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.widget.RichTextSpanInterceptNoTextView, com.ss.android.ugc.aweme.im.sdk.widget.SpanInterceptNoTextView, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ai.mar4.MarkdownRichTextSpanInterceptNoTextView", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_ai_markdown_MarkdownRichTextSpanInterceptNoTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.larus.business.markdown.api.view.text.IMarkdownTextView
    public void setMarkdown(MarkdownContent markdownContent) {
        SpannableStringBuilder markdown;
        IMarkwonStruct markwonStruct;
        Markwon markwon;
        MarkwonContent markwonContent = null;
        if (markdownContent != null && !(markdownContent instanceof MarkwonContent)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unsupport markdown: ");
            sb.append(markdownContent);
            IMLog.e("GeneralMarkdownTextView", StringBuilderCache.release(sb));
        } else if (markdownContent instanceof MarkwonContent) {
            markwonContent = (MarkwonContent) markdownContent;
        }
        this.h = markwonContent;
        if (markwonContent != null && (markdown = markwonContent.getMarkdown()) != null && (markwonStruct = markwonContent.getMarkwonStruct()) != null && (markwon = markwonStruct.getMarkwon()) != null) {
            markwon.setParsedMarkdown(this, markdown);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1CRP(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
