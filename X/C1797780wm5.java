package X;

import androidx.fragment.app.FragmentActivity;
import com.minigame.merge.miniapp.game.health.ui.dialog.verifyinput.VerifyInputDialog;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wm5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1797780wm5 extends AbstractC1797770wm4 {
    public final /* synthetic */ FragmentActivity LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ CharSequence LIZLLL;
    public final /* synthetic */ String LJ;
    public final /* synthetic */ byte LJFF;
    public final /* synthetic */ InterfaceC1797940wmL LJI;
    public final /* synthetic */ C1797700wlx LJII;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1797780wm5(C1797700wlx c1797700wlx, final VerifyInputDialog verifyInputDialog, FragmentActivity fragmentActivity, String str, CharSequence charSequence, String str2, byte b, InterfaceC1797940wmL interfaceC1797940wmL) {
        new InterfaceC1797360wlP() { // from class: X.0wm4
            @Override // X.InterfaceC1797360wlP
            public final void onDismiss() throws JSONException {
                VerifyInputDialog verifyInputDialog2 = verifyInputDialog;
                Integer num = verifyInputDialog2.mVerifiedRespCode;
                JSONObject jSONObject = verifyInputDialog2.response;
                C1797780wm5 c1797780wm5 = (C1797780wm5) this;
                c1797780wm5.LJII.LJ(c1797780wm5.LIZIZ, c1797780wm5.LIZJ, c1797780wm5.LIZLLL, c1797780wm5.LJ, c1797780wm5.LJFF, c1797780wm5.LJI, num, jSONObject);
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
