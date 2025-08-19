package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.comment.core.presenter.BaseCommentPresenter;
import com.ss.android.ugc.aweme.o.comment.core.uimodule.CommentUIModule;
import com.ss.android.ugc.aweme.o.comment.iconstyle.IconCommentOrientation;
import com.ss.android.ugc.aweme.o.comment.iconstyle.IconCommentUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14KW, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14KW {
    public final String LIZ;
    public final int LIZIZ;
    public IconCommentOrientation LIZJ;
    public Function2<? super QModel, ? super Context, ? extends Drawable> LIZLLL;
    public Function2<? super QModel, ? super Long, String> LJ;
    public Function1<? super QModel, ? extends DuxTextView.TextSpec> LJFF;
    public Function4<? super QModel, ? super ConstraintLayout, ? super DuxImageView, ? super DuxTextView, Unit> LJI;
    public Function2<? super QModel, ? super Boolean, Unit> LJII;
    public final List<QUIModule> LJIIIIZZ;
    public final List<QIPresenter> LJIIIZ;
    public Integer LJIIJ;

    public final CommentUIModule LIZIZ() {
        C20289514Kk c20289514Kk = new C20289514Kk(this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJIIJ, this.LJII);
        ((ArrayList) this.LJIIIIZZ).add(0, new IconCommentUIModule(c20289514Kk));
        return new CommentUIModule(this.LIZIZ, this.LIZ, this.LJIIIZ, this.LJIIIIZZ);
    }

    public final void LIZ(BaseCommentPresenter baseCommentPresenter) {
        if (baseCommentPresenter != null && !((ArrayList) this.LJIIIZ).contains(baseCommentPresenter)) {
            ((ArrayList) this.LJIIIZ).add(baseCommentPresenter);
        }
    }

    public C14KW(String hostName, int i) {
        Intrinsics.checkNotNullParameter(hostName, "hostName");
        this.LIZ = hostName;
        this.LIZIZ = i;
        this.LIZJ = IconCommentOrientation.VERTICAL;
        this.LJIIIIZZ = new ArrayList();
        this.LJIIIZ = new ArrayList();
    }
}
