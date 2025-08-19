package X;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BnM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2219651BnM {
    public final InterfaceC2219661BnN LIZ;
    public View LIZIZ;
    public View LIZJ;
    public View LIZLLL;

    public C2219651BnM(Context context) {
        if (context != null) {
            if (C2271821DpJ.LJIIIZ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusViewProvider");
            }
            InterfaceC2219671BnO interfaceC2219671BnO = C2271821DpJ.LJIIIZ;
            if (interfaceC2219671BnO == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusViewProvider");
                interfaceC2219671BnO = null;
            }
            this.LIZ = interfaceC2219671BnO.LIZ();
            return;
        }
        throw new IllegalArgumentException("DmtStatusView.Builder:Context can not be null");
    }
}
