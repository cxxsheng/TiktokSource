package X;

import com.ss.android.ugc.aweme.arch.model.DataModel;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.CharRange;

/* renamed from: X.0dCB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1045160dCB extends DataModel<CommentChangeEvent> implements InterfaceC1045800dDD, InterfaceC1045490dCi<CommentChangeEvent> {
    public static final CharRange g = new CharRange('a', 'z');
    public static long h;
    public final String d;
    public String e;
    public boolean f;

    public abstract Comment LJ(Comment comment);

    public abstract C1045200dCF LJFF(String str);

    public abstract int LJI(String str);

    public abstract CommentRoot<?> LJII();

    public abstract List<Comment> LJIIIIZZ();

    public abstract int LJIIIZ();

    public abstract int LJIIJ(String str);

    public abstract List<Comment> LJIIJJI(String str);

    public abstract boolean LJIIL(String str, String str2);

    public abstract boolean LJIILIIL(Comment comment);

    public abstract int LJIILJJIL();

    public void LJIILL() {
    }

    public abstract void LJIILLIIL(String str);

    public abstract void LJIIZILJ(Comment comment);

    public abstract void LJIJ(CommentRoot<?> commentRoot);

    @Override // X.InterfaceC1045800dDD
    public String getSessionId() {
        return this.d;
    }

    public final void LIZLLL() {
        if (this.f) {
            return;
        }
        this.f = true;
        String sessionId = getSessionId();
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C1045260dCL.LIZ.remove(sessionId);
        LJIILL();
    }

    public AbstractC1045160dCB(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.d = sessionId;
        this.e = "DEFAULT";
    }

    @Override // X.InterfaceC1045490dCi
    public final void LIZIZ(AbstractC1043660d9l e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C23454090v<E> c23454090v = this.b;
        c23454090v.getClass();
        c23454090v.LIZIZ.tryEmit(e);
    }

    @Override // X.InterfaceC1045490dCi
    public final void LIZ(C08TW e) {
        Intrinsics.checkNotNullParameter(e, "e");
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            ((InterfaceC1045500dCj) it.next()).LIZ(e);
        }
    }
}
