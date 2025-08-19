package X;

import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.collect.core.BaseCollectPresenter;
import com.ss.android.ugc.aweme.o.collect.core.CollectUIModule;
import com.ss.android.ugc.aweme.o.collect.iconstyle.IconCollectOrientation;
import com.ss.android.ugc.aweme.o.collect.iconstyle.IconCollectUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l1I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1345930l1I {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public IconCollectOrientation LIZLLL;
    public Function1<? super QModel, ? extends DuxTextView.TextSpec> LJ;
    public final boolean LJFF;
    public Function2<? super QModel, ? super C1074740dxt, Unit> LJI;
    public final List<QIPresenter> LJII;
    public final List<QUIModule> LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;

    public final CollectUIModule LIZIZ() {
        C1345880l1D c1345880l1D = new C1345880l1D(this.LIZLLL, this.LJ, this.LJI, this.LJIIIZ, this.LJIIJ);
        String str = this.LIZ;
        String str2 = this.LIZJ;
        boolean z = this.LJFF;
        int i = this.LIZIZ;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new IconCollectUIModule(c1345880l1D));
        arrayList.addAll(this.LJIIIIZZ);
        return new CollectUIModule(str, str2, z, i, arrayList, this.LJII);
    }

    public final void LIZ(BaseCollectPresenter baseCollectPresenter) {
        if (!((ArrayList) this.LJII).contains(baseCollectPresenter)) {
            ((ArrayList) this.LJII).add(baseCollectPresenter);
        }
    }

    public C1345930l1I(String host, int i, String enterMethod) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = host;
        this.LIZIZ = i;
        this.LIZJ = enterMethod;
        this.LIZLLL = IconCollectOrientation.VERTICAL;
        this.LJFF = true;
        this.LJII = new ArrayList();
        this.LJIIIIZZ = new ArrayList();
        this.LJIIJ = true;
    }
}
