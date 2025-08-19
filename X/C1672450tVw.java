package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaViewFactory;

/* renamed from: X.0tVw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1672450tVw extends AbstractC1680290tia {
    public final /* synthetic */ String e;
    public final /* synthetic */ NitaViewFactory f;
    public final /* synthetic */ NitaSchdulerType g;

    @Override // X.AbstractC1680290tia, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1680290tia, com.bytedance.nita.api.INitaView
    public final NitaSchdulerType schdulerType() {
        return this.g;
    }

    @Override // X.AbstractC1680280tiZ, com.bytedance.nita.api.INitaView
    public final NitaViewFactory viewFactory() {
        return this.f;
    }

    @Override // com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return this.e;
    }

    public C1672450tVw(String str, NitaViewFactory nitaViewFactory, NitaSchdulerType nitaSchdulerType) {
        this.e = str;
        this.f = nitaViewFactory;
        this.g = nitaSchdulerType;
    }
}
