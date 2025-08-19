package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.abtest.ClientABTestKey;
import java.util.Map;

/* renamed from: X.16yZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20992016yZ extends C0P7M {
    boolean BF();

    void broadcastPerfDowngrade(boolean z);

    void centerIconToast(Context context, Map<String, ? extends Object> map);

    void checkAndShowGuide(FragmentActivity fragmentActivity, String str, String str2);

    int getAppId();

    String getAppName();

    String getChannel();

    <T> T getClientABValue(ClientABTestKey<T> clientABTestKey);

    Activity getCurrentActivity();

    C962290b2W getCurrentLocation();

    Context getHostContext();

    Activity getTopActivity();

    int getUpdateVersionCode();

    String getVersionCode();

    boolean isAppInGuestMode();

    boolean isBoe();

    boolean isDeepCleanDowngrade();

    boolean isNeedProtectUnderage();

    boolean isPersonalRecommendOn();

    boolean nn0();

    void openWallet(Activity activity);

    int tU();
}
