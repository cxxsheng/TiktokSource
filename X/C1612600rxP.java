package X;

import X.C1627510sLS;
import com.bytedance.android.live.room.navi.userinfo_p.viewmodel.UserInfoVM;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rxP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1612600rxP<DC extends C1627510sLS> implements Lazy<DC> {
    public final Class<DC> a;
    public final Function0<DC> b;
    public DC c;
    public final /* synthetic */ UserInfoVM d;

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        if (this.c != null) {
            return true;
        }
        return false;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        DC dc = this.c;
        if (dc == null) {
            Pair pairLIZ = C183P.LIZ(new ALambdaS863S0100000_32(this, (C1612600rxP<C1627510sLS>) 52));
            this.d.b.add((Disposable) pairLIZ.getSecond());
            DC dc2 = (DC) pairLIZ.getFirst();
            C183Q.LIZ(dc2.getClass(), dc2);
            this.c = dc2;
            return dc2;
        }
        return dc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1612600rxP(UserInfoVM userInfoVM, Class<DC> dataContextClass, Function0<? extends DC> function0) {
        Intrinsics.checkNotNullParameter(dataContextClass, "dataContextClass");
        this.d = userInfoVM;
        this.a = dataContextClass;
        this.b = function0;
    }
}
