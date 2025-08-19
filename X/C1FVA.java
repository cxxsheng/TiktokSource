package X;

import android.net.Uri;
import android.view.View;
import com.bytedance.creativex.mediaimport.view.internal.bindhandler.SelectionViewHolderThumbnailLoader;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FVA, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1FVA extends SelectionViewHolderThumbnailLoader<InterfaceC568000M9j, SimpleDraweeView> {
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
    public C1FVA(View itemView, Function1<? super RoundingParams, Unit> function1) {
        super(itemView, function1);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.e = InterfaceC547080LQx.LLLLIL;
    }
}
