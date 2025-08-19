package X;

import com.ss.android.ugc.aweme.sticker.slideslip.config.EditInsertPropConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessorPriority;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RiF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C707440RiF implements InterfaceC707270Rhy<SlipEffect> {
    public final EditInsertPropConfig LIZ;
    public final Function1<SlideDataProcessSession<SlipEffect>, SlipEffect> LIZIZ;
    public final int LIZJ;

    @Override // X.InterfaceC707270Rhy
    public final int getPriority() {
        return this.LIZJ;
    }

    public SlipEffect LIZIZ(SlideDataProcessSession<SlipEffect> session) {
        Object next;
        Intrinsics.checkNotNullParameter(session, "session");
        Iterator<T> it = session.LJII.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof SlipEffect.SlipHotEffect) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (SlipEffect) next;
    }

    public /* synthetic */ C707440RiF(EditInsertPropConfig editInsertPropConfig, int i) {
        this((i & 1) != 0 ? null : editInsertPropConfig, (Function1<? super SlideDataProcessSession<SlipEffect>, ? extends SlipEffect>) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C707440RiF(EditInsertPropConfig editInsertPropConfig, Function1<? super SlideDataProcessSession<SlipEffect>, ? extends SlipEffect> function1) {
        this.LIZ = editInsertPropConfig;
        this.LIZIZ = function1;
        this.LIZJ = SlideDataProcessorPriority.DEFAULT_SELECTED_PRIORITY.getPriority();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ab  */
    @Override // X.InterfaceC707270Rhy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C707430RiE LIZ(com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession r5, X.C707230Rhu r6) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C707440RiF.LIZ(com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession, X.0Rhu):X.0RiE");
    }
}
