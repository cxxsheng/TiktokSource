package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewPageView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FVE, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FVE extends AbstractC2312031FVe<InterfaceC568000M9j, SimpleDraweeView> {
    public final /* synthetic */ C0LWV w;

    @Override // X.InterfaceC547080LQx
    public String R91(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        return this.w.R91(data);
    }

    public final int LJIJJ(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.w.getClass();
        return data.getHeight();
    }

    public final int LJIJJLI(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.w.getClass();
        return data.getWidth();
    }

    @Override // X.InterfaceC547080LQx
    public final Uri Nq0(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.w.getClass();
        return data.getUri();
    }

    @Override // X.InterfaceC547080LQx
    public final String n71(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.w.getClass();
        return data.getPath();
    }

    @Override // X.InterfaceC547080LQx
    public boolean nz0(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.w.getClass();
        return C0M9E.LIZLLL(data);
    }

    @Override // X.InterfaceC547080LQx
    public C0GRD us0(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.w.getClass();
        return data.getSourceType();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1FVE(final Context context, final LifecycleOwner lifecycle, final C0MAV c0mav, final List validators, final Function2 function2, final Function1 function1) {
        final ViewGroup viewGroup = null;
        final boolean z = false;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(validators, "validators");
        new BasePreviewPageView<DATA>(context, lifecycle, c0mav, viewGroup, z, validators, function2, function1) { // from class: X.1FVe
            public final C2312041FVf u;
            public IMAGE_VIEW v;

            @Override // com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewPageView
            public final boolean LJIILL() {
                return this.u.LIZ;
            }

            @Override // com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewPageView
            public final C0QYW LJIIZILJ() {
                return this.u.LIZLLL;
            }

            @Override // com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewPageView
            public final C0QYP LJIILIIL() {
                C0QYP c0qyp = this.u.LIZJ;
                if (c0qyp == null) {
                    return super.LJIILIIL();
                }
                return c0qyp;
            }

            @Override // com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewPageView
            public final void LJIIIZ() {
                super.LJIIIZ();
                ViewGroup content = LJFF();
                Intrinsics.checkNotNullParameter(content, "content");
                IMAGE_VIEW image_view = (IMAGE_VIEW) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.image_view);
                Intrinsics.checkNotNullExpressionValue(image_view, "findViewById(...)");
                this.v = image_view;
            }

            @Override // com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewPageView
            public final void LJIIL(DATA data) {
                this.h.onNext(data);
                View view = this.n;
                if (view != null) {
                    C0U20.LIZIZ(view, true);
                }
                IMAGE_VIEW image_view = this.v;
                if (image_view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageView");
                    image_view = null;
                }
                C0U20.LIZIZ(image_view, false);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:46:0x010f  */
            @Override // com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewPageView
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIIJJI(android.net.Uri r14, java.lang.Object r15) {
                /*
                    Method dump skipped, instructions count: 277
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2312031FVe.LJIIJJI(android.net.Uri, java.lang.Object):void");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, lifecycle, c0mav, viewGroup, z, function2, validators);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                Intrinsics.checkNotNullParameter(validators, "validators");
                C2312041FVf c2312041FVf = new C2312041FVf(0);
                this.u = c2312041FVf;
                if (function1 != null) {
                    function1.invoke(c2312041FVf);
                }
            }
        };
        this.w = InterfaceC547080LQx.LLLLIL;
    }
}
