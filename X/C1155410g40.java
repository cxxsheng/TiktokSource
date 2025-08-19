package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi;
import com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback;
import com.bytedance.ug.sdk.luckydog.api.view.ILuckyLynxView;
import com.bytedance.ug.sdk.route.IRouteRequestCallback;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0g40, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155410g40 extends AbstractC1152860fzt<ILuckyCatBulletApi> implements ILuckyCatBulletApi {
    public static final C1155410g40 b = new C1155410g40();

    @Override // X.AbstractC1152860fzt
    public final String LJ() {
        return "com.bytedance.ug.sdk.luckycat.container.LuckyCatBulletImpl";
    }

    @Override // com.bytedance.ug.sdk.service.IUgService
    public final String name() {
        return "LuckyCatBulletProxy";
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public final String getBulletTracertSessionIDKey() {
        ILuckyCatBulletApi iLuckyCatBulletApiLIZ = LIZ();
        if (iLuckyCatBulletApiLIZ != null) {
            return iLuckyCatBulletApiLIZ.getBulletTracertSessionIDKey();
        }
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public final void initBulletServices() {
        ILuckyCatBulletApi iLuckyCatBulletApiLIZ = LIZ();
        if (iLuckyCatBulletApiLIZ != null) {
            iLuckyCatBulletApiLIZ.initBulletServices();
        }
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public final void onDogSettingUpdate() {
        ILuckyCatBulletApi iLuckyCatBulletApiLIZ = LIZ();
        if (iLuckyCatBulletApiLIZ != null) {
            iLuckyCatBulletApiLIZ.onDogSettingUpdate();
        }
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public final void onFeedLoadFinish() {
        ILuckyCatBulletApi iLuckyCatBulletApiLIZ = LIZ();
        if (iLuckyCatBulletApiLIZ != null) {
            iLuckyCatBulletApiLIZ.onFeedLoadFinish();
        }
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public final void onSettingsUpdate() {
        ILuckyCatBulletApi iLuckyCatBulletApiLIZ = LIZ();
        if (iLuckyCatBulletApiLIZ != null) {
            iLuckyCatBulletApiLIZ.onSettingsUpdate();
        }
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public final void onUpdateDogCommonPrams() {
        ILuckyCatBulletApi iLuckyCatBulletApiLIZ = LIZ();
        if (iLuckyCatBulletApiLIZ != null) {
            iLuckyCatBulletApiLIZ.onUpdateDogCommonPrams();
        }
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public final String getBid() {
        String bid;
        ILuckyCatBulletApi iLuckyCatBulletApiLIZ = LIZ();
        if (iLuckyCatBulletApiLIZ != null && (bid = iLuckyCatBulletApiLIZ.getBid()) != null) {
            return bid;
        }
        return "BDUG_BID";
    }

    @Override // com.bytedance.ug.sdk.luckycat.service.ILuckyCatLynxPopupService
    public final void closePopup(String str) {
        ILuckyCatBulletApi iLuckyCatBulletApiLIZ = LIZ();
        if (iLuckyCatBulletApiLIZ != null) {
            iLuckyCatBulletApiLIZ.closePopup(str);
        }
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public final ILuckyLynxView getLuckyLynxView(Context context) {
        ILuckyCatBulletApi iLuckyCatBulletApiLIZ = LIZ();
        if (iLuckyCatBulletApiLIZ != null) {
            return iLuckyCatBulletApiLIZ.getLuckyLynxView(context);
        }
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckycat.service.ILuckyCatLynxPopupService
    public final List<String> getShowingLynxPopup(Activity activity) {
        ILuckyCatBulletApi iLuckyCatBulletApiLIZ = LIZ();
        if (iLuckyCatBulletApiLIZ != null) {
            return iLuckyCatBulletApiLIZ.getShowingLynxPopup(activity);
        }
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckycat.service.ILuckyCatLynxPopupService
    public final boolean isPopupSchema(String str) {
        ILuckyCatBulletApi iLuckyCatBulletApiLIZ = LIZ();
        if (iLuckyCatBulletApiLIZ != null) {
            return iLuckyCatBulletApiLIZ.isPopupSchema(str);
        }
        return false;
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public final void onGeckoUpdate(JSONObject jSONObject) {
        ILuckyCatBulletApi iLuckyCatBulletApiLIZ = LIZ();
        if (iLuckyCatBulletApiLIZ != null) {
            iLuckyCatBulletApiLIZ.onGeckoUpdate(jSONObject);
        }
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public final String getBulletTracertSessionID(Context context, String str) {
        ILuckyCatBulletApi iLuckyCatBulletApiLIZ = LIZ();
        if (iLuckyCatBulletApiLIZ != null) {
            return iLuckyCatBulletApiLIZ.getBulletTracertSessionID(context, str);
        }
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public final InterfaceC1155450g44 getLynxView(Context context, C1157710g7i c1157710g7i) {
        ILuckyCatBulletApi iLuckyCatBulletApiLIZ = LIZ();
        if (iLuckyCatBulletApiLIZ != null) {
            return iLuckyCatBulletApiLIZ.getLynxView(context, c1157710g7i);
        }
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public final void sendEventToBulletEventCenter(String str, JSONObject jSONObject) {
        ILuckyCatBulletApi iLuckyCatBulletApiLIZ = LIZ();
        if (iLuckyCatBulletApiLIZ != null) {
            iLuckyCatBulletApiLIZ.sendEventToBulletEventCenter(str, jSONObject);
        }
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public final void sendEventToLynxView(String str, JSONObject jSONObject) {
        ILuckyCatBulletApi iLuckyCatBulletApiLIZ = LIZ();
        if (iLuckyCatBulletApiLIZ != null) {
            iLuckyCatBulletApiLIZ.sendEventToLynxView(str, jSONObject);
        }
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public final boolean injectBulletTracertCategory(Context context, String str, String str2, String str3) {
        ILuckyCatBulletApi iLuckyCatBulletApiLIZ = LIZ();
        if (iLuckyCatBulletApiLIZ != null) {
            return iLuckyCatBulletApiLIZ.injectBulletTracertCategory(context, str, str2, str3);
        }
        return false;
    }

    @Override // com.bytedance.ug.sdk.luckycat.service.ILuckyCatLynxPopupService
    public final boolean showPopup(FragmentActivity fragmentActivity, String str, ILynxPopupCallback iLynxPopupCallback, boolean z) {
        ILuckyCatBulletApi iLuckyCatBulletApiLIZ = LIZ();
        if (iLuckyCatBulletApiLIZ != null) {
            return iLuckyCatBulletApiLIZ.showPopup(fragmentActivity, str, iLynxPopupCallback, z);
        }
        return false;
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public final boolean openSchema(Context context, String str, IRouteRequestCallback iRouteRequestCallback, JSONObject jSONObject) {
        C1156380g5Z.LIZIZ(str, true);
        ILuckyCatBulletApi iLuckyCatBulletApiLIZ = LIZ();
        if (iLuckyCatBulletApiLIZ != null) {
            return iLuckyCatBulletApiLIZ.openSchema(context, str, iRouteRequestCallback, jSONObject);
        }
        return false;
    }

    @Override // com.bytedance.ug.sdk.luckycat.service.ILuckyCatLynxPopupService
    public final boolean showPopup(FragmentActivity fragmentActivity, String str, JSONObject jSONObject, ILynxPopupCallback iLynxPopupCallback, boolean z) {
        ILuckyCatBulletApi iLuckyCatBulletApiLIZ = LIZ();
        if (iLuckyCatBulletApiLIZ != null) {
            return iLuckyCatBulletApiLIZ.showPopup(fragmentActivity, str, jSONObject, iLynxPopupCallback, z);
        }
        return false;
    }
}
