package X;

import androidx.lifecycle.LiveData;
import com.ss.ugc.aweme.creative.InfiniFilterData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TrK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764030TrK {
    public final LiveData<InfiniFilterData> LIZ;
    public final Function0<InfiniFilterData> LIZIZ;
    public final Function1<InfiniFilterData, Unit> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C764030TrK(LiveData<InfiniFilterData> liveData, Function0<InfiniFilterData> getter, Function1<? super InfiniFilterData, Unit> setter) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        Intrinsics.checkNotNullParameter(getter, "getter");
        Intrinsics.checkNotNullParameter(setter, "setter");
        this.LIZ = liveData;
        this.LIZIZ = getter;
        this.LIZJ = setter;
    }
}
