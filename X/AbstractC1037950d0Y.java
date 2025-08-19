package X;

import android.graphics.Rect;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;

/* renamed from: X.0d0Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1037950d0Y extends AbstractC1040350d4Q<C1037960d0Z> {
    public final boolean LJI = true;

    @Override // X.AbstractC1040350d4Q
    public final boolean LJIIJ() {
        return this.LJI;
    }

    @Override // X.AbstractC1040350d4Q
    public final InterfaceC961310b0w LJIJJ(Object obj, Object obj2) {
        CommentItemViewState commentItemViewState;
        Rect rect = null;
        if (obj instanceof CommentItemViewState) {
            commentItemViewState = (CommentItemViewState) obj;
        } else {
            commentItemViewState = null;
        }
        if (obj2 instanceof Rect) {
            rect = (Rect) obj2;
        }
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z == null) {
            c1037960d0Z = new C1037960d0Z();
        }
        c1037960d0Z.LIZ = commentItemViewState;
        c1037960d0Z.LIZIZ = rect;
        return c1037960d0Z;
    }
}
