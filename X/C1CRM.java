package X;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Trace;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.larus.business.markdown.api.depend.IMarkdownLogger;
import com.larus.business.markdown.api.depend.IMarkdownLoggerKt;
import com.larus.business.markdown.api.model.IMarkwonStruct;
import com.larus.business.markdown.api.model.MarkdownContent;
import com.larus.business.markdown.impl.markwon.MarkwonContent;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import defpackage.v2;
import io.noties.markwon.Markwon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1CRM, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CRM extends AppCompatTextView implements InterfaceC1207930hQi, InterfaceC2220591Bos {
    public final List<C1CRN> a;
    public C1CRO b;
    public InterfaceC2220581Bor c;
    public int d;
    public MarkwonContent e;

    @Override // com.larus.business.markdown.api.view.text.IMarkdownTextView
    public MarkdownContent getMarkdownContent() {
        return this.e;
    }

    @Override // com.larus.business.markdown.api.view.text.IMarkdownTextView
    public int getMarkdownWidth() {
        return this.d;
    }

    @Override // com.larus.business.markdown.api.view.text.IMarkdownTextView
    public final TextView asTextView() {
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type android.widget.TextView");
        return this;
    }

    @Override // X.InterfaceC1207930hQi
    public InterfaceC1207880hQd getTextSelector() {
        C1CRO c1cro = this.b;
        if (c1cro != null) {
            return c1cro.getTextSelector();
        }
        return null;
    }

    @Override // com.larus.business.markdown.api.view.text.IMarkdownTextView
    public int getSelectedColor() {
        Integer selectedColor;
        C1CRO c1cro = this.b;
        if (c1cro != null && (selectedColor = c1cro.getSelectedColor()) != null) {
            return selectedColor.intValue();
        }
        return 1719254015;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Iterator<C1CRN> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onAttachedToWindow();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Iterator<C1CRN> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJLJJL();
        }
    }

    @Override // android.widget.TextView, android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean zOnPreDraw = super.onPreDraw();
        if (!zOnPreDraw) {
            String strCheckClassName = OnPreDrawLancet.checkClassName(C1CRM.class.getName());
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

    @Override // X.InterfaceC2220591Bos
    public void setLinkClickObserver(InterfaceC2220581Bor interfaceC2220581Bor) {
        this.c = interfaceC2220581Bor;
    }

    @Override // com.larus.business.markdown.api.view.text.IMarkdownTextView
    public void setMarkdownWidth(int i) {
        this.d = i;
    }

    public final void LJIJJ(C1CRN component) {
        Intrinsics.checkNotNullParameter(component, "component");
        ((ArrayList) this.a).add(component);
        if (component instanceof C1CRO) {
            this.b = (C1CRO) component;
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.mar4.com.tex71.CustomMarkdownTextView", "com_ss_android_ugc_aweme_search_ai_commonbiz_markdown_common_textview_CustomMarkdownTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        for (C1CRN c1crn : this.a) {
            CharSequence text = getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            c1crn.LIZ(this, text, canvas, getLayout());
        }
        super.onDraw(canvas);
        for (C1CRN c1crn2 : this.a) {
            CharSequence text2 = getText();
            Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
            c1crn2.LIZIZ(this, text2, canvas, getLayout());
        }
    }

    @Override // com.larus.business.markdown.api.view.text.IMarkdownTextView
    public void setMarkdown(MarkdownContent markdownContent) {
        SpannableStringBuilder markdown;
        Markwon markwon;
        MarkwonContent markwonContent = null;
        if (markdownContent != null && !(markdownContent instanceof MarkwonContent)) {
            IMarkdownLogger markdownLoggerDelegate = IMarkdownLoggerKt.getMarkdownLoggerDelegate();
            if (markdownLoggerDelegate != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unsupport markdown: ");
                sb.append(markdownContent);
                markdownLoggerDelegate.e("mark_down", StringBuilderCache.release(sb));
            }
        } else if (markdownContent instanceof MarkwonContent) {
            markwonContent = (MarkwonContent) markdownContent;
        }
        this.e = markwonContent;
        if (markwonContent != null && (markdown = markwonContent.getMarkdown()) != null) {
            Iterator<C1CRN> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().LIZJ(this, markdown);
            }
            IMarkwonStruct markwonStruct = markwonContent.getMarkwonStruct();
            if (markwonStruct != null && (markwon = markwonStruct.getMarkwon()) != null) {
                markwon.setParsedMarkdown(this, markdown);
            }
        }
    }

    @Override // X.InterfaceC2220581Bor
    public final void LJIILLIIL(String url, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(url, "url");
        InterfaceC2220581Bor interfaceC2220581Bor = this.c;
        if (interfaceC2220581Bor != null) {
            interfaceC2220581Bor.LJIILLIIL(url, jSONObject);
        }
    }

    @Override // com.larus.business.markdown.api.view.text.IMarkdownTextView
    public final boolean isSelected(int i, int i2) {
        C1CRO c1cro;
        C1ESU textSelector;
        Pair<Integer, Integer> selectedPosition;
        if (i >= 0 && i2 >= i && (c1cro = this.b) != null && (textSelector = c1cro.getTextSelector()) != null && (selectedPosition = textSelector.getSelectedPosition()) != null && i >= selectedPosition.getFirst().intValue() && i2 <= selectedPosition.getSecond().intValue()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1CRM(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
    }
}
