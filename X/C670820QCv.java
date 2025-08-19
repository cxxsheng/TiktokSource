package X;

import com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel;
import com.bytedance.android.live.multilink.layoutconfig.resource.producer.ProducerResStep;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QCv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C670820QCv implements C0QDG {
    public final C0Q58 LIZ;
    public final List<C0QDS> LIZIZ;
    public final List<C0QDS> LIZJ;
    public final HashMap<String, LayoutConfigModel> LIZLLL;
    public final HashMap<String, HashMap<String, String>> LJ;
    public final HashMap<String, String> LJFF;
    public final HashMap<String, LayoutConfigModel> LJI;

    @Override // X.C0QDG
    public final C0QD0 LIZ() {
        return this.LIZ.LIZLLL;
    }

    @Override // X.C0QDG
    public final String LIZIZ() {
        return this.LIZ.LIZIZ;
    }

    @Override // X.C0QDG
    public final C0QDA LIZJ() {
        return this.LIZ.LIZJ;
    }

    @Override // X.C0QDG
    public final String getGeckoAccessKey() {
        return this.LIZ.LIZ;
    }

    public C670820QCv(C0Q58 layoutCoreConfig) {
        Intrinsics.checkNotNullParameter(layoutCoreConfig, "layoutCoreConfig");
        this.LIZ = layoutCoreConfig;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ArrayList();
        this.LIZLLL = new HashMap<>();
        this.LJ = new HashMap<>();
        this.LJFF = new HashMap<>();
        this.LJI = new HashMap<>();
    }

    public final void LIZLLL(C668750Q4w c668750Q4w, LayoutConfigModel layoutConfigModel, LayoutConfigModel layoutConfigModel2, C408340Fsz c408340Fsz, ProducerResStep producerResStep, InterfaceC670790QCs interfaceC670790QCs) {
        this.LIZ.LIZLLL.LIZJ().LIZLLL(c668750Q4w, c408340Fsz, layoutConfigModel, layoutConfigModel2);
        interfaceC670790QCs.LIZ(c668750Q4w, new C0Q5C(layoutConfigModel, producerResStep));
    }
}
