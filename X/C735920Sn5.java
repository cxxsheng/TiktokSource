package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxAction;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxActionPosition;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxActionTouchEventType;

/* renamed from: X.0Sn5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C735920Sn5 implements InterfaceC735860Smz {
    public static final C735920Sn5 LIZ = new C735920Sn5();
    public static final BoundingBoxAction LIZIZ = BoundingBoxAction.REPLACE;
    public static final int LIZJ = R.drawable.__res_0x7f085c95;
    public static final BoundingBoxActionPosition LIZLLL = BoundingBoxActionPosition.CUSTOM;
    public static final boolean LJ = true;
    public static final BoundingBoxActionTouchEventType LJFF = BoundingBoxActionTouchEventType.DOWN;

    @Override // X.InterfaceC735860Smz
    public final int LIZ() {
        return LIZJ;
    }

    @Override // X.InterfaceC735860Smz
    public final BoundingBoxActionTouchEventType LIZIZ() {
        return LJFF;
    }

    @Override // X.InterfaceC735860Smz
    public final boolean LIZJ() {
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
