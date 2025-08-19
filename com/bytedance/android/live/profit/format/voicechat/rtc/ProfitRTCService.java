package com.bytedance.android.live.profit.format.voicechat.rtc;

import X.C07VH;
import X.C0P9H;
import X.C0P9J;
import X.C0P9L;
import X.C0P9P;
import X.C21242317xq;
import X.InterfaceC21243017xx;
import X.InterfaceC643310P5a;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.ss.bytertc.engine.RTCRoomImpl;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ProfitRTCService implements InterfaceC21243017xx, C07VH {
    public boolean c;
    public C0P9H e;
    public String a = "";
    public final CopyOnWriteArrayList<C0P9P> b = new CopyOnWriteArrayList<>();
    public final HashSet<String> d = new HashSet<>();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 196));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 197));

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21243017xx
    public final void LIZIZ() {
        this.c = false;
        this.b.clear();
        C0P9H c0p9h = this.e;
        if (c0p9h != null) {
            c0p9h.LIZIZ();
        }
        this.e = null;
    }

    @Override // X.InterfaceC21243017xx
    public final void LJFF() {
        if (!this.c) {
            C0P9H c0p9h = this.e;
            if (c0p9h != null) {
                ALogger.i("ProfitRTCEngine", "publishStream");
                RTCRoomImpl rTCRoomImpl = c0p9h.LJIIIIZZ;
                if (rTCRoomImpl != null) {
                    rTCRoomImpl.publishStreamAudio(true);
                }
                C0P9J c0p9j = c0p9h.LIZIZ;
                if (c0p9j != null) {
                    c0p9j.LJ();
                }
                if (!c0p9h.LJ) {
                    c0p9h.LIZLLL(true);
                }
            }
            this.c = true;
        }
    }

    @Override // X.InterfaceC21243017xx
    public final void LJII() {
        if (this.c) {
            C0P9H c0p9h = this.e;
            if (c0p9h != null) {
                ALogger.i("ProfitRTCEngine", "unpublishStream");
                RTCRoomImpl rTCRoomImpl = c0p9h.LJIIIIZZ;
                if (rTCRoomImpl != null) {
                    rTCRoomImpl.publishStreamAudio(false);
                }
                C0P9J c0p9j = c0p9h.LIZIZ;
                if (c0p9j != null) {
                    c0p9j.LJ();
                }
                if (c0p9h.LJ) {
                    c0p9h.LIZLLL(false);
                }
            }
            this.c = false;
        }
    }

    @Override // X.InterfaceC21243017xx
    public final void LIZ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        C0P9H c0p9h = this.e;
        if (c0p9h != null) {
            c0p9h.LIZJ(content);
        }
    }

    @Override // X.InterfaceC21243017xx
    public final void LIZJ(C21242317xq listerner) {
        Intrinsics.checkNotNullParameter(listerner, "listerner");
        this.b.add(listerner);
    }

    @Override // X.InterfaceC21243017xx
    public final void LIZLLL(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        String str7;
        Intrinsics.checkNotNullParameter(context, "context");
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str4)) {
            if (str4 == null) {
                str7 = "";
            } else {
                str7 = str4;
            }
            this.a = str7;
        }
        IsNotNullOrEmptyKt.isNotNullOrEmpty(str5);
        this.e = new C0P9H(context, (C0P9J) this.f.getValue(), (InterfaceC643310P5a) this.g.getValue());
        C0P9L c0p9l = new C0P9L();
        c0p9l.LIZ = str;
        c0p9l.LIZIZ = str2;
        c0p9l.LIZJ = str3;
        if (str4 == null) {
            str4 = "";
        }
        c0p9l.LIZLLL = str4;
        if (str6 == null) {
            str6 = "";
        }
        c0p9l.LJ = str6;
        C0P9H c0p9h = this.e;
        if (c0p9h != null) {
            c0p9h.LIZ(c0p9l);
        }
    }
}
