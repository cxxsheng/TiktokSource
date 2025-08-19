package X;

import Y.ACListenerS8S0300000_7;
import Y.AConsumerS95S0100000_7;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.utils.AccessibilityUtil;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.events.ImagePosition;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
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

/* renamed from: X.0Cdi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322430Cdi extends C0D60<C0CYK> implements InterfaceC327120ClH {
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
        int width;
        Object objFirstOrNull;
        C0CYK item = (C0CYK) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.detailimages.AnchorV4DetailImageView");
        C2207108e2 c2207108e2 = (C2207108e2) view;
        AnchorV4VM viewModel = this.d;
        c2207108e2.getClass();
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        c2207108e2.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2207108e2, new ACListenerS8S0300000_7(viewModel, item, c2207108e2, 8));
        if (AccessibilityUtil.INSTANCE.isAccessibilityEnabled()) {
            c2207108e2.setContentDescription(C333640Cvn.LIZLLL(R.string.__res_0x7f118280, Integer.valueOf(item.c + 1)));
            C0D3L c0d3l = C0D3L.LIZ;
            ArrayList arrayList = new ArrayList();
            List<String> urlList = item.b.getUrlList();
            if (urlList != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList)) != null) {
                arrayList.add(objFirstOrNull);
            }
            c0d3l.getClass();
            C0D3L.LIZ(arrayList).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS480S0200000_7(c2207108e2, item, 76), 45), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(c2207108e2, 232), 45));
        }
        int height = 100;
        if (item.b.getWidth() == 0) {
            width = 100;
        } else {
            width = item.b.getWidth();
        }
        if (item.b.getHeight() != 0) {
            height = item.b.getHeight();
        }
        SharedUtils.Companion companion = SharedUtils.Companion;
        int screen_width = (companion.getSCREEN_WIDTH() * height) / width;
        ImageExtensionsKt.LJJIIZ(c2207108e2, new C1886380z4z("ec_detail", "ec_product_detail_image"));
        ImageHelper.LIZIZ(c2207108e2, item.b, null, Integer.valueOf(companion.getSCREEN_WIDTH()), Integer.valueOf(screen_width), null, new C331150Crm((List) item.b.getUrlList(), ImagePosition.GOODS_CONTENT.getValue(), (Function0) null, false, 28));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2207108e2, new ViewGroup.LayoutParams(-1, screen_width));
        c2207108e2.a = item;
        this.e = item;
        VisibleLogManager.LIZ(this.c, this, item);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C322430Cdi(ViewGroup viewGroup, VisibleLogManager logManager, AnchorV4VM anchorV4VM) {
        super(new C2207108e2(viewGroup.getContext()), false);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(logManager, "logManager");
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.b = viewGroup;
        this.c = logManager;
        this.d = anchorV4VM;
    }
}
