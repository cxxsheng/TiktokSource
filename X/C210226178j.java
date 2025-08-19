package X;

import com.bytedance.android.live.revlink.impl.pk.dialog.fragment.InteractPkRecordFragmentNew;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.178j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210226178j {
    /* JADX WARN: Multi-variable type inference failed */
    public static InteractPkRecordFragmentNew LIZ(InterfaceC210136174x interfaceC210136174x, DataCenter dataCenter, int i, int i2, boolean z, boolean z2) {
        IRoom room;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        InteractPkRecordFragmentNew interactPkRecordFragmentNew = new InteractPkRecordFragmentNew();
        interactPkRecordFragmentNew.e = new C210198177h(interactPkRecordFragmentNew);
        interactPkRecordFragmentNew.c = interfaceC210136174x;
        interactPkRecordFragmentNew.g = dataCenter;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.k6();
        } else {
            room = null;
        }
        interactPkRecordFragmentNew.h = room;
        interactPkRecordFragmentNew.o = new AnonymousClass1792();
        interactPkRecordFragmentNew.f6104m = i;
        interactPkRecordFragmentNew.p = "";
        interactPkRecordFragmentNew.q = null;
        interactPkRecordFragmentNew.r = null;
        interactPkRecordFragmentNew.s = i2;
        interactPkRecordFragmentNew.f6105t = z;
        interactPkRecordFragmentNew.l = z2;
        if (i2 == 1) {
            interactPkRecordFragmentNew.u = true;
        }
        Integer num = (Integer) new PluginProperty("live_pk_record_init_type", 0).LIZ();
        if (num != null && num.intValue() == 1) {
            interactPkRecordFragmentNew.s = 1;
        }
        if (!AnonymousClass1701.LIZ.LIZJ()) {
            interactPkRecordFragmentNew.s = 0;
        }
        return interactPkRecordFragmentNew;
    }
}
