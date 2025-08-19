package Y;

import X.AbstractC1184180goP;
import X.AbstractC1184200goR;
import X.AbstractC1184280goZ;
import X.C1192810h2K;
import X.InterfaceC1182630glu;
import X.InterfaceC1182950gmQ;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.SelectStatusViewModel;
import com.ss.android.ugc.aweme.search.common.filter.FilterSelectStatusViewModel;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ASListenerS2S0110000_26 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public boolean z1 = true;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 2:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ASListenerS2S0110000_26(AbstractC1184280goZ abstractC1184280goZ, AbstractC1184280goZ<RecyclerView.ViewHolder> abstractC1184280goZ2) {
        this.$t = abstractC1184280goZ2;
        this.l0 = abstractC1184280goZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ASListenerS2S0110000_26(AbstractC1184180goP abstractC1184180goP, AbstractC1184180goP<RecyclerView.ViewHolder> abstractC1184180goP2) {
        this.$t = abstractC1184180goP2;
        this.l0 = abstractC1184180goP;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ASListenerS2S0110000_26(AbstractC1184200goR abstractC1184200goR, AbstractC1184200goR<RecyclerView.ViewHolder> abstractC1184200goR2) {
        this.$t = abstractC1184200goR2;
        this.l0 = abstractC1184200goR;
    }

    public static final void onScrolled$0(ASListenerS2S0110000_26 aSListenerS2S0110000_26, RecyclerView recyclerView, int i, int i2) {
        ViewGroup viewGroupLIZJ;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        View viewJ2 = ((AbstractC1184280goZ) aSListenerS2S0110000_26.l0).J2();
        if (viewJ2 == null || (viewGroupLIZJ = C1192810h2K.LIZJ(recyclerView)) == null) {
            return;
        }
        if (aSListenerS2S0110000_26.z1) {
            AbstractC1184280goZ abstractC1184280goZ = (AbstractC1184280goZ) aSListenerS2S0110000_26.l0;
            abstractC1184280goZ.x = false;
            aSListenerS2S0110000_26.z1 = false;
            if (abstractC1184280goZ.K2(recyclerView)) {
                return;
            }
        }
        float translationY = viewGroupLIZJ.getTranslationY() - i2;
        if (i2 > 0) {
            if (translationY < 0.0f) {
                AbstractC1184280goZ abstractC1184280goZ2 = (AbstractC1184280goZ) aSListenerS2S0110000_26.l0;
                if (!abstractC1184280goZ2.x) {
                    abstractC1184280goZ2.x = true;
                }
                viewGroupLIZJ.setTranslationY(0.0f);
                return;
            }
            viewGroupLIZJ.setTranslationY(translationY);
            return;
        }
        if (translationY <= 0.0f || !((AbstractC1184280goZ) aSListenerS2S0110000_26.l0).x || viewJ2.getTop() > ((AbstractC1184280goZ) aSListenerS2S0110000_26.l0).w + i2) {
            return;
        }
        viewGroupLIZJ.setTranslationY(translationY);
    }

    public static final void onScrolled$1(ASListenerS2S0110000_26 aSListenerS2S0110000_26, RecyclerView recyclerView, int i, int i2) {
        View viewM;
        WeakReference<InterfaceC1182950gmQ> weakReference;
        InterfaceC1182950gmQ interfaceC1182950gmQ;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (((AbstractC1184180goP) aSListenerS2S0110000_26.l0).J2() == null) {
            return;
        }
        SelectStatusViewModel selectStatusViewModel = ((AbstractC1184180goP) aSListenerS2S0110000_26.l0).y;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
        if (selectStatusViewModel != null && (weakReference = selectStatusViewModel.g) != null && (interfaceC1182950gmQ = weakReference.get()) != null) {
            viewM = interfaceC1182950gmQ.m();
        } else {
            viewM = null;
        }
        if (viewM != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) viewM, 0);
        }
        ViewGroup viewGroupLIZJ = C1192810h2K.LIZJ(recyclerView);
        if (viewGroupLIZJ == null) {
            return;
        }
        if (aSListenerS2S0110000_26.z1) {
            aSListenerS2S0110000_26.z1 = false;
            if (((AbstractC1184180goP) aSListenerS2S0110000_26.l0).L2(recyclerView)) {
                return;
            }
        }
        float f = i2;
        float translationY = viewGroupLIZJ.getTranslationY() - f;
        if (translationY > 0.0f) {
            translationY = 0.0f;
        }
        if (translationY < (-r9.getHeight())) {
            translationY = -r9.getHeight();
        }
        viewGroupLIZJ.setTranslationY(translationY);
        if (ABManager.getInstance().getIntValue(true, "search_commodity_third_filter_can_top", 31744, 0) != 1 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && viewGroupLIZJ.getTranslationY() == (-r9.getHeight())) {
            float translationY2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTranslationY() - f;
            if (translationY2 < (-viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight())) {
                translationY2 = -viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight();
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setTranslationY(translationY2);
            if (viewM != null) {
                ViewGroup.LayoutParams layoutParams = viewM.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = (int) (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight() + translationY2);
                }
                if (viewM != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewM, layoutParams);
                    viewM.requestLayout();
                }
            }
        }
    }

    public static final void onScrolled$2(ASListenerS2S0110000_26 aSListenerS2S0110000_26, RecyclerView recyclerView, int i, int i2) {
        FilterSelectStatusViewModel filterSelectStatusViewModel;
        WeakReference<InterfaceC1182950gmQ> weakReference;
        InterfaceC1182950gmQ interfaceC1182950gmQ;
        View viewM;
        WeakReference<InterfaceC1182630glu> weakReference2;
        InterfaceC1182630glu interfaceC1182630glu;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (((AbstractC1184200goR) aSListenerS2S0110000_26.l0).h2() == null) {
            return;
        }
        AbstractC1184200goR abstractC1184200goR = (AbstractC1184200goR) aSListenerS2S0110000_26.l0;
        FilterSelectStatusViewModel filterSelectStatusViewModel2 = abstractC1184200goR.f;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
        if ((filterSelectStatusViewModel2 != null && (weakReference2 = filterSelectStatusViewModel2.a) != null && (interfaceC1182630glu = weakReference2.get()) != null && (fragment = interfaceC1182630glu.getFragment()) != null && fragment.isDetached()) || (filterSelectStatusViewModel = abstractC1184200goR.f) == null || (weakReference = filterSelectStatusViewModel.c) == null || (interfaceC1182950gmQ = weakReference.get()) == null) {
            viewM = null;
        } else {
            viewM = interfaceC1182950gmQ.m();
        }
        if (viewM != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) viewM, 0);
        }
        ViewGroup viewGroupLIZLLL = C1192810h2K.LIZLLL(((AbstractC1184200goR) aSListenerS2S0110000_26.l0).a);
        if (viewGroupLIZLLL == null) {
            return;
        }
        if (aSListenerS2S0110000_26.z1) {
            aSListenerS2S0110000_26.z1 = false;
            if (((AbstractC1184200goR) aSListenerS2S0110000_26.l0).j2(recyclerView)) {
                return;
            }
        }
        float f = i2;
        float translationY = viewGroupLIZLLL.getTranslationY() - f;
        if (translationY > 0.0f) {
            translationY = 0.0f;
        }
        if (translationY < (-r6.getHeight())) {
            translationY = -r6.getHeight();
        }
        viewGroupLIZLLL.setTranslationY(translationY);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && viewGroupLIZLLL.getTranslationY() == (-r6.getHeight())) {
            float translationY2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTranslationY() - f;
            if (translationY2 < (-viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight())) {
                translationY2 = -viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight();
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setTranslationY(translationY2);
            if (viewM != null) {
                ViewGroup.LayoutParams layoutParams = viewM.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = (int) (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight() + translationY2);
                }
                if (viewM != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewM, layoutParams);
                    viewM.requestLayout();
                }
            }
        }
    }
}
