package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardPictureExpModulePresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0qvH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class RunnableC1572840qvH implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PoiDetailCardPictureExpModulePresenter a;
    public final /* synthetic */ boolean b;

    public RunnableC1572840qvH(PoiDetailCardPictureExpModulePresenter poiDetailCardPictureExpModulePresenter, boolean z) {
        this.a = poiDetailCardPictureExpModulePresenter;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        LifecycleOwner lifecycleOwner = this.a.getQContext().lifecycleOwner();
        c788130Up6.getClass();
        InterfaceC1676930tdA interfaceC1676930tdA = (InterfaceC1676930tdA) C788130Up6.LJFF(InterfaceC1676930tdA.class, lifecycleOwner);
        if (interfaceC1676930tdA != null) {
            if (this.b) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            interfaceC1676930tdA.zP0(f, "PoiDetailCardPictureExpModulePresenter_inVisibleTabShadow");
        }
    }
}
