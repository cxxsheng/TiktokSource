package X;

import Y.ACListenerS4S0300000_2;
import Y.ATListenerS81S0400000_3;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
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

/* renamed from: X.1IXO, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IXO implements IMarkdownWidgetHandler {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final Function1<Node, Boolean> LIZ;
    public final MarkdownService LIZIZ;
    public final CustomMarkDownInfo LIZJ;
    public final Function4<Context, Node, Node, Boolean, C1IXW> LIZLLL;
    public final Object LJ;
    public final Function1<IMarkdownTextView, Unit> LJFF;
    public final Function5<IMarkdownTextView, Float, Float, Float, Float, Unit> LJI;
    public final Function2<IMarkdownTextView, Boolean, Unit> LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final Map<String, Object> LJIIJ;

    @Override // com.larus.business.markdown.api.widget.IMarkdownWidgetHandler
    public final int priority() {
        return 2;
    }

    @Override // com.larus.business.markdown.api.widget.IMarkdownWidgetHandler
    public final boolean canHandle(Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        return this.LIZ.invoke(node).booleanValue();
    }

    public final void LIZ(IMarkdownTextView iMarkdownTextView, MarkdownContent markdownContent) {
        if (iMarkdownTextView != null && iMarkdownTextView.asTextView() != null && markdownContent != null) {
            markdownContent.findAllSoftLinkSpans(new View.OnClickListener() { // from class: X.0QTm
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC675150QTm.class.getName());
                        LIZ(this, view);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static void LIZ(ViewOnClickListenerC675150QTm viewOnClickListenerC675150QTm, View view) {
                    Integer numValueOf;
                    Integer numValueOf2;
                    IMarkdownTextView iMarkdownTextView2;
                    MarkdownContent markdownContent2;
                    List<MarkDownLinkInfo> linkSpanInfo;
                    TextView textView;
                    TextView textView2;
                    viewOnClickListenerC675150QTm.getClass();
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
                            sb.append(viewOnClickListenerC675150QTm.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.mar4.com.widgethandlers.MarkdownCustomViewWidgetHandler$setMarkdownClickSpanListener$1$1", "com_ss_android_ugc_aweme_search_ai_commonbiz_markdown_common_widgethandlers_MarkdownCustomViewWidgetHandler$setMarkdownClickSpanListener$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            markdownContent.setCustomCitationSpansListener(iMarkdownTextView.asTextView(), new CitationSpanClickListener() { // from class: X.1Er3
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
        return new IMarkdownWidgetCallback() { // from class: X.1IXU
            @Override // com.larus.business.markdown.api.widget.IMarkdownWidgetCallback
            public final void handle(ViewGroup parent) {
                MarkdownContent markdownContentCreateMarkdownContentFromNode;
                Function2<IMarkdownTextView, Boolean, Unit> function2;
                Object obj;
                Intrinsics.checkNotNullParameter(parent, "parent");
                final C1IXW c1ixwInvoke = this.LIZ.LIZLLL.invoke(context, node2, node, bool);
                c1ixwInvoke.LIZ(context, node2);
                C1IXO c1ixo = this.LIZ;
                MarkdownService markdownService = c1ixo.LIZIZ;
                if (markdownService != null) {
                    Context context2 = context;
                    int i2 = i;
                    Node node3 = node2;
                    boolean z = c1ixo.LJIIIIZZ;
                    CustomMarkDownInfo customMarkDownInfo = c1ixwInvoke.getCustomMarkDownInfo();
                    if (customMarkDownInfo == null) {
                        customMarkDownInfo = this.LIZ.LIZJ;
                    }
                    markdownContentCreateMarkdownContentFromNode = markdownService.createMarkdownContentFromNode(context2, i2, node3, z, customMarkDownInfo, null, this.LIZ.LJIIJ, iMarkwonStruct, null);
                    if (markdownContentCreateMarkdownContentFromNode != null) {
                        Boolean bool2 = bool;
                        C1IXO c1ixo2 = this.LIZ;
                        SpannableStringBuilder markdown = markdownContentCreateMarkdownContentFromNode.getMarkdown();
                        Boolean bool3 = Boolean.TRUE;
                        if (Intrinsics.areEqual(bool2, bool3) && c1ixo2.LJIIIZ) {
                            markdown.append((CharSequence) "...");
                        } else if (Intrinsics.areEqual(bool2, bool3) && !c1ixo2.LJIIIIZZ && (obj = c1ixo2.LJ) != null) {
                            markdown.append("⚫", obj, 17);
                        }
                    }
                } else {
                    markdownContentCreateMarkdownContentFromNode = null;
                }
                this.LIZ.LIZ(c1ixwInvoke.getTextView(), markdownContentCreateMarkdownContentFromNode);
                IMarkdownTextView textView = c1ixwInvoke.getTextView();
                if (textView != null) {
                    textView.setMarkdown(markdownContentCreateMarkdownContentFromNode);
                }
                if (this.LIZ.LJIIIIZZ) {
                    c1ixwInvoke.LIZIZ();
                }
                IMarkdownTextView textView2 = c1ixwInvoke.getTextView();
                if (textView2 != null && (function2 = this.LIZ.LJII) != null) {
                    function2.invoke(textView2, Boolean.FALSE);
                }
                final C1IXO c1ixo3 = this.LIZ;
                final IMarkdownTextView textView3 = c1ixwInvoke.getTextView();
                c1ixo3.getClass();
                if (textView3 != null) {
                    final Ref.FloatRef floatRef = new Ref.FloatRef();
                    final Ref.FloatRef floatRef2 = new Ref.FloatRef();
                    final Ref.FloatRef floatRef3 = new Ref.FloatRef();
                    final Ref.FloatRef floatRef4 = new Ref.FloatRef();
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView3.asTextView(), new ATListenerS81S0400000_3(floatRef, floatRef2, floatRef3, floatRef4, 0));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3.asTextView(), new ACListenerS4S0300000_2(c1ixwInvoke, c1ixo3, textView3, 173));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(textView3.asTextView(), new View.OnLongClickListener() { // from class: X.053Y
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                return LIZ(this, view);
                            }
                            OperateMonitor.onLongClick(view, C053Y.class.getName());
                            return LIZ(this, view);
                        }

                        public static boolean LIZ(C053Y c053y, View view) {
                            boolean z2;
                            String simpleName;
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",3,");
                                    sb.append(c053y.toString());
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.mar4.com.widgethandlers.MarkdownCustomViewWidgetHandler$setWidgetClickListener$3", "com_ss_android_ugc_aweme_search_ai_commonbiz_markdown_common_widgethandlers_MarkdownCustomViewWidgetHandler$setWidgetClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            if (!c1ixwInvoke.getEnableLongClick()) {
                                z2 = false;
                            } else {
                                Function5<IMarkdownTextView, Float, Float, Float, Float, Unit> function5 = c1ixo3.LJI;
                                if (function5 != null) {
                                    function5.invoke(textView3, Float.valueOf(floatRef.element), Float.valueOf(floatRef2.element), Float.valueOf(floatRef3.element), Float.valueOf(floatRef4.element));
                                }
                                z2 = true;
                            }
                            Boolean boolValueOf = Boolean.valueOf(z2);
                            if (boolValueOf != null) {
                                return boolValueOf.booleanValue();
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    });
                }
                parent.addView(c1ixwInvoke.getCustomView());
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
        return new IMarkdownWidgetCallback() { // from class: X.1IXV
            @Override // com.larus.business.markdown.api.widget.IMarkdownWidgetCallback
            public final void handle(ViewGroup viewGroup) {
                IMarkdownWidgetCallback.DefaultImpls.handle(this, viewGroup);
            }

            @Override // com.larus.business.markdown.api.widget.IMarkdownWidgetCallback
            public final void updateHandle(int i3, ViewGroup currentViewGroup2) {
                C1IXW c1ixw;
                IMarkdownTextView textView;
                Object obj;
                Intrinsics.checkNotNullParameter(currentViewGroup2, "currentViewGroup");
                KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(currentViewGroup2, i3);
                MarkdownContent markdownContentCreateMarkdownContentFromNode = null;
                if ((callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C1IXW) && (c1ixw = (C1IXW) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null && (textView = c1ixw.getTextView()) != null) {
                    c1ixw.LIZ(context, node);
                    C1IXO c1ixo = this;
                    MarkdownService markdownService = c1ixo.LIZIZ;
                    if (markdownService != null) {
                        Context context2 = context;
                        int i4 = i;
                        Node node2 = node;
                        boolean z = c1ixo.LJIIIIZZ;
                        CustomMarkDownInfo customMarkDownInfo = c1ixw.getCustomMarkDownInfo();
                        if (customMarkDownInfo == null) {
                            customMarkDownInfo = this.LIZJ;
                        }
                        markdownContentCreateMarkdownContentFromNode = markdownService.createMarkdownContentFromNode(context2, i4, node2, z, customMarkDownInfo, null, this.LJIIJ, iMarkwonStruct, null);
                        if (markdownContentCreateMarkdownContentFromNode != null) {
                            Boolean bool2 = bool;
                            C1IXO c1ixo2 = this;
                            SpannableStringBuilder markdown = markdownContentCreateMarkdownContentFromNode.getMarkdown();
                            Boolean bool3 = Boolean.TRUE;
                            if (Intrinsics.areEqual(bool2, bool3) && c1ixo2.LJIIIZ) {
                                markdown.append((CharSequence) "...");
                            } else if (Intrinsics.areEqual(bool2, bool3) && !c1ixo2.LJIIIIZZ && (obj = c1ixo2.LJ) != null) {
                                markdown.append("⚫", obj, 17);
                            }
                        }
                    }
                    this.LIZ(textView, markdownContentCreateMarkdownContentFromNode);
                    textView.setMarkdown(markdownContentCreateMarkdownContentFromNode);
                    if (this.LJIIIIZZ) {
                        c1ixw.LIZIZ();
                    }
                    Function2<IMarkdownTextView, Boolean, Unit> function2 = this.LJII;
                    if (function2 != null) {
                        function2.invoke(textView, Boolean.TRUE);
                    }
                }
            }
        };
    }

    public C1IXO(Function1 handleNode, MarkdownService markdownService, CustomMarkDownInfo customMarkDownInfo, Function4 viewCreator, LoadingIndicatorSpan loadingIndicatorSpan, Function1 function1, Function5 function5, Function2 function2, boolean z, Map map) {
        Intrinsics.checkNotNullParameter(handleNode, "handleNode");
        Intrinsics.checkNotNullParameter(customMarkDownInfo, "customMarkDownInfo");
        Intrinsics.checkNotNullParameter(viewCreator, "viewCreator");
        this.LIZ = handleNode;
        this.LIZIZ = markdownService;
        this.LIZJ = customMarkDownInfo;
        this.LIZLLL = viewCreator;
        this.LJ = loadingIndicatorSpan;
        this.LJFF = function1;
        this.LJI = function5;
        this.LJII = function2;
        this.LJIIIIZZ = z;
        this.LJIIIZ = false;
        this.LJIIJ = map;
    }
}
