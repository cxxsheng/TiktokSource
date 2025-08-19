package X;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.interactors.LikeClickInteractor;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.view.HadesItemView;
import com.ss.android.ugc.aweme.im.business.readedpage.lazy.DmLikeExprViewWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uPd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1706980uPd {
    public final C1707060uPl LIZ(AbstractC1707130uPs hadesRoom, C1707170uPw likeExprViewWrapper, Context itemContext) {
        Intrinsics.checkNotNullParameter(hadesRoom, "hadesRoom");
        Intrinsics.checkNotNullParameter(likeExprViewWrapper, "likeExprViewWrapper");
        Intrinsics.checkNotNullParameter(itemContext, "itemContext");
        return new C1707060uPl(hadesRoom, likeExprViewWrapper, itemContext);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0uQ2] */
    public final C1707230uQ2 LIZIZ(final Context context, final LikeClickInteractor likeClickInteractor, final InterfaceC1449805fB likeAndReadJumpInteractor, final InterfaceC1702280uI3 likePanelShowExpandInteractor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(likeClickInteractor, "likeClickInteractor");
        Intrinsics.checkNotNullParameter(likeAndReadJumpInteractor, "likeAndReadJumpInteractor");
        Intrinsics.checkNotNullParameter(likePanelShowExpandInteractor, "likePanelShowExpandInteractor");
        return new AbstractC1707180uPx(context, likeClickInteractor, likeAndReadJumpInteractor, likePanelShowExpandInteractor) { // from class: X.0uQ2
            public final InterfaceC1702280uI3 LIZJ;
            public C1707240uQ3 LIZLLL;

            @Override // X.AbstractC1707180uPx
            public final void LIZIZ() {
                C1707240uQ3 c1707240uQ3 = this.LIZLLL;
                if (c1707240uQ3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHadesGroupView");
                    c1707240uQ3 = null;
                }
                c1707240uQ3.setVisibility(8);
            }

            @Override // X.AbstractC1707180uPx
            public final void LIZLLL() {
                C1707240uQ3 c1707240uQ3 = this.LIZLLL;
                if (c1707240uQ3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHadesGroupView");
                    c1707240uQ3 = null;
                }
                c1707240uQ3.LIZIZ();
            }

            @Override // X.AbstractC1707180uPx
            public final HadesItemView LIZ(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                C1707240uQ3 c1707240uQ3 = this.LIZLLL;
                if (c1707240uQ3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHadesGroupView");
                    c1707240uQ3 = null;
                }
                c1707240uQ3.getClass();
                Object obj = ((LinkedHashMap) c1707240uQ3.g).get(key);
                if (!(obj instanceof HadesItemView)) {
                    return null;
                }
                return (HadesItemView) obj;
            }

            @Override // X.AbstractC1707180uPx
            public final void LIZJ(DmLikeExprViewWrapper wrapper) {
                Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wrapper, R.id.kg0);
                C1707240uQ3 c1707240uQ3 = (C1707240uQ3) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                Context context2 = c1707240uQ3.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                c1707240uQ3.setItemOperator(new C1707300uQ9(context2));
                c1707240uQ3.setLikeAndReadInteractor(this.LIZIZ);
                c1707240uQ3.setLikePanelShowExpandInteractor(this.LIZJ);
                c1707240uQ3.setLikeClickInteractor(this.LIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HRV3 ImHadesGroupView....init listener...itemOperator is ");
                sb.append(c1707240uQ3.getItemOperator());
                sb.append(", likeClickInteractor = ");
                sb.append(this.LIZ);
                sb.append(" this = ");
                sb.append(c1707240uQ3);
                IMLog.LIZIZ("guyan", StringBuilderCache.release(sb));
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
                this.LIZLLL = c1707240uQ3;
            }

            @Override // X.AbstractC1707180uPx
            public final void LJ(C0UVH data, boolean z) {
                Intrinsics.checkNotNullParameter(data, "data");
                Map<String, List<C1707120uPr>> mapLIZ = data.LIZ();
                C1707240uQ3 c1707240uQ3 = null;
                if (mapLIZ.isEmpty()) {
                    C1707240uQ3 c1707240uQ32 = this.LIZLLL;
                    if (c1707240uQ32 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mHadesGroupView");
                    } else {
                        c1707240uQ3 = c1707240uQ32;
                    }
                    c1707240uQ3.setVisibility(8);
                    IMLog.LIZJ("hades dataMap is empty!");
                    return;
                }
                C1707240uQ3 c1707240uQ33 = this.LIZLLL;
                if (c1707240uQ33 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHadesGroupView");
                    c1707240uQ33 = null;
                }
                c1707240uQ33.setVisibility(0);
                C1707240uQ3 c1707240uQ34 = this.LIZLLL;
                if (c1707240uQ34 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHadesGroupView");
                } else {
                    c1707240uQ3 = c1707240uQ34;
                }
                c1707240uQ3.getClass();
                Map<String, InterfaceC1707270uQ6> map = c1707240uQ3.g;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                    if (!mapLIZ.keySet().contains(entry.getKey())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    c1707240uQ3.g.remove(entry2.getKey());
                    ((InterfaceC1707270uQ6) entry2.getValue()).LIZJ();
                }
                InterfaceC1707270uQ6 interfaceC1707270uQ6Remove = c1707240uQ3.g.remove("im_fast_guide");
                if (interfaceC1707270uQ6Remove != null) {
                    interfaceC1707270uQ6Remove.LIZJ();
                }
                c1707240uQ3.setGravity(z ? 1 : 0);
                IMLog.LIZIZ("guyan", "ImHadesGroupView....refresh with.." + mapLIZ.size() + ", itemOperator is " + c1707240uQ3.getItemOperator());
                for (Map.Entry<String, List<C1707120uPr>> entry3 : mapLIZ.entrySet()) {
                    String key = entry3.getKey();
                    List<C1707120uPr> value = entry3.getValue();
                    if (!c1707240uQ3.g.containsKey(key)) {
                        InterfaceC1707270uQ6 interfaceC1707270uQ6LIZ = c1707240uQ3.LIZ(key, value);
                        c1707240uQ3.g.put(key, interfaceC1707270uQ6LIZ);
                        interfaceC1707270uQ6LIZ.LIZJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ImHadesGroupView....refresh add one key is ");
                        sb.append(key);
                        IMLog.LIZIZ("guyan", StringBuilderCache.release(sb));
                        c1707240uQ3.addView(interfaceC1707270uQ6LIZ.realView());
                    }
                    List<C1707120uPr> list = CollectionsKt___CollectionsKt.toList(value);
                    InterfaceC1707270uQ6 interfaceC1707270uQ6 = (InterfaceC1707270uQ6) ((LinkedHashMap) c1707240uQ3.g).get(key);
                    if (interfaceC1707270uQ6 != null) {
                        interfaceC1707270uQ6.LIZ();
                        interfaceC1707270uQ6.LJ(c1707240uQ3.getItemOperator());
                        interfaceC1707270uQ6.LIZLLL(key, list, z);
                    }
                }
                c1707240uQ3.requestLayout();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, likeClickInteractor, likeAndReadJumpInteractor);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(likeClickInteractor, "likeClickInteractor");
                Intrinsics.checkNotNullParameter(likeAndReadJumpInteractor, "likeAndReadJumpInteractor");
                Intrinsics.checkNotNullParameter(likePanelShowExpandInteractor, "likePanelShowExpandInteractor");
                this.LIZJ = likePanelShowExpandInteractor;
            }
        };
    }
}
