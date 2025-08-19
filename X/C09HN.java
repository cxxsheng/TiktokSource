package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lvideo.theater.LVTheaterPageFragmentV2;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LVCardSpanType;
import com.ss.android.ugc.aweme.lvideo.theater.model.PreviewLVideo;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.submodule.InfoPanelModuleKt;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.09HN, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09HN implements InterfaceC2392009It {
    public final Fragment LIZ;
    public final Function1<String, Unit> LIZIZ;
    public final C09GZ LIZJ;

    @Override // X.InterfaceC2392009It
    public final LVCardSpanType LIZ() {
        return LVCardSpanType.FULL_SPAN;
    }

    @Override // X.InterfaceC2392009It
    public final boolean LIZIZ(InterfaceC2383809Fp blockBean) {
        Intrinsics.checkNotNullParameter(blockBean, "blockBean");
        if (!(blockBean instanceof PreviewLVideo)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2392009It
    public final C09L0 createViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Fragment fragment = this.LIZ;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        RecommendVideoPresenter recommendVideoPresenter = new RecommendVideoPresenter(this.LIZ);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        float f = 12;
        marginLayoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        return new RecommendVideoVH(fragment, new C1683170tnE(context, R.layout.__res_0x7f0d238b, null, recommendVideoPresenter, marginLayoutParams, null, null, DPlayerScene.LVT_RECOMMEND, 100), this.LIZIZ, this.LIZJ);
    }

    @Override // X.InterfaceC2392009It
    public final C09L0 LIZJ(ViewGroup parent, C10CN c10cn, C09H8 c09h8) {
        C10CN c10cn2 = C10CN.LIZ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return null;
    }

    public C09HN(Fragment fragment, Function1 onFocused, LVTheaterPageFragmentV2 lVTheaterPageFragmentV2) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(onFocused, "onFocused");
        this.LIZ = fragment;
        this.LIZIZ = onFocused;
        this.LIZJ = lVTheaterPageFragmentV2;
    }

    @Override // X.InterfaceC2392009It
    public final void LIZLLL(C09L0 holder, InterfaceC2383809Fp data, int i) {
        PreviewLVideo previewLVideo;
        RecommendVideoVH recommendVideoVH;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(data, "data");
        if ((data instanceof PreviewLVideo) && (previewLVideo = (PreviewLVideo) data) != null && (holder instanceof RecommendVideoVH) && (recommendVideoVH = (RecommendVideoVH) holder) != null) {
            String json = GsonUtil.toJson(previewLVideo.getLogPbBean());
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            recommendVideoVH.h2(previewLVideo, json);
        }
    }

    @Override // X.InterfaceC2392009It
    public final void LJ(C09L0 holder, InterfaceC2383809Fp data, int i, List<Object> payloads) {
        RecommendVideoVH recommendVideoVH;
        Boolean bool;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if ((data instanceof PreviewLVideo) && (holder instanceof RecommendVideoVH) && (recommendVideoVH = (RecommendVideoVH) holder) != null) {
            if (payloads.isEmpty()) {
                LIZLLL(holder, data, i);
                return;
            }
            boolean zBooleanValue = false;
            Object orNull = CollectionsKt___CollectionsKt.getOrNull(payloads, 0);
            if ((orNull instanceof Boolean) && (bool = (Boolean) orNull) != null) {
                zBooleanValue = bool.booleanValue();
            }
            InfoPanelModuleKt.LIZIZ(recommendVideoVH, zBooleanValue);
        }
    }
}
