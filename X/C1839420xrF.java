package X;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xrF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1839420xrF {
    public String LIZ;
    public Integer LIZIZ;
    public boolean LIZJ;
    public InterfaceC1840180xsT LIZLLL;
    public boolean LJ;
    public CreateGroupParams LJFF;
    public Function2<? super AbstractC1838200xpH, ? super BottomSheetDialog, Unit> LJI;
    public Function2<? super AbstractC1838200xpH, ? super InterfaceC1838970xqW, Unit> LJII;
    public boolean LJIIIIZZ;
    public ShareParams LJIIIZ;
    public boolean LJIIJ;
    public ChatEnterParams LJIIJJI;
    public C1840710xtK LJIIL;

    public final C1839430xrG LIZ() {
        C1839430xrG c1839430xrG = new C1839430xrG();
        c1839430xrG.LIZ = this.LJ;
        c1839430xrG.LIZIZ = this.LJFF;
        c1839430xrG.LJFF = this.LJIIIIZZ;
        c1839430xrG.LJI = this.LJIIIZ;
        c1839430xrG.LJII = this.LJIIJ;
        c1839430xrG.LJIIIIZZ = this.LJIIJJI;
        c1839430xrG.LIZJ = this.LJI;
        c1839430xrG.LIZLLL = this.LJII;
        c1839430xrG.LJ = this.LIZIZ;
        c1839430xrG.LJIIJ = this.LIZJ;
        c1839430xrG.LJIIIZ = this.LIZ;
        c1839430xrG.LJIIJJI = this.LIZLLL;
        c1839430xrG.LJIIL = this.LJIIL;
        return c1839430xrG;
    }

    public final void LIZIZ(CreateGroupParams createGroupParams, Function2 function2) {
        Intrinsics.checkNotNullParameter(createGroupParams, "createGroupParams");
        this.LJ = true;
        this.LJFF = createGroupParams;
        this.LJI = function2;
    }
}
