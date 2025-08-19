package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.15tJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20704615tJ extends AbstractC20705015tN {
    public C20704915tM LIZ;

    public final boolean LIZ() {
        InterfaceC20704715tK interfaceC20704715tK;
        C20704915tM c20704915tM = this.LIZ;
        if (c20704915tM == null || (interfaceC20704715tK = c20704915tM.LIZ) == null) {
            return false;
        }
        return interfaceC20704715tK.checkArgs();
    }

    public final int LIZJ() {
        InterfaceC20704715tK interfaceC20704715tK = this.LIZ.LIZ;
        if (interfaceC20704715tK == null) {
            return 0;
        }
        interfaceC20704715tK.type();
        return 2;
    }

    public final int LIZIZ() {
        InterfaceC20704715tK interfaceC20704715tK;
        C20704915tM c20704915tM = this.LIZ;
        if (c20704915tM != null && (interfaceC20704715tK = c20704915tM.LIZ) != null) {
            interfaceC20704715tK.LIZ();
            return 685;
        }
        return UserPublishActiveness.INVALID_VALUE;
    }

    public final void LIZLLL(Bundle bundle) {
        bundle.putInt("android.intent.lark.EXTRA_COMMAMD_TYPE", LIZJ());
        bundle.putString("android.intent.lark.EXTRA_BASEREQ_TRANSACTION", null);
        C20704915tM c20704915tM = this.LIZ;
        Bundle bundle2 = new Bundle();
        c20704915tM.getClass();
        bundle2.putInt("android.intent.lark.EXTRA_AP_OBJECT_SDK_VERSION", 0);
        bundle2.putString("android.intent.lark.EXTRA_AP_OBJECT_DESCRIPTION", null);
        bundle2.putByteArray("android.intent.lark.EXTRA_AP_OBJECT_THUMB_DATA", null);
        bundle2.putString("android.intent.lark.EXTRA_AP_OBJECT_THUMB_URL", null);
        InterfaceC20704715tK interfaceC20704715tK = c20704915tM.LIZ;
        if (interfaceC20704715tK != null) {
            bundle2.putString("android.intent.lark.EXTRA_AP_OBJECT_IDENTIFIER", interfaceC20704715tK.getClass().getName());
            c20704915tM.LIZ.serialize(bundle2);
        }
        bundle.putAll(bundle2);
        bundle.putInt("android.intent.lark.EXTRA_SEND_MESSAGE_SCENE", 0);
    }
}
