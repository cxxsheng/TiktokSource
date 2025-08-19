package X;

import X.C07QN;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07QI, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class C07QI<T extends C07QN> {
    public T a;
    public DataCenter b;
    public IMessageManager c;

    public final <D> InterfaceC1631180sRN<D> LJ() {
        C1631380sRh c1631380sRhLJFF = C1634230sWI.LJFF(this.a);
        Intrinsics.checkNotNullExpressionValue(c1631380sRhLJFF, "bind(...)");
        return c1631380sRhLJFF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LJFF() {
        IMessageManager iMessageManager;
        this.b = null;
        if ((this instanceof OnMessageListener) && (iMessageManager = this.c) != null) {
            iMessageManager.removeMessageListener((OnMessageListener) this);
        }
        this.a = null;
    }

    public final void LIZLLL(T view) {
        IMessageManager iMessageManager;
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        DataCenter dataCenter = view.getDataCenter();
        this.b = dataCenter;
        if (dataCenter != null) {
            iMessageManager = (IMessageManager) dataCenter.get("data_message_manager");
        } else {
            iMessageManager = null;
        }
        this.c = iMessageManager;
    }
}
