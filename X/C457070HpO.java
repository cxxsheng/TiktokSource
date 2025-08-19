package X;

import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ApkRequest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HpO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457070HpO implements InterfaceC457100HpR {
    public final /* synthetic */ C457040HpL LIZ;
    public final /* synthetic */ ApkRequest LIZIZ;

    public C457070HpO(C457040HpL c457040HpL, ApkRequest apkRequest) {
        this.LIZ = c457040HpL;
        this.LIZIZ = apkRequest;
    }

    @Override // X.InterfaceC457100HpR
    public final void LIZ(ApkRequest apkRequest, int i) {
        Intrinsics.checkNotNullParameter(apkRequest, "apkRequest");
        this.LIZ.LIZ(this.LIZIZ, i);
    }
}
