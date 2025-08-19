package Y;

import X.C0SPH;
import X.C1374160lkp;
import X.C1894860zIf;
import X.C692300Qyv;
import X.C738590SrO;
import X.C759160TjT;
import X.InterfaceC1900860zSL;
import X.InterfaceC738570SrM;
import Y.AContinuationS58S0110000_17;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleApi;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleMobExtKt;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleWorker;
import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import com.ss.android.ugc.aweme.tools.infini.subtitle.work.InfiniSubtitleWorkerComponent;
import com.ss.android.ugc.aweme.upload.UploadScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AContinuationS29S0210000_17 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS29S0210000_17 aContinuationS29S0210000_17, Task task) {
        String message;
        SubtitleWorker subtitleWorker = (SubtitleWorker) aContinuationS29S0210000_17.l0;
        Intrinsics.checkNotNull(task);
        boolean z = aContinuationS29S0210000_17.z2;
        subtitleWorker.getClass();
        if (task.getResult() != null && task.getError() == null && !task.isFaulted()) {
            SubtitleMobExtKt.LIZJ = System.currentTimeMillis();
            String str = ((SubtitleWorker) aContinuationS29S0210000_17.l0).f;
            Intrinsics.checkNotNull(str);
            UploadScene uploadScene = UploadScene.Subtitle;
            final SubtitleWorker subtitleWorker2 = (SubtitleWorker) aContinuationS29S0210000_17.l0;
            final C1894860zIf c1894860zIf = (C1894860zIf) aContinuationS29S0210000_17.l1;
            final boolean z2 = aContinuationS29S0210000_17.z2;
            C1374160lkp.LIZ(new InterfaceC1900860zSL() { // from class: X.0SrI
                @Override // X.InterfaceC1900860zSL
                public final void onSuccess(String tokenKey) {
                    Intrinsics.checkNotNullParameter(tokenKey, "tokenKey");
                    InterfaceC738570SrM interfaceC738570SrM = subtitleWorker2.l;
                    if (interfaceC738570SrM != null) {
                        interfaceC738570SrM.LJI();
                    }
                    SubtitleApi.LIZ.getClass();
                    SubtitleApi.Companion.LIZ().submit(tokenKey, 1, 20).continueWith(new AContinuationS58S0110000_17(subtitleWorker2, z2, 0), Task.UI_THREAD_EXECUTOR, c1894860zIf);
                }

                @Override // X.InterfaceC1900860zSL
                public final void LIZ(Throwable th) {
                    String message2;
                    InterfaceC738570SrM interfaceC738570SrM = subtitleWorker2.l;
                    if (interfaceC738570SrM != null) {
                        interfaceC738570SrM.LJ();
                    }
                    SubtitleMobExtKt.LIZLLL = System.currentTimeMillis();
                    if (th == null || (message2 = th.getMessage()) == null) {
                        message2 = "";
                    }
                    SubtitleMobExtKt.LIZIZ(null, "error", message2, subtitleWorker2.LJ(), subtitleWorker2.c, "upload");
                    SubtitleMobExtKt.LIZLLL(subtitleWorker2.LJ(), false, null, z2, Long.valueOf(System.currentTimeMillis() - SubtitleMobExtKt.LIZ));
                }
            }, uploadScene, str, AFLambdaS365S0000000_12.get$arr$(702));
        } else {
            if (task.getError() != null) {
                message = task.getError().getMessage();
            } else {
                message = "extract Audio Error";
            }
            SubtitleMobExtKt.LIZIZ(null, "error", message, subtitleWorker.LJ(), subtitleWorker.c, "before_upload");
            SubtitleMobExtKt.LIZLLL(subtitleWorker.LJ(), false, null, z, null);
            InterfaceC738570SrM interfaceC738570SrM = ((SubtitleWorker) aContinuationS29S0210000_17.l0).l;
            if (interfaceC738570SrM != null) {
                interfaceC738570SrM.LIZIZ();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$1(AContinuationS29S0210000_17 aContinuationS29S0210000_17, Task task) {
        String message;
        Boolean bool;
        String str;
        C692300Qyv c692300QyvY6;
        InfiniSubtitleWorkerComponent infiniSubtitleWorkerComponent = (InfiniSubtitleWorkerComponent) aContinuationS29S0210000_17.l0;
        Intrinsics.checkNotNull(task);
        boolean z = aContinuationS29S0210000_17.z2;
        infiniSubtitleWorkerComponent.getClass();
        if (task.getResult() != null && task.getError() == null && !task.isFaulted()) {
            C738590SrO c738590SrO = C738590SrO.LIZJ;
            c738590SrO.LJIIJ("request subtitle - extractAudio succeed");
            SubtitleMobExtKt.LIZJ = System.currentTimeMillis();
            c738590SrO.LJIIJ("request subtitle - uploadAudio start");
            String str2 = ((InfiniSubtitleWorkerComponent) aContinuationS29S0210000_17.l0).j;
            Intrinsics.checkNotNull(str2);
            UploadScene uploadScene = UploadScene.Subtitle;
            final InfiniSubtitleWorkerComponent infiniSubtitleWorkerComponent2 = (InfiniSubtitleWorkerComponent) aContinuationS29S0210000_17.l0;
            final C1894860zIf c1894860zIf = (C1894860zIf) aContinuationS29S0210000_17.l1;
            final boolean z2 = aContinuationS29S0210000_17.z2;
            C1374160lkp.LIZ(new InterfaceC1900860zSL() { // from class: X.0SrH
                @Override // X.InterfaceC1900860zSL
                public final void onSuccess(String tokenKey) {
                    Intrinsics.checkNotNullParameter(tokenKey, "tokenKey");
                    C738590SrO c738590SrO2 = C738590SrO.LIZJ;
                    c738590SrO2.LJIIJ("request subtitle - uploadAudio succeed");
                    InterfaceC738570SrM interfaceC738570SrM = infiniSubtitleWorkerComponent2.l;
                    if (interfaceC738570SrM != null) {
                        interfaceC738570SrM.LJI();
                    }
                    c738590SrO2.LJIIJ("request subtitle - submit start");
                    SubtitleApi.LIZ.getClass();
                    SubtitleApi.Companion.LIZ().submit(tokenKey, 1, 20).continueWith(new AContinuationS58S0110000_17(infiniSubtitleWorkerComponent2, z2, 1), Task.UI_THREAD_EXECUTOR, c1894860zIf);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1900860zSL
                public final void LIZ(Throwable th) {
                    String message2;
                    String message3;
                    Boolean bool2;
                    String str3;
                    C692300Qyv c692300QyvY62;
                    C738590SrO c738590SrO2 = C738590SrO.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("request subtitle - uploadAudio failed | ");
                    if (th != null) {
                        message2 = th.getMessage();
                    } else {
                        message2 = null;
                    }
                    sb.append(message2);
                    c738590SrO2.LJ(StringBuilderCache.release(sb));
                    QmiHandler.removeCallbacksAndMessages2(infiniSubtitleWorkerComponent2.i, null);
                    final InfiniSubtitleWorkerComponent infiniSubtitleWorkerComponent3 = infiniSubtitleWorkerComponent2;
                    infiniSubtitleWorkerComponent3.i.postDelayed(new Runnable() { // from class: X.0SrN
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC738570SrM interfaceC738570SrM = infiniSubtitleWorkerComponent3.l;
                            if (interfaceC738570SrM != null) {
                                interfaceC738570SrM.LJ();
                            }
                        }
                    }, 100L);
                    SubtitleMobExtKt.LIZLLL = System.currentTimeMillis();
                    if (th == null || (message3 = th.getMessage()) == null) {
                        message3 = "";
                    }
                    CreationData creationData = infiniSubtitleWorkerComponent2.getCreationData();
                    int iD0 = infiniSubtitleWorkerComponent2.D0();
                    Integer numValueOf = Integer.valueOf(infiniSubtitleWorkerComponent2.t0().u0(infiniSubtitleWorkerComponent2.t0().A0()));
                    C0SPH c0sphS0 = infiniSubtitleWorkerComponent2.s0();
                    if (c0sphS0 != null && (c692300QyvY62 = c0sphS0.Y6()) != null) {
                        bool2 = (Boolean) c692300QyvY62.getValue();
                    } else {
                        bool2 = null;
                    }
                    if (C759160TjT.LIZLLL(bool2)) {
                        str3 = "clip_edit_page";
                    } else {
                        str3 = null;
                    }
                    InfiniSubtitleMobKt.LIZLLL(null, "error", message3, creationData, iD0, "upload", numValueOf, str3);
                    InfiniSubtitleMobKt.LJJIJIIJIL(infiniSubtitleWorkerComponent2.getCreationData(), false, null, z2, Long.valueOf(System.currentTimeMillis() - SubtitleMobExtKt.LIZ));
                }
            }, uploadScene, str2, AFLambdaS365S0000000_12.get$arr$(890));
        } else {
            if (task.getError() != null) {
                message = task.getError().getMessage();
            } else {
                message = "extract Audio Error";
            }
            CreationData creationData = infiniSubtitleWorkerComponent.getCreationData();
            int iD0 = infiniSubtitleWorkerComponent.D0();
            Integer numValueOf = Integer.valueOf(infiniSubtitleWorkerComponent.t0().u0(infiniSubtitleWorkerComponent.t0().A0()));
            C0SPH c0sphS0 = infiniSubtitleWorkerComponent.s0();
            if (c0sphS0 != null && (c692300QyvY6 = c0sphS0.Y6()) != null) {
                bool = (Boolean) c692300QyvY6.getValue();
            } else {
                bool = null;
            }
            if (C759160TjT.LIZLLL(bool)) {
                str = "clip_edit_page";
            } else {
                str = null;
            }
            InfiniSubtitleMobKt.LIZLLL(null, "error", message, creationData, iD0, "before_upload", numValueOf, str);
            InfiniSubtitleMobKt.LJJIJIIJIL(infiniSubtitleWorkerComponent.getCreationData(), false, null, z, null);
            C738590SrO c738590SrO2 = C738590SrO.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request subtitle - extractAudio failed | ");
            sb.append(task.getError().getMessage());
            c738590SrO2.LJ(StringBuilderCache.release(sb));
            InterfaceC738570SrM interfaceC738570SrM = ((InfiniSubtitleWorkerComponent) aContinuationS29S0210000_17.l0).l;
            if (interfaceC738570SrM != null) {
                interfaceC738570SrM.LIZIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public AContinuationS29S0210000_17(Object obj, Object obj2, boolean z, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.z2 = z;
        this.l1 = obj;
    }
}
