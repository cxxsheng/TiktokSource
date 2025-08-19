package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxAction;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxActionPosition;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxActionTouchEventType;

/* renamed from: X.0Sn0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C735870Sn0 implements InterfaceC735860Smz {
    public static final C735870Sn0 LIZ = new C735870Sn0();
    public static final BoundingBoxAction LIZIZ = BoundingBoxAction.ROTATE;
    public static final int LIZJ = R.drawable.__res_0x7f085c96;
    public static final BoundingBoxActionPosition LIZLLL = BoundingBoxActionPosition.BR;
    public static final BoundingBoxActionTouchEventType LJ = BoundingBoxActionTouchEventType.ROTATE;

    @Override // X.InterfaceC735860Smz
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.InterfaceC735860Smz
    public final int LIZ() {
        return LIZJ;
    }

    @Override // X.InterfaceC735860Smz
    public final BoundingBoxActionTouchEventType LIZIZ() {
        return LJ;
    }

    @Override // X.InterfaceC735860Smz
    public final BoundingBoxAction getAction() {
        return LIZIZ;
    }

    @Override // X.InterfaceC735860Smz
    public final BoundingBoxActionPosition getPosition() {
        return LIZLLL;
    }
}
