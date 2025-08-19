package X;

import Y.ACListenerS16S0200000_2;
import Y.ATListenerS81S0400000_3;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.larus.business.markdown.api.MarkdownService;
import com.larus.business.markdown.api.model.CitationSpanClickListener;
import com.larus.business.markdown.api.model.CustomMarkDownInfo;
import com.larus.business.markdown.api.model.ICustomCitationSpan;
import com.larus.business.markdown.api.model.IMarkwonStruct;
import com.larus.business.markdown.api.model.MarkDownLinkInfo;
import com.larus.business.markdown.api.model.MarkdownContent;
import com.larus.business.markdown.api.view.text.IMarkdownTextView;
import com.larus.business.markdown.api.widget.IMarkdownWidgetCallback;
import com.larus.business.markdown.api.widget.IMarkdownWidgetHandler;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.ai.basecore.component.LoadingIndicatorSpan;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.commonmark.node.Node;

/* renamed from: X.1IXP, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IXP implements IMarkdownWidgetHandler {
    public static final /* synthetic */ int LJIIJ = 0;
    public final MarkdownService LIZ;
    public final CustomMarkDownInfo LIZIZ;
    public final Function4<Context, Node, Node, Boolean, IMarkdownTextView> LIZJ;
    public final Object LIZLLL;
    public final Function1<IMarkdownTextView, Unit> LJ;
    public final Function5<IMarkdownTextView, Float, Float, Float, Float, Unit> LJFF;
    public final Function2<IMarkdownTextView, Boolean, Unit> LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final Map<String, Object> LJIIIZ;

    @Override // com.larus.business.markdown.api.widget.IMarkdownWidgetHandler
    public final boolean canHandle(Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        return true;
    }

    @Override // com.larus.business.markdown.api.widget.IMarkdownWidgetHandler
    public final int priority() {
        return 1;
    }

    public final void LIZ(IMarkdownTextView iMarkdownTextView, MarkdownContent markdownContent) {
        if (iMarkdownTextView.asTextView() != null && markdownContent != null) {
            markdownContent.findAllSoftLinkSpans(new View.OnClickListener() { // from class: X.0QTn
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC675160QTn.class.getName());
                        LIZ(this, view);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static void LIZ(ViewOnClickListenerC675160QTn viewOnClickListenerC675160QTn, View view) {
                    Integer numValueOf;
                    Integer numValueOf2;
                    IMarkdownTextView iMarkdownTextView2;
                    MarkdownContent markdownContent2;
                    List<MarkDownLinkInfo> linkSpanInfo;
                    TextView textView;
                    TextView textView2;
                    viewOnClickListenerC675160QTn.getClass();
                    boolean z = view instanceof TextView;
                    String simpleName = null;
                    if (z && (textView2 = (TextView) view) != null) {
                        numValueOf = Integer.valueOf(textView2.getSelectionStart());
                    } else {
                        numValueOf = null;
                    }
                    if (z && (textView = (TextView) view) != null) {
                        numValueOf2 = Integer.valueOf(textView.getSelectionEnd());
                    } else {
                        numValueOf2 = null;
                    }
                    if ((view instanceof IMarkdownTextView) && (iMarkdownTextView2 = (IMarkdownTextView) view) != null && (markdownContent2 = iMarkdownTextView2.getMarkdownContent()) != null && (linkSpanInfo = markdownContent2.getLinkSpanInfo()) != null) {
                        int i = 0;
                        for (Object obj : linkSpanInfo) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            MarkDownLinkInfo markDownLinkInfo = (MarkDownLinkInfo) obj;
                            if (Intrinsics.areEqual(numValueOf, markDownLinkInfo.getStartIndex())) {
                                Intrinsics.areEqual(numValueOf2, markDownLinkInfo.getEndIndex());
                            }
                            i = i2;
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC675160QTn.toString());
                            sb.append(',');
                            if (view != 0) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.mar4.com.widgethandlers.MarkdownTextViewWidgetHandler$setMarkdownClickSpanListener$1$1", "com_ss_android_ugc_aweme_search_ai_commonbiz_markdown_common_widgethandlers_MarkdownTextViewWidgetHandler$setMarkdownClickSpanListener$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            markdownContent.setCustomCitationSpansListener(iMarkdownTextView.asTextView(), new CitationSpanClickListener() { // from class: X.1Er4
                @Override // com.larus.business.markdown.api.model.CitationSpanClickListener
                public final void onClick(ICustomCitationSpan span) {
                    Intrinsics.checkNotNullParameter(span, "span");
                }
            });
        }
    }

    @Override // com.larus.business.markdown.api.widget.IMarkdownWidgetHandler
    public final IMarkdownWidgetCallback generateMarkdownWidget(final Context context, final int i, final Node node, final Node node2, final Boolean bool, final IMarkwonStruct iMarkwonStruct) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node2, "node");
        return new IMarkdownWidgetCallback() { // from class: X.1IXT
            @Override // com.larus.business.markdown.api.widget.IMarkdownWidgetCallback
            public final void handle(ViewGroup parent) {
                MarkdownContent markdownContentCreateMarkdownContentFromNode;
                Object obj;
                Intrinsics.checkNotNullParameter(parent, "parent");
                final IMarkdownTextView iMarkdownTextViewInvoke = this.LIZ.LIZJ.invoke(context, node2, node, bool);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(iMarkdownTextViewInvoke.asTextView(), new LinearLayout.LayoutParams(-1, -2));
                C1IXP c1ixp = this.LIZ;
                MarkdownService markdownService = c1ixp.LIZ;
                if (markdownService != null) {
                    markdownContentCreateMarkdownContentFromNode = markdownService.createMarkdownContentFromNode(context, i, node2, c1ixp.LJII, c1ixp.LIZIZ, iMarkdownTextViewInvoke.asTextView().getText(), this.LIZ.LJIIIZ, iMarkwonStruct, null);
                    if (markdownContentCreateMarkdownContentFromNode != null) {
                        Boolean bool2 = bool;
                        C1IXP c1ixp2 = this.LIZ;
                        SpannableStringBuilder markdown = markdownContentCreateMarkdownContentFromNode.getMarkdown();
                        Boolean bool3 = Boolean.TRUE;
                        if (Intrinsics.areEqual(bool2, bool3) && c1ixp2.LJIIIIZZ) {
                            markdown.append((CharSequence) "...");
                        } else if (Intrinsics.areEqual(bool2, bool3) && !c1ixp2.LJII && (obj = c1ixp2.LIZLLL) != null) {
                            markdown.append("⚫", obj, 17);
                        }
                    }
                } else {
                    markdownContentCreateMarkdownContentFromNode = null;
                }
                this.LIZ.LIZ(iMarkdownTextViewInvoke, markdownContentCreateMarkdownContentFromNode);
                iMarkdownTextViewInvoke.setMarkdown(markdownContentCreateMarkdownContentFromNode);
                Function2<IMarkdownTextView, Boolean, Unit> function2 = this.LIZ.LJI;
                if (function2 != null) {
                    function2.invoke(iMarkdownTextViewInvoke, Boolean.FALSE);
                }
                final C1IXP c1ixp3 = this.LIZ;
                c1ixp3.getClass();
                final Ref.FloatRef floatRef = new Ref.FloatRef();
                final Ref.FloatRef floatRef2 = new Ref.FloatRef();
                final Ref.FloatRef floatRef3 = new Ref.FloatRef();
                final Ref.FloatRef floatRef4 = new Ref.FloatRef();
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(iMarkdownTextViewInvoke.asTextView(), new ATListenerS81S0400000_3(floatRef, floatRef2, floatRef3, floatRef4, 1));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(iMarkdownTextViewInvoke.asTextView(), new ACListenerS16S0200000_2(c1ixp3, iMarkdownTextViewInvoke, 1241));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(iMarkdownTextViewInvoke.asTextView(), new View.OnLongClickListener() { // from class: X.053W
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view);
                        }
                        OperateMonitor.onLongClick(view, C053W.class.getName());
                        return LIZ(this, view);
                    }

                    public static boolean LIZ(C053W c053w, View view) {
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(c053w.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.mar4.com.widgethandlers.MarkdownTextViewWidgetHandler$setWidgetClickListener$3", "com_ss_android_ugc_aweme_search_ai_commonbiz_markdown_common_widgethandlers_MarkdownTextViewWidgetHandler$setWidgetClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        Function5<IMarkdownTextView, Float, Float, Float, Float, Unit> function5 = c1ixp3.LJFF;
                        if (function5 != null) {
                            function5.invoke(iMarkdownTextViewInvoke, Float.valueOf(floatRef.element), Float.valueOf(floatRef2.element), Float.valueOf(floatRef3.element), Float.valueOf(floatRef4.element));
                        }
                        if (Boolean.TRUE != null) {
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
                parent.addView(frameLayout);
            }

            @Override // com.larus.business.markdown.api.widget.IMarkdownWidgetCallback
            public final void updateHandle(int i2, ViewGroup viewGroup) {
                IMarkdownWidgetCallback.DefaultImpls.updateHandle(this, i2, viewGroup);
            }
        };
    }

    @Override // com.larus.business.markdown.api.widget.IMarkdownWidgetHandler
    public final IMarkdownWidgetCallback updateMarkdownWidget(final Context context, final int i, int i2, ViewGroup currentViewGroup, final Node node, final Boolean bool, final IMarkwonStruct iMarkwonStruct) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentViewGroup, "currentViewGroup");
        Intrinsics.checkNotNullParameter(node, "node");
        return new IMarkdownWidgetCallback() { // from class: X.1IXS
            @Override // com.larus.business.markdown.api.widget.IMarkdownWidgetCallback
            public final void handle(ViewGroup viewGroup) {
                IMarkdownWidgetCallback.DefaultImpls.handle(this, viewGroup);
            }

            @Override // com.larus.business.markdown.api.widget.IMarkdownWidgetCallback
            public final void updateHandle(int i3, ViewGroup currentViewGroup2) {
                KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                IMarkdownTextView iMarkdownTextView;
                Object obj;
                ViewGroup viewGroup;
                Intrinsics.checkNotNullParameter(currentViewGroup2, "currentViewGroup");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(currentViewGroup2, i3);
                MarkdownContent markdownContentCreateMarkdownContentFromNode = null;
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof FrameLayout) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                    callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
                } else {
                    callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                }
                if ((callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof IMarkdownTextView) && (iMarkdownTextView = (IMarkdownTextView) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                    C1IXP c1ixp = this.LIZ;
                    MarkdownService markdownService = c1ixp.LIZ;
                    if (markdownService != null && (markdownContentCreateMarkdownContentFromNode = markdownService.createMarkdownContentFromNode(context, i, node, c1ixp.LJII, c1ixp.LIZIZ, iMarkdownTextView.asTextView().getText(), this.LIZ.LJIIIZ, iMarkwonStruct, null)) != null) {
                        Boolean bool2 = bool;
                        C1IXP c1ixp2 = this.LIZ;
                        SpannableStringBuilder markdown = markdownContentCreateMarkdownContentFromNode.getMarkdown();
                        Boolean bool3 = Boolean.TRUE;
                        if (Intrinsics.areEqual(bool2, bool3) && c1ixp2.LJIIIIZZ) {
                            markdown.append((CharSequence) "...");
                        } else if (Intrinsics.areEqual(bool2, bool3) && !c1ixp2.LJII && (obj = c1ixp2.LIZLLL) != null) {
                            markdown.append("⚫", obj, 17);
                        }
                    }
                    this.LIZ.LIZ(iMarkdownTextView, markdownContentCreateMarkdownContentFromNode);
                    iMarkdownTextView.setMarkdown(markdownContentCreateMarkdownContentFromNode);
                    Function2<IMarkdownTextView, Boolean, Unit> function2 = this.LIZ.LJI;
                    if (function2 != null) {
                        function2.invoke(iMarkdownTextView, Boolean.TRUE);
                    }
                }
            }
        };
    }

    public C1IXP(MarkdownService markdownService, CustomMarkDownInfo customMarkDownInfo, Function4 textViewCreator, LoadingIndicatorSpan loadingIndicatorSpan, Function1 function1, Function5 function5, Function2 function2, boolean z, Map map) {
        Intrinsics.checkNotNullParameter(customMarkDownInfo, "customMarkDownInfo");
        Intrinsics.checkNotNullParameter(textViewCreator, "textViewCreator");
        this.LIZ = markdownService;
        this.LIZIZ = customMarkDownInfo;
        this.LIZJ = textViewCreator;
        this.LIZLLL = loadingIndicatorSpan;
        this.LJ = function1;
        this.LJFF = function5;
        this.LJI = function2;
        this.LJII = z;
        this.LJIIIIZZ = false;
        this.LJIIIZ = map;
    }
}
