package X;

import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.goldbooster_api.taskpage.ITaskPage;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fkn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class ViewOnClickListenerC1143500fkn extends AbstractC1143540fkr implements View.OnClickListener {
    public static final int j = C1143520fkp.LIZ();
    public final Fragment d;
    public final String e;
    public final ITaskPage f;
    public final Lazy g;
    public final C1143700fl7 h;
    public final Lazy i;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1143500fkn.class.getName());
            LIZIZ(this, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(X.ViewOnClickListenerC1143500fkn r20, android.view.View r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 970
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1143500fkn.LIZIZ(X.0fkn, android.view.View):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC1143500fkn(Fragment fragment, FrameLayout viewGroup, C1143790flG c1143790flG) {
        super(viewGroup);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.d = fragment;
        this.e = "feed";
        this.f = c1143790flG;
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(285));
        this.h = C1143680fl5.LIZ;
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(286));
    }
}
