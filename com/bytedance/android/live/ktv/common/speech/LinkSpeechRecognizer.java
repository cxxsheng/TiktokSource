package com.bytedance.android.live.ktv.common.speech;

import X.C04O3;
import X.C08KX;
import X.C0P0R;
import X.C0PYR;
import X.C0PYT;
import X.C12M5;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C1637570sbg;
import X.C1E4A;
import X.C1E4B;
import X.C1E4D;
import X.C270760AcZ;
import X.C644880PBb;
import X.C648650PPo;
import X.C649740PTt;
import X.C652110PbC;
import X.C936650aNA;
import X.C945080aal;
import X.InterfaceC639450Ovs;
import X.InterfaceC644870PBa;
import X.InterfaceC670430QBi;
import Y.AConsumerS136S0100000_49;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.ktv.common.api.KtvCommonApi;
import com.bytedance.android.live.ktv.common.model.api.SearchFingerprintResponse;
import com.bytedance.android.live.ktv.common.speech.LinkSpeechRecognizer;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.model.OrderSongTurnOnConfig;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.component.lyric.ViewPainter;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.speech.speechengine.SpeechEngine;
import com.bytedance.speech.speechengine.SpeechEngineGenerator;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS1S0402100_49;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS6S0210100_49;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class LinkSpeechRecognizer implements InterfaceC644870PBa {
    public C08KX LIZ;
    public boolean LIZIZ;
    public InterfaceC639450Ovs LIZJ;
    public Client LIZLLL;
    public C1E4D LJ;
    public SpeechEngine LJFF;
    public long LJI;
    public SpeechEngine LJII;
    public long LJIIIIZZ;
    public Disposable LJIIJ;
    public Disposable LJIIJJI;
    public Disposable LJIIL;
    public C0PYR LJIILIIL;
    public C1E4A LJIILJJIL;
    public C1E4A LJIILL;
    public InterfaceC670430QBi LJIILLIIL;
    public boolean LJIL;
    public boolean LJJ;
    public boolean LJJI;
    public Disposable LJJIIJZLJL;
    public AudienceLyricsRecognizer LJJIIZ;
    public final CompositeDisposable LJIIIZ = new CompositeDisposable();
    public final Lazy LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(67));
    public final ArrayBlockingQueue<byte[]> LJIJ = new ArrayBlockingQueue<>(3072);
    public final AtomicInteger LJIJI = new AtomicInteger(0);
    public final AtomicBoolean LJIJJ = new AtomicBoolean(true);
    public final AtomicBoolean LJIJJLI = new AtomicBoolean(true);
    public final Map<String, String> LJJIFFI = new LinkedHashMap();
    public final Lazy LJJII = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(65));
    public final Lazy LJJIII = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 111));
    public final Lazy LJJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(66));

    @Override // X.InterfaceC644870PBa
    public final String getAppId() {
        return null;
    }

    @Override // X.InterfaceC644870PBa
    public final boolean LIZJ() {
        return this.LJJ;
    }

    public final boolean LJIIIZ() {
        return ((Boolean) this.LJJII.getValue()).booleanValue();
    }

    public final int LJIIJ() {
        return ((Number) this.LJIIZILJ.getValue()).intValue();
    }

    @Override // X.InterfaceC644870PBa
    public final boolean LIZ() {
        if (C270760AcZ.LJIIIIZZ()) {
            return this.LJJI;
        }
        AudienceLyricsRecognizer audienceLyricsRecognizer = this.LJJIIZ;
        if (audienceLyricsRecognizer != null && audienceLyricsRecognizer.LJIIIZ) {
            return true;
        }
        return false;
    }

    public final void LJIJ() {
        Disposable disposable;
        Disposable disposable2 = this.LJJIIJZLJL;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LJJIIJZLJL) != null) {
            disposable.dispose();
        }
        this.LJJIIJZLJL = null;
    }

    public final byte[] LJII() {
        ArrayList arrayList = new ArrayList();
        this.LJIJ.drainTo(arrayList);
        Iterator it = arrayList.iterator();
        int length = 0;
        while (it.hasNext()) {
            length += ((byte[]) it.next()).length;
        }
        byte[] bArr = new byte[length];
        Iterator it2 = arrayList.iterator();
        int length2 = 0;
        while (it2.hasNext()) {
            byte[] bArr2 = (byte[]) it2.next();
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        this.LJIJI.set(0);
        return bArr;
    }

    public final void LJIILIIL() {
        ImageView aiTagView;
        TextView aiTipsTextView;
        C0PYT c0pytLIZIZ;
        Disposable disposable;
        ALogger.i("LinkSpeechRecognizer", "anchor hideLyrics");
        Disposable disposable2 = this.LJIIJJI;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LJIIJJI) != null) {
            disposable.dispose();
        }
        C0PYR c0pyr = this.LJIILIIL;
        if (c0pyr != null && (c0pytLIZIZ = c0pyr.LIZIZ()) != null) {
            c0pytLIZIZ.reset();
        }
        InterfaceC670430QBi interfaceC670430QBi = this.LJIILLIIL;
        if (interfaceC670430QBi != null) {
            interfaceC670430QBi.LIZ();
        }
        this.LJJI = false;
        C08KX c08kx = this.LIZ;
        if (c08kx != null && (aiTipsTextView = c08kx.getAiTipsTextView()) != null) {
            aiTipsTextView.setVisibility(8);
        }
        C08KX c08kx2 = this.LIZ;
        if (c08kx2 != null && (aiTagView = c08kx2.getAiTagView()) != null) {
            aiTagView.setVisibility(8);
        }
    }

    @Override // X.InterfaceC644870PBa
    public final void destroyEngine() {
        Disposable disposable;
        Disposable disposable2;
        Disposable disposable3;
        ALogger.i("LinkSpeechRecognizer", "destroyEngine");
        ((LinkedHashMap) this.LJJIFFI).clear();
        LJIILIIL();
        LJIIZILJ(null, 0L, 0);
        AudienceLyricsRecognizer audienceLyricsRecognizer = this.LJJIIZ;
        if (audienceLyricsRecognizer != null) {
            audienceLyricsRecognizer.LIZ();
        }
        this.LIZIZ = false;
        this.LIZ = null;
        SpeechEngine speechEngine = this.LJFF;
        if (speechEngine != null) {
            speechEngine.destroyEngine();
        }
        this.LJI = -1L;
        this.LJFF = null;
        SpeechEngine speechEngine2 = this.LJII;
        if (speechEngine2 != null) {
            speechEngine2.destroyEngine();
        }
        this.LJIIIIZZ = -1L;
        this.LJII = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJIIIZ.clear();
        Disposable disposable4 = this.LJIIJJI;
        if (disposable4 != null && !disposable4.isDisposed() && (disposable3 = this.LJIIJJI) != null) {
            disposable3.dispose();
        }
        Disposable disposable5 = this.LJIIJ;
        if (disposable5 != null && !disposable5.isDisposed() && (disposable2 = this.LJIIJ) != null) {
            disposable2.dispose();
        }
        Disposable disposable6 = this.LJIIL;
        if (disposable6 != null && !disposable6.isDisposed() && (disposable = this.LJIIL) != null) {
            disposable.dispose();
        }
        this.LJIILLIIL = null;
        LJIJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b3 A[PHI: r1
      0x00b3: PHI (r1v6 java.lang.String) = (r1v1 java.lang.String), (r1v7 java.lang.String) binds: [B:10:0x0019, B:8:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC644870PBa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() throws org.json.JSONException {
        /*
            r10 = this;
            java.lang.String r2 = "LinkSpeechRecognizer"
            java.lang.String r0 = "stopRecognize"
            com.bytedance.android.live.core.log.ALogger.i(r2, r0)
            boolean r1 = r10.LJJ
            r6 = 0
            r0 = 1
            if (r1 != r0) goto Lbc
            r5 = 1
        Le:
            X.1E4A r3 = r10.LJIILL
            java.lang.String r4 = ""
            if (r3 == 0) goto L18
            java.lang.String r1 = r3.LIZIZ
            if (r1 != 0) goto Lb3
        L18:
            r1 = r4
            if (r3 != 0) goto Lb3
            r0 = 0
        L1c:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            org.json.JSONObject r8 = new org.json.JSONObject
            r8.<init>()
            java.lang.String r0 = "is_recognizing"
            r8.put(r0, r5)
            int r0 = r1.length()
            if (r0 == 0) goto L35
            java.lang.String r0 = "song_id"
            r8.put(r0, r1)
        L35:
            int r0 = r4.length()
            if (r0 == 0) goto L40
            java.lang.String r0 = "song_name"
            r8.put(r0, r4)
        L40:
            if (r3 == 0) goto L4b
            java.lang.String r1 = "similarity"
            int r0 = r3.intValue()
            r8.put(r1, r0)
        L4b:
            com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness r3 = com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness.AILyricsRecognize
            com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent r4 = com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent.LyricsRecognize
            java.lang.String r5 = "stopRecognize"
            r7 = 0
            r9 = 88
            X.C936650aNA.LIZIZ(r3, r4, r5, r6, r7, r8, r9)
            r10.LJJ = r6
            r10.LJIILIIL()
            r0 = 0
            r10.LJIIZILJ(r7, r0, r6)
            io.reactivex.disposables.Disposable r0 = r10.LJIIL
            if (r0 == 0) goto L72
            boolean r0 = r0.isDisposed()
            if (r0 != 0) goto L72
            io.reactivex.disposables.Disposable r0 = r10.LJIIL
            if (r0 == 0) goto L72
            r0.dispose()
        L72:
            kotlin.jvm.internal.Ref$IntRef r5 = new kotlin.jvm.internal.Ref$IntRef
            r5.<init>()
            r0 = 10
            r5.element = r0
            r3 = 1
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            io.reactivex.Observable r1 = X.C1631590sS2.LIZLLL(r3, r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r4 = r1.observeOn(r0)
            kotlin.jvm.internal.ALambdaS521S0200000_49 r3 = new kotlin.jvm.internal.ALambdaS521S0200000_49
            r0 = 10
            r3.<init>(r5, r10, r0)
            Y.AConsumerS136S0100000_49 r1 = new Y.AConsumerS136S0100000_49
            r0 = 38
            r1.<init>(r3, r0)
            io.reactivex.disposables.Disposable r0 = r4.subscribe(r1)
            r10.LJIIL = r0
            java.lang.String r0 = "onStop"
            com.bytedance.android.live.core.log.ALogger.i(r2, r0)
            r10.LJIJ()
            r10.LJIILL = r7
            r10.LJIILJJIL = r7
            java.util.Map<java.lang.String, java.lang.String> r0 = r10.LJJIFFI
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            r0.clear()
            return
        Lb3:
            java.lang.String r0 = r3.LJII
            if (r0 == 0) goto Lb8
            r4 = r0
        Lb8:
            int r0 = r3.LJFF
            goto L1c
        Lbc:
            r5 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ktv.common.speech.LinkSpeechRecognizer.LIZLLL():void");
    }

    @Override // X.InterfaceC644870PBa
    public final void initEngine() {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        if (!this.LIZIZ) {
            this.LIZIZ = true;
            SpeechEngine speechEngineGenerator = SpeechEngineGenerator.getInstance();
            Integer numValueOf4 = null;
            if (speechEngineGenerator != null) {
                this.LJFF = speechEngineGenerator;
                this.LJI = speechEngineGenerator.createEngine();
                SpeechEngine speechEngine = this.LJFF;
                if (speechEngine != null) {
                    speechEngine.setOptionString("log_level", "TRACE");
                }
                SpeechEngine speechEngine2 = this.LJFF;
                if (speechEngine2 != null) {
                    speechEngine2.setOptionString("debug_path", "");
                }
                SpeechEngine speechEngine3 = this.LJFF;
                if (speechEngine3 != null) {
                    speechEngine3.setOptionString("engine_name", "afp");
                }
                SpeechEngine speechEngine4 = this.LJFF;
                if (speechEngine4 != null) {
                    numValueOf2 = Integer.valueOf(speechEngine4.initEngine());
                    if (numValueOf2 != null && numValueOf2.intValue() == 0) {
                        SpeechEngine speechEngine5 = this.LJFF;
                        if (speechEngine5 != null) {
                            numValueOf3 = Integer.valueOf(speechEngine5.resetEngine(this.LJI));
                        } else {
                            numValueOf3 = null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("reset fp engine, ret = ");
                        sb.append(numValueOf3);
                        ALogger.i("LinkSpeechRecognizer", StringBuilderCache.release(sb));
                    }
                } else {
                    numValueOf2 = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("init fp engine error, ret = ");
                sb2.append(numValueOf2);
                ALogger.i("LinkSpeechRecognizer", StringBuilderCache.release(sb2));
            }
            SpeechEngine speechEngineGenerator2 = SpeechEngineGenerator.getInstance();
            if (speechEngineGenerator2 != null) {
                this.LJII = speechEngineGenerator2;
                this.LJIIIIZZ = speechEngineGenerator2.createEngine();
                SpeechEngine speechEngine6 = this.LJII;
                if (speechEngine6 != null) {
                    speechEngine6.setOptionString("log_level", "TRACE");
                }
                SpeechEngine speechEngine7 = this.LJII;
                if (speechEngine7 != null) {
                    speechEngine7.setOptionString("debug_path", "");
                }
                SpeechEngine speechEngine8 = this.LJII;
                if (speechEngine8 != null) {
                    speechEngine8.setOptionString("engine_name", "coversong");
                }
                SpeechEngine speechEngine9 = this.LJII;
                if (speechEngine9 != null) {
                    numValueOf = Integer.valueOf(speechEngine9.initEngine());
                    if (numValueOf != null && numValueOf.intValue() == 0) {
                        SpeechEngine speechEngine10 = this.LJII;
                        if (speechEngine10 != null) {
                            numValueOf4 = Integer.valueOf(speechEngine10.resetEngine(this.LJIIIIZZ));
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("reset cover engine, ret = ");
                        sb3.append(numValueOf4);
                        ALogger.i("LinkSpeechRecognizer", StringBuilderCache.release(sb3));
                        return;
                    }
                } else {
                    numValueOf = null;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("init cover engine error, ret = ");
                sb4.append(numValueOf);
                ALogger.i("LinkSpeechRecognizer", StringBuilderCache.release(sb4));
            }
        }
    }

    @Override // X.InterfaceC644870PBa
    public final void onSei(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        AudienceLyricsRecognizer audienceLyricsRecognizer = this.LJJIIZ;
        if (audienceLyricsRecognizer != null) {
            audienceLyricsRecognizer.LIZIZ(sei);
        }
    }

    @Override // X.InterfaceC644870PBa
    public final void LJ(C644880PBb listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ALogger.i("LinkSpeechRecognizer", "setRecognizeResultListener");
        this.LJIILLIIL = listener;
        AudienceLyricsRecognizer audienceLyricsRecognizer = this.LJJIIZ;
        if (audienceLyricsRecognizer != null) {
            audienceLyricsRecognizer.LIZIZ = listener;
        }
    }

    @Override // X.InterfaceC644870PBa
    public final void LJFF(ConstraintLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ALogger.i("LinkSpeechRecognizer", "detachLyricsView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(parent, this.LIZ);
    }

    public final void LJIIIIZZ(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            int iRemaining = byteBuffer.remaining();
            byte[] bArr = new byte[iRemaining];
            byteBuffer.get(bArr);
            if (this.LJIJI.get() >= LJIIJ()) {
                return;
            }
            if (this.LJIJ.offer(bArr)) {
                this.LJIJI.addAndGet(iRemaining);
                int i = this.LJIJI.get();
                if (this.LJIJJ.get() && i >= ((Number) this.LJJIII.getValue()).floatValue()) {
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    if (this.LJIJJ.compareAndSet(true, false)) {
                        final byte[] bArrLJII = LJII();
                        GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.1E4E
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                LinkSpeechRecognizer linkSpeechRecognizer = this.a;
                                byte[] bArr2 = bArrLJII;
                                long j = jCurrentTimeMillis;
                                SpeechEngine speechEngine = linkSpeechRecognizer.LJII;
                                if (speechEngine != null) {
                                    linkSpeechRecognizer.LJIIJJI(j, speechEngine, false, bArr2);
                                }
                            }
                        });
                        if (!((Boolean) this.LJJIIJ.getValue()).booleanValue()) {
                            this.LJIJ.clear();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!((Boolean) this.LJJIIJ.getValue()).booleanValue() || this.LJIJJ.get() || !this.LJIJJLI.get() || i < LJIIJ()) {
                    return;
                }
                final long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (!this.LJIJJLI.compareAndSet(true, false)) {
                    return;
                }
                final byte[] bArrLJII2 = LJII();
                GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.1E4C
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        SpeechEngine speechEngine;
                        Integer numValueOf;
                        LinkSpeechRecognizer linkSpeechRecognizer = this.a;
                        byte[] bArr2 = bArrLJII2;
                        long j = jCurrentTimeMillis2;
                        linkSpeechRecognizer.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("verifySongInfo, displayRecognitionResult : ");
                        sb.append(linkSpeechRecognizer.LJIILL);
                        ALogger.i("LinkSpeechRecognizer", StringBuilderCache.release(sb));
                        C1E4A c1e4a = linkSpeechRecognizer.LJIILL;
                        if (c1e4a == null) {
                            SpeechEngine speechEngine2 = linkSpeechRecognizer.LJII;
                            if (speechEngine2 != null) {
                                linkSpeechRecognizer.LJIIJJI(j, speechEngine2, false, bArr2);
                                return;
                            }
                            return;
                        }
                        if (c1e4a.LJFF > KtvSettingHelper.LJIL().LJIILJJIL()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("has recognize result, similarity: ");
                            C1E4A c1e4a2 = linkSpeechRecognizer.LJIILL;
                            if (c1e4a2 != null) {
                                numValueOf = Integer.valueOf(c1e4a2.LJFF);
                            } else {
                                numValueOf = null;
                            }
                            sb2.append(numValueOf);
                            ALogger.i("LinkSpeechRecognizer", StringBuilderCache.release(sb2));
                            return;
                        }
                        C1E4A c1e4a3 = linkSpeechRecognizer.LJIILL;
                        if (c1e4a3 == null) {
                            return;
                        }
                        int i2 = c1e4a3.LIZ;
                        if (i2 != 0) {
                            if (i2 != 1 || (speechEngine = linkSpeechRecognizer.LJII) == null) {
                                return;
                            }
                            linkSpeechRecognizer.LJIIJJI(j, speechEngine, true, bArr2);
                            return;
                        }
                        SpeechEngine speechEngine3 = linkSpeechRecognizer.LJFF;
                        if (speechEngine3 == null) {
                            return;
                        }
                        linkSpeechRecognizer.LJIIL(j, speechEngine3, true, bArr2);
                    }
                });
                this.LJIJ.clear();
                return;
            }
            ALogger.w("LinkSpeechRecognizer", "Buffer queue is full, dropping audio data");
        }
    }

    public final void LJIILLIIL(C1E4A c1e4a) throws JSONException {
        TextView aiTipsTextView;
        LyricsDisplayConfig lyricsDisplayConfigLJ;
        Disposable disposable;
        Disposable disposable2;
        if (!this.LJJ) {
            return;
        }
        Disposable disposable3 = this.LJIIL;
        if (disposable3 != null && !disposable3.isDisposed() && (disposable2 = this.LJIIL) != null) {
            disposable2.dispose();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recognizeSuccess, songName: ");
        sb.append(c1e4a.LJII);
        sb.append(", similarity: ");
        sb.append(c1e4a.LJFF);
        ALogger.i("LinkSpeechRecognizer", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = (System.currentTimeMillis() - c1e4a.LJI) + ((long) (c1e4a.LIZLLL * 1000));
        int i = c1e4a.LJ * 1000;
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = jCurrentTimeMillis + KtvSettingHelper.LJIL().LJIIL();
        Disposable disposable4 = this.LJIIJJI;
        if (disposable4 != null && !disposable4.isDisposed() && (disposable = this.LJIIJJI) != null) {
            disposable.dispose();
        }
        this.LJIIJJI = C1631590sS2.LIZIZ(0L, 55L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS1S0402100_49(longRef, 55L, this, new Ref.LongRef(), KtvSettingHelper.LJIL().LJIILIIL(), c1e4a, i, 0), 38));
        String str = c1e4a.LIZJ;
        String str2 = c1e4a.LIZIZ;
        if (str2 == null) {
            str2 = "";
        }
        String strLIZJ = C648650PPo.LIZJ(str, str2);
        C0PYR c0pyr = this.LJIILIIL;
        if (c0pyr != null && (lyricsDisplayConfigLJ = c0pyr.LJ()) != null) {
            C652110PbC c652110PbCLIZ = C648650PPo.LIZ(c1e4a.LIZJ, strLIZJ, lyricsDisplayConfigLJ);
            c652110PbCLIZ.LJII = c1e4a.LJIIIIZZ;
            C0PYR c0pyr2 = this.LJIILIIL;
            if (c0pyr2 != null) {
                c0pyr2.LJIIL(c652110PbCLIZ);
            }
        }
        OrderSongTurnOnConfig orderSongTurnOnConfigLIZ = LiveInfraPluginProperties.INTERACTIVE_SONG_TURN_ON_CONFIG.LIZ();
        C08KX c08kx = this.LIZ;
        ImageView aiTagView = null;
        if (c08kx != null) {
            aiTipsTextView = c08kx.getAiTipsTextView();
        } else {
            aiTipsTextView = null;
        }
        C08KX c08kx2 = this.LIZ;
        if (c08kx2 != null) {
            aiTagView = c08kx2.getAiTagView();
        }
        if (Intrinsics.areEqual(orderSongTurnOnConfigLIZ.getShowGiftInfo(), Boolean.FALSE) && !this.LJIL) {
            if (aiTipsTextView != null) {
                aiTipsTextView.setVisibility(0);
            }
            if (aiTagView != null) {
                aiTagView.setVisibility(8);
            }
        } else {
            if (aiTipsTextView != null) {
                aiTipsTextView.setVisibility(8);
            }
            if (aiTagView != null) {
                aiTagView.setVisibility(0);
            }
        }
        InterfaceC670430QBi interfaceC670430QBi = this.LJIILLIIL;
        if (interfaceC670430QBi != null) {
            interfaceC670430QBi.LIZIZ();
        }
        this.LJJI = true;
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119d6a);
        if (!PadConfigUtils.LIZJ()) {
            ToastUtil.centerToast(strLJJIII);
        }
        Intrinsics.checkNotNull(strLJJIII);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("toast", strLJJIII);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("song_recognition_result", jSONObject);
        Client client = this.LIZLLL;
        if (client != null) {
            client.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        }
        LJIILJJIL(c1e4a.LIZ, c1e4a.LIZIZ, true);
        this.LJIILL = c1e4a;
    }

    public final void LJIILJJIL(int i, String str, boolean z) {
        String str2;
        String str3;
        HashMap map = new HashMap();
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "2";
        }
        map.put("is_recognition_success", str2);
        if (i == 0) {
            str3 = "fp";
        } else {
            str3 = "cover";
        }
        map.put("recognition_type", str3);
        if (z && str != null && str.length() != 0) {
            map.put("recognition_song_id", str);
        }
        map.putAll(this.LJJIFFI);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ai_lyric_recognition", map, IRoom.class);
    }

    public final void LJIIZILJ(C1E4A c1e4a, long j, int i) {
        JSONObject jSONObject = new JSONObject();
        if (c1e4a != null) {
            jSONObject.put("lyrics_url", c1e4a.LIZJ);
            jSONObject.put("song_id", c1e4a.LIZIZ);
            jSONObject.put("play_time", j);
            jSONObject.put("duration", c1e4a.LJ);
            jSONObject.put("song_title", c1e4a.LJII);
            jSONObject.put("lyric_type", c1e4a.LJIIIIZZ);
        }
        jSONObject.put("state", i);
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZJ;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.addSeiField("music_recognition_result", jSONObject, 1, false, false);
        }
    }

    @Override // X.InterfaceC644870PBa
    public final void LIZIZ(Context context, ConstraintLayout parent, boolean z) {
        Disposable disposable;
        ViewPainter lyricsView;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attachLyricsView, lyricsContainerView=");
        sb.append(this.LIZ);
        ALogger.i("LinkSpeechRecognizer", StringBuilderCache.release(sb));
        C08KX c08kx = this.LIZ;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (c08kx != null) {
            ViewParent parent2 = c08kx.getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LIZ);
            }
            parent.addView(this.LIZ);
            return;
        }
        this.LJIL = z;
        this.LIZ = new C08KX(context, null, 0);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -1);
        parent.addView(this.LIZ);
        layoutParams.topToTop = 0;
        layoutParams.leftToLeft = 0;
        layoutParams.rightToRight = 0;
        layoutParams.bottomToBottom = 0;
        C08KX c08kx2 = this.LIZ;
        if (c08kx2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c08kx2, layoutParams);
        }
        C08KX c08kx3 = this.LIZ;
        if (c08kx3 != null && (lyricsView = c08kx3.getLyricsView()) != null) {
            boolean zAreEqual = Intrinsics.areEqual(LiveInfraPluginProperties.INTERACTIVE_SONG_TURN_ON_CONFIG.LIZ().getShowGiftInfo(), Boolean.TRUE);
            lyricsView.setVisibility(0);
            ViewGroup.LayoutParams layoutParams2 = lyricsView.getLayoutParams();
            if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            }
            if (zAreEqual || z) {
                if (marginLayoutParams != null) {
                    marginLayoutParams.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(4);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lyricsView, marginLayoutParams);
            }
            LyricsDisplayConfig lyricsDisplayConfig = new LyricsDisplayConfig();
            int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(14);
            lyricsDisplayConfig.LIZ();
            lyricsDisplayConfig.LJIIIZ = Float.valueOf(0.0f);
            float f = iLJIIJ;
            lyricsDisplayConfig.LJIIJJI.setTextSize(f);
            lyricsDisplayConfig.LJIIJ.setTextSize(f);
            lyricsDisplayConfig.LJI = 1;
            lyricsDisplayConfig.LJ(Paint.Align.LEFT, 1);
            Paint.FontMetrics fontMetrics = lyricsDisplayConfig.LJIIJJI.getFontMetrics();
            Intrinsics.checkNotNullExpressionValue(fontMetrics, "getFontMetrics(...)");
            float fLJIIJ = (UtilityKotlinExtentionsKt.LJIIJ(18) + iLJIIJ) / 2.0f;
            lyricsDisplayConfig.LJIILLIIL = new LinearGradient(0.0f, fLJIIJ + fontMetrics.ascent, 0.0f, fLJIIJ + fontMetrics.descent, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFE267"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFF994F"), Shader.TileMode.CLAMP);
            C649740PTt c649740PTt = new C649740PTt();
            c649740PTt.LIZ = lyricsDisplayConfig;
            c649740PTt.LIZIZ = lyricsView;
            this.LJIILIIL = c649740PTt.LIZ(context);
        }
        if (!C270760AcZ.LJIIIIZZ()) {
            this.LJJIIZ = new AudienceLyricsRecognizer(this.LJIILIIL, this.LJIILLIIL, this.LIZ, z);
            Disposable disposable2 = this.LJIIJ;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LJIIJ) != null) {
                disposable.dispose();
            }
            this.LJIIJ = RxBus.LIZJ().LIZIZ(C04O3.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS899S0100000_15(this, 97), 38));
        }
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [X.1E4D] */
    @Override // X.InterfaceC644870PBa
    public final void LJI(Client client, InterfaceC639450Ovs interfaceC639450Ovs, final C1E4B recognitionParams) {
        Client.AudioFrameCallbackType audioFrameCallbackType;
        Intrinsics.checkNotNullParameter(recognitionParams, "recognitionParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startRecognize, maxBufferSize: ");
        sb.append(LJIIJ());
        sb.append(", isRetry: ");
        sb.append(recognitionParams.LIZJ);
        sb.append(", interactId: ");
        sb.append(recognitionParams.LJ);
        ALogger.i("LinkSpeechRecognizer", StringBuilderCache.release(sb));
        int iLJIIJ = LJIIJ();
        boolean z = recognitionParams.LIZJ;
        String interactId = recognitionParams.LJ;
        boolean z2 = recognitionParams.LIZLLL;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("buffer_size", iLJIIJ);
        jSONObject.put("isRetry", z);
        jSONObject.put("interact_id", interactId);
        jSONObject.put("anchor_is_singer", z2);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.AILyricsRecognize, MultiTraceData$TraceEvent.LyricsRecognize, "startRecognize", 0, null, jSONObject, 88);
        this.LJJ = true;
        this.LJIILJJIL = null;
        if (!recognitionParams.LIZJ) {
            this.LJIILL = null;
        }
        this.LJIJJ.set(true);
        this.LJIJJLI.set(true);
        this.LJIJI.set(0);
        this.LJIJ.clear();
        this.LIZJ = interfaceC639450Ovs;
        this.LIZLLL = client;
        ((LinkedHashMap) this.LJJIFFI).clear();
        this.LJ = new C0P0R() { // from class: X.1E4D
            @Override // X.C0P0R
            public final void LIZIZ() {
            }

            @Override // X.C0P0R
            public final boolean LIZLLL() {
                return !this.LIZ.LJIIIZ();
            }

            @Override // X.C0P0R
            public final boolean LJFF() {
                if (this.LIZ.LJIIIZ() && recognitionParams.LIZLLL) {
                    return true;
                }
                return false;
            }

            @Override // X.C0P0R
            public final boolean LJI() {
                if (this.LIZ.LJIIIZ() && !recognitionParams.LIZLLL) {
                    return true;
                }
                return false;
            }

            @Override // X.C0P0R
            public final void LIZ(ByteBuffer byteBuffer) {
                this.LIZ.LJIIIIZZ(byteBuffer);
            }

            @Override // X.C0P0R
            public final void LIZJ(String str, ByteBuffer byteBuffer) {
                if (Intrinsics.areEqual(str, recognitionParams.LJ)) {
                    this.LIZ.LJIIIIZZ(byteBuffer);
                }
            }

            @Override // X.C0P0R
            public final void LJ(int i, int i2, int i3, long j, ByteBuffer byteBuffer) {
                this.LIZ.LJIIIIZZ(byteBuffer);
            }
        };
        if (LJIIIZ() && recognitionParams.LIZLLL) {
            audioFrameCallbackType = Client.AudioFrameCallbackType.AUDIO_FRAME_CALLBACK_RECORD;
        } else if (LJIIIZ()) {
            audioFrameCallbackType = Client.AudioFrameCallbackType.AUDIO_FRAME_CALLBACK_REMOTE_USER;
        } else {
            audioFrameCallbackType = Client.AudioFrameCallbackType.AUDIO_FRAME_CALLBACK_MIXED;
        }
        if (client != null) {
            client.LLJL(audioFrameCallbackType, 8000, this.LJ);
        }
        if (!recognitionParams.LIZJ) {
            ALogger.i("LinkSpeechRecognizer", "onStart");
            LJIJ();
            this.LJJIIJZLJL = Observable.interval(KtvSettingHelper.LJIL().LJIILL(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS521S0200000_49(this, recognitionParams, 9), 38), new AConsumerS136S0100000_49((Function1) AFLambdaS377S0000000_19.get$arr$(47), 38));
        }
    }

    public final void LJIIJJI(long j, SpeechEngine speechEngine, boolean z, byte[] bArr) throws JSONException {
        if (!this.LJJ) {
            return;
        }
        speechEngine.resetEngine();
        speechEngine.processAudio(bArr, bArr.length, true);
        JSONObject jSONObject = new JSONObject(speechEngine.fetchResult(1301));
        int iOptInt = jSONObject.optInt("err_code");
        if (iOptInt < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSongInfoByCover fetchResult error, code: ");
            sb.append(iOptInt);
            ALogger.e("LinkSpeechRecognizer", StringBuilderCache.release(sb));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("is_verify", z);
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.AILyricsRecognize, MultiTraceData$TraceEvent.LyricsRecognize, "extractCover", -1, "cover extract error", jSONObject2, 64);
            this.LJJIFFI.put("cover_extract", "0");
            if (!z) {
                SpeechEngine speechEngine2 = this.LJFF;
                if (speechEngine2 != null) {
                    LJIIL(j, speechEngine2, false, bArr);
                    return;
                }
                return;
            }
            LJIILJJIL(1, null, false);
            return;
        }
        this.LJJIFFI.put("cover_extract", ProfileManager.VERSION);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
        if (jSONArrayOptJSONArray == null) {
            ALogger.e("LinkSpeechRecognizer", "getSongInfoByCover featureList is null");
            return;
        }
        int length = jSONArrayOptJSONArray.length();
        String strRelease = "";
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
            Intrinsics.checkNotNullExpressionValue(jSONObject3, "getJSONObject(...)");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(jSONObject3.optString("fingerprint"));
            strRelease = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("cover resultCode = ");
        sb3.append(iOptInt);
        sb3.append(", resultByteArray size=");
        sb3.append(bArr.length);
        sb3.append(", isVerity: ");
        sb3.append(z);
        ALogger.i("LinkSpeechRecognizer", StringBuilderCache.release(sb3));
        CompositeDisposable compositeDisposable = this.LJIIIZ;
        Observable<C12M5<SearchFingerprintResponse>> observableSearchFingerprint = ((KtvCommonApi) LiveClient.get().getService(KtvCommonApi.class)).searchFingerprint(strRelease, 2L, 0L);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        compositeDisposable.add(observableSearchFingerprint.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS6S0210100_49(this, j, bArr, z, 0), 38), new AConsumerS136S0100000_49((Function1) new ALambdaS6S0210100_49(z, this, j, bArr, 1), 38)));
    }

    public final void LJIIL(long j, SpeechEngine speechEngine, boolean z, byte[] bArr) throws JSONException {
        C1E4A c1e4a;
        if (!this.LJJ) {
            return;
        }
        speechEngine.resetEngine();
        speechEngine.processAudio(bArr, bArr.length, true);
        JSONObject jSONObject = new JSONObject(speechEngine.fetchResult(1201));
        int iOptInt = jSONObject.optInt("err_code");
        if (iOptInt < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSongInfoByFp fetchResult error, code: ");
            sb.append(iOptInt);
            ALogger.e("LinkSpeechRecognizer", StringBuilderCache.release(sb));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("is_verify", z);
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.AILyricsRecognize, MultiTraceData$TraceEvent.LyricsRecognize, "extractFp", -1, "fp extract error", jSONObject2, 64);
            this.LJJIFFI.put("fp_extract", "0");
            if (!z && (c1e4a = this.LJIILJJIL) != null) {
                Intrinsics.checkNotNull(c1e4a);
                LJIILLIIL(c1e4a);
                return;
            } else {
                LJIILJJIL(0, null, false);
                return;
            }
        }
        this.LJJIFFI.put("fp_extract", ProfileManager.VERSION);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
        if (jSONArrayOptJSONArray == null) {
            ALogger.e("LinkSpeechRecognizer", "getSongInfoByFp featureList is null");
            return;
        }
        int length = jSONArrayOptJSONArray.length();
        String strRelease = "";
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
            Intrinsics.checkNotNullExpressionValue(jSONObject3, "getJSONObject(...)");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(jSONObject3.optString("fingerprint"));
            strRelease = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("fp resultCode = ");
        sb3.append(iOptInt);
        sb3.append(", musicFeature len: ");
        sb3.append(strRelease.length());
        sb3.append(", resultByteArray size=");
        sb3.append(bArr.length);
        sb3.append(", isVerity: ");
        sb3.append(z);
        ALogger.i("LinkSpeechRecognizer", StringBuilderCache.release(sb3));
        CompositeDisposable compositeDisposable = this.LJIIIZ;
        Observable<C12M5<SearchFingerprintResponse>> observableSearchFingerprint = ((KtvCommonApi) LiveClient.get().getService(KtvCommonApi.class)).searchFingerprint(strRelease, 1L, 0L);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        compositeDisposable.add(observableSearchFingerprint.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS6S0210100_49(z, this, j, bArr, 2), 38), new AConsumerS136S0100000_49((Function1) new ALambdaS6S0210100_49(z, this, j, bArr, 3), 38)));
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0152 A[PHI: r10
      0x0152: PHI (r10v4 java.lang.String) = (r10v1 java.lang.String), (r10v5 java.lang.String) binds: [B:16:0x0049, B:14:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILL(java.util.List<X.C2577209wd> r27, long r28, int r30, byte[] r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ktv.common.speech.LinkSpeechRecognizer.LJIILL(java.util.List, long, int, byte[]):boolean");
    }
}
