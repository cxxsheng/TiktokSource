package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.room.engin.session.AbsSessionEngine;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Avp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282700Avp {
    public final String LIZ;
    public String LIZIZ;
    public final TransmitHandler LIZJ;
    public final AbsSessionEngine LIZLLL;
    public final C281590Au2 LJ;
    public final C309280Bxb LJFF;
    public String LJI;
    public final RunnableC282780Avx LJII;

    public final boolean LIZIZ() {
        if (!LIZJ()) {
            return false;
        }
        C281590Au2 c281590Au2 = this.LJ;
        if (!(c281590Au2 instanceof C281590Au2) || c281590Au2 == null || !c281590Au2.LJIILJJIL) {
            return false;
        }
        return true;
    }

    public final boolean LIZJ() {
        C309280Bxb c309280Bxb = this.LJFF;
        if (!Intrinsics.areEqual(c309280Bxb.LIZIZ.LIZIZ(), C2398831Iog.LIZ) && !Intrinsics.areEqual(c309280Bxb.LIZIZ.LIZIZ(), C2398821Iof.LIZ)) {
            return false;
        }
        return true;
    }

    public final void LIZLLL() {
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VirtualContainer---RemoveContainer, roomId = ");
        String str2 = this.LIZIZ;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        sb.append(", uniqueKey = ");
        String str4 = this.LJI;
        if (str4 != null) {
            str3 = str4;
        }
        sb.append(str3);
        sb.append(",hashcode = ");
        sb.append(hashCode());
        ALogger.i(str, StringBuilderCache.release(sb));
        this.LJFF.LIZJ(new C282890Aw8(this.LIZIZ, new EndReason.LIVE_DISTRIBUTION_EXIT("splitStopContinue")));
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Avx] */
    public C282700Avp(C282550Ava initParams) {
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LIZ = "LiveDistributionController";
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VirtualRoomContainer_<init>_mHandler");
        TransmitHandler transmitHandler2 = transmitHandler;
        this.LIZJ = transmitHandler2;
        AbsSessionEngine absSessionEngine = new AbsSessionEngine();
        this.LIZLLL = absSessionEngine;
        C281590Au2 c281590Au2 = new C281590Au2(initParams, absSessionEngine);
        this.LJ = c281590Au2;
        C309280Bxb c309280Bxb = new C309280Bxb(c281590Au2);
        this.LJFF = c309280Bxb;
        c281590Au2.LJIIL = transmitHandler2;
        c281590Au2.LJIIJJI = c309280Bxb;
        this.LJII = new Runnable() { // from class: X.0Avx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str = this.a.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VirtualContainer---ContinueExitLive, roomId = ");
                String str2 = this.a.LIZIZ;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                sb.append(str2);
                sb.append(", uniqueKey = ");
                String str4 = this.a.LJI;
                if (str4 != null) {
                    str3 = str4;
                }
                sb.append(str3);
                sb.append(",hashcode = ");
                sb.append(this.a.hashCode());
                ALogger.i(str, StringBuilderCache.release(sb));
                C309280Bxb c309280Bxb2 = this.a.LJFF;
                new EndReason.LIVE_DISTRIBUTION_EXIT("splitStopContinue");
                c309280Bxb2.LIZJ(new AbstractC283060AwP() { // from class: X.0Aw7
                });
            }
        };
    }

    public final void LIZ(boolean z) {
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VirtualContainer---ExitRoom, isAysnc = ");
        sb.append(z);
        sb.append(",roomId = ");
        String str2 = this.LIZIZ;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        sb.append(", uniqueKey = ");
        String str4 = this.LJI;
        if (str4 == null) {
            str4 = "";
        }
        sb.append(str4);
        sb.append(", hashcode = ");
        sb.append(hashCode());
        ALogger.i(str, StringBuilderCache.release(sb));
        if (z) {
            String str5 = this.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("VirtualContainer---PartExitLive, roomId = ");
            String str6 = this.LIZIZ;
            if (str6 == null) {
                str6 = "";
            }
            sb2.append(str6);
            sb2.append(", uniqueKey = ");
            String str7 = this.LJI;
            if (str7 != null) {
                str3 = str7;
            }
            sb2.append(str3);
            sb2.append(",hashcode = ");
            sb2.append(hashCode());
            ALogger.i(str5, StringBuilderCache.release(sb2));
            this.LJFF.LIZJ(new C283050AwO(this.LIZIZ, new EndReason.LIVE_DISTRIBUTION_EXIT("splitStopPart")));
            this.LIZJ.post(this.LJII);
            return;
        }
        String str8 = this.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("VirtualContainer---FullExitLive, roomId = ");
        String str9 = this.LIZIZ;
        if (str9 == null) {
            str9 = "";
        }
        sb3.append(str9);
        sb3.append(", uniqueKey = ");
        String str10 = this.LJI;
        if (str10 != null) {
            str3 = str10;
        }
        sb3.append(str3);
        sb3.append(",hashcode = ");
        sb3.append(hashCode());
        ALogger.i(str8, StringBuilderCache.release(sb3));
        this.LJFF.LIZJ(new C282930AwC(true, this.LIZIZ, new EndReason.LIVE_DISTRIBUTION_EXIT("splitStopContinue")));
    }
}
