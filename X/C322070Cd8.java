package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.Radius;
import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.KolReviewElement;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.KolGridComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.bytedance.android.shopping.anchorv4.voavhs.kolevaluation.AnchorV4KolEvaluationDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.kolevaluation.AnchorV4KolEvaluationMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.kolevaluation.AnchorV4KolEvaluationTrackMeta;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cd8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322070Cd8 extends C0D60<C0CWL> implements InterfaceC327120ClH, InterfaceC319430CXi {
    public final ViewGroup b;
    public final VisibleLogManager c;
    public final Context d;
    public final AnchorV4VM e;
    public final Lazy f;

    @Override // X.InterfaceC319430CXi
    public final void G(Action action, Object obj) {
    }

    @Override // X.InterfaceC319430CXi
    public final Function0<Unit> I(Action action) {
        return null;
    }

    @Override // X.C0D60, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC327120ClH
    public final void onVisible() {
    }

    @Override // X.InterfaceC327120ClH
    public final View LJJIIZ() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // X.InterfaceC327120ClH
    public final int c0() {
        return C357840Dtj.LIZIZ(60);
    }

    @Override // X.InterfaceC327120ClH
    public final void onScan() {
        AnchorV4KolEvaluationTrackMeta trackMeta;
        String contentSource;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AnchorV4KolEvaluationMeta anchorV4KolEvaluationMeta = ((C0CWL) getItem()).c;
        if (anchorV4KolEvaluationMeta != null && (trackMeta = anchorV4KolEvaluationMeta.getTrackMeta()) != null && (contentSource = trackMeta.getContentSource()) != null) {
            linkedHashMap.put("content_source", contentSource);
        }
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.e;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            anchorV4TrackerImplLIZIZ.LIZLLL = linkedHashMap;
            anchorV4TrackerImplLIZIZ.LIZ("goods_video_entrance_show", false, "", false, null);
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object obj) {
        C322080Cd9 c322080Cd9;
        CommonMeta commonMetaBl1;
        List<KolReviewElement> kolReviewList;
        List<KolReviewElement> kolReviewList2;
        boolean z;
        float edgePercent;
        List<KolReviewElement> kolReviewList3;
        LongContentLabelComponent kolReviewTitle;
        C0CWL item = (C0CWL) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        View view = this.itemView;
        Boolean boolValueOf = null;
        if ((view instanceof C322080Cd9) && (c322080Cd9 = (C322080Cd9) view) != null) {
            AnchorV4VM anchorV4VM = this.e;
            LongContentLabelComponentView longContentLabelComponentView = c322080Cd9.a;
            if (longContentLabelComponentView != null) {
                AnchorV4KolEvaluationDisplay anchorV4KolEvaluationDisplay = item.b;
                if (anchorV4KolEvaluationDisplay != null) {
                    kolReviewTitle = anchorV4KolEvaluationDisplay.getKolReviewTitle();
                } else {
                    kolReviewTitle = null;
                }
                longContentLabelComponentView.bind(kolReviewTitle);
            }
            AnchorV4KolEvaluationDisplay anchorV4KolEvaluationDisplay2 = item.b;
            int i = 0;
            if (anchorV4KolEvaluationDisplay2 != null && (kolReviewList = anchorV4KolEvaluationDisplay2.getKolReviewList()) != null) {
                int size = kolReviewList.size();
                if (size > 3) {
                    LinearLayout linearLayout = c322080Cd9.c;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(8);
                    }
                    KolGridComponentView kolGridComponentView = c322080Cd9.b;
                    if (kolGridComponentView != null) {
                        kolGridComponentView.setVisibility(0);
                    }
                    KolGridComponentView kolGridComponentView2 = c322080Cd9.b;
                    if (kolGridComponentView2 != null) {
                        AnchorV4KolEvaluationDisplay anchorV4KolEvaluationDisplay3 = item.b;
                        if (anchorV4KolEvaluationDisplay3 != null) {
                            kolReviewList3 = anchorV4KolEvaluationDisplay3.getKolReviewList();
                        } else {
                            kolReviewList3 = null;
                        }
                        kolGridComponentView2.LIZ(kolReviewList3, new ALambdaS838S0100000_7(c322080Cd9, 479));
                    }
                } else if (size > 0) {
                    AnchorV4KolEvaluationDisplay anchorV4KolEvaluationDisplay4 = item.b;
                    if (anchorV4KolEvaluationDisplay4 != null) {
                        kolReviewList2 = anchorV4KolEvaluationDisplay4.getKolReviewList();
                    } else {
                        kolReviewList2 = null;
                    }
                    LinearLayout linearLayout2 = c322080Cd9.c;
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(0);
                    }
                    KolGridComponentView kolGridComponentView3 = c322080Cd9.b;
                    if (kolGridComponentView3 != null) {
                        kolGridComponentView3.setVisibility(8);
                    }
                    LinearLayout linearLayout3 = c322080Cd9.c;
                    if (linearLayout3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout3);
                    }
                    if (kolReviewList2 != null && kolReviewList2.size() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        LinearLayout linearLayout4 = c322080Cd9.c;
                        if (linearLayout4 != null) {
                            Context context = c322080Cd9.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            C323100Cen c323100Cen = new C323100Cen(context);
                            c323100Cen.LIZ((KolReviewElement) CollectionsKt___CollectionsKt.firstOrNull((List) kolReviewList2), null);
                            linearLayout4.addView(c323100Cen, -1, -2);
                        }
                    } else if (kolReviewList2 != null && (!kolReviewList2.isEmpty())) {
                        KolReviewElement kolReviewElement = (KolReviewElement) CollectionsKt___CollectionsKt.firstOrNull((List) kolReviewList2);
                        if (kolReviewElement != null) {
                            edgePercent = kolReviewElement.getEdgePercent();
                        } else {
                            edgePercent = 1.0f;
                        }
                        float fLIZIZ = (SharedUtils.SCREEN_WIDTH_WITH_PADDING_40 - (C357840Dtj.LIZIZ(8) * (((int) (1 / edgePercent)) - 1))) * edgePercent;
                        for (Object obj2 : kolReviewList2) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            Context context2 = c322080Cd9.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            C323100Cen c323100Cen2 = new C323100Cen(context2);
                            int i3 = (int) fLIZIZ;
                            c323100Cen2.LIZ((KolReviewElement) obj2, new ViewGroup.MarginLayoutParams(i3, i3));
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i3, -2);
                            if (i > 0) {
                                layoutParams.leftMargin = C357840Dtj.LIZIZ(8);
                            }
                            LinearLayout linearLayout5 = c322080Cd9.c;
                            if (linearLayout5 != null) {
                                linearLayout5.addView(c323100Cen2, layoutParams);
                            }
                            i = i2;
                        }
                    }
                }
            }
            if (anchorV4VM != null && (commonMetaBl1 = anchorV4VM.bl1()) != null) {
                boolValueOf = Boolean.valueOf(commonMetaBl1.getEnablePDPOptimize());
            }
            if (C337620D5h.LJIIIIZZ(boolValueOf)) {
                c322080Cd9.d.LJFF(new Radius(12, 12, 12, 12));
            }
        }
        View view2 = this.itemView;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
        ExtensionsKt.LJ((ViewGroup) view2, this);
        VisibleLogManager.LIZ(this.c, this, item);
    }

    @Override // X.InterfaceC319430CXi
    public final void h0(View view, Action action, Object obj) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
        C322960CeZ c322960CeZ = (C322960CeZ) this.f.getValue();
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c322960CeZ.h0(itemView, action, obj);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C322070Cd8(ViewGroup viewGroup, VisibleLogManager logManager, FragmentActivity context, AnchorV4VM viewModel) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(logManager, "logManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Context context2 = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        super(new C322080Cd9(context2), true);
        this.b = viewGroup;
        this.c = logManager;
        this.d = context;
        this.e = viewModel;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 478));
    }
}
