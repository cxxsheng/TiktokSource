package X;

import android.os.Message;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0jST, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1285900jST {
    public final List<InterfaceC1286250jT2> mObservers = new ArrayList();
    public List<InterfaceC1286250jT2> mRemoveObservers = new ArrayList();
    public List<InterfaceC1286250jT2> mAddObservers = new ArrayList();
    public volatile boolean haveRemove = false;
    public volatile boolean haveAdd = false;

    public void setup(Object obj) {
    }

    public void addMessageObserver(InterfaceC1286250jT2 interfaceC1286250jT2) {
        synchronized (this.mObservers) {
            if (interfaceC1286250jT2 != null) {
                if (!this.mAddObservers.contains(interfaceC1286250jT2)) {
                    this.mAddObservers.add(interfaceC1286250jT2);
                    this.haveAdd = true;
                }
            }
        }
    }

    public void removeMessageObserver(InterfaceC1286250jT2 interfaceC1286250jT2) {
        synchronized (this.mObservers) {
            if (interfaceC1286250jT2 != null) {
                if (!this.mRemoveObservers.contains(interfaceC1286250jT2)) {
                    this.mRemoveObservers.add(interfaceC1286250jT2);
                    this.haveRemove = true;
                }
            }
        }
    }

    public void messageDispatchStarting(String str) {
        if (this.haveAdd) {
            synchronized (this.mObservers) {
                for (InterfaceC1286250jT2 interfaceC1286250jT2 : this.mAddObservers) {
                    if (!this.mObservers.contains(interfaceC1286250jT2)) {
                        this.mObservers.add(interfaceC1286250jT2);
                    }
                }
                this.mAddObservers.clear();
                this.haveAdd = false;
            }
        }
        for (InterfaceC1286250jT2 interfaceC1286250jT22 : this.mObservers) {
            if (interfaceC1286250jT22 != null) {
                interfaceC1286250jT22.LIZIZ(str);
            }
        }
    }

    public void messageDispatched(String str, Message message) {
        for (InterfaceC1286250jT2 interfaceC1286250jT2 : this.mObservers) {
            if (interfaceC1286250jT2 != null) {
                interfaceC1286250jT2.LIZ(str, message);
            }
        }
        if (this.haveRemove) {
            synchronized (this.mObservers) {
                for (InterfaceC1286250jT2 interfaceC1286250jT22 : this.mRemoveObservers) {
                    this.mObservers.remove(interfaceC1286250jT22);
                    this.mAddObservers.remove(interfaceC1286250jT22);
                }
                this.mRemoveObservers.clear();
                this.haveRemove = false;
            }
        }
    }
}
