package Y;

import X.C0SPH;
import X.C692300Qyv;
import X.C738590SrO;
import X.C759160TjT;
import X.InterfaceC738570SrM;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubmitAudioBody;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleExtentionsKt;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleMobExtKt;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleWorker;
import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import com.ss.android.ugc.aweme.tools.infini.subtitle.work.InfiniSubtitleWorkerComponent;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AContinuationS58S0110000_17 implements Continuation {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public static final Object then$0(AContinuationS58S0110000_17 aContinuationS58S0110000_17, Task task) {
        String language;
        String strValueOf;
        SubtitleMobExtKt.LIZLLL = System.currentTimeMillis();
        if (task.isCompleted() && ((SubmitAudioBody) task.getResult()).getStatusCode() == 0 && ((SubmitAudioBody) task.getResult()).getVideoCaption().getId().length() > 0) {
            String id = ((SubmitAudioBody) task.getResult()).getVideoCaption().getId();
            Intrinsics.checkNotNullParameter(id, "<set-?>");
            SubtitleExtentionsKt.LIZ = id;
            ((SubtitleWorker) aContinuationS58S0110000_17.l0).LIZJ(id, aContinuationS58S0110000_17.z1);
        } else {
            InterfaceC738570SrM interfaceC738570SrM = ((SubtitleWorker) aContinuationS58S0110000_17.l0).l;
            if (interfaceC738570SrM != null) {
                interfaceC738570SrM.LJ();
            }
            SubmitAudioBody submitAudioBody = (SubmitAudioBody) task.getResult();
            if (submitAudioBody != null) {
                language = submitAudioBody.getLanguage();
            } else {
                language = null;
            }
            if (task.getError() != null) {
                strValueOf = task.getError().getMessage();
            } else if (task.getResult() != null) {
                strValueOf = String.valueOf(((SubmitAudioBody) task.getResult()).getStatusCode());
            } else {
                strValueOf = "";
            }
            SubtitleMobExtKt.LIZIZ(language, "error", strValueOf, ((SubtitleWorker) aContinuationS58S0110000_17.l0).LJ(), ((SubtitleWorker) aContinuationS58S0110000_17.l0).c, "submit");
            SubtitleMobExtKt.LIZLLL(((SubtitleWorker) aContinuationS58S0110000_17.l0).LJ(), false, null, aContinuationS58S0110000_17.z1, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$1(AContinuationS58S0110000_17 aContinuationS58S0110000_17, Task task) {
        String message;
        String string;
        String language;
        Boolean bool;
        String str;
        C692300Qyv c692300QyvY6;
        SubtitleMobExtKt.LIZLLL = System.currentTimeMillis();
        if (task.isCompleted() && ((SubmitAudioBody) task.getResult()).getStatusCode() == 0 && ((SubmitAudioBody) task.getResult()).getVideoCaption().getId().length() > 0) {
            C738590SrO.LIZJ.LJIIJ("request subtitle - submit succeed");
            String id = ((SubmitAudioBody) task.getResult()).getVideoCaption().getId();
            Intrinsics.checkNotNullParameter(id, "<set-?>");
            SubtitleExtentionsKt.LIZ = id;
            ((InfiniSubtitleWorkerComponent) aContinuationS58S0110000_17.l0).A0(id, aContinuationS58S0110000_17.z1);
        } else {
            C738590SrO c738590SrO = C738590SrO.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request subtitle - submit failed | ");
            Exception error = task.getError();
            if (error != null) {
                message = error.getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            c738590SrO.LJ(StringBuilderCache.release(sb));
            InterfaceC738570SrM interfaceC738570SrM = ((InfiniSubtitleWorkerComponent) aContinuationS58S0110000_17.l0).l;
            if (interfaceC738570SrM != null) {
                interfaceC738570SrM.LJ();
            }
            if (task.getError() != null) {
                string = task.getError().getMessage();
            } else {
                SubmitAudioBody submitAudioBody = (SubmitAudioBody) task.getResult();
                if (submitAudioBody == null || (string = Integer.valueOf(submitAudioBody.getStatusCode()).toString()) == null) {
                    string = "";
                }
            }
            SubmitAudioBody submitAudioBody2 = (SubmitAudioBody) task.getResult();
            if (submitAudioBody2 != null) {
                language = submitAudioBody2.getLanguage();
            } else {
                language = null;
            }
            CreationData creationData = ((InfiniSubtitleWorkerComponent) aContinuationS58S0110000_17.l0).getCreationData();
            int iD0 = ((InfiniSubtitleWorkerComponent) aContinuationS58S0110000_17.l0).D0();
            Integer numValueOf = Integer.valueOf(((InfiniSubtitleWorkerComponent) aContinuationS58S0110000_17.l0).t0().u0(((InfiniSubtitleWorkerComponent) aContinuationS58S0110000_17.l0).t0().A0()));
            C0SPH c0sphS0 = ((InfiniSubtitleWorkerComponent) aContinuationS58S0110000_17.l0).s0();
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
            InfiniSubtitleMobKt.LIZLLL(language, "error", string, creationData, iD0, "submit", numValueOf, str);
            InfiniSubtitleMobKt.LJJIJIIJIL(((InfiniSubtitleWorkerComponent) aContinuationS58S0110000_17.l0).getCreationData(), false, null, aContinuationS58S0110000_17.z1, null);
        }
        return Unit.INSTANCE;
    }

    public AContinuationS58S0110000_17(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
