package X;

import com.bytedance.android.live.room.api.screenrotation.entrance.IRotateEntrance;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Qr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1903007Qr extends AbstractC1902907Qq implements Observer<KVData> {
    public final String d = "LandVisibleCommonJudge";
    public boolean e;

    @Override // X.InterfaceC1903107Qs
    public final String getTag() {
        return this.d;
    }

    @Override // X.AbstractC1902907Qq, X.InterfaceC1903107Qs
    public final void onUnload() {
        DataCenter dataCenterLIZIZ;
        super.onUnload();
        InterfaceC1903307Qu interfaceC1903307Qu = this.a;
        if (interfaceC1903307Qu != null && (dataCenterLIZIZ = interfaceC1903307Qu.LIZIZ()) != null) {
            dataCenterLIZIZ.removeObserver(this);
        }
    }

    @Override // X.InterfaceC1903107Qs
    public final boolean LIZIZ(IRotateEntrance entrance) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        return !this.e;
    }

    @Override // X.AbstractC1902907Qq
    public final void LIZLLL(InterfaceC1903307Qu session) {
        Intrinsics.checkNotNullParameter(session, "session");
        DataCenter dataCenterLIZIZ = session.LIZIZ();
        if (dataCenterLIZIZ != null) {
            dataCenterLIZIZ.observe("data_keyboard_status", this);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        boolean zAreEqual;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 1060055221 && key.equals("data_keyboard_status")) {
            if (kVData != null) {
                zAreEqual = Intrinsics.areEqual(kVData.getData(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            this.e = zAreEqual;
            this.b.LIZ();
        }
    }
}
