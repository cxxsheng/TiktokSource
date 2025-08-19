package X;

import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.presenter.TrendsDetailCardSightChecker$trigger$1;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailViewModel;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailBaseViewHolder;
import com.ss.ugc.aweme.TrendsMaterial;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0kjn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335080kjn extends AbstractC1335090kjo<C1334860kjR> implements C1BES {
    public C1BEO h;
    public final OwnerViewModelLazy i;

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        C1BEO c1beo = this.h;
        if (c1beo != null) {
            CoroutinesUtilsKt.LJIILIIL(c1beo.LIZLLL, new TrendsDetailCardSightChecker$trigger$1(null));
        }
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        this.h = new C1BEO(LJJIFFI(), "material", this);
    }

    @Override // X.C1BES
    public final Object LIZ() {
        C1334860kjR c1334860kjRLJJI;
        TrendsMaterial trendsMaterial;
        String str;
        if (!this.e || (c1334860kjRLJJI = LJJI()) == null || (trendsMaterial = c1334860kjRLJJI.LIZ) == null || (str = trendsMaterial.id) == null) {
            return "";
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0093  */
    @Override // X.C1BES
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(boolean r14) {
        /*
            r13 = this;
            if (r14 != 0) goto L3
            return
        L3:
            com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData r0 = r13.g
            com.ss.ugc.aweme.TrendsInfo r8 = r0.getTrendsInfo()
            if (r8 != 0) goto Lc
            return
        Lc:
            boolean r0 = r13.e
            r7 = 0
            if (r0 == 0) goto Lc3
            java.lang.Object r0 = r13.LJJI()
            X.0kjR r0 = (X.C1334860kjR) r0
            if (r0 == 0) goto Lc3
            com.ss.ugc.aweme.TrendsMaterial r9 = r0.LIZ
            if (r9 == 0) goto Lc3
            java.util.List<com.ss.ugc.aweme.TrendsMaterial> r0 = r8.trendsMaterials
            if (r0 == 0) goto L66
            int r0 = r0.indexOf(r9)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L29:
            int r6 = X.C0G0D.LJI(r0)
            int r1 = r9.materialType
            r0 = 9
            if (r1 != r0) goto L63
            java.lang.String r1 = "trends_page_one_click_film_material_id"
        L35:
            if (r1 == 0) goto Lc2
            com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy r0 = r13.i
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailViewModel r0 = (com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailViewModel) r0
            java.util.Set<java.lang.String> r0 = r0.f
            boolean r0 = r0.add(r1)
            if (r0 == 0) goto Lc2
            java.lang.String r0 = r9.buttonSchema
            if (r0 == 0) goto L61
            android.net.Uri r1 = android.net.Uri.parse(r0)
            if (r1 == 0) goto L61
            java.lang.String r0 = "template_model"
            java.lang.String r1 = r1.getQueryParameter(r0)
        L57:
            r5 = 1
            if (r1 == 0) goto L93
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            if (r0 != 0) goto L93
            goto L68
        L61:
            r1 = r7
            goto L57
        L63:
            java.lang.String r1 = r9.id
            goto L35
        L66:
            r0 = r7
            goto L29
        L68:
            java.lang.Class<com.ss.android.ugc.aweme.material.model.MaterialStruct> r0 = com.ss.android.ugc.aweme.material.model.MaterialStruct.class
            java.lang.Object r1 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L72
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L72
            goto L85
        L72:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.tre.pre.TrendsDetailMaterialCardSightPresenter"
            java.lang.String r2 = "onSightChange"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L85:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r1)
            if (r0 == 0) goto L8d
            com.bytedance.ies.ugc.aweme.category.utils.LogLevel r0 = com.bytedance.ies.ugc.aweme.category.utils.LogLevel.VERBOSE
        L8d:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L94
        L93:
            r1 = r7
        L94:
            com.ss.android.ugc.aweme.material.model.MaterialStruct r1 = (com.ss.android.ugc.aweme.material.model.MaterialStruct) r1
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils.LIZ
            java.lang.String r7 = "trends_page_mimic_entrance_show"
            com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData r10 = r13.g
            int r0 = r6 + 1
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
            java.util.Map r2 = kotlin.collections.MapsKt.createMapBuilder()
            if (r1 == 0) goto Lba
            java.lang.String r1 = r1.LJFF()
            if (r1 == 0) goto Lba
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            r5 = r5 ^ r0
            if (r5 == 0) goto Lba
            java.lang.String r0 = "jianying_mv_id"
            r2.put(r0, r1)
        Lba:
            java.util.Map r12 = kotlin.collections.MapsKt.build(r2)
            com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils.LJIIJ(r7, r8, r9, r10, r11, r12)
            return
        Lc2:
            return
        Lc3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1335080kjn.LIZJ(boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1335080kjn(TrendsDetailBaseViewHolder owner, TrendsDetailActivityPageData pageData) {
        super(owner, pageData);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        this.i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(TrendsDetailViewModel.class), new ALambdaS859S0100000_28(this, 997), null);
    }
}
