package X;

import android.content.Context;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Single;
import java.util.Map;

/* renamed from: X.17Xu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21088717Xu extends InterfaceC926170a6G {
    C1464930o7E N30(DataCenter dataCenter, String str);

    C1464930o7E ZV(C966020b8X c966020b8X);

    String getCurrentGameName();

    String getCurrentSonicGameAppId();

    InterfaceC1408910mes getOpenGameClient();

    Map<String, String> getOpenPlatformGameCommonLogMap();

    void hidePlugin(boolean z);

    Boolean isOpenPlatformGameOpeningLynxPanelInGame();

    void showPlugin(boolean z);

    void ss(Context context, String str, C1639470sek c1639470sek);

    void stopGameCastToAudience();

    Single<Boolean> v81(Context context, DataCenter dataCenter, InterfaceC1464970o7I interfaceC1464970o7I);
}
