package X;

import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.PluginInfo;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sr5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647120sr5 {
    public static final boolean LIZ(DIYGiftCardInfo dIYGiftCardInfo, DIYGiftCardInfo dIYGiftCardInfo2) {
        ArrayList<PluginInfo> arrayListLJFF;
        Intrinsics.checkNotNullParameter(dIYGiftCardInfo, "<this>");
        ArrayList<PluginInfo> arrayListLJFF2 = C1651930syq.LJFF(dIYGiftCardInfo);
        if (dIYGiftCardInfo2 != null) {
            arrayListLJFF = C1651930syq.LJFF(dIYGiftCardInfo2);
        } else {
            arrayListLJFF = null;
        }
        return C1651930syq.LJI(arrayListLJFF2, arrayListLJFF);
    }

    public static final boolean LIZIZ(DIYGiftCardInfo dIYGiftCardInfo, ArrayList<PluginInfo> arrayList, String str) {
        String cardName;
        String cardName2;
        Intrinsics.checkNotNullParameter(dIYGiftCardInfo, "<this>");
        if (C1651930syq.LJI(C1651930syq.LJFF(dIYGiftCardInfo), arrayList) || ((cardName = dIYGiftCardInfo.getCardName()) != null && cardName.length() != 0 && str != null && str.length() != 0 && (cardName2 = dIYGiftCardInfo.getCardName()) != null && cardName2.equals(str))) {
            return true;
        }
        return false;
    }
}
