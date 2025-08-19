package X;

import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17O7, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17O7 implements InterfaceC1648280ssx {
    public final View LIZ;
    public final List<View> LIZIZ;
    public final TextView LIZJ;
    public final Function1<Integer, Unit> LIZLLL;
    public final int LJ;
    public Context LJFF;
    public C1438100nPx LJI;
    public final CompositeDisposable LJII;
    public boolean LJIIIIZZ;

    @Override // X.InterfaceC1648280ssx
    public final void onUnload() {
        C1438100nPx c1438100nPx = this.LJI;
        if (c1438100nPx != null) {
            c1438100nPx.LIZLLL();
        }
        this.LJFF = null;
        this.LJII.clear();
        this.LJI = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C17O7(View view, List<? extends View> actionViews, TextView updateView, Function1<? super Integer, Unit> function1, int i, Context context) {
        Intrinsics.checkNotNullParameter(actionViews, "actionViews");
        Intrinsics.checkNotNullParameter(updateView, "updateView");
        this.LIZ = view;
        this.LIZIZ = actionViews;
        this.LIZJ = updateView;
        this.LIZLLL = function1;
        this.LJ = i;
        this.LJFF = context;
        this.LJII = new CompositeDisposable();
        Iterator it = actionViews.iterator();
        while (it.hasNext()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) it.next(), new ACListenerS80S0100000_43(this, 150));
        }
        RxUtilKt.LIZIZ(C21180417nr.LIZ(C21171317mO.LIZJ, true).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 535), 893)), this.LJII);
    }
}
