package X;

import Y.AObjectS64S1200000_16;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.property.CreationModelRefactor;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.ugc.aweme.creative.FilterModel;

/* renamed from: X.0SXr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C727200SXr implements C0SY4 {
    public final /* synthetic */ C727250SXw LIZ;

    @Override // X.C0SY4
    public final void onShow() {
    }

    @Override // X.C0SY4
    public final void onDismiss() {
        InterfaceC727170SXo interfaceC727170SXo = this.LIZ.LJFF;
        if (interfaceC727170SXo != null) {
            ((C727040SXb) interfaceC727170SXo).LIZIZ.LJIIIZ(true, false);
        }
    }

    public C727200SXr(C727250SXw c727250SXw) {
        this.LIZ = c727250SXw;
    }

    @Override // X.C0SY4
    public final void LIZ(FilterBean filterBean) {
        InterfaceC727170SXo interfaceC727170SXo = this.LIZ.LJFF;
        if (interfaceC727170SXo != null) {
            interfaceC727170SXo.getClass();
        }
    }

    @Override // X.C0SY4
    public final void LIZIZ(FilterBean filterBean, int i) {
    }

    @Override // X.C0SY4
    public final void LIZJ(FilterBean filterBean, String str) {
        String name;
        boolean z;
        C727250SXw c727250SXw = this.LIZ;
        c727250SXw.LIZ = filterBean;
        InterfaceC727170SXo interfaceC727170SXo = c727250SXw.LJFF;
        if (interfaceC727170SXo != null) {
            C727040SXb c727040SXb = (C727040SXb) interfaceC727170SXo;
            C727180SXp c727180SXp = c727040SXb.LIZIZ.LJ;
            c727180SXp.LJFF = filterBean;
            c727180SXp.LJIIIIZZ.LIZ(filterBean);
            C719100S2n c719100S2n = c727040SXb.LIZIZ.LIZJ;
            c719100S2n.Yk1();
            c719100S2n.c.setValue(new C0S24(false, filterBean, false, (String) null, 16));
            FilterModel filterModel = new FilterModel();
            if (CreationModelRefactor.LIZ()) {
                filterModel = new FilterModel(String.valueOf(filterBean.getId()), Boolean.TRUE, Float.valueOf(C0S6L.LIZJ(filterBean, c727040SXb.LIZ)), null, C0SYF.LJII(filterBean, C2268221DjV.LIZ().LJJJJJL().LJI().LJIIL()), filterBean.getResId(), filterBean.getEnName(), null, null);
            } else {
                filterModel.setFilter(C0SYF.LJII(filterBean, C2268221DjV.LIZ().LJJJJJL().LJI().LJIIL()));
                filterModel.setEditFilterId(String.valueOf(filterBean.getId()));
                filterModel.setSelectedFilterResId(filterBean.getResId());
                filterModel.setEditFilterLabel(filterBean.getEnName());
                filterModel.setFilterIntensity(Float.valueOf(C0S6L.LIZJ(filterBean, c727040SXb.LIZ)));
                if (filterModel.getEditFilterId() != null) {
                    z = true;
                } else {
                    z = false;
                }
                filterModel.setEditedWithLightingFilter(Boolean.valueOf(z));
            }
            c727040SXb.LIZIZ.LIZLLL.setFilterModel(filterModel);
        }
        EffectCategoryResponse effectCategoryResponseLIZ = C0SYF.LIZ(filterBean, C2268221DjV.LIZ().LJJZZI().LJI().LJIIL());
        if (effectCategoryResponseLIZ == null) {
            name = "";
        } else {
            name = effectCategoryResponseLIZ.getName();
        }
        CreativeMonitorExperiment.LJII("select_filter", new AObjectS64S1200000_16(this, name, filterBean, 3));
    }
}
