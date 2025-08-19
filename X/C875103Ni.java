package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.03Ni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C875103Ni extends C03NQ implements InterfaceC875503Nm {
    public static final C875103Ni e = new C875103Ni();
    public final String b = "playlet";
    public int c;
    public int d;

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return "playlet_insert_ad_click_count";
    }

    @Override // X.AbstractC8318036r
    public final String LJIIIZ() {
        return "realtime_click";
    }

    @Override // X.C03NQ
    public final String LJIIJJI() {
        return this.b;
    }

    @Override // X.InterfaceC886503Rs
    public final InterfaceC885603Rj LJI() {
        return new C8151030g();
    }

    public C875103Ni() {
        Object objLIZ = C414990G8w.LIZ("playlet_insert_ad_click_count");
        if (objLIZ != null && (objLIZ instanceof Integer)) {
            this.c = ((Number) objLIZ).intValue();
            SequenceWorkThread.LIZ(new Runnable() { // from class: X.03Nj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C875103Ni c875103Ni = this.a;
                    c875103Ni.a.LIZ(Integer.valueOf(c875103Ni.c));
                }
            });
        }
    }

    @Override // X.InterfaceC875503Nm
    public final void LIZJ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.d--;
    }

    @Override // X.InterfaceC875503Nm
    public final void LJFF(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        int i = this.d;
        int i2 = 1;
        if (i > 0) {
            i2 = 1 + i;
        }
        this.d = i2;
    }

    @Override // X.InterfaceC875503Nm
    public final void LIZ(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // X.InterfaceC875503Nm
    public final void LIZIZ(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // X.InterfaceC875503Nm
    public final void LJJIII(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // X.C03NQ
    public final void LJIIL(long j, JSONObject jSONObject) {
        if (this.d <= 0) {
            return;
        }
        this.c++;
        SequenceWorkThread.LIZ(new Runnable() { // from class: X.03Nk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C875103Ni c875103Ni = this.a;
                c875103Ni.a.LIZ(Integer.valueOf(c875103Ni.c));
            }
        });
        Keva keva = C414990G8w.LIZ;
        C414990G8w.LIZIZ(Integer.valueOf(this.c), this.b, "playlet_insert_ad_click_count");
    }
}
