package X;

import Y.ACListenerS8S0300000_7;
import Y.AConsumerS95S0100000_7;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.utils.AccessibilityUtil;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.shopping.anchorv3.repository.dto.DetailMoreInfo;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.events.ImagePosition;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cdj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322440Cdj extends C0D60<C0CYK> implements InterfaceC327120ClH {
    public final ViewGroup b;
    public final VisibleLogManager c;
    public final AnchorV4VM d;
    public C0CYK e;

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
        Object orNull;
        List<String> list;
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.d;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pd_picture_show");
            sb.append(((C0CYK) getItem()).c);
            AnchorV4TrackerImpl anchorV4TrackerImplLJFF = anchorV4TrackerImplLIZIZ.LJFF(StringBuilderCache.release(sb));
            if (anchorV4TrackerImplLJFF != null) {
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("display_rank", String.valueOf(((C0CYK) getItem()).c));
                C0CYK c0cyk = this.e;
                if (c0cyk != null && (list = c0cyk.g) != null) {
                    orNull = CollectionsKt___CollectionsKt.getOrNull(list, ((C0CYK) getItem()).c);
                } else {
                    orNull = null;
                }
                pairArr[1] = TuplesKt.to("pic_type", orNull);
                anchorV4TrackerImplLJFF.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
                anchorV4TrackerImplLJFF.LIZ("pd_picture_show", false, String.valueOf(((C0CYK) getItem()).c), false, null);
            }
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object obj) {
        String title;
        int width;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Object objFirstOrNull;
        C0CYK item = (C0CYK) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.detailimages.AnchorV4DetailImageMoreInfoView");
        C2148508Nc c2148508Nc = (C2148508Nc) view;
        AnchorV4VM viewModel = this.d;
        c2148508Nc.getClass();
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        TextView textView = c2148508Nc.b;
        DetailMoreInfo detailMoreInfo = item.d;
        if (detailMoreInfo == null || (title = detailMoreInfo.getTitle()) == null) {
            title = "";
        }
        textView.setText(title);
        c2148508Nc.a.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FOCUS_CROP);
        c2148508Nc.a.getHierarchy().setActualImageFocusPoint(new PointF(0.0f, 0.0f));
        if (AccessibilityUtil.INSTANCE.isAccessibilityEnabled()) {
            c2148508Nc.setContentDescription(C333640Cvn.LIZLLL(R.string.__res_0x7f118280, Integer.valueOf(item.c + 1)));
            C0D3L c0d3l = C0D3L.LIZ;
            ArrayList arrayList = new ArrayList();
            List<String> urlList = item.b.getUrlList();
            if (urlList != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList)) != null) {
                arrayList.add(objFirstOrNull);
            }
            c0d3l.getClass();
            C0D3L.LIZ(arrayList).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS480S0200000_7(c2148508Nc, item, 75), 44), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(c2148508Nc, 231), 44));
        }
        int screen_width = 100;
        if (item.b.getWidth() == 0) {
            width = 100;
        } else {
            width = item.b.getWidth();
        }
        if (item.b.getHeight() != 0) {
            screen_width = item.b.getHeight();
        }
        if (width != 0) {
            screen_width = (SharedUtils.Companion.getSCREEN_WIDTH() * screen_width) / width;
        }
        ImageExtensionsKt.LJJIIZ(c2148508Nc.a, new C1886380z4z("ec_detail", "ec_product_detail_image"));
        ECFrescoHelper.bindImage(c2148508Nc.a, item.b, SharedUtils.Companion.getSCREEN_WIDTH(), screen_width, (Postprocessor) null, new C331150Crm((List) item.b.getUrlList(), ImagePosition.GOODS_CONTENT.getValue(), (Function0) null, false, 28));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2148508Nc.a, new ConstraintLayout.LayoutParams(-1, screen_width));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2148508Nc, new ACListenerS8S0300000_7(viewModel, item, c2148508Nc, 7));
        c2148508Nc.c = item;
        this.e = item;
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = C357840Dtj.LIZIZ(0);
            marginLayoutParams.bottomMargin = C357840Dtj.LIZIZ(12);
        } else {
            View view2 = this.itemView;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-1, -2);
            marginLayoutParams2.topMargin = C357840Dtj.LIZIZ(0);
            marginLayoutParams2.bottomMargin = C357840Dtj.LIZIZ(12);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams2);
        }
        VisibleLogManager.LIZ(this.c, this, item);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C322440Cdj(ViewGroup viewGroup, VisibleLogManager logManager, AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(logManager, "logManager");
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(new C2148508Nc(context, null, 0), false);
        this.b = viewGroup;
        this.c = logManager;
        this.d = anchorV4VM;
    }
}
