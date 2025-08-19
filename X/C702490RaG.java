package X;

import android.content.Intent;
import com.ss.android.ugc.aweme.tools.extension.Scene;
import com.ss.android.ugc.aweme.tools.extension.SupportedBusiness;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0RaG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702490RaG {
    public static boolean LIZIZ;
    public static final Map<SupportedBusiness, InterfaceC702530RaK> LIZ = new ConcurrentHashMap();
    public static final C702500RaH LIZJ = new InterfaceC702530RaK() { // from class: X.0RaH
        @Override // X.InterfaceC702530RaK
        public final String LIZ(String str, Scene scene, Scene scene2) {
            if (scene2 == Scene.DRAFT) {
                return null;
            }
            return str;
        }
    };

    public static void LIZ(Intent intent, InterfaceC702520RaJ interfaceC702520RaJ, Scene scene, Scene scene2) {
        for (SupportedBusiness supportedBusiness : SupportedBusiness.values()) {
            String str = supportedBusiness.intentKey;
            InterfaceC702530RaK interfaceC702530RaK = (InterfaceC702530RaK) ((ConcurrentHashMap) LIZ).get(supportedBusiness);
            if (interfaceC702530RaK == null) {
                interfaceC702530RaK = LIZJ;
            }
            intent.putExtra(str, interfaceC702530RaK.LIZ(interfaceC702520RaJ.LIZ(supportedBusiness), scene, scene2));
        }
    }

    public static void LIZIZ(Intent intent, Intent intent2, Scene scene, Scene scene2) {
        for (SupportedBusiness supportedBusiness : SupportedBusiness.values()) {
            String str = supportedBusiness.intentKey;
            InterfaceC702530RaK interfaceC702530RaK = (InterfaceC702530RaK) ((ConcurrentHashMap) LIZ).get(supportedBusiness);
            if (interfaceC702530RaK == null) {
                interfaceC702530RaK = LIZJ;
            }
            intent2.putExtra(str, interfaceC702530RaK.LIZ(intent.getStringExtra(supportedBusiness.intentKey), scene, scene2));
        }
    }

    public static void LIZJ(InterfaceC702520RaJ interfaceC702520RaJ, InterfaceC702510RaI interfaceC702510RaI, Scene scene, Scene scene2) {
        for (SupportedBusiness supportedBusiness : SupportedBusiness.values()) {
            InterfaceC702530RaK interfaceC702530RaK = (InterfaceC702530RaK) ((ConcurrentHashMap) LIZ).get(supportedBusiness);
            if (interfaceC702530RaK == null) {
                interfaceC702530RaK = LIZJ;
            }
            interfaceC702510RaI.LIZ(supportedBusiness, interfaceC702530RaK.LIZ(interfaceC702520RaJ.LIZ(supportedBusiness), scene, scene2));
        }
    }
}
