package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.account.business.authorize.authtype.BindType;
import com.ss.android.ugc.aweme.account.business.authorize.authtype.LoginType;
import com.ss.android.ugc.aweme.account.business.authorize.authtype.OnlyAuthType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V2A, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V2A {
    public static final /* synthetic */ C0V2A LIZ = new C0V2A();

    public static C0V2B LIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        boolean z = bundle.getBoolean("is_login", true);
        boolean z2 = bundle.getBoolean("IS_AUTHORIZE_ONLY", false);
        if (bundle.getBoolean("IS_AUTHORIZE_AND_SWITCH", false)) {
            return new C0V2B() { // from class: X.0CVH
                public static final /* synthetic */ int LIZIZ = 0;

                @Override // X.C0V2B
                public final int getType() {
                    return 4;
                }
            };
        }
        if (z2) {
            return new OnlyAuthType();
        }
        if (z) {
            return new LoginType();
        }
        return new BindType();
    }
}
