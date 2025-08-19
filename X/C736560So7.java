package X;

import Y.AObjectS155S0100000_17;
import android.R;
import android.app.Activity;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.property.VideoCoverEditUsePixelTemplateAB;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniScenario;
import com.ss.android.ugc.aweme.tools.infini.core.window.FusionVideoCoverEditWindowSizeStrategy;
import com.ss.android.ugc.aweme.tools.infini.core.window.ImageCoverEditWindowSizeStrategy;
import com.ss.android.ugc.aweme.tools.infini.core.window.ImagePreviewWindowSizeStrategy;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniPreviewWindowSizeManager;
import com.ss.android.ugc.aweme.tools.infini.core.window.VideoCoverEditWindowSizeStrategy;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0So7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736560So7 {
    public static final /* synthetic */ int LJI = 0;
    public final Activity LIZ;
    public final Function1<C736770SoS, Unit> LIZIZ;
    public final InfiniPreviewWindowSizeManager LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final AObjectS155S0100000_17 LJFF;

    public final void LIZJ() {
        if (this.LJ) {
            this.LJ = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int LIZ() {
        return ((C736460Snx) this.LIZJ.LIZJ.getValue()).LJII;
    }

    public final void LIZIZ() {
        View viewFindViewById;
        C736570So8 c736570So8;
        InfiniPreviewWindowSizeManager infiniPreviewWindowSizeManager = this.LIZJ;
        if (infiniPreviewWindowSizeManager != null && (c736570So8 = infiniPreviewWindowSizeManager.LIZJ) != null) {
            c736570So8.removeObserver(this.LJFF);
        }
        InfiniPreviewWindowSizeManager infiniPreviewWindowSizeManager2 = this.LIZJ;
        if (infiniPreviewWindowSizeManager2 != null && (viewFindViewById = infiniPreviewWindowSizeManager2.LIZ.findViewById(R.id.content)) != null) {
            viewFindViewById.removeOnLayoutChangeListener((View.OnLayoutChangeListener) infiniPreviewWindowSizeManager2.LJ.getValue());
        }
    }

    public final void LIZLLL() {
        C736570So8 c736570So8;
        if (this.LIZLLL) {
            this.LIZLLL = false;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(this.LIZ.getWindow(), 1024);
            C706790RhC.LJ(this.LIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(this.LIZ.getWindow(), ViewCompat.MEASURED_STATE_MASK);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.LIZ.getWindow()).setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            InfiniPreviewWindowSizeManager infiniPreviewWindowSizeManager = this.LIZJ;
            if (infiniPreviewWindowSizeManager != null && (c736570So8 = infiniPreviewWindowSizeManager.LIZJ) != null) {
                c736570So8.observeForever(this.LJFF);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C736560So7(Activity context, CreationData creationData, InfiniScenario scenario, boolean z, Function1<? super C736770SoS, Unit> modify) {
        InterfaceC736660SoH strategy;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        Intrinsics.checkNotNullParameter(modify, "modify");
        this.LIZ = context;
        this.LIZIZ = modify;
        InfiniPreviewWindowSizeManager infiniPreviewWindowSizeManager = new InfiniPreviewWindowSizeManager(context);
        this.LIZJ = infiniPreviewWindowSizeManager;
        this.LIZLLL = true;
        this.LJ = true;
        if (scenario == InfiniScenario.COVER_EDIT && CoverExtKt.LJIJJ(creationData)) {
            if (VideoCoverEditUsePixelTemplateAB.LIZ() && CoverExtKt.LJIIJJI(creationData)) {
                if (CoverFusionExperiment.INSTANCE.coverEditEnable()) {
                    strategy = FusionVideoCoverEditWindowSizeStrategy.LIZ;
                } else {
                    strategy = VideoCoverEditWindowSizeStrategy.LIZ;
                }
            } else {
                strategy = ImageCoverEditWindowSizeStrategy.LIZ;
            }
            Intrinsics.checkNotNullParameter(strategy, "strategy");
            infiniPreviewWindowSizeManager.LIZIZ = strategy;
        } else if (z) {
            C2276571Dwy strategy2 = C2276571Dwy.LIZ;
            Intrinsics.checkNotNullParameter(strategy2, "strategy");
            infiniPreviewWindowSizeManager.LIZIZ = strategy2;
        } else if (creationData != null && C1920960zyl.LIZIZ(creationData)) {
            ImagePreviewWindowSizeStrategy strategy3 = ImagePreviewWindowSizeStrategy.LIZ;
            Intrinsics.checkNotNullParameter(strategy3, "strategy");
            infiniPreviewWindowSizeManager.LIZIZ = strategy3;
        } else {
            C2276551Dww strategy4 = C2276551Dww.LIZ;
            Intrinsics.checkNotNullParameter(strategy4, "strategy");
            infiniPreviewWindowSizeManager.LIZIZ = strategy4;
        }
        new Object() { // from class: X.01J6
            public final boolean LIZ = false;

            public final Object[] LIZ() {
                return new Object[]{Boolean.valueOf(this.LIZ)};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C01J6) {
                    return CheckNpe.checkEqual(((C01J6) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("InfiniPreviewWindowSizeManagerConfig:%s", LIZ());
            }
        };
        infiniPreviewWindowSizeManager.LIZ("init");
        View viewFindViewById = infiniPreviewWindowSizeManager.LIZ.findViewById(R.id.content);
        if (viewFindViewById != null) {
            viewFindViewById.removeOnLayoutChangeListener((View.OnLayoutChangeListener) infiniPreviewWindowSizeManager.LJ.getValue());
            viewFindViewById.addOnLayoutChangeListener((View.OnLayoutChangeListener) infiniPreviewWindowSizeManager.LJ.getValue());
        }
        this.LJFF = new AObjectS155S0100000_17(this, 48);
    }
}
