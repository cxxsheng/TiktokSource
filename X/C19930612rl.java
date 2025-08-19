package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.portrait.api.PortraitSrcType;
import com.ss.android.portrait.api.PortraitType;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12rl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C19930612rl extends AbstractC19909312oK {
    public static C19930612rl e;
    public Keva b;
    public boolean c;
    public final String d = "kv_solaria_portraits_user";

    @Override // X.AbstractC19909312oK
    public void LIZIZ() {
        LJI();
    }

    public final Keva LJI() {
        Keva keva = this.b;
        if (keva == null && !this.c) {
            if (C19908812oF.LIZ) {
                System.currentTimeMillis();
            }
            synchronized (this.d) {
                if (this.b == null) {
                    this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync(this.d, 0);
                }
            }
            this.c = true;
            if (C19908812oF.LIZ) {
                System.currentTimeMillis();
            }
            return this.b;
        }
        return keva;
    }

    @Override // X.AbstractC19909312oK
    public boolean LIZ(String str, PortraitType type) {
        Keva kevaLJI;
        Intrinsics.checkNotNullParameter(type, "type");
        if (str == null) {
            return false;
        }
        if ((type == PortraitType.USER || type == PortraitType.ALL) && (((kevaLJI = LJI()) != null && kevaLJI.contains(str)) || C19930912ro.LJII(str, PortraitSrcType.UserPortrait))) {
            return true;
        }
        if ((type != PortraitType.VIDEO && type != PortraitType.ALL) || !C19930912ro.LJII(str, PortraitSrcType.VideoPortrait)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC19909312oK
    public C1760580vo5 LIZJ(PortraitType type, String str, String str2, JSONObject jSONObject) {
        Keva kevaLJI;
        String string;
        InterfaceC19929512ra interfaceC19929512raLIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        if (str == null) {
            return null;
        }
        if ((type == PortraitType.USER || type == PortraitType.ALL) && (kevaLJI = LJI()) != null && (string = kevaLJI.getString(str, null)) != null) {
            return new C1760580vo5(string);
        }
        if ((type == PortraitType.VIDEO || type == PortraitType.ALL) && (interfaceC19929512raLIZ = C19932912s8.LIZ()) != null) {
            if (str2 == null) {
                str2 = "default";
            }
            interfaceC19929512raLIZ.LIZLLL(str, str2);
        }
        return null;
    }
}
