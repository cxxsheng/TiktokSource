package Y;

import X.C0RDW;
import X.C0UCM;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarHelper;

/* loaded from: classes10.dex */
public class AObjectS98S0101000_17 implements Observer {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS98S0101000_17 aObjectS98S0101000_17, Object obj) {
        C0RDW c0rdwB4;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            EditToolbarHelper editToolbarHelper = (EditToolbarHelper) aObjectS98S0101000_17.l0;
            int i = aObjectS98S0101000_17.i1;
            boolean zBooleanValue = bool.booleanValue();
            C0UCM c0ucm = editToolbarHelper.LIZJ;
            if (c0ucm != null && (c0rdwB4 = c0ucm.B4(i)) != null) {
                c0ucm.jI(c0rdwB4, !zBooleanValue);
            }
        }
    }

    public static final void onChanged$1(AObjectS98S0101000_17 aObjectS98S0101000_17, Object obj) {
        C0RDW c0rdwB4;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            EditToolbarHelper editToolbarHelper = (EditToolbarHelper) aObjectS98S0101000_17.l0;
            int i = aObjectS98S0101000_17.i1;
            boolean zBooleanValue = bool.booleanValue();
            C0UCM c0ucm = editToolbarHelper.LIZJ;
            if (c0ucm != null && (c0rdwB4 = c0ucm.B4(i)) != null) {
                c0ucm.jI(c0rdwB4, !zBooleanValue);
            }
        }
    }

    public static final void onChanged$2(AObjectS98S0101000_17 aObjectS98S0101000_17, Object obj) {
        C0RDW c0rdwB4;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            EditToolbarHelper editToolbarHelper = (EditToolbarHelper) aObjectS98S0101000_17.l0;
            int i = aObjectS98S0101000_17.i1;
            boolean zBooleanValue = bool.booleanValue();
            C0UCM c0ucm = editToolbarHelper.LIZJ;
            if (c0ucm != null && (c0rdwB4 = c0ucm.B4(i)) != null) {
                c0ucm.cl(c0rdwB4, zBooleanValue);
            }
        }
    }

    public AObjectS98S0101000_17(EditToolbarHelper editToolbarHelper, int i, int i2) {
        this.$t = i2;
        this.l0 = editToolbarHelper;
        this.i1 = i;
    }
}
