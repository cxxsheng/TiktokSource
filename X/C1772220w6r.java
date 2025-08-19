package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.alligator.tools.now.camera.shoot.BaseFeatureComponent;
import com.bytedance.alligator.tools.now.camera.ui.ScrollableLinearLayout;
import com.bytedance.alligator.tools.now.camera.ui.TabHost;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentTabState;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w6r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1772220w6r extends BaseFeatureComponent {
    public final C1772630w7W LIZJ;
    public final NowCameraStageViewModel LIZLLL;
    public TabHost LJ;
    public FrameLayout LJFF;
    public ScrollableLinearLayout LJI;
    public View LJII;
    public boolean LJIIIIZZ;

    public final void LIZJ() {
        C1772630w7W c1772630w7W = this.LIZJ;
        Iterator it = ((ArrayList) c1772630w7W.LIZ).iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C1772480w7H c1772480w7H = (C1772480w7H) it.next();
            Function0<? extends MomentTabState> function0 = c1772630w7W.LIZJ;
            if (function0 != null && c1772480w7H.LIZIZ == function0.invoke()) {
                i = i2;
                break;
            }
            i2++;
        }
        TabHost tabHost = this.LJ;
        if (tabHost != null) {
            tabHost.LJ(i);
        }
    }

    public final MomentTabState LIZIZ(int i) {
        if (i < ((ArrayList) this.LIZJ.LIZIZ).size()) {
            return ((C1772480w7H) ((ArrayList) this.LIZJ.LIZIZ).get(i)).LIZIZ;
        }
        return MomentTabState.NEW_MOMENT;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1772220w6r(Context context, C1772630w7W tabManager, NowCameraStageViewModel stageViewModel) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabManager, "tabManager");
        Intrinsics.checkNotNullParameter(stageViewModel, "stageViewModel");
        this.LIZJ = tabManager;
        this.LIZLLL = stageViewModel;
    }
}
