package X;

import android.content.Context;
import android.view.ViewGroup;
import com.google.gson.JsonObject;
import com.ss.android.ugc.campaign.api.coin.CoinEntryType;

/* renamed from: X.0eoR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1107320eoR {
    void attachView(Context context, ViewGroup viewGroup);

    void avoid();

    void cancelTimer(boolean z);

    void changePendantStatus(int i, String str);

    String getCoinVersion();

    CoinEntryType getEntryType();

    JsonObject getGoldFeature();

    void hideFromCrowIncentive();

    boolean inServerTime();

    boolean isCoinUsable();

    boolean isCoinVisible();

    boolean isUserClose();

    void onClickBubbleEvent(String str);

    void onShowBubbleEvent(String str);

    int restartCoinTask(long j, boolean z);

    boolean setUserClose(boolean z, boolean z2, boolean z3);

    void tryShowBubble(C1107550eoo c1107550eoo);

    void updatePendantData(String str);
}
