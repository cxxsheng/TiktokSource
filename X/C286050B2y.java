package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostFeed;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0B2y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C286050B2y extends ViewModel {
    public static final /* synthetic */ int j = 0;
    public final List<C2284211EMe> a;
    public final boolean b;
    public C2284211EMe c;
    public AbstractC285920B2l d;
    public Disposable e;
    public final ArrayList<AbstractC285920B2l> f;
    public final int g;
    public C286060B2z h;
    public int i;

    public C286050B2y() {
        boolean z = C289490BGe.LIZLLL;
        List<C2284211EMe> listLIZJ = C0B4J.LIZ().LIZJ();
        this.a = listLIZJ;
        this.b = ((IHostFeed) ServiceManager.LJIIJ(IHostFeed.class)).shouldDrawerMultiTab();
        this.f = new ArrayList<>();
        this.g = listLIZJ.size();
        this.i = -1;
    }
}
