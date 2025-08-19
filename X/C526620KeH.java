package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.experiment.SaveLocalAutoFailedTools;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.port.internal.Task;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcException;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KeH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C526620KeH extends C526570KeC {
    public final AwemeDraft LIZ;
    public final Function1<Boolean, Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C526620KeH(AwemeDraft tempDraft, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(tempDraft, "tempDraft");
        this.LIZ = tempDraft;
        this.LIZIZ = function1;
    }

    @Override // X.InterfaceC526530Ke8
    public final void LIZIZ(Task<VideoPublishEditModel, String> task, C0KP4<String> result) {
        String str;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof C0KP3) {
            C1G59.LJIILIIL(C0GHI.LIZIZ, "save to local task success");
            AVServiceImpl.LIZIZ().draftService().LJI().execute(new Runnable() { // from class: X.0KeK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2268221DjV.LIZ().LJJIIZ();
                    DraftServiceOld.LIZ.LJIIIZ(this.a.LIZ, "copy_draft_trigger");
                }
            });
            Function1<Boolean, Unit> function1 = this.LIZIZ;
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
                return;
            }
            return;
        }
        if (result instanceof C0KP2) {
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("save to local task failed : ");
            C0KP2 c0kp2 = (C0KP2) result;
            sb.append(c0kp2.LIZIZ);
            C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
            String string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f11656e);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Throwable th = c0kp2.LIZJ;
            if (((th instanceof EcException) || (th instanceof SaveLocalAutoFailedTools.AutoFailedException)) && (str = c0kp2.LIZIZ) != null) {
                string = str;
            }
            CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), string);
            AVServiceImpl.LIZIZ().draftService().LJI().execute(new Runnable() { // from class: X.0KeL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2268221DjV.LIZ().LJJIIZ();
                    DraftServiceOld.LIZ.LJIIIZ(this.a.LIZ, "copy_draft_trigger");
                }
            });
            Function1<Boolean, Unit> function12 = this.LIZIZ;
            if (function12 == null) {
                return;
            }
            function12.invoke(Boolean.FALSE);
            return;
        }
        Function1<Boolean, Unit> function13 = this.LIZIZ;
        if (function13 == null) {
            return;
        }
        function13.invoke(Boolean.FALSE);
    }
}
