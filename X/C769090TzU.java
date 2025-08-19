package X;

import Y.AObjectS282S0100000_9;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaGroupName;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerComponent;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TzU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C769090TzU {
    public static void LIZ(UIAreaManagerComponent uIAreaManagerComponent) {
        Intrinsics.checkNotNullParameter(uIAreaManagerComponent, "<this>");
        C1374930lm4 tag = C1374930lm4.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Object objLJII = uIAreaManagerComponent.a.LJII(null, InfiniWindowsPreviewApi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        final CreationData creationData = (CreationData) uIAreaManagerComponent.a.LJIILIIL(null, CreationData.class);
        ((InfiniWindowsPreviewApi) objLJII).Si1().observe(uIAreaManagerComponent, new AObjectS282S0100000_9(uIAreaManagerComponent, 11));
        final LinkedHashSet linkedHashSet = new LinkedHashSet();
        uIAreaManagerComponent.K01(new InterfaceC418920GNz() { // from class: X.0TzT
            @Override // X.InterfaceC418920GNz
            public final void LIZ(List<C1373490ljk> elements, AbstractC1373430lje action, UIAreaManagerReason reason, UIAreaGroupName from) {
                Intrinsics.checkNotNullParameter(elements, "elements");
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(reason, "reason");
                Intrinsics.checkNotNullParameter(from, "from");
            }

            @Override // X.InterfaceC418920GNz
            public final String name() {
                return "PermanentWhiteListAdapter";
            }

            @Override // X.InterfaceC418920GNz
            public final String LIZIZ() {
                return C418860GNt.LIZ(this);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00b4  */
            /* JADX WARN: Type inference failed for: r2v1 */
            /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List<X.0ljk>] */
            /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList] */
            @Override // X.InterfaceC418920GNz
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.List<X.C1373490ljk> LIZJ(java.util.List<X.C1373490ljk> r6, X.AbstractC1373430lje r7, com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason r8, com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaGroupName r9) {
                /*
                    Method dump skipped, instructions count: 259
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C769080TzT.LIZJ(java.util.List, X.0lje, com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason, com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaGroupName):java.util.List");
            }
        });
    }
}
