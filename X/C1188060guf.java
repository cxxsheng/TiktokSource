package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.ContentFilterCardStruct;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0guf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1188060guf extends SearchCommonCard<ContentFilterCardStruct> implements C0Z68, C0ZFA, InterfaceC1182950gmQ, InterfaceC1182960gmR {
    public final ViewGroup A;
    public final Fragment B;
    public final InterfaceC1186810gse C;
    public final C1188030guc D;
    public int E;
    public final C1188090gui F;
    public boolean G;
    public final LinearLayout H;
    public final CachalotContext z;

    @Override // X.InterfaceC1182960gmR
    public final /* synthetic */ void A9(Integer num) {
    }

    @Override // X.InterfaceC1182960gmR
    public final /* synthetic */ void D() {
    }

    @Override // X.C0Z68
    public final void LJIJJLI() {
    }

    @Override // X.C0Z68
    public final void LJIL() {
    }

    @Override // X.InterfaceC1182960gmR
    public final /* synthetic */ void LJJJJI() {
    }

    @Override // com.ss.ugc.android.cachalot.api.IContainerGetter
    public final Object getContainer() {
        return this;
    }

    @Override // X.InterfaceC1182950gmQ
    public final boolean k() {
        return false;
    }

    @Override // X.InterfaceC1182950gmQ
    public final void l() {
    }

    @Override // X.InterfaceC1182950gmQ
    public final View m() {
        return null;
    }

    @Override // X.InterfaceC1182950gmQ
    public final void n(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    @Override // X.C0ZFA
    public final void onScrollStateChanged(int i) {
    }

    @Override // X.InterfaceC1182950gmQ
    public final void p() {
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard
    public final View LJJLIIJ() {
        return this.D.LJI;
    }

    @Override // X.InterfaceC1182950gmQ
    public final View getItemView() {
        return getView();
    }

    @Override // X.InterfaceC1182950gmQ
    public final View q() {
        return getView();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0ZEZ.LIZIZ(getContext(), this);
    }

    @Override // X.C0Z68
    public final void LJJIJIL() {
        C1187770guC.LIZIZ(this.B).Yk1();
        C1187770guC.LIZIZ(this.B).Zk1(false);
    }

    @Override // X.InterfaceC1182950gmQ
    public final View o() {
        int childCount;
        C1188030guc c1188030guc;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        C1188030guc c1188030guc2 = this.D;
        if (c1188030guc2 != null && (linearLayout2 = c1188030guc2.LJI) != null) {
            childCount = linearLayout2.getChildCount();
        } else {
            childCount = 0;
        }
        if (childCount < 1 || (c1188030guc = this.D) == null || (linearLayout = c1188030guc.LJI) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, 0);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0ZEZ.LIZIZ(getContext(), this);
        C0ZEZ.LIZ(getContext(), this);
    }

    @Override // X.InterfaceC1182960gmR
    public final void sb(int i) {
        int height;
        float f;
        LinearLayout linearLayout = this.H;
        if (linearLayout != null) {
            View viewO = o();
            if (viewO != null) {
                height = viewO.getHeight();
            } else {
                height = -this.E;
            }
            if (i >= (-height) && i <= 0) {
                f = i;
            } else {
                f = 0.0f;
            }
            linearLayout.setTranslationY(f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1188060guf(CachalotContext cachalotContext, ViewGroup parent) {
        super(parent, cachalotContext);
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.z = cachalotContext;
        this.A = parent;
        Object objLIZLLL = cachalotContext.LIZLLL(Fragment.class);
        Intrinsics.checkNotNull(objLIZLLL, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        Fragment fragment = (Fragment) objLIZLLL;
        this.B = fragment;
        Object objLJFF = cachalotContext.LJFF("IFilterAbility");
        Intrinsics.checkNotNull(objLJFF, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.components.filter.IFilterAbility");
        InterfaceC1186810gse interfaceC1186810gse = (InterfaceC1186810gse) objLJFF;
        this.C = interfaceC1186810gse;
        C1188030guc c1188030guc = new C1188030guc(fragment, new HashMap(C1186910gso.LIZ), interfaceC1186810gse, null);
        Context context = c1188030guc.LIZ.getContext();
        if (context != null) {
            c1188030guc.LJI.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGPrimary));
        }
        this.D = c1188030guc;
        this.F = new C1188090gui(fragment, c1188030guc);
        this.H = c1188030guc.LJI;
    }

    @Override // X.C0ZFA
    public final void LIZIZ(int i, int i2) {
        boolean z;
        C1188030guc c1188030guc;
        FilterViewModel filterViewModel;
        SelectInfo selectInfo;
        List<RenderLine> renderInfo;
        SelectInfo selectInfo2;
        List<RenderLine> renderInfo2;
        if (i2 == 0) {
            return;
        }
        if (getCardLocationHelper().getCardTop() <= getCardLocationHelper().getContainerTop()) {
            z = true;
        } else {
            z = false;
        }
        this.G = z;
        Fragment fragment = this.B;
        if ((fragment != null && (selectInfo2 = C1187770guC.LIZIZ(fragment).a) != null && (renderInfo2 = selectInfo2.getRenderInfo()) != null && renderInfo2.size() == 1) || (c1188030guc = this.D) == null || (filterViewModel = c1188030guc.LJII) == null || (selectInfo = filterViewModel.a) == null || (renderInfo = selectInfo.getRenderInfo()) == null) {
            return;
        }
        Iterator<T> it = renderInfo.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            if (((RenderLine) it.next()).getRenderItemList() != null && (i3 = i3 + 1) >= 2) {
                View viewO = o();
                if (viewO == null) {
                    return;
                }
                int height = viewO.getHeight() - this.E;
                LinearLayout linearLayout = this.H;
                if (linearLayout == null) {
                    return;
                }
                float f = 0.0f;
                if (getCardLocationHelper().getCardTop() > getCardLocationHelper().getContainerTop()) {
                    if (linearLayout.getTranslationY() < 0.0f) {
                        linearLayout.setTranslationY(0.0f);
                        return;
                    }
                    return;
                } else {
                    float translationY = linearLayout.getTranslationY() - i2;
                    if (translationY <= 0.0f) {
                        f = translationY;
                    }
                    if (f < (-height)) {
                        f = -height;
                    }
                    linearLayout.setTranslationY(f);
                    return;
                }
            }
        }
    }

    public final GradientDrawable LJLJJL(ContentFilterCardStruct contentFilterCardStruct, int i) {
        SelectInfo selectInfoLIZIZ;
        List<RenderLine> renderInfo;
        RenderLine renderLine;
        Integer topCornerRadius;
        if (contentFilterCardStruct == null || (selectInfoLIZIZ = contentFilterCardStruct.LIZIZ()) == null || (renderInfo = selectInfoLIZIZ.getRenderInfo()) == null || renderInfo.size() <= i || (renderLine = renderInfo.get(i)) == null) {
            return null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{C1187100gt7.LIZ(R.color.transparent, this.z.LIZJ, null, renderLine.getBgStartColor()), C1187100gt7.LIZ(R.color.transparent, this.z.LIZJ, null, renderLine.getBgEndColor())});
        if (getBindPosition() > 0 && (topCornerRadius = renderLine.getTopCornerRadius()) != null) {
            float fLIZ = C938603ev.LIZ(topCornerRadius.intValue());
            gradientDrawable.setCornerRadii(new float[]{fLIZ, fLIZ, fLIZ, fLIZ, 0.0f, 0.0f, 0.0f, 0.0f});
        }
        String bgEndColor = renderLine.getBgEndColor();
        if (bgEndColor == null || bgEndColor.length() == 0) {
            return null;
        }
        return gradientDrawable;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindData(Object obj, JSONObject jSONObject) throws Resources.NotFoundException {
        int childCount;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        int bottomPadding;
        FilterViewModel filterViewModel;
        SelectInfo selectInfo;
        List<RenderLine> renderInfo;
        RenderLine renderLine;
        Drawable drawable;
        Resources resources;
        Drawable drawable2;
        Resources resources2;
        C1188030guc c1188030guc;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        ContentFilterCardStruct contentFilterCardStruct = (ContentFilterCardStruct) obj;
        if (!this.C.hasRemoveCard()) {
            this.F.LIZ(contentFilterCardStruct);
            View viewO = o();
            C1188030guc c1188030guc2 = this.D;
            if (c1188030guc2 != null && (linearLayout2 = c1188030guc2.LJI) != null) {
                childCount = linearLayout2.getChildCount();
            } else {
                childCount = 0;
            }
            SelectInfo selectInfoLIZIZ = null;
            if (childCount >= 2 && (c1188030guc = this.D) != null && (linearLayout = c1188030guc.LJI) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, 1);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
            }
            if (viewO != null) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    LinearLayout linearLayout3 = this.H;
                    linearLayout3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(linearLayout3.getContext(), R.color.transparent));
                    GradientDrawable gradientDrawableLJLJJL = LJLJJL(contentFilterCardStruct, 0);
                    GradientDrawable gradientDrawableLJLJJL2 = LJLJJL(contentFilterCardStruct, 1);
                    if (gradientDrawableLJLJJL != null) {
                        viewO.setBackground(gradientDrawableLJLJJL);
                    } else {
                        viewO.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewO.getContext(), R.color.__res_0x7f06010c));
                    }
                    if (gradientDrawableLJLJJL2 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(gradientDrawableLJLJJL2);
                    } else {
                        Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getContext();
                        if (context != null && (resources2 = context.getResources()) != null) {
                            drawable2 = resources2.getDrawable(R.drawable.__res_0x7f08568d);
                        } else {
                            drawable2 = null;
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(drawable2);
                    }
                } else {
                    LinearLayout linearLayout4 = this.H;
                    linearLayout4.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(linearLayout4.getContext(), R.color.transparent));
                    GradientDrawable gradientDrawableLJLJJL3 = LJLJJL(contentFilterCardStruct, 0);
                    if (gradientDrawableLJLJJL3 != null) {
                        viewO.setBackground(gradientDrawableLJLJJL3);
                    } else {
                        Context context2 = viewO.getContext();
                        if (context2 != null && (resources = context2.getResources()) != null) {
                            drawable = resources.getDrawable(R.drawable.__res_0x7f08568d);
                        } else {
                            drawable = null;
                        }
                        viewO.setBackground(drawable);
                    }
                }
            } else {
                LinearLayout linearLayout5 = this.H;
                linearLayout5.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(linearLayout5.getContext(), R.color.BGPrimary));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(null);
                }
            }
            C1188030guc c1188030guc3 = this.D;
            if (c1188030guc3 != null && (filterViewModel = c1188030guc3.LJII) != null && (selectInfo = filterViewModel.a) != null && (renderInfo = selectInfo.getRenderInfo()) != null && (renderLine = (RenderLine) CollectionsKt___CollectionsKt.getOrNull(renderInfo, 0)) != null) {
                bottomPadding = renderLine.getBottomPadding();
            } else {
                bottomPadding = 0;
            }
            this.E = (int) C938603ev.LIZ(bottomPadding);
            if (contentFilterCardStruct != null) {
                selectInfoLIZIZ = contentFilterCardStruct.LIZIZ();
            }
            if (selectInfoLIZIZ != null) {
                this.H.setTranslationY(0.0f);
                this.G = false;
            } else if (this.G) {
                this.C.scrollWithOffset(this.H.getTranslationY());
            } else {
                this.H.setTranslationY(0.0f);
            }
            TimonTransmit.android_view_View_post(this.H, new Runnable() { // from class: X.0guq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!this.a.C.onRefreshLoading() && this.a.getBindPosition() == 0) {
                        this.a.G = true;
                    }
                }
            });
        }
    }
}
