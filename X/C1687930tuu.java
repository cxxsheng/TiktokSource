package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0tuu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687930tuu extends C2Section {
    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        if (IPadUIService.LIZ.getInstance().LJ().LIZIZ()) {
            return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC2204171B8i() { // from class: X.0tuw
                public View a;

                @Override // X.AbstractC2204171B8i
                public final void onCardViewCreated(View itemView) {
                    Intrinsics.checkNotNullParameter(itemView, "itemView");
                    super.onCardViewCreated(itemView);
                    this.a = itemView;
                }

                /* JADX WARN: Removed duplicated region for block: B:76:0x0130  */
                @Override // X.AbstractC2204171B8i
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onBindData(com.ss.android.ugc.aweme.feed.model.Aweme r20) throws java.lang.Throwable {
                    /*
                        Method dump skipped, instructions count: 542
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1687950tuw.onBindData(com.ss.android.ugc.aweme.feed.model.Aweme):void");
                }
            });
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC2204171B8i() { // from class: X.0tuk
            public View a;

            @Override // X.AbstractC2204171B8i
            public final void onCardViewCreated(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                super.onCardViewCreated(itemView);
                this.a = itemView;
            }

            @Override // X.AbstractC2204171B8i
            public final void onBindData(Aweme aweme) {
                View viewFindViewWithTag;
                C1687960tux c1687960tux;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                boolean zLIZ = C1687970tuy.LIZ(aweme);
                if (zLIZ) {
                    View rootView = getRootView();
                    if ((rootView instanceof C1687960tux) && (c1687960tux = (C1687960tux) rootView) != null) {
                        c1687960tux.LIZ(aweme, C2Scene.HOMEPAGE_MEDIUM_VIDEO.getValue());
                    }
                    View rootView2 = getRootView();
                    if (rootView2 != null) {
                        ViewExtensionsKt.LJIIIIZZ(rootView2);
                        AnonymousClass0976.LJI(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), rootView2);
                    }
                } else {
                    View rootView3 = getRootView();
                    if (rootView3 != null) {
                        ViewExtensionsKt.makeGone(rootView3);
                    }
                }
                boolean z = !zLIZ;
                View view = this.a;
                if (view != null && (viewFindViewWithTag = view.findViewWithTag(view.getContext().getString(R.string.__res_0x7f115dc8))) != null) {
                    UtilityKotlinExtentionsKt.LJ(viewFindViewWithTag, z);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        if (IPadUIService.LIZ.getInstance().LJ().LIZIZ()) {
            C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
            C1687940tuv c1687940tuv = new C1687940tuv(context);
            c1688390tve.getClass();
            return C1688390tve.LIZ(c1687940tuv);
        }
        C1688390tve c1688390tve2 = InterfaceC1688400tvf.LIZIZ;
        C1687960tux c1687960tux = new C1687960tux(context);
        c1688390tve2.getClass();
        return C1688390tve.LIZ(c1687960tux);
    }
}
