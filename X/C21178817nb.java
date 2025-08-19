package X;

import android.content.Context;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17nb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21178817nb {
    public static final C21178717na LIZ(ExchangeInfo exchangeInfo) {
        Intrinsics.checkNotNullParameter(exchangeInfo, "<this>");
        C21178717na c21178717na = new C21178717na();
        c21178717na.LIZIZ(exchangeInfo.getHideCashExchange());
        c21178717na.LIZJ(exchangeInfo.getHideCombineExchange());
        Context contextLJI = C1621630sBy.LJI();
        Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
        c21178717na.LIZ(C17Q7.LIZIZ(contextLJI));
        return c21178717na;
    }
}
