package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.13Tl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20058213Tl extends C20049813Qf {
    public boolean c;
    public int d;

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJIILIIL() {
        C13XJ player = this.b.getPlayer();
        if (player != null && this.c) {
            player.setIntOption(7, 1);
        }
    }

    @Override // X.C20049813Qf, X.C13X4
    public final Map<String, String> LJJJJLL() {
        String str;
        HashMap map = new HashMap();
        if (this.c) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("hw_config", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.d);
        sb.append("");
        map.put("play_codec", StringBuilderCache.release(sb));
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01db  */
    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(java.util.Map<java.lang.String, java.lang.Object> r14) {
        /*
            Method dump skipped, instructions count: 592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20058213Tl.LJJ(java.util.Map):void");
    }

    public C20058213Tl(InterfaceC20049613Qd interfaceC20049613Qd, boolean z) {
        super(interfaceC20049613Qd);
        this.c = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00f6 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJFF(android.util.SparseIntArray r9, java.util.Map<java.lang.String, java.lang.Object> r10) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20058213Tl.LJFF(android.util.SparseIntArray, java.util.Map):boolean");
    }
}
