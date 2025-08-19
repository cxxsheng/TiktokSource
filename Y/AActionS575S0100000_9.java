package Y;

import X.C1G59;
import X.C426560GhH;
import X.C530450KkS;
import X.InterfaceC679930Qey;
import android.content.DialogInterface;
import bolts.TaskCompletionSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.draft.repository.DraftCopyException;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.tools.draft.repository.task.SaveDraftTask;
import io.reactivex.ObservableEmitter;
import io.reactivex.functions.Action;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public class AActionS575S0100000_9 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
    public final void run() throws DraftCopyException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
        }
    }

    public static final void run$6(AActionS575S0100000_9 aActionS575S0100000_9) {
        ((Function0) aActionS575S0100000_9.l0).invoke();
    }

    public static final void run$8(AActionS575S0100000_9 aActionS575S0100000_9) {
        ((DialogInterface) aActionS575S0100000_9.l0).dismiss();
    }

    public static final void run$0(AActionS575S0100000_9 aActionS575S0100000_9) {
        ((TaskCompletionSource) aActionS575S0100000_9.l0).LIZJ(TuplesKt.to(Boolean.FALSE, null));
    }

    public static final void run$9(AActionS575S0100000_9 aActionS575S0100000_9) {
        InterfaceC679930Qey interfaceC679930Qey = (InterfaceC679930Qey) aActionS575S0100000_9.l0;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
    }

    public static final void run$1(AActionS575S0100000_9 aActionS575S0100000_9) {
        C1G59.LIZJ(C530450KkS.LIZIZ, "EditComposerCompat -> prepareFontsSource: resume finally");
        Continuation continuation = (Continuation) aActionS575S0100000_9.l0;
        Unit unit = Unit.INSTANCE;
        Result.m1866constructorimpl(unit);
        continuation.resumeWith(unit);
    }

    public static final void run$10(AActionS575S0100000_9 aActionS575S0100000_9) {
        if (!((ObservableEmitter) aActionS575S0100000_9.l0).isDisposed()) {
            ((ObservableEmitter) aActionS575S0100000_9.l0).onComplete();
        }
    }

    public static final void run$2(AActionS575S0100000_9 aActionS575S0100000_9) {
        C1G59.LIZJ(C530450KkS.LIZIZ, "EditComposerCompat -> prepareMvSource: resume finally");
        Continuation continuation = (Continuation) aActionS575S0100000_9.l0;
        Unit unit = Unit.INSTANCE;
        Result.m1866constructorimpl(unit);
        continuation.resumeWith(unit);
    }

    public static final void run$3(AActionS575S0100000_9 aActionS575S0100000_9) {
        C1G59.LIZJ(ToolsLogBusiness.ComposerScheme.LIZIZ, "EditComposerCompat -> prepareFontsSource: resume finally");
        Continuation continuation = (Continuation) aActionS575S0100000_9.l0;
        Unit unit = Unit.INSTANCE;
        Result.m1866constructorimpl(unit);
        continuation.resumeWith(unit);
    }

    public static final void run$4(AActionS575S0100000_9 aActionS575S0100000_9) {
        C1G59.LIZJ(C530450KkS.LIZIZ, "VideoComposerAdapter -> prepareFontsSource: resume finally");
        Continuation continuation = (Continuation) aActionS575S0100000_9.l0;
        Unit unit = Unit.INSTANCE;
        Result.m1866constructorimpl(unit);
        continuation.resumeWith(unit);
    }

    public static final void run$5(AActionS575S0100000_9 aActionS575S0100000_9) {
        C1G59.LIZJ(C530450KkS.LIZIZ, "VideoComposerAdapter -> prepareMvSource: resume finally");
        Continuation continuation = (Continuation) aActionS575S0100000_9.l0;
        Unit unit = Unit.INSTANCE;
        Result.m1866constructorimpl(unit);
        continuation.resumeWith(unit);
    }

    public static final void run$7(AActionS575S0100000_9 aActionS575S0100000_9) throws DraftCopyException {
        Pair pairLJFF = AwemeDraftExtension.LJFF(1, ((SaveDraftTask) aActionS575S0100000_9.l0).LIZIZ);
        if (((Number) pairLJFF.getFirst()).intValue() == 0) {
            return;
        }
        C426560GhH c426560GhHLIZ = ((SaveDraftTask) aActionS575S0100000_9.l0).LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code: ");
        sb.append(((Number) pairLJFF.getFirst()).intValue());
        sb.append(", path : ");
        sb.append((String) pairLJFF.getSecond());
        sb.append(", src file not valid!");
        c426560GhHLIZ.LIZIZ(StringBuilderCache.release(sb));
        DraftMonitorLog.LIZIZ("[SaveDraftRequest]: src file not valid!");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("code: ");
        sb2.append(((Number) pairLJFF.getFirst()).intValue());
        sb2.append("  path : ");
        sb2.append((String) pairLJFF.getSecond());
        throw new DraftCopyException(StringBuilderCache.release(sb2));
    }

    public AActionS575S0100000_9(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
