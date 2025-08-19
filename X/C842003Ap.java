package X;

import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Ap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C842003Ap extends C1BQV {
    @Override // X.C1BQV, X.C1BN7
    public final boolean isDarkMode() {
        return TiktokSkinHelper.isNightMode();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C842003Ap(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
    }
}
