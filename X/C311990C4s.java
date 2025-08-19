package X;

import android.content.Context;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C4s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C311990C4s extends AbstractC312010C4u {
    public final InterfaceC314510CEk LIZLLL;
    public final C0C8C LJ;
    public final C312000C4t LJFF;

    @Override // X.AbstractC312010C4u
    public final void LIZJ() {
        C0C7H.LJIIJ().LJI(this.LJFF);
    }

    @Override // X.AbstractC312010C4u
    public final void LIZLLL() {
        super.LIZLLL();
        C0C7H.LJIIJ().LJIIIZ(this.LJFF);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0298  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(X.C668030Q2c r20, X.C0C3W r21) {
        /*
            Method dump skipped, instructions count: 864
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C311990C4s.LJI(X.0Q2c, X.0C3W):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0C4t] */
    public C311990C4s(Context context, DataCenter dataCenter, InterfaceC314510CEk service, C0C8C c0c8c) {
        super(context, dataCenter);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZLLL = service;
        this.LJ = c0c8c;
        this.LJFF = new InterfaceC1698806eF() { // from class: X.0C4t
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                Integer num = (Integer) obj;
                if (num != null) {
                    C311990C4s c311990C4s = this.a;
                    int iIntValue = num.intValue();
                    InterfaceC314510CEk interfaceC314510CEk = c311990C4s.LIZLLL;
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("apply_state", Integer.valueOf(iIntValue));
                    interfaceC314510CEk.X3("apply_waiting_dialog", jsonObject, "apply_state", false);
                }
            }
        };
    }
}
