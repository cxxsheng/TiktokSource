package X;

import com.ss.android.ugc.aweme.im.slardar.DefaultCrashReporter;
import com.ss.android.ugc.aweme.im.slardar.IMCrashReportSettings;
import com.ss.android.ugc.aweme.im.slardar.IMCrashReporter;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jId, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279800jId {
    public static final /* synthetic */ C1279800jId LIZ = new C1279800jId();

    public static IMCrashReporter LIZ(IMCrashReporter.Page page) {
        Set setEmptySet;
        Intrinsics.checkNotNullParameter(page, "page");
        AnonymousClass0392 anonymousClass0392 = (AnonymousClass0392) IMCrashReportSettings.LIZ.getValue();
        if (anonymousClass0392.LIZIZ() && !anonymousClass0392.LIZ().contains(page.getValue())) {
            List<String> list = anonymousClass0392.LIZLLL().get(page.getValue());
            if (list == null || (setEmptySet = CollectionsKt___CollectionsKt.toSet(list)) == null) {
                setEmptySet = SetsKt__SetsKt.emptySet();
            }
            return new DefaultCrashReporter(page, setEmptySet);
        }
        return new IMCrashReporter() { // from class: X.0jIe
            @Override // com.ss.android.ugc.aweme.im.slardar.IMCrashReporter
            public final void LIZ(AbstractC1279750jIY... info) {
                Intrinsics.checkNotNullParameter(info, "info");
            }

            @Override // com.ss.android.ugc.aweme.im.slardar.IMCrashReporter
            public final void removeAll() {
            }
        };
    }
}
