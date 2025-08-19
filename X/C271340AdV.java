package X;

import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AdV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C271340AdV {
    public static final FirstLevelTab LIZ(int i) {
        for (FirstLevelTab firstLevelTab : FirstLevelTab.values()) {
            if (firstLevelTab.getValue() == i) {
                return firstLevelTab;
            }
        }
        return FirstLevelTab.Unknown;
    }

    public static final String LIZIZ(FirstLevelTab firstLevelTab) {
        Intrinsics.checkNotNullParameter(firstLevelTab, "firstLevelTab");
        int value = firstLevelTab.getValue();
        if (value == FirstLevelTab.MySongTab.getValue()) {
            return "mine";
        }
        if (value == FirstLevelTab.OrderedSongTab.getValue()) {
            return "order";
        }
        if (value == FirstLevelTab.OrderSongTab.getValue()) {
            return "request";
        }
        if (value == FirstLevelTab.WantListenTab.getValue()) {
            return "listen";
        }
        if (value == FirstLevelTab.AudienceSingTab.getValue()) {
            return "user_order";
        }
        if (value == FirstLevelTab.PersonalKaraokeSungTab.getValue()) {
            return "history";
        }
        return "";
    }
}
