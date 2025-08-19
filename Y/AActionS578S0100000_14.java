package Y;

import X.C0NMQ;
import android.view.View;
import com.bytedance.android.ec.sdk.plugin.PluginLoader;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStoreViewModel;
import com.bytedance.android.shopping.store.moments.viewmodel.ECStoreMomentViewModel;
import com.bytedance.android.shopping.store.tabkit.mixframe.MixFrameViewModel;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import java.util.Date;

/* loaded from: classes7.dex */
public class AActionS578S0100000_14 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
        }
    }

    public static final void run$4(AActionS578S0100000_14 aActionS578S0100000_14) {
        ((ECStoreMomentViewModel) aActionS578S0100000_14.l0).i = true;
    }

    public static final void run$0(AActionS578S0100000_14 aActionS578S0100000_14) {
        ((PluginLoader) aActionS578S0100000_14.l0).LIZLLL();
        System.out.println((Object) "Django ==> plugin load success");
    }

    public static final void run$6(AActionS578S0100000_14 aActionS578S0100000_14) {
        View view = (View) aActionS578S0100000_14.l0;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public static final void run$1(AActionS578S0100000_14 aActionS578S0100000_14) {
        CompositeDisposable compositeDisposable = ((C0NMQ) aActionS578S0100000_14.l0).y;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        ((C0NMQ) aActionS578S0100000_14.l0).y = null;
    }

    public static final void run$2(AActionS578S0100000_14 aActionS578S0100000_14) {
        BaseFollowStoreViewModel baseFollowStoreViewModel = (BaseFollowStoreViewModel) aActionS578S0100000_14.l0;
        baseFollowStoreViewModel.i = false;
        baseFollowStoreViewModel.b.setHybridListNetEnd(Long.valueOf(System.currentTimeMillis()));
    }

    public static final void run$3(AActionS578S0100000_14 aActionS578S0100000_14) {
        ECStoreMomentViewModel eCStoreMomentViewModel = (ECStoreMomentViewModel) aActionS578S0100000_14.l0;
        eCStoreMomentViewModel.i = true;
        eCStoreMomentViewModel.c.setHybridListNetEnd(Long.valueOf(new Date().getTime()));
    }

    public static final void run$5(AActionS578S0100000_14 aActionS578S0100000_14) {
        MixFrameViewModel mixFrameViewModel = (MixFrameViewModel) aActionS578S0100000_14.l0;
        mixFrameViewModel.k = false;
        mixFrameViewModel.e.setHybridListNetEnd(Long.valueOf(new Date().getTime()));
    }

    public AActionS578S0100000_14(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
