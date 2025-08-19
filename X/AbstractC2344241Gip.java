package X;

import com.bytedance.android.ec.adapter.api.message.wrapper.LiveShoppingMessageWrapper;

/* renamed from: X.1Gip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2344241Gip implements InterfaceC2344221Gin {
    public abstract boolean LIZIZ(LiveShoppingMessageWrapper liveShoppingMessageWrapper);

    public abstract void LIZJ(InterfaceC625350OXy interfaceC625350OXy);

    @Override // X.InterfaceC2344221Gin
    public final <T> boolean LIZ(InterfaceC2344291Giu<T> interfaceC2344291Giu) {
        T message = interfaceC2344291Giu.getMessage();
        if ((message instanceof LiveShoppingMessageWrapper) && LIZIZ((LiveShoppingMessageWrapper) message)) {
            return true;
        }
        return interfaceC2344291Giu.LIZ(interfaceC2344291Giu.getMessage());
    }
}
