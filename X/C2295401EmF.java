package X;

import Y.ACallableS436S0100000_50;
import android.view.View;
import bolts.Task;
import com.alibaba.android.vlayout.graduallyrender.GraduallyRenderComponent;
import com.alibaba.android.vlayout.graduallyrender.GraduallyRenderRecorder;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.monitor.TraceType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EmF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295401EmF implements GraduallyRenderComponent {
    public C1G9T LIZ;
    public final C1G9U LIZIZ;
    public final /* synthetic */ C2295391EmE LIZJ;

    @Override // com.alibaba.android.vlayout.graduallyrender.GraduallyRenderComponent
    public final GraduallyRenderRecorder getGraduallyRenderRecorder() {
        return this.LIZIZ;
    }

    @Override // com.alibaba.android.vlayout.graduallyrender.GraduallyRenderComponent
    public final View getView() {
        View view = this.LIZJ.LIZ.getView();
        Intrinsics.checkNotNull(view);
        return view;
    }

    @Override // com.alibaba.android.vlayout.graduallyrender.GraduallyRenderComponent
    public final View tryGetView() {
        return this.LIZJ.LIZ.getView();
    }

    @Override // com.alibaba.android.vlayout.graduallyrender.GraduallyRenderComponent
    public final int visibility() {
        C2295391EmE c2295391EmE = this.LIZJ;
        QModel qModel = c2295391EmE.LIZIZ;
        if (qModel == null) {
            return 8;
        }
        return c2295391EmE.LIZ.visibility(qModel);
    }

    @Override // com.alibaba.android.vlayout.graduallyrender.GraduallyRenderComponent
    public final void bind() {
        C2295391EmE c2295391EmE = this.LIZJ;
        System.currentTimeMillis();
        c2295391EmE.LIZ.getUiManager().bind(c2295391EmE.LIZ.getClass(), c2295391EmE.LIZIZ);
        System.currentTimeMillis();
        boolean z = this.LIZJ.LIZIZ instanceof SearchCardParams;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1G9U] */
    public C2295401EmF(final C2295391EmE c2295391EmE) {
        this.LIZJ = c2295391EmE;
        this.LIZIZ = new GraduallyRenderRecorder() { // from class: X.1G9U
            @Override // com.alibaba.android.vlayout.graduallyrender.GraduallyRenderRecorder
            public final void onBindEnd(long j, long j2, boolean z) {
                SearchCardParams searchCardParams;
                String str;
                if (!z) {
                    C2295401EmF c2295401EmF = this.LIZ;
                    C1G9T c1g9t = new C1G9T();
                    c2295401EmF.LIZ = c1g9t;
                    String strModuleName = c2295391EmE.LIZ.moduleName();
                    Intrinsics.checkNotNullParameter(strModuleName, "<set-?>");
                    c1g9t.LIZJ = strModuleName;
                    QModel qModel = c2295391EmE.LIZIZ;
                    if ((qModel instanceof SearchCardParams) && (searchCardParams = (SearchCardParams) qModel) != null) {
                        C1G9T c1g9t2 = this.LIZ.LIZ;
                        String str2 = "";
                        if (c1g9t2 != null) {
                            ItemMobParam itemMobParamLIZJ = searchCardParams.LIZJ();
                            if (itemMobParamLIZJ == null || (str = itemMobParamLIZJ.LJ) == null) {
                                str = "";
                            }
                            c1g9t2.LIZ = str;
                        }
                        C1G9T c1g9t3 = this.LIZ.LIZ;
                        if (c1g9t3 != null) {
                            String str3 = searchCardParams.B;
                            if (str3 == null) {
                                str3 = "";
                            }
                            c1g9t3.LIZIZ = str3;
                        }
                        C1G9T c1g9t4 = this.LIZ.LIZ;
                        if (c1g9t4 != null) {
                            c1g9t4.LIZLLL = j;
                        }
                        C2380391I0c c2380391I0cLJFF = searchCardParams.LJFF();
                        if (c2380391I0cLJFF != null) {
                            String str4 = searchCardParams.B;
                            if (str4 != null) {
                                str2 = str4;
                            }
                            C1G9V c1g9v = new C1G9V(str2, j, j2, str4);
                            c1g9v.LJFF = c2295391EmE.LIZ.moduleName();
                            c2380391I0cLJFF.Yk1(new C2380511I0o(c1g9v, TraceType.CARD_BIND));
                        }
                    }
                }
            }

            @Override // com.alibaba.android.vlayout.graduallyrender.GraduallyRenderRecorder
            public final void onMeasureEnd(long j, long j2, boolean z) {
                SearchCardParams searchCardParams;
                C2380391I0c c2380391I0cLJFF;
                String str;
                if (!z) {
                    C1G9T c1g9t = this.LIZ.LIZ;
                    if (c1g9t != null) {
                        c1g9t.LJ = j;
                    }
                    QModel qModel = c2295391EmE.LIZIZ;
                    if ((qModel instanceof SearchCardParams) && (searchCardParams = (SearchCardParams) qModel) != null && (c2380391I0cLJFF = searchCardParams.LJFF()) != null) {
                        String str2 = searchCardParams.B;
                        if (str2 == null) {
                            str = "";
                        } else {
                            str = str2;
                        }
                        C1G9V c1g9v = new C1G9V(str, j, j2, str2);
                        c1g9v.LJFF = c2295391EmE.LIZ.moduleName();
                        c2380391I0cLJFF.Yk1(new C2380511I0o(c1g9v, TraceType.CARD_MEASURE_LAYOUT));
                    }
                    C1G9T c1g9t2 = this.LIZ.LIZ;
                    if (c1g9t2 != null) {
                        Task.callInBackground(new ACallableS436S0100000_50(c1g9t2, 8));
                    }
                }
                this.LIZ.LIZ = null;
            }
        };
    }
}
