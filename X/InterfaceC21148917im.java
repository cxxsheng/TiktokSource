package X;

import com.bytedance.android.live.recharge.model.ExchangeInfo;
import io.reactivex.Observable;

/* renamed from: X.17im, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21148917im {
    long getAvailableDiamonds();

    ExchangeInfo getExchangeInfo();

    boolean isDiamondAvailable(long j);

    boolean isSyncWalletInfoSuccess();

    Observable<ExchangeInfo> observeExchangeInfo();

    Observable<Long> observeWallet();

    void setAvailableDiamonds(long j);

    void sync(String str);

    void syncExchangeInfo();

    void syncFromEnterRoom();

    void syncWithExtra(String str, String str2);
}
