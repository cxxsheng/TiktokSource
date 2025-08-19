package X;

import androidx.lifecycle.MutableLiveData;

/* renamed from: X.0jv9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1303680jv9 extends MutableLiveData<Integer> {
    public boolean a;
    public InterfaceC1303690jvA b = new InterfaceC1303690jvA() { // from class: X.0jvB
        public int LIZ;

        @Override // X.InterfaceC1303690jvA
        public final int getValue() {
            return this.LIZ;
        }

        @Override // X.InterfaceC1303690jvA
        public final void LIZ(int i) {
            this.LIZ = i;
        }

        @Override // X.InterfaceC1303690jvA
        public final void setValue(int i) {
            this.LIZ = i;
        }
    };

    @Override // androidx.lifecycle.LiveData
    public final Object getValue() {
        return Integer.valueOf(this.b.getValue());
    }

    public final void LIZ(int i) {
        this.b.setValue(i);
        super.setValue(Integer.valueOf(i));
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final /* bridge */ /* synthetic */ void setValue(Object obj) {
        LIZ(((Number) obj).intValue());
    }

    public final void LIZIZ(int i, boolean z) {
        this.b.LIZ(i);
        super.setValue(Integer.valueOf(i));
    }
}
