package X;

import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RequestSourceType;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aI5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C933500aI5 {
    public final C933160aHX LIZ;
    public final C0M4N LIZIZ;
    public final C933520aI7 LIZJ;
    public final Function3<RequestSourceType, Boolean, Boolean, Unit> LIZLLL;
    public Function4<? super C933160aHX, ? super C0M4N, ? super C933520aI7, ? super Function3<? super RequestSourceType, ? super Boolean, ? super Boolean, Unit>, Unit> LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C933500aI5(C933160aHX data, C0M4N dispatcher, C933520aI7 c933520aI7, Function3<? super RequestSourceType, ? super Boolean, ? super Boolean, Unit> invokeCompletion) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(invokeCompletion, "invokeCompletion");
        this.LIZ = data;
        this.LIZIZ = dispatcher;
        this.LIZJ = c933520aI7;
        this.LIZLLL = invokeCompletion;
    }
}
