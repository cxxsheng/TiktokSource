package X;

import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LRM, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LRM extends C0LRL<InterfaceC568000M9j> {
    public final /* synthetic */ C0LWV b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0LRM(Function0<Unit> onFileNotExist) {
        super(onFileNotExist);
        Intrinsics.checkNotNullParameter(onFileNotExist, "onFileNotExist");
        this.b = InterfaceC547080LQx.LLLLIL;
    }

    @Override // X.InterfaceC547080LQx
    public String R91(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        return this.b.R91(data);
    }

    @Override // X.InterfaceC547080LQx
    public final Uri Nq0(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.b.getClass();
        return data.getUri();
    }

    @Override // X.InterfaceC547080LQx
    public final String n71(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.b.getClass();
        return data.getPath();
    }

    @Override // X.InterfaceC547080LQx
    public boolean nz0(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.b.getClass();
        return C0M9E.LIZLLL(data);
    }

    @Override // X.InterfaceC547080LQx
    public C0GRD us0(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.b.getClass();
        return data.getSourceType();
    }
}
