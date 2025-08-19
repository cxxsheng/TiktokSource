package X;

import android.net.Uri;
import android.view.View;
import com.bytedance.creativex.mediaimport.view.internal.bindhandler.ViewHolderSelectedHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FVL, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1FVL extends ViewHolderSelectedHandler<InterfaceC568000M9j> {
    public final /* synthetic */ C0LWV c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1FVL(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = InterfaceC547080LQx.LLLLIL;
    }

    @Override // X.InterfaceC547080LQx
    public String R91(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        return this.c.R91(data);
    }

    @Override // X.InterfaceC547080LQx
    public Uri Nq0(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.c.getClass();
        return data.getUri();
    }

    @Override // X.InterfaceC547080LQx
    public String n71(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.c.getClass();
        return data.getPath();
    }

    @Override // X.InterfaceC547080LQx
    public boolean nz0(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.c.getClass();
        return C0M9E.LIZLLL(data);
    }

    @Override // X.InterfaceC547080LQx
    public C0GRD us0(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.c.getClass();
        return data.getSourceType();
    }
}
