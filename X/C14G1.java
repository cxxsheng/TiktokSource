package X;

import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14G1, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14G1 {
    public static final void LIZ(Function1<? super Integer, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Iterator it = NoticeConstantsHelper.LIZJ().iterator();
        while (it.hasNext()) {
            block.invoke(it.next());
        }
    }
}
