package X;

import android.net.Uri;
import android.view.View;
import com.bytedance.creativex.mediaimport.view.internal.bindhandler.ViewHolderThumbnailLoader;
import com.facebook.drawee.view.SimpleDraweeView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FVH, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1FVH extends ViewHolderThumbnailLoader<InterfaceC568000M9j, C1FVM, SimpleDraweeView> {
    public final /* synthetic */ C0LWV e;

    @Override // X.InterfaceC547080LQx
    public String R91(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        return this.e.R91(data);
    }

    @Override // X.InterfaceC547080LQx
    public Uri Nq0(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.e.getClass();
        return data.getUri();
    }

    @Override // X.InterfaceC547080LQx
    public final String n71(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.e.getClass();
        return data.getPath();
    }

    @Override // X.InterfaceC547080LQx
    public boolean nz0(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.e.getClass();
        return C0M9E.LIZLLL(data);
    }

    @Override // X.InterfaceC547080LQx
    public C0GRD us0(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.e.getClass();
        return data.getSourceType();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1FVH(View itemView, C1FVV viewConfigure) {
        super(itemView, viewConfigure);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewConfigure, "viewConfigure");
        this.e = InterfaceC547080LQx.LLLLIL;
    }
}
