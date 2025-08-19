package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import kotlin.jvm.JvmStatic;

@ABKey("feed_profiled_card_reverse_enable")
/* renamed from: X.01BN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01BN implements InterfaceC1023710cda {
    public static final C01BN LIZ = new C01BN();

    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "feed_profiled_card_reverse_enable", 31744, false) && !LocalTest.get().isCloseAlienCardControl()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1023710cda
    public final boolean enable(String str) {
        return LIZ();
    }
}
