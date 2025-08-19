package Y;

import X.AbstractC19911312oe;
import X.InterfaceC854400XWx;
import android.content.Context;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.homepage.controller.setting.HomePageControllerSetting;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFHomePageControllerComponent;
import kotlin.Unit;

/* loaded from: classes14.dex */
public class AContinuationS306S0200000_20 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$1(AContinuationS306S0200000_20 aContinuationS306S0200000_20, Task task) {
        return Boolean.valueOf(((AbstractC19911312oe) aContinuationS306S0200000_20.l0).LJIIJ((Context) aContinuationS306S0200000_20.l1));
    }

    public static final Object then$0(AContinuationS306S0200000_20 aContinuationS306S0200000_20, Task task) {
        boolean z;
        MPFHomePageControllerComponent mPFHomePageControllerComponent = (MPFHomePageControllerComponent) aContinuationS306S0200000_20.l0;
        HomePageControllerSetting.LIZ.getClass();
        mPFHomePageControllerComponent.LLFZ(HomePageControllerSetting.LIZ());
        InterfaceC854400XWx interfaceC854400XWx = (InterfaceC854400XWx) aContinuationS306S0200000_20.l1;
        if (((MPFHomePageControllerComponent) aContinuationS306S0200000_20.l0).e.d.size() >= MPFHomePageControllerComponent.s) {
            z = true;
        } else {
            z = false;
        }
        interfaceC854400XWx.onResult(z);
        return Unit.INSTANCE;
    }

    public AContinuationS306S0200000_20(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
