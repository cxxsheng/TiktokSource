package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.slices.template.SlcTemplateView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CjY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326050CjY {
    public final Function2<ISlice, View, Unit> LIZ;
    public final FrameLayout LIZIZ;
    public final C326000CjT LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C326050CjY(Context context, SlcContext slcContext, Function2<? super ISlice, ? super View, Unit> onSliceViewCreated) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(slcContext, "slcContext");
        Intrinsics.checkNotNullParameter(onSliceViewCreated, "onSliceViewCreated");
        this.LIZ = onSliceViewCreated;
        FrameLayout frameLayout = new FrameLayout(context);
        this.LIZIZ = frameLayout;
        this.LIZJ = new C326000CjT(frameLayout, slcContext, new InterfaceC326020CjV() { // from class: X.0CjZ
            @Override // X.InterfaceC326020CjV
            public final void LIZ(ISlice slice) {
                Intrinsics.checkNotNullParameter(slice, "slice");
            }

            @Override // X.InterfaceC326020CjV
            public final void LIZIZ(ISlice slice, SlcTemplateView view) {
                Intrinsics.checkNotNullParameter(slice, "slice");
                Intrinsics.checkNotNullParameter(view, "view");
                this.LIZ.LIZ.invoke(slice, view);
            }
        });
    }
}
