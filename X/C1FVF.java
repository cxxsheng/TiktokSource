package X;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewVideoPageView;
import com.facebook.drawee.view.SimpleDraweeView;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FVF, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FVF extends BasePreviewVideoPageView<InterfaceC568000M9j, SimpleDraweeView> {

    /* renamed from: J, reason: collision with root package name */
    public final /* synthetic */ C0LWV f4877J;

    @Override // X.InterfaceC547080LQx
    public String R91(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        return this.f4877J.R91(data);
    }

    public final int LJJ(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.f4877J.getClass();
        return data.getHeight();
    }

    public final int LJJI(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.f4877J.getClass();
        return data.getWidth();
    }

    @Override // X.InterfaceC547080LQx
    public final Uri Nq0(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.f4877J.getClass();
        return data.getUri();
    }

    @Override // X.InterfaceC547080LQx
    public final String n71(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.f4877J.getClass();
        return data.getPath();
    }

    @Override // X.InterfaceC547080LQx
    public boolean nz0(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.f4877J.getClass();
        return C0M9E.LIZLLL(data);
    }

    @Override // X.InterfaceC547080LQx
    public C0GRD us0(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.f4877J.getClass();
        return data.getSourceType();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1FVF(Context context, LifecycleOwner lifecycle, C0MAV c0mav, List validators, Function2 function2, Function1 function1, Function0 videoPlayerProvider) {
        super(context, lifecycle, c0mav, null, false, validators, function2, function1, videoPlayerProvider);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(validators, "validators");
        Intrinsics.checkNotNullParameter(videoPlayerProvider, "videoPlayerProvider");
        this.f4877J = InterfaceC547080LQx.LLLLIL;
    }
}
