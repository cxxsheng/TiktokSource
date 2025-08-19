package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;

/* renamed from: X.12ru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19931512ru {
    public static final /* synthetic */ int LIZJ = 0;
    public Keva LIZ;
    public boolean LIZIZ;

    public final Keva LIZ() {
        Keva keva = this.LIZ;
        if (keva == null && !this.LIZIZ) {
            if (C19908812oF.LIZ) {
                System.currentTimeMillis();
            }
            synchronized ("client_portraits_saver_kv_fp") {
                if (this.LIZ == null) {
                    this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("client_portraits_saver_kv_fp", 0);
                }
            }
            this.LIZIZ = true;
            if (C19908812oF.LIZ) {
                System.currentTimeMillis();
            }
            return this.LIZ;
        }
        return keva;
    }
}
