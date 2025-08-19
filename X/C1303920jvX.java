package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.DataStreamBridge;

/* renamed from: X.0jvX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1303920jvX extends MutableLiveData<Integer> {
    public boolean a;
    public DataStreamBridge b = new DataStreamBridge() { // from class: X.0jvY
        public int LIZ;

        @Override // com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.DataStreamBridge
        public final int getValue() {
            return this.LIZ;
        }

        @Override // com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.DataStreamBridge
        public final void setValue(int i) {
            this.LIZ = i;
        }

        @Override // com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.DataStreamBridge
        public final void setValue(int i, boolean z) {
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
        this.b.setValue(i, z);
        super.setValue(Integer.valueOf(i));
    }
}
