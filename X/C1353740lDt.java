package X;

import Y.AObjectS166S0100000_29;
import android.graphics.drawable.ColorDrawable;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.toolbar.ToolbarSection;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lDt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1353740lDt extends AbsToolbarItemConfiguration {
    public static final C1395120mId q = new C0RDW() { // from class: X.0mId
        public final ToolbarSection a = ToolbarSection.SECTION_PERMANENT;
        public final C1395130mIe b = C1395130mIe.LIZ;

        @Override // X.C0RDW
        public final String getConfName() {
            return "decoration";
        }

        @Override // X.C0RDW
        public final int getOrdinal() {
            return 1026;
        }

        @Override // X.C0RDW
        public final InterfaceC696350RDa getExperiment() {
            return this.b;
        }

        @Override // X.C0RDW
        public final ToolbarSection getSection() {
            return this.a;
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public final LifecycleOwner f3261m;
    public final ObjectContainer n;
    public boolean o;
    public final AObjectS166S0100000_29 p;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f11079d;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f083187;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f11079d;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return q;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        return this.o;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        LJIIJ().gq0().observe(this.f3261m, this.p);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0mId] */
    static {
        ColorDrawable colorDrawable = new ColorDrawable();
        colorDrawable.setColor(-1);
        colorDrawable.setAlpha(NitaOptAB.OPEN_ALL);
    }

    public C1353740lDt(LifecycleOwner parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.f3261m = parentScene;
        this.n = diContainer;
        this.p = new AObjectS166S0100000_29(this, 214);
    }
}
