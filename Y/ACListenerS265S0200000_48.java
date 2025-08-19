package Y;

import X.C1DB0;
import X.C2253531D2e;
import X.C2255821DAz;
import X.InterfaceC2255831DBa;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.recommend.manager.FamiliarRecommendRequestManager;
import com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDeleteDialog;
import kotlin.jvm.functions.Function0;

/* loaded from: classes44.dex */
public class ACListenerS265S0200000_48 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS265S0200000_48(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS265S0200000_48(X.C2255821DAz r2, X.C1DB0 r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 2 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS265S0200000_48.<init>(X.1DAz, X.1DB0, int):void");
    }

    public static final void onClick$0(ACListenerS265S0200000_48 aCListenerS265S0200000_48, DialogInterface dialogInterface, int i) {
        Aweme aweme = (Aweme) aCListenerS265S0200000_48.l0;
        C2253531D2e c2253531D2e = (C2253531D2e) aCListenerS265S0200000_48.l1;
        FamiliarRecommendMobUtils.LJII(aweme, "cancel", c2253531D2e.LIZIZ, c2253531D2e.LJFF, c2253531D2e.LIZLLL);
        dialogInterface.dismiss();
    }

    public static final void onClick$2(ACListenerS265S0200000_48 aCListenerS265S0200000_48, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        C1DB0 c1db0 = (C1DB0) aCListenerS265S0200000_48.l0;
        PermissionPanelParams permissionPanelParams = ((C2255821DAz) aCListenerS265S0200000_48.l1).LIZ;
        c1db0.getClass();
        C1DB0.LIZJ("rejct", permissionPanelParams);
    }

    public static final void onClick$3(ACListenerS265S0200000_48 aCListenerS265S0200000_48, DialogInterface dialogInterface, int i) {
        InterfaceC2255831DBa interfaceC2255831DBa = ((C2255821DAz) aCListenerS265S0200000_48.l0).LIZJ;
        if (interfaceC2255831DBa != null) {
            interfaceC2255831DBa.LIZJ();
        }
        C1DB0 c1db0 = (C1DB0) aCListenerS265S0200000_48.l1;
        PermissionPanelParams permissionPanelParams = ((C2255821DAz) aCListenerS265S0200000_48.l0).LIZ;
        c1db0.getClass();
        C1DB0.LIZJ("confirm", permissionPanelParams);
    }

    public static final void onClick$4(ACListenerS265S0200000_48 aCListenerS265S0200000_48, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS265S0200000_48.l0).invoke();
        BottomSheetDeleteDialog.showChargeAwemeConfirmDialog$mob((Aweme) aCListenerS265S0200000_48.l1, "paidvideo_delete_popclick", "yes");
    }

    public static final void onClick$1(ACListenerS265S0200000_48 aCListenerS265S0200000_48, DialogInterface dialogInterface, int i) {
        Aweme aweme = (Aweme) aCListenerS265S0200000_48.l0;
        C2253531D2e c2253531D2e = (C2253531D2e) aCListenerS265S0200000_48.l1;
        FamiliarRecommendMobUtils.LJII(aweme, "cancel_recommend", c2253531D2e.LIZIZ, c2253531D2e.LJFF, c2253531D2e.LIZLLL);
        dialogInterface.dismiss();
        FamiliarRecommendRequestManager.LIZ.LIZIZ((Aweme) aCListenerS265S0200000_48.l0, (C2253531D2e) aCListenerS265S0200000_48.l1);
    }
}
