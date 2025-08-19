package Y;

import X.C1377930lqu;
import cn.everphoto.template_panel.fragment.CutSameTemplateFragment;
import com.bytedance.ies.cutsameconsumer.templatemodel.TemplateModel;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* loaded from: classes24.dex */
public class AObjectS19S0200100_29 implements Observer {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS19S0200100_29 aObjectS19S0200100_29, Object obj) {
        ((CutSameTemplateFragment) aObjectS19S0200100_29.l0).BV().cl1((NLETemplateModel) aObjectS19S0200100_29.l1, 1);
        C1377930lqu c1377930lqu = ((CutSameTemplateFragment) aObjectS19S0200100_29.l0).f5117m;
        if (c1377930lqu != null) {
            c1377930lqu.LIZIZ(aObjectS19S0200100_29.j2, (NLETemplateModel) aObjectS19S0200100_29.l1);
        }
    }

    public static final void onChanged$1(AObjectS19S0200100_29 aObjectS19S0200100_29, Object obj) {
        ((CutSameTemplateFragment) aObjectS19S0200100_29.l0).BV().dl1((TemplateModel) aObjectS19S0200100_29.l1, 1);
        C1377930lqu c1377930lqu = ((CutSameTemplateFragment) aObjectS19S0200100_29.l0).f5117m;
        if (c1377930lqu != null) {
            c1377930lqu.LIZIZ(aObjectS19S0200100_29.j2, (TemplateModel) aObjectS19S0200100_29.l1);
        }
    }

    public AObjectS19S0200100_29(Object obj, Object obj2, long j, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.j2 = j;
    }
}
