package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lku, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C556210Lku<V> {
    public final Function0<V> LIZ;
    public V LIZIZ;
    public String LIZJ;

    public final V LIZ() {
        V v = this.LIZIZ;
        if (v == null || !Intrinsics.areEqual(this.LIZJ, AccountProxyService.userService().getCurUserId())) {
            V vInvoke = this.LIZ.invoke();
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            this.LIZJ = curUserId;
            this.LIZIZ = vInvoke;
            return vInvoke;
        }
        return v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C556210Lku(Function0<? extends V> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
        this.LIZJ = "";
    }
}
