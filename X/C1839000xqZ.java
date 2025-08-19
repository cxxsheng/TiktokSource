package X;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xqZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1839000xqZ {
    public final int LIZ;
    public final String LIZIZ;
    public List<Long> LIZJ;
    public boolean LIZLLL;
    public CreateGroupParams LJ;
    public Function2<? super AbstractC1838200xpH, ? super BottomSheetDialog, Unit> LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public ShareParams LJIIIZ;
    public boolean LJIIJ;
    public ChatEnterParams LJIIJJI;
    public Map<String, String> LJIIL;

    public final C1839010xqa LIZ() {
        C1839010xqa c1839010xqa = new C1839010xqa();
        c1839010xqa.LIZ = this.LIZ;
        String str = this.LIZIZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1839010xqa.LIZIZ = str;
        c1839010xqa.LIZJ = null;
        c1839010xqa.LIZLLL = this.LIZJ;
        c1839010xqa.LJ = this.LIZLLL;
        c1839010xqa.LJFF = this.LJ;
        c1839010xqa.LJIIIZ = this.LJII;
        c1839010xqa.LJIIJ = this.LJIIIIZZ;
        c1839010xqa.LJII = this.LJFF;
        c1839010xqa.LJIIIIZZ = this.LJI;
        c1839010xqa.LJI = this.LJIIIZ;
        c1839010xqa.LJIIJJI = null;
        c1839010xqa.LJIIL = this.LJIIJ;
        c1839010xqa.LJIILIIL = this.LJIIJJI;
        c1839010xqa.LJIILJJIL = this.LJIIL;
        c1839010xqa.LJIILLIIL = null;
        return c1839010xqa;
    }

    public C1839000xqZ(int i, String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        this.LIZ = i;
        this.LIZIZ = cid;
        this.LJII = true;
    }

    public final void LIZJ(Boolean bool, ChatEnterParams chatEnterParams) {
        boolean zBooleanValue;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.LJIIJ = zBooleanValue;
        this.LJIIJJI = chatEnterParams;
    }

    public final void LIZLLL(Boolean bool, ShareParams shareParams) {
        boolean zBooleanValue;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.LJI = zBooleanValue;
        this.LJIIIZ = shareParams;
    }

    public final void LIZIZ(Boolean bool, CreateGroupParams createGroupParams, Function2 function2) {
        boolean zBooleanValue;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.LIZLLL = zBooleanValue;
        this.LJ = createGroupParams;
        this.LJFF = function2;
    }
}
