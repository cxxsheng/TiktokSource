package X;

import Y.ACallableS438S0100000_52;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.serviceimpl.voiceconversion.StreamVCHandler;
import com.ss.android.ugc.aweme.services.audio.IAudioParams;
import com.ss.android.ugc.aweme.services.audio.IAudioService;
import com.ss.android.ugc.aweme.services.audio.IAudioServiceFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SFz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C722600SFz implements IAudioServiceFactory<IAudioParams> {
    public static final C722600SFz LIZ = new C722600SFz();
    public static C1I1F LIZIZ;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1I1F] */
    @Override // com.ss.android.ugc.aweme.services.audio.IAudioServiceFactory
    public final IAudioService getAudioService(IAudioParams iAudioParams) {
        if (LIZIZ == null) {
            LIZIZ = new C0SFB() { // from class: X.1I1F
                public C1I1G LIZ;

                @Override // X.C0SFB
                public final long LJIIIIZZ() {
                    C1I1G c1i1g = this.LIZ;
                    if (c1i1g != null) {
                        return c1i1g.LIZLLL;
                    }
                    return 0L;
                }

                @Override // X.C0SFB
                public final void destroy() {
                    ToolsLogBusiness.StreamVoiceConversion streamVoiceConversion = ToolsLogBusiness.StreamVoiceConversion.INSTANCE;
                    ToolsLogUtil.d(streamVoiceConversion, "begin destroy");
                    C1I1G c1i1g = this.LIZ;
                    if (c1i1g != null) {
                        ToolsLogUtil.d(streamVoiceConversion, "blockingQueue.add:TYPE_DESTROY");
                        LinkedBlockingQueue<C1I1E> linkedBlockingQueue = c1i1g.LIZ;
                        C1I1E c1i1e = new C1I1E();
                        c1i1e.LIZ = 3;
                        linkedBlockingQueue.add(c1i1e);
                    }
                }

                @Override // X.C0SFB
                public final void cancel() {
                    ToolsLogUtil.d(ToolsLogBusiness.StreamVoiceConversion.INSTANCE, "begin cancel");
                    C1I1G c1i1g = this.LIZ;
                    if (c1i1g != null) {
                        c1i1g.LJFF.clear();
                        c1i1g.LJ.clear();
                        StreamVCHandler streamVCHandler = c1i1g.LIZJ;
                        if (streamVCHandler != null) {
                            new C1I1E();
                            Task.callInBackground(new ACallableS438S0100000_52(streamVCHandler, 4));
                        }
                    }
                }

                @Override // X.C0SFB
                public final void init() {
                    C1894850zIe c1894850zIe;
                    ToolsLogUtil.d(ToolsLogBusiness.StreamVoiceConversion.INSTANCE, "begin init");
                    if (this.LIZ == null) {
                        this.LIZ = new C1I1G();
                    }
                    final C1I1G c1i1g = this.LIZ;
                    if (c1i1g != null) {
                        if (c1i1g.LIZJ == null) {
                            c1i1g.LIZIZ = new C1894850zIe();
                            StreamVCHandler streamVCHandler = new StreamVCHandler();
                            C1I1H lifecycle = c1i1g.LJII;
                            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                            streamVCHandler.LIZJ = lifecycle;
                            StreamVCHandler streamVCHandler2 = c1i1g.LIZJ;
                            if (streamVCHandler2 != null) {
                                streamVCHandler2.LIZIZ = new C1I1D() { // from class: X.1I1J
                                    @Override // X.C1I1D
                                    public final void LIZ(int i, String filePath, String msg, long j, long j2, int i2) {
                                        Intrinsics.checkNotNullParameter(filePath, "filePath");
                                        Intrinsics.checkNotNullParameter(msg, "msg");
                                        C1I1G c1i1g2 = c1i1g;
                                        c1i1g2.LIZLLL = j * 1000;
                                        if (i != 0 && i != 1) {
                                            if (i != 2 && i != 3) {
                                                if (i != 4 || !c1i1g2.LIZIZ(c1i1g2.LJFF.get(filePath))) {
                                                    return;
                                                }
                                                c1i1g.LIZ(filePath, false);
                                                return;
                                            }
                                            c1i1g2.LIZ(filePath, false);
                                            return;
                                        }
                                        c1i1g2.LIZ(filePath, true);
                                    }
                                };
                            }
                            c1i1g.LIZJ = streamVCHandler;
                            if (!c1i1g.LJI && (c1894850zIe = c1i1g.LIZIZ) != null) {
                                C1894860zIf c1894860zIfLIZ = c1894850zIe.LIZ();
                                c1i1g.LJI = true;
                                Task.callInBackground(new ACallableS438S0100000_52(c1i1g, 5), c1894860zIfLIZ);
                            }
                        }
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(BtmExtKt.toJSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("passport-auth", "session"), TuplesKt.to("sdk-version", C2268221DjV.LIZ().getAccountService().getSDKVersion()), TuplesKt.to("x-tt-token", C2268221DjV.LIZ().getAccountService().getXTTToken()))));
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        LinkedBlockingQueue<C1I1E> linkedBlockingQueue = c1i1g.LIZ;
                        C1I1E c1i1e = new C1I1E();
                        c1i1e.LIZ = 0;
                        c1i1e.LIZLLL = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                        c1i1e.LIZIZ = "wss://sami.bytedance.com/internal/api/v1/ws";
                        c1i1e.LIZJ = "BrxvYbTLMH";
                        linkedBlockingQueue.add(c1i1e);
                    }
                }

                @Override // X.C0SFB
                public final boolean LJ(String str) {
                    C1I1G c1i1g = this.LIZ;
                    if (c1i1g != null) {
                        return c1i1g.LIZIZ(str);
                    }
                    return false;
                }

                @Override // X.C0SFB
                public final void LIZLLL(final C1I1D vcCallback) {
                    StreamVCHandler streamVCHandler;
                    Intrinsics.checkNotNullParameter(vcCallback, "vcCallback");
                    final C1I1G c1i1g = this.LIZ;
                    if (c1i1g != null && (streamVCHandler = c1i1g.LIZJ) != null) {
                        streamVCHandler.LIZIZ = new C1I1D() { // from class: X.1I1I
                            @Override // X.C1I1D
                            public final void LIZ(int i, String filePath, String msg, long j, long j2, int i2) {
                                Intrinsics.checkNotNullParameter(filePath, "filePath");
                                Intrinsics.checkNotNullParameter(msg, "msg");
                                C1I1G c1i1g2 = c1i1g;
                                c1i1g2.LIZLLL = 1000 * j;
                                if (i != 0 && i != 1) {
                                    if (i != 2 && i != 3) {
                                        if (i == 4) {
                                            if (!c1i1g2.LIZIZ(c1i1g2.LJFF.get(filePath))) {
                                                return;
                                            } else {
                                                c1i1g.LIZ(filePath, false);
                                            }
                                        }
                                    } else {
                                        c1i1g2.LIZ(filePath, false);
                                    }
                                } else {
                                    c1i1g2.LIZ(filePath, true);
                                }
                                C1I1D c1i1d = vcCallback;
                                if (c1i1d != null) {
                                    c1i1d.LIZ(i, filePath, msg, j, j2, i2);
                                }
                            }
                        };
                    }
                }

                @Override // X.C0SFB
                public final void LJIILJJIL(List inputAudios, String speakerId, List outputAudios, String targetAudioFile, List trimInMSTimes, List trimOutMSTimes) {
                    Intrinsics.checkNotNullParameter(speakerId, "speakerId");
                    Intrinsics.checkNotNullParameter(inputAudios, "inputAudios");
                    Intrinsics.checkNotNullParameter(outputAudios, "outputAudios");
                    Intrinsics.checkNotNullParameter(trimInMSTimes, "trimInMSTimes");
                    Intrinsics.checkNotNullParameter(trimOutMSTimes, "trimOutMSTimes");
                    Intrinsics.checkNotNullParameter(targetAudioFile, "targetAudioFile");
                    ToolsLogUtil.d(ToolsLogBusiness.StreamVoiceConversion.INSTANCE, "begin startStreamVC");
                    C1I1G c1i1g = this.LIZ;
                    if (c1i1g != null) {
                        c1i1g.LJFF.put(targetAudioFile, speakerId);
                        c1i1g.LIZ(targetAudioFile, true);
                        LinkedBlockingQueue<C1I1E> linkedBlockingQueue = c1i1g.LIZ;
                        C1I1E c1i1e = new C1I1E();
                        c1i1e.LIZ = 1;
                        c1i1e.LJIILIIL = speakerId;
                        c1i1e.LJIIIIZZ = inputAudios;
                        c1i1e.LJIIIZ = outputAudios;
                        c1i1e.LJIIJ = trimInMSTimes;
                        c1i1e.LJIIJJI = trimOutMSTimes;
                        c1i1e.LJIIL = targetAudioFile;
                        linkedBlockingQueue.add(c1i1e);
                    }
                }
            };
        }
        C1I1F c1i1f = LIZIZ;
        if (c1i1f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("service");
            return null;
        }
        return c1i1f;
    }
}
