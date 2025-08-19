package X;

import com.ss.android.ugc.aweme.sticker.slideslip.config.EditInsertPropConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RiG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707450RiG extends C707440RiF {
    public C707450RiG(EditInsertPropConfig editInsertPropConfig) {
        super(editInsertPropConfig, (Function1<? super SlideDataProcessSession<SlipEffect>, ? extends SlipEffect>) null);
    }

    @Override // X.C707440RiF
    public final SlipEffect LIZIZ(SlideDataProcessSession<SlipEffect> session) {
        Object next;
        Intrinsics.checkNotNullParameter(session, "session");
        if (session.LIZ.LIZIZ.LIZJ.invoke().booleanValue()) {
            return C0UAZ.LIZ;
        }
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

    public C707450RiG(EditInsertPropConfig editInsertPropConfig, Function1<? super SlideDataProcessSession<SlipEffect>, ? extends SlipEffect> function1) {
        super(editInsertPropConfig, function1);
    }
}
