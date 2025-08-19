package Y;

import X.C15LU;
import X.C15LY;
import X.C20545615Kx;
import android.app.Activity;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.poi.RequestLocationPermissionHelper;
import kotlin.coroutines.Continuation;

/* loaded from: classes38.dex */
public class ACListenerS9S1400000_42 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$0(ACListenerS9S1400000_42 aCListenerS9S1400000_42, DialogInterface dialogInterface, int i) {
        C15LY.LIZJ("location_inapp_serve_click", (C20545615Kx) aCListenerS9S1400000_42.l1, "open", null);
        ((RequestLocationPermissionHelper) aCListenerS9S1400000_42.l2).LJ((Activity) aCListenerS9S1400000_42.l3, aCListenerS9S1400000_42.s0, (C15LU) aCListenerS9S1400000_42.l4, (C20545615Kx) aCListenerS9S1400000_42.l1);
        dialogInterface.dismiss();
    }

    public static final void onClick$1(ACListenerS9S1400000_42 aCListenerS9S1400000_42, DialogInterface dialogInterface, int i) {
        C15LY.LIZJ("location_inapp_permission_click", (C20545615Kx) aCListenerS9S1400000_42.l1, "open", null);
        RequestLocationPermissionHelper requestLocationPermissionHelper = (RequestLocationPermissionHelper) aCListenerS9S1400000_42.l2;
        Continuation continuation = (Continuation) aCListenerS9S1400000_42.l3;
        Activity activity = (Activity) aCListenerS9S1400000_42.l4;
        String str = aCListenerS9S1400000_42.s0;
        if (str == null) {
            str = "undefined";
        }
        requestLocationPermissionHelper.LJFF(activity, str, continuation);
        dialogInterface.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS9S1400000_42(C20545615Kx c20545615Kx, C20545615Kx c20545615Kx2, RequestLocationPermissionHelper requestLocationPermissionHelper, Continuation<? super Boolean> continuation, Activity activity, String str) {
        this.$t = str;
        this.l1 = c20545615Kx;
        this.l2 = c20545615Kx2;
        this.l3 = requestLocationPermissionHelper;
        this.l4 = continuation;
        this.s0 = activity;
    }

    public ACListenerS9S1400000_42(RequestLocationPermissionHelper requestLocationPermissionHelper, Activity activity, String str, C15LU c15lu, String str2, String str3, C20545615Kx c20545615Kx, int i) {
        this.$t = i;
        this.l1 = c20545615Kx;
        this.l2 = requestLocationPermissionHelper;
        this.l3 = activity;
        this.s0 = str;
        this.l4 = c15lu;
    }
}
