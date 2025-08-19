package X;

import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.google.gson.JsonObject;

/* renamed from: X.17Ho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21046517Ho {
    public static boolean LIZJ() {
        ILinkService iLinkService = (ILinkService) C1486800ogV.LIZ(ILinkService.class);
        InterfaceC1647280srL pkService = iLinkService.getPkService();
        InterfaceC20898516jU interfaceC20898516jULJIILL = iLinkService.getMultiAnchorService().LJIILL();
        if (pkService.LJII() != RevPkState.PK || pkService.LJJLI() || (interfaceC20898516jULJIILL != null && interfaceC20898516jULJIILL.xi())) {
            return false;
        }
        return true;
    }

    public static JsonObject LIZ() {
        C1758080vk3 c1758080vk3LJIILIIL;
        int i;
        int i2;
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = new JsonObject();
        InterfaceC1647280srL pkService = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService();
        if (pkService != null) {
            c1758080vk3LJIILIIL = pkService.LJIILIIL();
        } else {
            c1758080vk3LJIILIIL = null;
        }
        int i3 = -1;
        if (c1758080vk3LJIILIIL != null) {
            i = c1758080vk3LJIILIIL.LIZ;
        } else {
            i = -1;
        }
        jsonObject2.addProperty("play_mode", Integer.valueOf(i));
        if (c1758080vk3LJIILIIL != null) {
            i2 = c1758080vk3LJIILIIL.LIZIZ;
        } else {
            i2 = -1;
        }
        jsonObject2.addProperty("team_mode", Integer.valueOf(i2));
        if (c1758080vk3LJIILIIL != null) {
            i3 = c1758080vk3LJIILIIL.LIZJ;
        }
        jsonObject2.addProperty("activity_mode", Integer.valueOf(i3));
        jsonObject.add("pk_scene", jsonObject2);
        return jsonObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c8 A[PHI: r7
      0x00c8: PHI (r7v1 boolean) = (r7v0 boolean), (r7v5 boolean) binds: [B:63:0x00c5, B:37:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cc A[PHI: r5 r7
      0x00cc: PHI (r5v1 boolean) = (r5v0 boolean), (r5v3 boolean), (r5v3 boolean), (r5v3 boolean) binds: [B:66:0x00c9, B:40:0x008c, B:42:0x0094, B:44:0x009a] A[DONT_GENERATE, DONT_INLINE]
      0x00cc: PHI (r7v2 boolean) = (r7v1 boolean), (r7v4 boolean), (r7v4 boolean), (r7v4 boolean) binds: [B:66:0x00c9, B:40:0x008c, B:42:0x0094, B:44:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZIZ() {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21046517Ho.LIZIZ():int");
    }
}
