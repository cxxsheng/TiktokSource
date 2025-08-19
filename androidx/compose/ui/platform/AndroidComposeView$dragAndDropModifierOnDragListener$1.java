package androidx.compose.ui.platform;

import X.C0FBQ;
import X.C0FBR;
import X.C373280EdX;
import X.C387000Ezf;
import X.InterfaceC388360F4l;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Point;
import android.os.Build;
import android.view.View;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes54.dex */
public /* synthetic */ class AndroidComposeView$dragAndDropModifierOnDragListener$1 extends FunctionReferenceImpl implements Function3<C0FBR, C387000Ezf, Function1<? super InterfaceC388360F4l, ? extends Unit>, Boolean> {
    public AndroidComposeView$dragAndDropModifierOnDragListener$1(Object obj) {
        super(3, obj, AndroidComposeView.class, "startDrag", "startDrag-12SF9DM(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* synthetic */ Boolean invoke(C0FBR c0fbr, C387000Ezf c387000Ezf, Function1<? super InterfaceC388360F4l, ? extends Unit> function1) {
        return m70invoke12SF9DM(c0fbr, c387000Ezf.LIZ, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0FAy, android.view.View$DragShadowBuilder] */
    /* renamed from: invoke-12SF9DM, reason: not valid java name */
    public final Boolean m70invoke12SF9DM(C0FBR c0fbr, final long j, final Function1<? super InterfaceC388360F4l, Unit> function1) {
        boolean zStartDrag;
        View view = (View) this.receiver;
        Resources resources = view.getContext().getResources();
        final C373280EdX c373280EdX = new C373280EdX(resources.getDisplayMetrics().density, resources.getConfiguration().fontScale);
        ?? r2 = new View.DragShadowBuilder(c373280EdX, j, function1) { // from class: X.0FAy
            public final InterfaceC371120Ea3 LIZ;
            public final long LIZIZ;
            public final Function1<InterfaceC388360F4l, Unit> LIZJ;

            @Override // android.view.View.DragShadowBuilder
            public final void onDrawShadow(Canvas canvas) {
                C389960FAp c389960FAp = new C389960FAp();
                InterfaceC371120Ea3 interfaceC371120Ea3 = this.LIZ;
                long j2 = this.LIZIZ;
                LayoutDirection layoutDirection = LayoutDirection.Ltr;
                Canvas canvas2 = C0FB8.LIZ;
                C392700FLd c392700FLd = new C392700FLd();
                c392700FLd.LIZ = canvas;
                Function1<InterfaceC388360F4l, Unit> function12 = this.LIZJ;
                C389980FAr c389980FAr = c389960FAp.a;
                InterfaceC371120Ea3 interfaceC371120Ea32 = c389980FAr.LIZ;
                LayoutDirection layoutDirection2 = c389980FAr.LIZIZ;
                InterfaceC372460EcD interfaceC372460EcD = c389980FAr.LIZJ;
                long j3 = c389980FAr.LIZLLL;
                c389980FAr.LIZ = interfaceC371120Ea3;
                c389980FAr.LIZIZ = layoutDirection;
                c389980FAr.LIZJ = c392700FLd;
                c389980FAr.LIZLLL = j2;
                c392700FLd.save();
                function12.invoke(c389960FAp);
                c392700FLd.restore();
                C389980FAr c389980FAr2 = c389960FAp.a;
                c389980FAr2.LIZ = interfaceC371120Ea32;
                c389980FAr2.LIZIZ = layoutDirection2;
                c389980FAr2.LIZJ = interfaceC372460EcD;
                c389980FAr2.LIZLLL = j3;
            }

            @Override // android.view.View.DragShadowBuilder
            public final void onProvideShadowMetrics(Point point, Point point2) {
                InterfaceC371120Ea3 interfaceC371120Ea3 = this.LIZ;
                point.set(interfaceC371120Ea3.LJJIJIIJIL(interfaceC371120Ea3.LJLJLJ(C387000Ezf.LIZLLL(this.LIZIZ))), interfaceC371120Ea3.LJJIJIIJIL(interfaceC371120Ea3.LJLJLJ(C387000Ezf.LIZIZ(this.LIZIZ))));
                point2.set(point.x / 2, point.y / 2);
            }

            {
                this.LIZ = c373280EdX;
                this.LIZIZ = j;
                this.LIZJ = function1;
            }
        };
        if (Build.VERSION.SDK_INT >= 24) {
            zStartDrag = C0FBQ.LIZ.LIZ(view, c0fbr, r2);
        } else {
            c0fbr.getClass();
            zStartDrag = view.startDrag(null, r2, null, 0);
        }
        return Boolean.valueOf(zStartDrag);
    }
}
