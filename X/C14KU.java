package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggModule;
import com.ss.android.ugc.aweme.feed.quick.component.digg.icondigg.IconDiggModule;
import com.ss.android.ugc.aweme.feed.quick.component.digg.icondigg.IconDiggOrientation;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14KU, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14KU {
    public final String LIZ;
    public final int LIZIZ;
    public String LIZJ;
    public Function2<? super QModel, ? super C1062680deR, String> LIZLLL;
    public Function1<? super QModel, ? extends Drawable> LJ;
    public Function1<? super QModel, ? extends Drawable> LJFF;
    public Function1<? super QModel, Integer> LJI;
    public Function1<? super QModel, ? extends DuxTextView.TextSpec> LJII;
    public boolean LJIIIIZZ;
    public final List<QIPresenter> LJIIIZ;
    public IconDiggOrientation LJIIJ;
    public Function4<? super QModel, ? super ConstraintLayout, ? super ImageView, ? super DuxTextView, Unit> LJIIJJI;
    public Integer LJIIL;
    public final List<QUIModule> LJIILIIL;
    public final boolean LJIILJJIL;

    public final DiggModule LIZIZ() {
        String str = this.LIZJ;
        Function1<? super QModel, ? extends Drawable> function1 = this.LJ;
        Function1<? super QModel, ? extends Drawable> function12 = this.LJFF;
        Function2<? super QModel, ? super C1062680deR, String> function2 = this.LIZLLL;
        Function1<? super QModel, Integer> function13 = this.LJI;
        IconDiggOrientation iconDiggOrientation = this.LJIIJ;
        Function4<? super QModel, ? super ConstraintLayout, ? super ImageView, ? super DuxTextView, Unit> function4 = this.LJIIJJI;
        C14C1 c14c1 = new C14C1(str, iconDiggOrientation, function12, function1, function2, function13, this.LJII, this.LJIIIIZZ, function4, this.LJIILJJIL, this.LJIIL);
        ((ArrayList) this.LJIILIIL).add(0, new IconDiggModule(c14c1));
        return new DiggModule(this.LIZ, this.LIZIZ, this.LJIILIIL, this.LJIIIZ);
    }

    public final void LIZ(QIPresenter qIPresenter) {
        if (qIPresenter != null && !((ArrayList) this.LJIIIZ).contains(qIPresenter)) {
            ((ArrayList) this.LJIIIZ).add(qIPresenter);
        }
    }

    public C14KU(String hostName, int i) {
        Intrinsics.checkNotNullParameter(hostName, "hostName");
        this.LIZ = hostName;
        this.LIZIZ = i;
        this.LIZJ = "click_like";
        this.LJIIIZ = new ArrayList();
        this.LJIIJ = IconDiggOrientation.VERTICAL;
        this.LJIILIIL = new ArrayList();
        this.LJIILJJIL = true;
    }
}
