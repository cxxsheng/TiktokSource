package X;

import com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vtz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C816640Vtz {
    /* JADX WARN: Multi-variable type inference failed */
    public static C819040Vxr LIZ(FeedEntryModule entryModule, QModel qModel) {
        int iPriority;
        Intrinsics.checkNotNullParameter(entryModule, "entryModule");
        if (entryModule instanceof InterfaceC816630Vty) {
            iPriority = (int) ((InterfaceC816630Vty) entryModule).LIZLLL(qModel);
        } else {
            iPriority = entryModule.priority();
        }
        return new C819040Vxr(iPriority);
    }
}
