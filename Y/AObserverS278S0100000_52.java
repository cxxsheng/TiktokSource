package Y;

import X.C943830aYk;
import androidx.lifecycle.Observer;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.core.AppBarScrollPresenter;
import com.ss.android.ugc.aweme.feed.adaption.ContainerCornerComponent;
import kotlin.jvm.internal.ALambdaS988S0100000_52;

/* loaded from: classes49.dex */
public class AObserverS278S0100000_52 implements Observer {
    public final int $t;
    public Object l0;

    public static final void onChanged$1(AObserverS278S0100000_52 aObserverS278S0100000_52, Object obj) {
        ALambdaS988S0100000_52.m3216lambda$semisugar$invoke$lambda0$0$0((C943830aYk) aObserverS278S0100000_52.l0, (Boolean) obj);
    }

    public static final void onChanged$2(AObserverS278S0100000_52 aObserverS278S0100000_52, Object obj) {
        ALambdaS988S0100000_52.m3217lambda$semisugar$invoke$lambda1$0$1((C943830aYk) aObserverS278S0100000_52.l0, (Boolean) obj);
    }

    public static final void onChanged$3(AObserverS278S0100000_52 aObserverS278S0100000_52, Object obj) {
        ALambdaS988S0100000_52.m3218lambda$semisugar$invoke$lambda2$0$2((C943830aYk) aObserverS278S0100000_52.l0, (String) obj);
    }

    public static final void onChanged$4(AObserverS278S0100000_52 aObserverS278S0100000_52, Object obj) {
        ALambdaS988S0100000_52.m3219lambda$semisugar$invoke$lambda3$0$3((C943830aYk) aObserverS278S0100000_52.l0, (String) obj);
    }

    public static final void onChanged$5(AObserverS278S0100000_52 aObserverS278S0100000_52, Object obj) {
        ALambdaS988S0100000_52.m3220lambda$semisugar$invoke$lambda4$0$4((C943830aYk) aObserverS278S0100000_52.l0, (Boolean) obj);
    }

    public static final void onChanged$6(AObserverS278S0100000_52 aObserverS278S0100000_52, Object obj) {
        ALambdaS988S0100000_52.m3221lambda$semisugar$invoke$lambda5$0$5((C943830aYk) aObserverS278S0100000_52.l0, (Boolean) obj);
    }

    public static final void onChanged$7(AObserverS278S0100000_52 aObserverS278S0100000_52, Object obj) {
        ALambdaS988S0100000_52.m3222lambda$semisugar$invoke$lambda6$0$6((C943830aYk) aObserverS278S0100000_52.l0, (Boolean) obj);
    }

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
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObserverS278S0100000_52 aObserverS278S0100000_52, Object obj) {
        ((AppBarScrollPresenter) aObserverS278S0100000_52.l0).LJJIZ();
    }

    public AObserverS278S0100000_52(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$8(AObserverS278S0100000_52 aObserverS278S0100000_52, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((ContainerCornerComponent) aObserverS278S0100000_52.l0).LJLLI();
        } else {
            ((ContainerCornerComponent) aObserverS278S0100000_52.l0).LJLLLL();
        }
    }
}
