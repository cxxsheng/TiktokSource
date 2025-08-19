package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.creativex.filter.view.widget.CompositeFilterIndicator;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;

/* renamed from: X.0SXq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C727190SXq {
    public final Context LIZ;
    public final ViewGroup LIZIZ;
    public CompositeFilterIndicator LIZJ;
    public FilterBean LIZLLL;
    public final C0R7Z LJ;

    public final void LIZ(FilterBean filterBean) {
        String name;
        boolean z;
        if (this.LIZJ == null) {
            return;
        }
        int iLJII = C0SYF.LJII(this.LIZLLL, this.LJ);
        int iLJII2 = C0SYF.LJII(filterBean, this.LJ);
        if (iLJII == iLJII2) {
            return;
        }
        FilterBean filterBean2 = this.LIZLLL;
        EffectCategoryResponse effectCategoryResponseLIZ = C0SYF.LIZ(filterBean2, C2268221DjV.LIZ().LJJZZI().LJI().LJIIL());
        EffectCategoryResponse effectCategoryResponseLIZ2 = C0SYF.LIZ(filterBean, C2268221DjV.LIZ().LJJZZI().LJI().LJIIL());
        CompositeFilterIndicator compositeFilterIndicator = this.LIZJ;
        String name2 = filterBean2.getName();
        String name3 = null;
        if (effectCategoryResponseLIZ != null) {
            name = effectCategoryResponseLIZ.getName();
        } else {
            name = null;
        }
        C1367860laf c1367860laf = new C1367860laf(name2, name);
        String name4 = filterBean.getName();
        if (effectCategoryResponseLIZ2 != null) {
            name3 = effectCategoryResponseLIZ2.getName();
        }
        C1367860laf c1367860laf2 = new C1367860laf(name4, name3);
        if (iLJII < iLJII2) {
            z = true;
        } else {
            z = false;
        }
        compositeFilterIndicator.LIZ(c1367860laf, c1367860laf2, z);
        this.LIZLLL = filterBean;
    }

    public C727190SXq(AppCompatActivity appCompatActivity, ViewGroup viewGroup, FilterBean filterBean, C0R7Z c0r7z) {
        this.LIZ = appCompatActivity;
        this.LIZIZ = viewGroup;
        this.LIZLLL = filterBean == null ? C2268221DjV.LIZ().LJJZZI().LJFF().getFilter(0) : filterBean;
        this.LJ = c0r7z;
    }
}
