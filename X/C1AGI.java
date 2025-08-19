package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.hangout.feed.context.PageContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AGI, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AGI<Response, ReqParam> {
    public final PageContext LIZ;
    public final int LIZIZ;
    public final C1AF8<Response, ReqParam> LIZJ;
    public final List<InterfaceC431290Gou<Aweme, Response>> LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final List<C1AFB> LJI;
    public C1AFC<RecyclerView.ViewHolder> LJII;
    public C1AFC<RecyclerView.ViewHolder> LJIIIIZZ;
    public final int LJIIIZ;
    public boolean LJIIJ;

    public final void LIZ(C1AFB config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ((ArrayList) this.LJI).add(config);
    }

    public C1AGI(PageContext pageContext, C1AHT repository) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.LIZ = pageContext;
        this.LIZIZ = R.id.omc;
        this.LIZJ = repository;
        this.LIZLLL = new ArrayList();
        this.LJ = true;
        this.LJFF = true;
        this.LJI = new ArrayList();
        this.LJII = new C1AFC<>();
        this.LJIIIIZZ = new C1AFC<>();
        this.LJIIIZ = -1;
        this.LJIIJ = true;
    }
}
