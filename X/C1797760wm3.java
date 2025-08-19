package X;

import androidx.fragment.app.FragmentActivity;
import com.minigame.merge.miniapp.game.health.ui.dialog.verifyinput.VerifyResultDialog;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wm3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1797760wm3 extends AbstractC1797750wm2 {
    public final /* synthetic */ FragmentActivity LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ CharSequence LIZLLL;
    public final /* synthetic */ String LJ;
    public final /* synthetic */ byte LJFF;
    public final /* synthetic */ InterfaceC1797940wmL LJI;
    public final /* synthetic */ C1797700wlx LJII;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1797760wm3(C1797700wlx c1797700wlx, final VerifyResultDialog verifyResultDialog, FragmentActivity fragmentActivity, String str, CharSequence charSequence, String str2, byte b, InterfaceC1797940wmL interfaceC1797940wmL) {
        new InterfaceC1797360wlP() { // from class: X.0wm2
            @Override // X.InterfaceC1797360wlP
            public final void onDismiss() throws JSONException {
                VerifyResultDialog verifyResultDialog2 = verifyResultDialog;
                Integer num = verifyResultDialog2.mVerifiedRespCode;
                JSONObject jSONObject = verifyResultDialog2.response;
                C1797760wm3 c1797760wm3 = (C1797760wm3) this;
                c1797760wm3.LJII.LJ(c1797760wm3.LIZIZ, c1797760wm3.LIZJ, c1797760wm3.LIZLLL, c1797760wm3.LJ, c1797760wm3.LJFF, c1797760wm3.LJI, num, jSONObject);
            }
        };
        this.LJII = c1797700wlx;
        this.LIZIZ = fragmentActivity;
        this.LIZJ = str;
        this.LIZLLL = charSequence;
        this.LJ = str2;
        this.LJFF = b;
        this.LJI = interfaceC1797940wmL;
    }
}
