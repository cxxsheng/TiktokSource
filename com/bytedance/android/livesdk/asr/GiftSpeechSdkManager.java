package com.bytedance.android.livesdk.asr;

import X.C0QFQ;
import X.C1486680ogJ;
import X.C1486800ogV;
import X.C15979067i;
import X.C1E4N;
import X.C1E4P;
import X.C442650HHg;
import X.C468180IHl;
import X.HandlerThreadC2213981BeD;
import X.InterfaceC1487270ohG;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC20938116ps;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.speech.speechengine.SpeechEngine;
import com.bytedance.speech.speechengine.SpeechEngineGenerator;
import com.bytedance.speech.speechengine.SpeechEngineLoader;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS173S1100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.ALambdaS93S0201000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GiftSpeechSdkManager implements InterfaceC1487270ohG {
    public final C468180IHl LIZ;
    public volatile SpeechEngine LIZIZ;
    public volatile boolean LIZJ;
    public final AtomicInteger LIZLLL;
    public C1E4P LJ;
    public volatile HandlerThreadC2213981BeD LJFF;
    public volatile int LJI;
    public final GiftSpeechSdkManager$mSdkListener$1 LJII;
    public C1E4N LJIIIIZZ;

    public final void LJII() {
        LIZJ("stopEngine", new ALambdaS933S0100000_49(this, 107), false, true);
    }

    public final void LIZIZ() {
        LIZJ("destroyEngine", new ALambdaS933S0100000_49(this, 103), false, true);
        this.LJ = null;
        LJIIIIZZ();
        HandlerThreadC2213981BeD handlerThreadC2213981BeD = this.LJFF;
        if (handlerThreadC2213981BeD != null) {
            handlerThreadC2213981BeD.quit();
        }
        this.LJFF = null;
    }

    public final void LIZLLL() {
        LJIIIIZZ();
        LIZJ("finishTalking", new ALambdaS933S0100000_49(this, 104), false, true);
    }

    public final void LJI() {
        boolean zIsAnchor;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            zIsAnchor = interfaceC1642330sjM.isAnchor();
        } else {
            zIsAnchor = true;
        }
        ((InterfaceC20938116ps) C1486680ogJ.LIZ(InterfaceC20938116ps.class)).wL0(zIsAnchor, this);
        LIZJ("startEngine", new ALambdaS933S0100000_49(this, 106), true, true);
    }

    public final void LJIIIIZZ() {
        boolean zIsAnchor;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            zIsAnchor = interfaceC1642330sjM.isAnchor();
        } else {
            zIsAnchor = true;
        }
        ((InterfaceC20938116ps) C1486680ogJ.LIZ(InterfaceC20938116ps.class)).Nd1(zIsAnchor, this);
        this.LJIIIIZZ = null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.android.livesdk.asr.GiftSpeechSdkManager$mSdkListener$1] */
    public GiftSpeechSdkManager(C468180IHl giftASREventTracker) {
        Intrinsics.checkNotNullParameter(giftASREventTracker, "giftASREventTracker");
        this.LIZ = giftASREventTracker;
        this.LIZLLL = new AtomicInteger(0);
        this.LJI = 44100;
        this.LJII = new SpeechEngine.SpeechListener() { // from class: com.bytedance.android.livesdk.asr.GiftSpeechSdkManager$mSdkListener$1
            @Override // com.bytedance.speech.speechengine.SpeechEngine.SpeechListener
            public final void onSpeechMessage(int i, byte[] bArr, int i2) {
                GiftSpeechSdkManager giftSpeechSdkManager = this.LIZ;
                giftSpeechSdkManager.LIZJ("onSdkMessage", new ALambdaS93S0201000_49(giftSpeechSdkManager, i, bArr, 0), false, false);
            }
        };
    }

    public final ASRResult LJ(String str) {
        try {
            return (ASRResult) GsonHelper.get().fromJson(str, ASRResult.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.asr.GiftSpeechSdkManager", "pares", "java/lang/Throwable", ProfileManager.VERSION);
            this.LIZ.LIZIZ("parseResult", "failed", th);
            return null;
        }
    }

    public final void LJIIIZ(List<String> hotWordsList) {
        Intrinsics.checkNotNullParameter(hotWordsList, "hotWordsList");
        if (!this.LIZJ && (!hotWordsList.isEmpty())) {
            final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hotWordsList, 10));
            for (final String str : hotWordsList) {
                final double dLJFF = C0QFQ.LIZ().LJFF();
                arrayList.add(new Object(str, dLJFF) { // from class: X.01yP

                    @SerializedName("word")
                    public final String LIZ;

                    @SerializedName("scale")
                    public final double LIZIZ;

                    public final Object[] LIZ() {
                        return new Object[]{this.LIZ, Double.valueOf(this.LIZIZ)};
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (obj instanceof C549801yP) {
                            return CheckNpe.checkEqual(((C549801yP) obj).LIZ(), LIZ());
                        }
                        return false;
                    }

                    public final int hashCode() {
                        return Objects.hash(LIZ());
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("HotWord:%s,%s", LIZ());
                    }

                    {
                        Intrinsics.checkNotNullParameter(str, "word");
                        this.LIZ = str;
                        this.LIZIZ = dLJFF;
                    }
                });
            }
            LIZJ("setHotWords", new ALambdaS173S1100000_49(GsonProtectorUtils.toJson(GsonHelper.get(), new Object(arrayList) { // from class: X.0ay4

                @SerializedName("hotwords")
                public final List<C549801yP> LIZ;

                public final int hashCode() {
                    return Objects.hash(this.LIZ);
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("HotWordList:%s", this.LIZ);
                }

                {
                    Intrinsics.checkNotNullParameter(arrayList, "hotWords");
                    this.LIZ = arrayList;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C959530ay4)) {
                        return false;
                    }
                    return CheckNpe.checkEqual(new Object[]{((C959530ay4) obj).LIZ}, new Object[]{this.LIZ});
                }
            }), this, 2), false, true);
        }
    }

    public final int LJFF(SpeechEngine speechEngine, int i) {
        int iSendDirective = speechEngine.sendDirective(i, "");
        C468180IHl c468180IHl = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(type=");
        sb.append(i);
        sb.append(", result=");
        sb.append(iSendDirective);
        sb.append(')');
        c468180IHl.LIZJ("sendDirective", StringBuilderCache.release(sb));
        return iSendDirective;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    @Override // X.InterfaceC1487270ohG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(long r9, java.lang.Object r11, int r12) {
        /*
            r8 = this;
            r8.LJI = r12
            boolean r0 = r8.LIZJ
            if (r0 == 0) goto L7
            return
        L7:
            boolean r0 = r11 instanceof java.nio.ByteBuffer
            r2 = 0
            if (r0 == 0) goto L66
            java.nio.ByteBuffer r11 = (java.nio.ByteBuffer) r11
            if (r11 == 0) goto L66
            X.1E4N r7 = r8.LJIIIIZZ
            r4 = 0
            r1 = 1
            if (r7 == 0) goto L42
            boolean r0 = r7.LIZ(r11)
            if (r0 == 0) goto L60
            int r0 = r7.LIZLLL
            if (r0 > 0) goto L5c
            r8.LJIIIIZZ = r2
            r6 = 0
        L23:
            kotlin.jvm.internal.ALambdaS1031S0100000_49 r5 = new kotlin.jvm.internal.ALambdaS1031S0100000_49
            r0 = 0
            r5.<init>(r8, r0)
            boolean r0 = r7.LIZIZ
            if (r0 != 0) goto L40
            r7.LIZIZ = r1
            byte[] r3 = r7.LJ
            int r0 = r7.LIZJ
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            long r0 = r7.LIZ
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r5.invoke(r3, r2, r0)
        L40:
            if (r6 == 0) goto L5c
        L42:
            r11.position(r4)
            int r2 = r11.remaining()
            X.1E4N r1 = new X.1E4N
            X.1E4O r0 = X.C0QFQ.LIZ()
            int r0 = r0.LIZJ()
            int r2 = r2 * r0
            r1.<init>(r2, r9)
            r8.LJIIIIZZ = r1
            r1.LIZ(r11)
        L5c:
            r11.position(r4)
            return
        L60:
            r8.LJIIIIZZ = r2
            r6 = 1
            if (r6 == 0) goto L40
            goto L23
        L66:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.asr.GiftSpeechSdkManager.LIZ(long, java.lang.Object, int):void");
    }

    /* JADX WARN: Type inference failed for: r0v43, types: [X.1BeD] */
    public final void LIZJ(String str, Function1 function1, boolean z, boolean z2) {
        IBaseUser user;
        int andIncrement = this.LIZLLL.getAndIncrement();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(andIncrement);
        String strRelease = StringBuilderCache.release(sb);
        if (this.LIZJ) {
            C468180IHl c468180IHl = this.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("engine is destroyed, skip ");
            sb2.append(strRelease);
            c468180IHl.LIZJ("enqueue", StringBuilderCache.release(sb2));
            return;
        }
        if (z2) {
            this.LIZ.LIZJ("enqueue", strRelease);
        }
        if (this.LJFF == null) {
            this.LJFF = new TransmitHandlerThread() { // from class: X.1BeD
                public CallbackRunnable _d_p;
            };
        }
        if (z2) {
            this.LIZ.LIZJ("dequeue", strRelease);
        }
        if (this.LIZJ) {
            C468180IHl c468180IHl2 = this.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("engine is destroyed, skip ");
            sb3.append(strRelease);
            c468180IHl2.LIZJ("enqueue", StringBuilderCache.release(sb3));
            return;
        }
        SpeechEngine speechEngineGenerator = this.LIZIZ;
        if (speechEngineGenerator == null) {
            String idString = null;
            if (z) {
                speechEngineGenerator = SpeechEngineGenerator.getInstance();
                speechEngineGenerator.createEngine();
                Intrinsics.checkNotNull(speechEngineGenerator);
                speechEngineGenerator.setContext(C442650HHg.LIZ());
                speechEngineGenerator.setOptionString("engine_name", "asr");
                speechEngineGenerator.setOptionString("appid", C0QFQ.LIZ().LIZ());
                speechEngineGenerator.setOptionString("token", C0QFQ.LIZ().LIZIZ());
                speechEngineGenerator.setOptionString("asr_address", "wss://speech.bytedance.com");
                speechEngineGenerator.setOptionString("asr_uri", "/api/v2/asr");
                speechEngineGenerator.setOptionString("asr_cluster", C0QFQ.LIZ().LIZLLL());
                InterfaceC15980067j.LJJLIL.getClass();
                InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                if (interfaceC1642330sjM != null && (user = interfaceC1642330sjM.m51()) != null) {
                    idString = user.getIdString();
                }
                speechEngineGenerator.setOptionString("uid", idString);
                speechEngineGenerator.setOptionBoolean("asr_auto_stop", false);
                speechEngineGenerator.setOptionBoolean("asr_enable_itn", true);
                speechEngineGenerator.setOptionString("recorder_data_source_type", "Stream");
                speechEngineGenerator.setOptionBoolean("enable_resampler", true);
                speechEngineGenerator.setOptionInt("custom_channel", 2);
                speechEngineGenerator.setOptionInt("custom_sample_rate", this.LJI);
                speechEngineGenerator.setOptionInt("channel", 1);
                speechEngineGenerator.setOptionInt("sample_rate", 16000);
                speechEngineGenerator.setOptionBoolean("enable_filter_head_silence", true);
                int iInitEngine = speechEngineGenerator.initEngine();
                C468180IHl c468180IHl3 = this.LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("initializeEngine (state=");
                sb4.append(SpeechEngineLoader.getInstance().state);
                sb4.append(", result=");
                sb4.append(iInitEngine);
                sb4.append(')');
                c468180IHl3.LIZJ("createSpeechEngine", StringBuilderCache.release(sb4));
                C1E4P c1e4p = this.LJ;
                if (c1e4p != null) {
                    c1e4p.LJ(iInitEngine);
                }
                if (iInitEngine != 0) {
                    speechEngineGenerator.destroyEngine();
                } else {
                    speechEngineGenerator.setListener(this.LJII);
                    this.LIZIZ = speechEngineGenerator;
                }
            }
            C468180IHl c468180IHl4 = this.LIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("engine is null, skip ");
            sb5.append(strRelease);
            c468180IHl4.LIZJ("getSpeechEngine", StringBuilderCache.release(sb5));
            return;
        }
        function1.invoke(speechEngineGenerator);
    }
}
