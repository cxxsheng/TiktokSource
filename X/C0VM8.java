package X;

import android.content.Context;
import com.bytedance.sdk.account.api.IBDAccount;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.user.UserManager;

/* renamed from: X.0VM8, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VM8 {
    public static volatile boolean LIZ;

    public static IBDAccount LIZ(Context context) {
        IBDAccount iBDAccountInstance = BDAccountDelegate.instance(context);
        if (!LIZ) {
            synchronized (C0VM8.class) {
                if (LIZ) {
                    return iBDAccountInstance;
                }
                String str = UserManager.c;
                iBDAccountInstance.LJII(C0VMX.LIZ.LJ());
                iBDAccountInstance.LJIIJ(new C0VTY() { // from class: X.0VM9
                    /* JADX WARN: Removed duplicated region for block: B:56:0x012c  */
                    @Override // X.C0VTY
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onReceiveAccountEvent(X.C0VMA r15) throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 358
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0VM9.onReceiveAccountEvent(X.0VMA):void");
                    }
                });
                LIZ = true;
                return iBDAccountInstance;
            }
        }
        return iBDAccountInstance;
    }
}
