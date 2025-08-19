package Y;

import X.C1DXK;
import android.view.View;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes44.dex */
public class AObjectS160S0300000_48 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS160S0300000_48 aObjectS160S0300000_48) {
        ((TagLayout) aObjectS160S0300000_48.l0).LJ((Aweme) aObjectS160S0300000_48.l1, (List) aObjectS160S0300000_48.l2);
        return null;
    }

    public static final Object invoke$1(AObjectS160S0300000_48 aObjectS160S0300000_48) {
        C1DXK c1dxk = (C1DXK) aObjectS160S0300000_48.l0;
        View view = (View) aObjectS160S0300000_48.l1;
        Aweme aweme = (Aweme) aObjectS160S0300000_48.l2;
        c1dxk.LIZLLL(true);
        c1dxk.LIZJ.f4714m.onClickDiggItem(view, aweme, 1);
        return null;
    }

    public static final Object invoke$2(AObjectS160S0300000_48 aObjectS160S0300000_48) {
        C1DXK c1dxk = (C1DXK) aObjectS160S0300000_48.l0;
        View view = (View) aObjectS160S0300000_48.l1;
        Aweme aweme = (Aweme) aObjectS160S0300000_48.l2;
        c1dxk.LIZLLL(false);
        c1dxk.LIZJ.f4714m.onClickDiggItem(view, aweme, 0);
        return null;
    }

    public AObjectS160S0300000_48(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj3;
        this.l1 = obj;
        this.l2 = obj2;
    }
}
