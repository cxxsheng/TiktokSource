package X;

import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.livesdk.message.model.ShelfTradeData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oIB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471720oIB implements InterfaceC1471580oHx {
    public final List<ShelfCardInfo> LIZ;
    public final ShelfTradeData LIZIZ;

    public C1471720oIB(List<ShelfCardInfo> cardInfoList, ShelfTradeData shelfTradeData) {
        Intrinsics.checkNotNullParameter(cardInfoList, "cardInfoList");
        this.LIZ = cardInfoList;
        this.LIZIZ = shelfTradeData;
    }
}
