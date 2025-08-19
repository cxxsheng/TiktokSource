package X;

import X.AbstractC1368560lbn;
import android.content.Context;
import com.google.common.base.Supplier;
import com.ss.android.ugc.aweme.filter.repository.internal.main.DefaultFilterRepository;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lbb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368440lbb implements InterfaceC1368540lbl {
    public final Context LIZ;
    public final Supplier<C0GDR> LIZIZ;
    public final Supplier<String> LIZJ;
    public Supplier<InterfaceC1368480lbf> LIZLLL;
    public Supplier<AbstractC1368560lbn> LJ;
    public Boolean LJFF;
    public Supplier<InterfaceC1368550lbm> LJI;
    public Supplier<InterfaceC1369510ldK> LJII;

    @Override // X.InterfaceC1368540lbl
    public final DefaultFilterRepository create() {
        InterfaceC1368480lbf c1369490ldI;
        boolean zBooleanValue;
        Supplier<InterfaceC1368480lbf> supplier = this.LIZLLL;
        if (supplier == null || (c1369490ldI = supplier.get()) == null) {
            String absolutePath = new File(FileUtils.LJIIJJI(this.LIZ), "filters").getAbsolutePath();
            Intrinsics.checkNotNull(absolutePath);
            c1369490ldI = new C1369490ldI(new C1368460lbd(absolutePath));
        }
        Supplier<InterfaceC1369510ldK> supplier2 = this.LJII;
        if (supplier2 != null) {
            InterfaceC1369510ldK interfaceC1369510ldK = supplier2.get();
            Intrinsics.checkNotNullExpressionValue(interfaceC1369510ldK, "get(...)");
            c1369490ldI.LJ(interfaceC1369510ldK);
        }
        Supplier<AbstractC1368560lbn> supplier3 = this.LJ;
        if (supplier3 == null) {
            supplier3 = new Supplier<AbstractC1368560lbn>() { // from class: com.ss.android.ugc.aweme.filter.repository.internal.main.DefaultFilterRepositoryFactory$create$downloaderSupplier$1
                public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(308));

                /* JADX WARN: Type inference failed for: r0v1, types: [X.0lbn, java.lang.Object] */
                @Override // com.google.common.base.Supplier
                public final AbstractC1368560lbn get() {
                    return this.a.getValue();
                }
            };
        }
        C1368420lbZ c1368420lbZ = new C1368420lbZ(c1369490ldI, supplier3);
        Supplier<InterfaceC1368550lbm> supplier4 = this.LJI;
        if (supplier4 != null) {
            InterfaceC1368550lbm interfaceC1368550lbm = supplier4.get();
            Intrinsics.checkNotNullExpressionValue(interfaceC1368550lbm, "get(...)");
            InterfaceC1368550lbm observer = interfaceC1368550lbm;
            Intrinsics.checkNotNullParameter(observer, "observer");
            c1368420lbZ.LJII = observer;
        }
        C1368400lbX c1368400lbX = new C1368400lbX(c1368420lbZ, c1369490ldI);
        C1368330lbQ c1368330lbQ = new C1368330lbQ(new C1368350lbS(), new C1368340lbR(this.LIZIZ, this.LIZJ));
        C1368240lbH c1368240lbH = new C1368240lbH();
        Boolean bool = this.LJFF;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        return new DefaultFilterRepository(c1369490ldI, c1368420lbZ, c1368330lbQ, c1368400lbX, c1368240lbH, zBooleanValue);
    }

    public C1368440lbb(Context context, Supplier effectPlatform, Supplier panelSupplier) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(panelSupplier, "panelSupplier");
        this.LIZ = context;
        this.LIZIZ = effectPlatform;
        this.LIZJ = panelSupplier;
    }
}
