package X;

import android.media.MediaRecorder;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.mediarecorder.MediaRecorderEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.audiocomment.keyboard.AudioRecordAnimView;
import com.ss.android.ugc.aweme.comment.audiocomment.recorder.AudioRecordStatus;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dgg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064070dgg extends BaseCmtInputModule<C1038870d22, C1038920d27<C1038870d22>> implements InterfaceC840790Wrq, InterfaceC1390840mBj {

    /* renamed from: m, reason: collision with root package name */
    public View f2885m;
    public AudioRecordAnimView n;
    public final List<Float> o;
    public final C1784230wQE p;
    public final CountDownTimerC1069640dpf q;

    @Override // X.InterfaceC1390840mBj
    public final Long LIZ() {
        long jUptimeMillis;
        C1784230wQE c1784230wQE = this.p;
        if (c1784230wQE != null) {
            if (c1784230wQE.LJI) {
                jUptimeMillis = SystemClock.uptimeMillis() - c1784230wQE.LJII;
            } else {
                jUptimeMillis = 0;
            }
            return Long.valueOf(jUptimeMillis);
        }
        return null;
    }

    @Override // X.InterfaceC1390840mBj
    public final void LIZJ(final boolean z) {
        final C1784230wQE c1784230wQE = this.p;
        if (c1784230wQE != null && c1784230wQE.LJI) {
            c1784230wQE.LJI = false;
            TransmitHandler transmitHandler = c1784230wQE.LJIIJ;
            if (transmitHandler != null) {
                Intrinsics.checkNotNull(transmitHandler);
                transmitHandler.post(new Runnable() { // from class: X.0dpg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1784230wQE c1784230wQE2 = c1784230wQE;
                        boolean z2 = z;
                        c1784230wQE2.LIZLLL.LIZ(false);
                        MediaRecorder mediaRecorder = c1784230wQE2.LJFF;
                        if (mediaRecorder != null) {
                            try {
                                mediaRecorder.setOnErrorListener(null);
                                MediaRecorder mediaRecorder2 = c1784230wQE2.LJFF;
                                if (mediaRecorder2 != null) {
                                    MediaRecorderEntry.Companion.stop(mediaRecorder2, TokenCert.Companion.with(c1784230wQE2.LIZIZ));
                                }
                                MediaRecorder mediaRecorder3 = c1784230wQE2.LJFF;
                                if (mediaRecorder3 != null) {
                                    mediaRecorder3.reset();
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.aud5.rec1.com43", "rea1sto", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("MediaRecorder stop fail - ");
                                sb.append(e);
                                CrashlyticsWrapper.log(6, "CommentAudioRecord", StringBuilderCache.release(sb));
                            }
                        }
                        long jUptimeMillis = SystemClock.uptimeMillis() - c1784230wQE2.LJII;
                        if (jUptimeMillis < 1000) {
                            File file = c1784230wQE2.LJIIIIZZ;
                            if (file != null) {
                                Intrinsics.checkNotNull(file);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                            }
                            c1784230wQE2.LIZLLL.LIZIZ(AudioRecordStatus.RRCORD_ERROR, new C1064120dgl(null, null, null, -1, 15));
                            return;
                        }
                        if (z2) {
                            File file2 = c1784230wQE2.LJIIIIZZ;
                            if (file2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                            }
                            c1784230wQE2.LIZLLL.LIZIZ(AudioRecordStatus.RECORD_CANCEL, new C1064120dgl("realStop", null, Long.valueOf(jUptimeMillis), null, 26));
                            return;
                        }
                        c1784230wQE2.LIZLLL.LIZIZ(AudioRecordStatus.RECORD_COMPLETE, new C1064120dgl("realStop", c1784230wQE2.LJIIIIZZ, Long.valueOf(jUptimeMillis), null, 24));
                    }
                });
            }
        }
        C1055690dTA c1055690dTA = this.e;
        InterfaceC1052840dOZ interfaceC1052840dOZ = c1055690dTA.c;
        if (interfaceC1052840dOZ != null) {
            interfaceC1052840dOZ.LLILLIZIL(new C1053950dQM(c1055690dTA.q));
        }
    }

    @Override // X.InterfaceC1390840mBj
    public final void LIZIZ(String str) {
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        FragmentActivity fragmentActivity = this.e.b;
        Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        AudioCommentPlayStateModel audioCommentPlayStateModel = new AudioCommentPlayStateModel(1, null, null);
        audioCommentPlayStateModel.LJIIJJI();
        commentServiceLLLL.LLJJIJIL(fragmentActivity, audioCommentPlayStateModel);
        C1055690dTA c1055690dTA = this.e;
        InterfaceC1052840dOZ interfaceC1052840dOZ = c1055690dTA.c;
        if (interfaceC1052840dOZ != null) {
            interfaceC1052840dOZ.B(new C1053950dQM(c1055690dTA.q));
        }
        final C1784230wQE c1784230wQE = this.p;
        if (c1784230wQE != null) {
            if (c1784230wQE.LJIIIZ == null) {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("t_CommentAudioRecord");
                c1784230wQE.LJIIIZ = pthreadHandlerThreadV2;
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
            }
            PthreadHandlerThreadV2 pthreadHandlerThreadV22 = c1784230wQE.LJIIIZ;
            if (pthreadHandlerThreadV22 != null && c1784230wQE.LJIIJ == null) {
                TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV22.getLooper());
                QmiHandler.setName2(transmitHandler, "CommentAudioRecordService_tryInit_mHandler");
                TransmitHandler transmitHandler2 = transmitHandler;
                c1784230wQE.LJIIJ = transmitHandler2;
                if (transmitHandler2 != null) {
                    transmitHandler2.post(new Runnable() { // from class: X.0dik
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                c1784230wQE.LJFF = new MediaRecorder();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.aud5.rec1.CommentAudioRecordService$tryInit$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                CrashlyticsWrapper.log(6, "CommentAudioRecord", "MediaRecorder initialize fail - " + e);
                            }
                        }
                    });
                }
            }
            if (!c1784230wQE.LJI) {
                c1784230wQE.LJI = true;
                TransmitHandler transmitHandler3 = c1784230wQE.LJIIJ;
                if (transmitHandler3 != null) {
                    transmitHandler3.post(new Runnable() { // from class: X.0dph
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1784230wQE c1784230wQE2 = c1784230wQE;
                            c1784230wQE2.getClass();
                            try {
                                MediaRecorder mediaRecorder = c1784230wQE2.LJFF;
                                if (mediaRecorder != null) {
                                    Intrinsics.checkNotNull(mediaRecorder);
                                    mediaRecorder.reset();
                                }
                                c1784230wQE2.LIZIZ();
                                c1784230wQE2.LJII = SystemClock.uptimeMillis();
                                MediaRecorder mediaRecorder2 = c1784230wQE2.LJFF;
                                if (mediaRecorder2 != null) {
                                    MediaRecorderEntry.Companion.start(mediaRecorder2, TokenCert.Companion.with(c1784230wQE2.LIZ));
                                }
                                c1784230wQE2.LIZLLL.LIZ(true);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.aud5.rec1.com43", "rea1st", "java/lang/Exception", ProfileManager.VERSION);
                                CrashlyticsWrapper.log(6, "CommentAudioRecord", "MediaRecorder start fail - " + e);
                            }
                            InterfaceC1069670dpi interfaceC1069670dpi = c1784230wQE.LIZLLL;
                            AudioRecordStatus audioRecordStatus = AudioRecordStatus.RECORD_START;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("start bpeaCert = ");
                            sb.append(c1784230wQE.LIZ);
                            interfaceC1069670dpi.LIZIZ(audioRecordStatus, new C1064120dgl(StringBuilderCache.release(sb), null, null, null, 30));
                        }
                    });
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        this.f2885m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.a79);
        View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.a78)).inflate();
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.audiocomment.keyboard.AudioRecordAnimView");
        this.n = (AudioRecordAnimView) viewInflate;
        View view = this.f2885m;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0dgh
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    View view2 = this.a.f2885m;
                    if (view2 != null) {
                        int height = view2.getHeight();
                        AudioRecordAnimView audioRecordAnimView = this.a.n;
                        if (audioRecordAnimView != null) {
                            float f = height;
                            if (audioRecordAnimView.p != f) {
                                audioRecordAnimView.p = f;
                                audioRecordAnimView.LIZ();
                                if (audioRecordAnimView.getVisibility() == 0) {
                                    audioRecordAnimView.invalidate();
                                }
                            }
                        }
                    }
                }
            });
        }
        AudioRecordAnimView audioRecordAnimView = this.n;
        if (audioRecordAnimView != null) {
            audioRecordAnimView.setListener(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0dgk] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0dpf] */
    public C1064070dgg(final C1055690dTA inputContext, C1038920d27<C1038870d22> viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Fragment fragment = inputContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC840790Wrq.class, this, fragment);
        }
        this.o = new ArrayList();
        this.p = new C1784230wQE(new InterfaceC1069670dpi() { // from class: X.0dgk
            @Override // X.InterfaceC1069670dpi
            public final void LIZ(boolean z) {
                if (z) {
                    CountDownTimerC1069640dpf countDownTimerC1069640dpf = this.LIZ.q;
                    if (countDownTimerC1069640dpf != null) {
                        CallbackContextCarrier.captureAndSet(countDownTimerC1069640dpf);
                    }
                    countDownTimerC1069640dpf.start();
                    return;
                }
                cancel();
            }

            @Override // X.InterfaceC1069670dpi
            public final void LIZIZ(AudioRecordStatus audioRecordStatus, final C1064120dgl info) {
                long j;
                long jLongValue;
                Intrinsics.checkNotNullParameter(info, "info");
                if (audioRecordStatus != null) {
                    int i = C1064140dgn.LIZ[audioRecordStatus.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                C1055690dTA c1055690dTA = inputContext;
                                C1063490dfk.LIZIZ(c1055690dTA.q, c1055690dTA.d, info.LIZJ, true);
                                return;
                            }
                            return;
                        }
                        final File file = info.LIZIZ;
                        if (file == null) {
                            return;
                        }
                        Long l = info.LIZJ;
                        int i2 = 4;
                        if (l != null && l.longValue() >= 0) {
                            if (l.longValue() <= 10) {
                                j = 4;
                                jLongValue = l.longValue();
                            } else if (l.longValue() <= 20) {
                                j = 14;
                                jLongValue = (l.longValue() - 10) / 2;
                            } else if (l.longValue() <= 60) {
                                j = 19;
                                jLongValue = (l.longValue() - 20) / 8;
                            } else {
                                i2 = 22;
                            }
                            i2 = (int) (j + jLongValue);
                        }
                        List<Float> data = this.LIZ.o;
                        Intrinsics.checkNotNullParameter(data, "data");
                        final ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = (ArrayList) data;
                        int size = arrayList2.size() / i2;
                        int i3 = 0;
                        int i4 = 0;
                        while (i3 < i2) {
                            int i5 = i4 + size;
                            List listSubList = arrayList2.subList(i4, i5);
                            Iterator it = listSubList.iterator();
                            float f = Float.MIN_VALUE;
                            float f2 = Float.MAX_VALUE;
                            while (it.hasNext()) {
                                float fFloatValue = ((Number) it.next()).floatValue();
                                if (fFloatValue > f) {
                                    f = fFloatValue;
                                }
                                if (fFloatValue < f2) {
                                    f2 = fFloatValue;
                                }
                            }
                            arrayList.add(Float.valueOf((float) CollectionsKt___CollectionsKt.averageOfFloat(listSubList)));
                            i3++;
                            i4 = i5;
                        }
                        C1055690dTA c1055690dTA2 = inputContext;
                        C1063490dfk.LIZIZ(c1055690dTA2.q, c1055690dTA2.d, info.LIZJ, false);
                        final C1064070dgg c1064070dgg = this.LIZ;
                        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0dPZ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC1037010cz2 interfaceC1037010cz2;
                                C1064070dgg c1064070dgg2 = c1064070dgg;
                                File file2 = file;
                                List<Float> list = arrayList;
                                Long l2 = info.LIZJ;
                                c1064070dgg2.getClass();
                                C1055690dTA c1055690dTA3 = c1064070dgg2.e;
                                C1053160dP5.LIZIZ(c1055690dTA3.e, Boolean.valueOf(c1055690dTA3.f2865t), false);
                                Fragment fragment2 = c1064070dgg2.e.e;
                                if (fragment2 != null && (interfaceC1037010cz2 = (InterfaceC1037010cz2) C840780Wrp.LIZ(InterfaceC1037010cz2.class, fragment2)) != null) {
                                    interfaceC1037010cz2.gG0(file2, list, l2);
                                }
                                C1036380cy1 c1036380cy1 = InterfaceC1036390cy2.k0;
                                C1055690dTA c1055690dTA4 = c1064070dgg2.e;
                                c1036380cy1.getClass();
                                InterfaceC1036390cy2 interfaceC1036390cy2LIZ = C1036380cy1.LIZ(c1055690dTA4);
                                if (interfaceC1036390cy2LIZ != null) {
                                    interfaceC1036390cy2LIZ.Ru0(true);
                                }
                            }
                        });
                        return;
                    }
                    Integer num = info.LJ;
                    if (num == null || num.intValue() != -1) {
                        return;
                    }
                    final C1055690dTA c1055690dTA3 = inputContext;
                    ThreadUtils.LIZIZ(new Runnable() { // from class: X.0WJ1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DuxToast.showText(c1055690dTA3.b, "说话时间太短");
                        }
                    });
                }
            }
        });
        this.q = new CountDownTimer() { // from class: X.0dpf
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    final C1064070dgg c1064070dgg = this.LIZ;
                    ThreadUtils.LIZIZ(new Runnable() { // from class: X.0dpk
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AudioRecordAnimView audioRecordAnimView = c1064070dgg.n;
                            if (audioRecordAnimView != null && audioRecordAnimView.a) {
                                audioRecordAnimView.c = false;
                                audioRecordAnimView.d = false;
                                audioRecordAnimView.LIZJ();
                                RunnableC1069700dpl runnableC1069700dpl = new RunnableC1069700dpl(audioRecordAnimView);
                                if (audioRecordAnimView.b2 == 0) {
                                    runnableC1069700dpl.run();
                                } else {
                                    ((ArrayList) audioRecordAnimView.g2).add(runnableC1069700dpl);
                                }
                            }
                        }
                    });
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            {
                super(60000L, 20L);
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j) throws IllegalStateException {
                int maxAmplitude;
                float f;
                AudioRecordAnimView audioRecordAnimView;
                C1784230wQE c1784230wQE = this.LIZ.p;
                MediaRecorder mediaRecorder = c1784230wQE.LJFF;
                if (mediaRecorder != null) {
                    try {
                        maxAmplitude = mediaRecorder.getMaxAmplitude();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.aud5.rec1.com43", "gvolevne", "java/lang/Exception", ProfileManager.VERSION);
                        maxAmplitude = 0;
                    }
                    int i = maxAmplitude / 1000;
                    int iIntValue = ((Number) ((ArrayList) c1784230wQE.LJIIJJI).get(i)).intValue() + 1;
                    ((ArrayList) c1784230wQE.LJIIJJI).set(i, Integer.valueOf(iIntValue));
                    if (iIntValue > c1784230wQE.LJIIL) {
                        c1784230wQE.LJIIL = iIntValue;
                    }
                    int i2 = (i + 1) * 1000;
                    if (maxAmplitude > i2) {
                        maxAmplitude = i2;
                    }
                    f = (maxAmplitude / r1) / 1000.0f;
                } else {
                    f = 0.0f;
                }
                if (j <= ImSdkSlowDbOpCostLimitSettings.DEFAULT && (audioRecordAnimView = this.LIZ.n) != null) {
                    audioRecordAnimView.setCountDownFrom10s(j);
                }
                AudioRecordAnimView audioRecordAnimView2 = this.LIZ.n;
                if (audioRecordAnimView2 != null) {
                    audioRecordAnimView2.setVolumeLevel(f);
                }
                ((ArrayList) this.LIZ.o).add(Float.valueOf(f));
            }
        };
    }

    @Override // X.InterfaceC840790Wrq
    public final boolean bq0(MotionEvent ev, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(ev, "ev");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
        AudioRecordAnimView audioRecordAnimView = this.n;
        if (audioRecordAnimView == null) {
            return false;
        }
        audioRecordAnimView.LIZIZ(r3[0], r3[1], ev, view);
        return true;
    }
}
