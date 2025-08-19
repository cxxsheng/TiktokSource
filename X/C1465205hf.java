package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.05hf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1465205hf {
    public static final C1465205hf LIZLLL = new C1465205hf();
    public final Keva LIZ = Keva.getRepo("shake_shake");
    public final String LIZIZ = "shake_switch";
    public final String LIZJ = "shake_24h_setting";

    public final boolean LIZ(String str) {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append(str);
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final Integer LIZIZ(String str) {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(str);
        if (!keva.contains(StringBuilderCache.release(sb))) {
            return null;
        }
        Keva keva2 = this.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZIZ);
        sb2.append(str);
        return Integer.valueOf(keva2.getInt(StringBuilderCache.release(sb2), 0));
    }

    public final void LIZJ(String str, boolean z) {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append(str);
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }

    public final void LIZLLL(Integer num, String str) {
        if (num == null) {
            return;
        }
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(str);
        keva.storeInt(StringBuilderCache.release(sb), num.intValue());
        if (num.intValue() == 1) {
            LIZJ(str, false);
        }
    }
}
