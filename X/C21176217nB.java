package X;

import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.recharge.exchange.IAutoExchangeService;
import com.bytedance.android.live.recharge.platform.business.model.exchange.IDiamondExchangeDataHs;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.17nB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21176217nB implements Function1 {
    public static final C21176217nB a = new C21176217nB();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws ApiServerException {
        IDiamondExchangeDataHs iDiamondExchangeDataHs;
        int userType;
        InterfaceC21194117q4 interfaceC21194117q4 = (InterfaceC21194117q4) ((ExtraResponse) obj).LIZJ;
        if (!(interfaceC21194117q4 instanceof IDiamondExchangeDataHs) || ((userType = (iDiamondExchangeDataHs = (IDiamondExchangeDataHs) interfaceC21194117q4).getUserType()) != 4 && userType != 5)) {
            return Unit.INSTANCE;
        }
        ApiServerException apiServerException = new ApiServerException(IAutoExchangeService.ExchangeRiskCode.HotsoonExchangeExceeding.getValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iDiamondExchangeDataHs.getPrompt());
        sb.append('\n');
        sb.append(iDiamondExchangeDataHs.getPromptBody());
        apiServerException.setPrompt(StringBuilderCache.release(sb));
        throw apiServerException;
    }
}
