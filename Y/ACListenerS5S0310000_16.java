package Y;

import X.C683630Qkw;
import X.C683660Qkz;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.ecommerce.ECommerceRecordPermissionActivity;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ACListenerS5S0310000_16 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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
        }
    }

    public static final void onClick$2(ACListenerS5S0310000_16 aCListenerS5S0310000_16, DialogInterface dialogInterface, int i) {
        if (aCListenerS5S0310000_16.z3) {
            CreativePermissionManager.LJJ((FragmentActivity) aCListenerS5S0310000_16.l0, null);
        } else {
            C683660Qkz.LIZIZ((FragmentActivity) aCListenerS5S0310000_16.l0, (Function0) aCListenerS5S0310000_16.l1, (Function0) aCListenerS5S0310000_16.l2, false);
        }
    }

    public static final void onClick$0(ACListenerS5S0310000_16 aCListenerS5S0310000_16, DialogInterface dialogInterface, int i) {
        if (aCListenerS5S0310000_16.z3) {
            CreativePermissionManager.LJJ((ECommerceRecordPermissionActivity) aCListenerS5S0310000_16.l0, null);
            ((ECommerceRecordPermissionActivity) aCListenerS5S0310000_16.l0).finish();
        } else {
            ((ECommerceRecordPermissionActivity) aCListenerS5S0310000_16.l0).w4((String[]) aCListenerS5S0310000_16.l1, (Function1) aCListenerS5S0310000_16.l2);
        }
    }

    public static final void onClick$1(ACListenerS5S0310000_16 aCListenerS5S0310000_16, DialogInterface dialogInterface, int i) {
        if (aCListenerS5S0310000_16.z3) {
            ((Function0) aCListenerS5S0310000_16.l0).invoke();
            CreativePermissionManager.LJJ((FragmentActivity) aCListenerS5S0310000_16.l1, null);
        } else {
            C683630Qkw.LJ((FragmentActivity) aCListenerS5S0310000_16.l1, (Function0) aCListenerS5S0310000_16.l2, (Function0) aCListenerS5S0310000_16.l0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS5S0310000_16(boolean z, boolean z2, ECommerceRecordPermissionActivity eCommerceRecordPermissionActivity, String[] strArr, Function1<? super Context, Boolean> function1) {
        this.$t = function1;
        this.z3 = z;
        this.l0 = z2;
        this.l1 = eCommerceRecordPermissionActivity;
        this.l2 = strArr;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS5S0310000_16(androidx.fragment.app.FragmentActivity r2, kotlin.jvm.functions.Function0 r3, kotlin.jvm.functions.Function0 r4, boolean r5, int r6) {
        /*
            r1 = this;
            r1.$t = r6
            int r6 = 1 - r6
            if (r6 == 0) goto L13
            r0 = r1
            r0.z3 = r5
            r0.l0 = r2
            r0.l1 = r3
            r0.l2 = r4
        Lf:
            r0.<init>()
            return
        L13:
            r0 = r1
            r0.z3 = r5
            r0.l0 = r3
            r0.l1 = r2
            r0.l2 = r4
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS5S0310000_16.<init>(androidx.fragment.app.FragmentActivity, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, int):void");
    }
}
