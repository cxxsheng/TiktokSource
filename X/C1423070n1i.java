package X;

import com.bytedance.android.annie.api.bridge.IShareInfoProvider;
import com.bytedance.android.annie.api.bridge.ShareInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n1i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423070n1i implements IShareInfoProvider {
    public ShareInfo LIZ;
    public final List<WeakReference<InterfaceC1423080n1j>> LIZIZ = new ArrayList();

    @Override // com.bytedance.android.annie.api.bridge.IShareInfoProvider
    public final ShareInfo getShareInfo() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.api.bridge.IShareInfoProvider
    public final void refreshFromShare() {
        Iterator<WeakReference<InterfaceC1423080n1j>> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            InterfaceC1423080n1j interfaceC1423080n1j = it.next().get();
            if (interfaceC1423080n1j != null) {
                interfaceC1423080n1j.onRefresh();
            }
        }
    }

    public final void LIZ(InterfaceC1423080n1j listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LIZIZ).add(new WeakReference(listener));
    }

    @Override // com.bytedance.android.annie.api.bridge.IShareInfoProvider
    public final void injectShareInfo(ShareInfo shareInfo) {
        this.LIZ = shareInfo;
        Iterator<WeakReference<InterfaceC1423080n1j>> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            InterfaceC1423080n1j interfaceC1423080n1j = it.next().get();
            if (interfaceC1423080n1j != null) {
                interfaceC1423080n1j.onInjectShareInfo(shareInfo);
            }
        }
    }
}
