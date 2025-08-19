package X;

import com.ss.android.ugc.aweme.dsp.TabInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2191281Aih {
    public static TabInfo LIZ(String str) {
        TabInfo tabInfo = TabInfo.DSP_GUESS_LIKE;
        if (!Intrinsics.areEqual(str, tabInfo.getHybridPageType())) {
            TabInfo tabInfo2 = TabInfo.DSP_MY_COLLECTION;
            if (!Intrinsics.areEqual(str, tabInfo2.getHybridPageType())) {
                TabInfo tabInfo3 = TabInfo.DSP_OTHER_COLLECTION;
                if (!Intrinsics.areEqual(str, tabInfo3.getHybridPageType())) {
                    TabInfo tabInfo4 = TabInfo.HOMEPAGE_HOT;
                    if (!Intrinsics.areEqual(str, tabInfo4.getHybridPageType())) {
                        TabInfo tabInfo5 = TabInfo.CHAT;
                        if (!Intrinsics.areEqual(str, tabInfo5.getHybridPageType())) {
                            return null;
                        }
                        return tabInfo5;
                    }
                    return tabInfo4;
                }
                return tabInfo3;
            }
            return tabInfo2;
        }
        return tabInfo;
    }
}
