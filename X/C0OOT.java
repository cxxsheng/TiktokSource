package X;

import android.content.Context;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OOT, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OOT extends C622910OOo {
    public final C0OOY LIZLLL;
    public final C0OOX LJ;
    public final C622890OOm LJFF;
    public final C0OOW LJI;
    public final C0OOS LJII;
    public final C0OOU LJIIIIZZ;
    public final C0OOV LJIIIZ;

    public static InterfaceC622900OOn LIZ(C621580OJl c621580OJl, List list) {
        Object next;
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC622900OOn) next).LIZIZ(c621580OJl)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (InterfaceC622900OOn) next;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0OOT(Context context, LivePromotionCardArgs argument) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.LIZLLL = new C0OOY(argument);
        this.LJ = new C0OOX(argument);
        this.LJFF = new C622890OOm(argument);
        this.LJI = new C0OOW();
        this.LJII = new C0OOS(argument);
        this.LJIIIIZZ = new C0OOU();
        this.LJIIIZ = new C0OOV(argument);
    }
}
