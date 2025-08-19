package X;

import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03An, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C841803An extends C1BUP {
    @Override // X.C1BUP, X.C1BN7
    public final boolean isDarkMode() {
        return TiktokSkinHelper.isNightMode();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C841803An(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
    }
}
