package X;

import com.facebook.imagepipeline.memory.BasePool;

/* renamed from: X.0zAH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889660zAH implements InterfaceC1890790zC6 {
    public static C1889660zAH LIZ;

    @Override // X.InterfaceC1890790zC6
    public void onAlloc(int i) {
    }

    @Override // X.InterfaceC1890790zC6
    public void onFree(int i) {
    }

    @Override // X.InterfaceC1890790zC6
    public void onHardCapReached() {
    }

    @Override // X.InterfaceC1890790zC6
    public void onSoftCapReached() {
    }

    @Override // X.InterfaceC1890790zC6
    public void onValueRelease(int i) {
    }

    @Override // X.InterfaceC1890790zC6
    public void onValueReuse(int i) {
    }

    @Override // X.InterfaceC1890790zC6
    public void setBasePool(BasePool basePool) {
    }

    public static synchronized C1889660zAH getInstance() {
        if (LIZ == null) {
            LIZ = new C1889660zAH();
        }
        return LIZ;
    }
}
