package X;

import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FM2, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FM2 {
    public static final List<C1FME> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new C1FME[]{C1FMB.LIZ, C1FMA.LIZ, C1FM1.LIZ, C1FM0.LIZ, C1FM9.LIZ});
    public static final NextLiveData<Pair<String, C1FME>> LIZIZ = new NextLiveData<>();

    public static void LIZ(final C1FME trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.1FM3
            public CallbackRunnable _d_p;
            public final /* synthetic */ String b = "MFErrorHandlerComponent";

            @Override // java.lang.Runnable
            public final void run() {
                List<C1FME> list = C1FM2.LIZ;
                if (C1FM2.LIZ.contains(trigger)) {
                    C1FM2.LIZIZ.setValue(new Pair<>(this.b, trigger));
                } else {
                    C1BUH.LIZIZ.LIZ("HPETriggersManager", "HPE: just allow common trigger");
                }
            }
        });
    }
}
