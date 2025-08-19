package Y;

import X.C0O6J;
import X.C0XNL;
import X.C15UM;
import X.C357840Dtj;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.widget.flow.FlowLayout;
import com.bytedance.android.ec.core.widget.flow.TagAdapter;
import com.bytedance.android.ec.core.widget.flow.TagFlowLayout;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductSkuStruct;
import com.bytedance.android.ec.model.response.anchorv3.SkuTextViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.comment.CommentViewModel;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentSkuPanelView;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentTitleBarView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class ACListenerS8S0500000_42 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS8S0500000_42 aCListenerS8S0500000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS8S0500000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0500000_42.class.getName());
            LIZ$0(aCListenerS8S0500000_42, view);
        }
    }

    public static final void onClick$1(ACListenerS8S0500000_42 aCListenerS8S0500000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS8S0500000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0500000_42.class.getName());
            LIZ$1(aCListenerS8S0500000_42, view);
        }
    }

    public static void LIZ$0(ACListenerS8S0500000_42 aCListenerS8S0500000_42, View view) {
        String simpleName;
        if (!((ArrayList) ((CommentTitleBarView) aCListenerS8S0500000_42.l0).k).isEmpty() && ((CommentSkuPanelView) aCListenerS8S0500000_42.l1).getVisibility() != 0) {
            CommentTitleBarView commentTitleBarView = (CommentTitleBarView) aCListenerS8S0500000_42.l0;
            if (commentTitleBarView.j) {
                final CommentSkuPanelView commentSkuPanelView = (CommentSkuPanelView) aCListenerS8S0500000_42.l1;
                CommentViewModel mViewModel = (CommentViewModel) aCListenerS8S0500000_42.l2;
                List<PromotionProductSkuStruct> skuInfoList = commentTitleBarView.k;
                Function1<String, Unit> commentTitleChangeCB = commentTitleBarView.f7011m;
                Function0<Unit> splitLineVisibleCB = commentTitleBarView.n;
                Function0<Unit> showLoadingCB = (Function0) aCListenerS8S0500000_42.l3;
                Function0<Unit> recyclerViewScrollToHeadCB = (Function0) aCListenerS8S0500000_42.l4;
                commentSkuPanelView.getClass();
                Intrinsics.checkNotNullParameter(mViewModel, "mViewModel");
                Intrinsics.checkNotNullParameter(skuInfoList, "skuInfoList");
                Intrinsics.checkNotNullParameter(commentTitleChangeCB, "commentTitleChangeCB");
                Intrinsics.checkNotNullParameter(splitLineVisibleCB, "splitLineVisibleCB");
                Intrinsics.checkNotNullParameter(showLoadingCB, "showLoadingCB");
                Intrinsics.checkNotNullParameter(recyclerViewScrollToHeadCB, "recyclerViewScrollToHeadCB");
                commentSkuPanelView.c = mViewModel;
                commentSkuPanelView.d = commentTitleChangeCB;
                commentSkuPanelView.e = splitLineVisibleCB;
                commentSkuPanelView.f = showLoadingCB;
                commentSkuPanelView.g = recyclerViewScrollToHeadCB;
                LinearLayout linearLayout = new LinearLayout(commentSkuPanelView.getContext());
                linearLayout.setOrientation(1);
                ArrayList arrayList = (ArrayList) skuInfoList;
                Iterator it = arrayList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    final PromotionProductSkuStruct promotionProductSkuStruct = (PromotionProductSkuStruct) next;
                    final SkuTextViewGroup skuTextViewGroup = new SkuTextViewGroup(promotionProductSkuStruct.getSpecKey(), new ArrayList());
                    TextView textView = new TextView(commentSkuPanelView.getContext());
                    textView.setText(promotionProductSkuStruct.getSpecKey());
                    ResourceHelper.Companion companion = ResourceHelper.Companion;
                    Context context = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    textView.setTextColor(companion.getColor(context, R.color.TextPrimary));
                    textView.setTextSize(1, 13.0f);
                    linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
                    TagFlowLayout tagFlowLayout = new TagFlowLayout(commentSkuPanelView.getContext());
                    final List<String> specNameList = promotionProductSkuStruct.getSpecNameList();
                    tagFlowLayout.setAdapter(new TagAdapter<String>(specNameList) { // from class: X.15P5
                        @Override // com.bytedance.android.ec.core.widget.flow.TagAdapter
                        public final View getView(FlowLayout flowLayout, int i3, String str) {
                            Context context2 = commentSkuPanelView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            promotionProductSkuStruct.getSpecKey();
                            TextView textView2 = new TextView(context2);
                            textView2.setText(str);
                            textView2.setTextColor(ResourceHelper.Companion.getColor(context2, R.color.TextReverse2));
                            textView2.setTextSize(1, 12.0f);
                            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                            marginLayoutParams.setMargins(0, 0, C357840Dtj.LIZIZ(8), C357840Dtj.LIZIZ(8));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, marginLayoutParams);
                            textView2.setPadding(C357840Dtj.LIZIZ(16), C357840Dtj.LIZIZ(5), C357840Dtj.LIZIZ(16), C357840Dtj.LIZIZ(5));
                            textView2.setBackgroundResource(R.drawable.__res_0x7f081932);
                            textView2.setGravity(17);
                            skuTextViewGroup.getTextViewList().add(textView2);
                            return textView2;
                        }
                    });
                    tagFlowLayout.setOnTagClickListener(new TagFlowLayout.OnTagClickListener() { // from class: X.15P7
                        @Override // com.bytedance.android.ec.core.widget.flow.TagFlowLayout.OnTagClickListener
                        public final boolean onTagClick(View view2, int i3, FlowLayout flowLayout) {
                            String str;
                            CommentSkuPanelView commentSkuPanelView2 = commentSkuPanelView;
                            String specKey = promotionProductSkuStruct.getSpecKey();
                            List<String> specNameList2 = promotionProductSkuStruct.getSpecNameList();
                            if (specNameList2 != null) {
                                str = (String) CollectionsKt___CollectionsKt.getOrNull(specNameList2, i3);
                            } else {
                                str = null;
                            }
                            if (specKey != null) {
                                if (commentSkuPanelView2.j.containsKey(specKey)) {
                                    if (Intrinsics.areEqual(((LinkedHashMap) commentSkuPanelView2.j).get(specKey), str)) {
                                        commentSkuPanelView2.j.remove(specKey);
                                        commentSkuPanelView2.LIZJ(specKey, str, str);
                                        return true;
                                    }
                                    if (str == null) {
                                        return true;
                                    }
                                    commentSkuPanelView2.LIZJ(specKey, (String) ((LinkedHashMap) commentSkuPanelView2.j).get(specKey), str);
                                    commentSkuPanelView2.j.put(specKey, str);
                                    return true;
                                }
                                if (str == null) {
                                    return true;
                                }
                                commentSkuPanelView2.LIZJ(specKey, null, str);
                                commentSkuPanelView2.j.put(specKey, str);
                                return true;
                            }
                            commentSkuPanelView2.getClass();
                            return true;
                        }
                    });
                    ((ArrayList) commentSkuPanelView.h).add(skuTextViewGroup);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.setMargins(0, C357840Dtj.LIZIZ(12), 0, 0);
                    linearLayout.addView(tagFlowLayout, layoutParams);
                    if (i < arrayList.size() - 1) {
                        View view2 = new View(commentSkuPanelView.getContext());
                        Context context2 = view2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        view2.setBackgroundColor(companion.getColor(context2, R.color.__res_0x7f06081c));
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, C357840Dtj.LIZIZ(Double.valueOf(0.5d)));
                        layoutParams2.setMargins(0, C357840Dtj.LIZIZ(8), 0, C357840Dtj.LIZIZ(Double.valueOf(11.5d)));
                        linearLayout.addView(view2, layoutParams2);
                    }
                    i = i2;
                }
                ViewGroup.LayoutParams layoutParams3 = new ViewGroup.LayoutParams(-1, -2);
                ScrollView scrollView = commentSkuPanelView.a;
                if (scrollView != null) {
                    scrollView.addView(linearLayout, layoutParams3);
                }
                ((CommentTitleBarView) aCListenerS8S0500000_42.l0).setFirstBindSkuInfo(false);
            }
            ((CommentSkuPanelView) aCListenerS8S0500000_42.l1).setSelectedSkuInfo(((CommentViewModel) aCListenerS8S0500000_42.l2).i);
            Context context3 = ((CommentTitleBarView) aCListenerS8S0500000_42.l0).getContext();
            if (context3 != null) {
                ((CommentTitleBarView) aCListenerS8S0500000_42.l0).f.setBackgroundColor(ResourceHelper.Companion.getColor(context3, R.color.transparent));
            }
            ((CommentSkuPanelView) aCListenerS8S0500000_42.l1).setVisibility(0);
            EventBusWrapper.post(new C0O6J(true));
            C15UM c15um = C15UM.LIZ;
            CommentParams commentParams = ((CommentViewModel) aCListenerS8S0500000_42.l2).b;
            Context context4 = ((CommentTitleBarView) aCListenerS8S0500000_42.l0).getContext();
            c15um.getClass();
            C15UM.LJII(context4, commentParams, "show_select_comment");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0500000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentTitleBarView$bind$2", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentTitleBarView$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x053f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$1(Y.ACListenerS8S0500000_42 r31, android.view.View r32) {
        /*
            Method dump skipped, instructions count: 1543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS8S0500000_42.LIZ$1(Y.ACListenerS8S0500000_42, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS8S0500000_42(Object obj, CommentTitleBarView commentTitleBarView, CommentSkuPanelView commentSkuPanelView, CommentViewModel commentViewModel, Function0<Unit> function0, Function0<Unit> function02) {
        this.$t = function02;
        this.l0 = obj;
        this.l1 = commentTitleBarView;
        this.l2 = commentSkuPanelView;
        this.l3 = commentViewModel;
        this.l4 = function0;
    }
}
