package X;

import com.bytedance.android.latch.LatchOptions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pzJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1536900pzJ extends LatchOptions {
    public InterfaceC1537030pzW LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1536900pzJ(LatchOptions.ScriptContentLoader scriptContentLoader) {
        super(scriptContentLoader);
        Intrinsics.checkNotNullParameter(scriptContentLoader, "scriptContentLoader");
        this.LJ = new InterfaceC1537030pzW() { // from class: X.0pzK
            @Override // X.InterfaceC1537030pzW
            public final void LJJZ(String pageUrl) {
                Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
            }

            @Override // X.InterfaceC1537030pzW
            public final C02LW LJJZZI(String pageUrl) {
                Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
                return null;
            }
        };
    }
}
