package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.hangout.feed.context.PageContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AGH, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AGH<Response, ReqParam> {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final PageContext LIZ;
    public final int LIZIZ;
    public final C1AF8<Response, ReqParam> LIZJ;
    public final List<InterfaceC431290Gou<Aweme, Response>> LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final List<C1AFB> LJI;
    public final C1AFC<RecyclerView.ViewHolder> LJII;
    public final C1AFC<RecyclerView.ViewHolder> LJIIIIZZ;
    public final int LJIIIZ;
    public final boolean LJIIJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1AGH(PageContext pageContext, int i, C1AF8<Response, ReqParam> repository, List<? extends InterfaceC431290Gou<Aweme, Response>> responseInterceptors, boolean z, boolean z2, List<? extends C1AFB> otherFeedVHConfigs, C1AFC<RecyclerView.ViewHolder> refreshVHConfig, C1AFC<RecyclerView.ViewHolder> appendVHConfig, int i2, boolean z3) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(responseInterceptors, "responseInterceptors");
        Intrinsics.checkNotNullParameter(otherFeedVHConfigs, "otherFeedVHConfigs");
        Intrinsics.checkNotNullParameter(refreshVHConfig, "refreshVHConfig");
        Intrinsics.checkNotNullParameter(appendVHConfig, "appendVHConfig");
        this.LIZ = pageContext;
        this.LIZIZ = i;
        this.LIZJ = repository;
        this.LIZLLL = responseInterceptors;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = otherFeedVHConfigs;
        this.LJII = refreshVHConfig;
        this.LJIIIIZZ = appendVHConfig;
        this.LJIIIZ = i2;
        this.LJIIJ = z3;
    }
}
