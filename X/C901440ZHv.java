package X;

import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZHv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901440ZHv {
    public static final C0ZHR LIZ(C901330ZHk c901330ZHk) {
        InterfaceC897940Z4j interfaceC897940Z4j;
        Intrinsics.checkNotNullParameter(c901330ZHk, "<this>");
        TabFeedModel tabFeedModel = c901330ZHk.LJIIZILJ;
        if (tabFeedModel != null) {
            interfaceC897940Z4j = tabFeedModel.buildFragmentConfig;
        } else {
            interfaceC897940Z4j = null;
        }
        if (!(interfaceC897940Z4j instanceof C0ZHR)) {
            return null;
        }
        return (C0ZHR) interfaceC897940Z4j;
    }
}
