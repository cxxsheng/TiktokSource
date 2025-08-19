package Y;

import X.InterfaceC671650QGa;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class ASListenerS5S0000000_15 extends RecyclerView.OnScrollListener {
    public final int $t;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        if (this.$t != 0) {
            super.onScrolled(recyclerView, i, i2);
        } else {
            onScrolled$0(this, recyclerView, i, i2);
        }
    }

    public ASListenerS5S0000000_15(int i) {
        this.$t = i;
    }

    public static final void onScrollStateChanged$0(ASListenerS5S0000000_15 aSListenerS5S0000000_15, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$1(ASListenerS5S0000000_15 aSListenerS5S0000000_15, RecyclerView recyclerView, int i) {
        InterfaceC671650QGa interactAnimationService;
        InterfaceC671650QGa interactAnimationService2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            return;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interactAnimationService2 = iInteractService.getInteractAnimationService()) != null) {
            interactAnimationService2.LIZLLL(2);
        }
        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService2 != null && (interactAnimationService = iInteractService2.getInteractAnimationService()) != null) {
            interactAnimationService.LIZLLL(1);
        }
    }

    public static final void onScrolled$0(ASListenerS5S0000000_15 aSListenerS5S0000000_15, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
    }
}
