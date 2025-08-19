package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftAnnotationChecker$serializedNameCheck$1;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxActivity;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0GlW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429190GlW {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    public static void LIZ(DraftBoxActivity context, Class... clazz) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (!LIZ.compareAndSet(false, true)) {
            return;
        }
        for (Class cls : clazz) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new DraftAnnotationChecker$serializedNameCheck$1(cls, context, null), 3, null);
        }
    }
}
