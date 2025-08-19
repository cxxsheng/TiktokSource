package X;

import android.content.Context;
import android.content.res.Configuration;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.larus.business.markdown.api.model.BlockQuoteConfig;
import com.larus.business.markdown.api.model.CodeBlockConfig;
import com.larus.business.markdown.api.model.CustomMarkDownInfo;
import com.larus.business.markdown.api.model.ListConfig;
import com.larus.business.markdown.api.model.TableConfig;
import com.larus.business.markdown.api.model.ThematicBreakConfig;
import com.larus.business.markdown.api.model.TitleStyle;
import com.larus.business.markdown.api.view.text.IMarkdownTextView;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid.InnerScrollView;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid.MermaidCodeMarkdownView;
import com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiFoldAndPadUtils;
import com.vivo.push.BuildConfig;
import defpackage.v2;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.core.spans.ListMarginInfo;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.commonmark.node.FencedCodeBlock;
import org.commonmark.node.Node;

/* renamed from: X.1Esy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2299571Esy extends FrameLayout implements C1IXW {
    public final IMarkdownTextView a;
    public final Map<String, Object> b;
    public final C1IMN c;
    public boolean d;
    public MermaidCodeMarkdownView e;
    public final Lazy f;

    @Override // X.C1IXW
    public final void LIZIZ() {
    }

    @Override // X.C1IXW
    public View getCustomView() {
        return this;
    }

    public final C1IMN getMarkdownConfig() {
        return this.c;
    }

    public final IMarkdownTextView getMarkdownTextview() {
        return this.a;
    }

    public final Map<String, Object> getPayload() {
        return this.b;
    }

    @Override // X.C1IXW
    public IMarkdownTextView getTextView() {
        return this.a;
    }

    @Override // X.C1IXW
    public boolean getEnableClick() {
        if (this.e != null) {
            return false;
        }
        return true;
    }

    @Override // X.C1IXW
    public boolean getEnableLongClick() {
        if (this.e != null) {
            return false;
        }
        return true;
    }

    @Override // X.C1IXW
    public CustomMarkDownInfo getCustomMarkDownInfo() {
        C1IMN c1imn;
        InterfaceC2299881EtT interfaceC2299881EtTLIZ;
        CustomMarkDownInfo customMarkDownInfoLIZ;
        boolean enableSyntaxHighlight;
        boolean enableCodeTitle;
        boolean enableBlockBackground;
        Integer blockBackgroundColor;
        Integer backgroundColor;
        MermaidCodeMarkdownView mermaidCodeMarkdownView = this.e;
        Integer codeTextColor = null;
        if (mermaidCodeMarkdownView == null || (c1imn = mermaidCodeMarkdownView.LJ) == null || (interfaceC2299881EtTLIZ = c1imn.LIZ()) == null || (customMarkDownInfoLIZ = interfaceC2299881EtTLIZ.LIZ(mermaidCodeMarkdownView.LIZ)) == null) {
            return null;
        }
        Float f = customMarkDownInfoLIZ.LJIILIIL;
        BlockQuoteConfig blockQuoteConfig = customMarkDownInfoLIZ.LJIJJ;
        TableConfig tableConfig = customMarkDownInfoLIZ.LJJ;
        ListMarginInfo listMarginInfo = customMarkDownInfoLIZ.LJJI;
        ListConfig listConfig = customMarkDownInfoLIZ.LJJII;
        CodeBlockConfig codeBlockConfig = customMarkDownInfoLIZ.LJIL;
        if (codeBlockConfig != null) {
            enableSyntaxHighlight = codeBlockConfig.getEnableSyntaxHighlight();
        } else {
            enableSyntaxHighlight = false;
        }
        CodeBlockConfig codeBlockConfig2 = customMarkDownInfoLIZ.LJIL;
        if (codeBlockConfig2 != null) {
            enableCodeTitle = codeBlockConfig2.getEnableCodeTitle();
        } else {
            enableCodeTitle = false;
        }
        CodeBlockConfig codeBlockConfig3 = customMarkDownInfoLIZ.LJIL;
        if (codeBlockConfig3 != null) {
            enableBlockBackground = codeBlockConfig3.getEnableBlockBackground();
        } else {
            enableBlockBackground = false;
        }
        CodeBlockConfig codeBlockConfig4 = customMarkDownInfoLIZ.LJIL;
        if (codeBlockConfig4 != null) {
            blockBackgroundColor = codeBlockConfig4.getBlockBackgroundColor();
        } else {
            blockBackgroundColor = null;
        }
        CodeBlockConfig codeBlockConfig5 = customMarkDownInfoLIZ.LJIL;
        if (codeBlockConfig5 != null) {
            backgroundColor = codeBlockConfig5.getBackgroundColor();
        } else {
            backgroundColor = null;
        }
        CodeBlockConfig codeBlockConfig6 = customMarkDownInfoLIZ.LJIL;
        if (codeBlockConfig6 != null) {
            codeTextColor = codeBlockConfig6.getCodeTextColor();
        }
        CodeBlockConfig codeBlockConfig7 = new CodeBlockConfig(0, null, 0, true, "", true, TitleStyle.NORMAL, enableCodeTitle, backgroundColor, blockBackgroundColor, codeTextColor, null, false, false, null, enableBlockBackground, null, null, 0, enableSyntaxHighlight);
        ThematicBreakConfig thematicBreakConfig = customMarkDownInfoLIZ.LJIJJLI;
        Integer num = customMarkDownInfoLIZ.LJI;
        List<AbstractC2327651FxA> list = customMarkDownInfoLIZ.LIZJ;
        List<AbstractMarkwonPlugin> list2 = customMarkDownInfoLIZ.LJJIFFI;
        Integer num2 = customMarkDownInfoLIZ.LJIJ;
        Function1<Node, Integer> function1 = customMarkDownInfoLIZ.LJIJI;
        Boolean bool = Boolean.TRUE;
        return new CustomMarkDownInfo(0, null, list, null, false, false, num, 0.0f, 0, 0, 0, null, 0.0f, f, 0, 0, null, null, num2, function1, blockQuoteConfig, thematicBreakConfig, codeBlockConfig7, tableConfig, listMarginInfo, list2, listConfig, null, null, null, bool, bool, 939777979, null);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.mar4.cus12.code.CodeMarkdownView", "com_ss_android_ugc_aweme_search_ai_commonbiz_markdown_customview_code_CodeMarkdownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        MermaidCodeMarkdownView mermaidCodeMarkdownView = this.e;
        if (mermaidCodeMarkdownView != null && SearchAiFoldAndPadUtils.LIZIZ()) {
            InnerScrollView innerScrollView = mermaidCodeMarkdownView.LJFF;
            if (innerScrollView != null) {
                ViewGroup.LayoutParams layoutParams = innerScrollView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = mermaidCodeMarkdownView.LIZ();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(innerScrollView, layoutParams);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            SmartImageView smartImageView = mermaidCodeMarkdownView.LJII;
            if (smartImageView != null) {
                ViewGroup.LayoutParams layoutParams2 = smartImageView.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = mermaidCodeMarkdownView.LIZ();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams2);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
    }

    @Override // X.C1IXW
    public final void LIZ(Context context, Node currentNode) {
        String str;
        FencedCodeBlock fencedCodeBlock;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentNode, "currentNode");
        if (this.e != null) {
            return;
        }
        MermaidCodeMarkdownView mermaidCodeMarkdownView = null;
        if ((currentNode instanceof FencedCodeBlock) && (fencedCodeBlock = (FencedCodeBlock) currentNode) != null) {
            str = fencedCodeBlock.LJI;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "mermaid") && ((Boolean) this.f.getValue()).booleanValue()) {
            mermaidCodeMarkdownView = new MermaidCodeMarkdownView(context, this, this.a, this.b, this.c);
        }
        this.e = mermaidCodeMarkdownView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2299571Esy(Context context, IMarkdownTextView markdownTextview, Map map, C1IMM markdownConfig) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(markdownTextview, "markdownTextview");
        Intrinsics.checkNotNullParameter(markdownConfig, "markdownConfig");
        this.a = markdownTextview;
        this.b = map;
        this.c = markdownConfig;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, BuildConfig.VERSION_CODE));
        addView(markdownTextview.asTextView(), new FrameLayout.LayoutParams(-1, -2));
    }
}
