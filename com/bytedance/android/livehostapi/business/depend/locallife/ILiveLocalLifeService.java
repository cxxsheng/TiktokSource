package com.bytedance.android.livehostapi.business.depend.locallife;

import X.InterfaceC921080Zy3;
import android.app.Activity;
import android.os.Bundle;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.livesdk.locallife.LiveLocalLifeServiceImpl")
/* loaded from: classes48.dex */
public interface ILiveLocalLifeService extends IService {

    /* renamed from: com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService$-CC, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final /* synthetic */ class CC {
        public static Bundle $default$getLiveLocalRoomInfo(ILiveLocalLifeService iLiveLocalLifeService, FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return null;
        }

        public static void $default$removeLiveLocalRoomInfo(ILiveLocalLifeService iLiveLocalLifeService, FragmentActivity activity, String key) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(key, "key");
        }
    }

    void addShortTermStateListener(FragmentActivity fragmentActivity, ShortTermStateListener shortTermStateListener);

    void attachWindow(Activity activity, String str, Window window, Function2<? super Boolean, ? super Integer, Unit> function2);

    void detachWindow(Activity activity, String str, Window window);

    String getAnchorShelfSchema();

    JSONObject getCurrentRoomInfo(FragmentActivity fragmentActivity);

    /* bridge */ /* synthetic */ Bundle getLiveLocalRoomInfo(FragmentActivity fragmentActivity);

    Bundle getLiveLocalRoomInfo(FragmentActivity fragmentActivity, String str, boolean z);

    Room getRoomInfoByUniqueKey(FragmentActivity fragmentActivity, String str);

    ShortTermState getShortTermState(FragmentActivity fragmentActivity);

    long getTimeStamp(String str, String str2);

    void injectLiveLifeInfoHandler(FragmentActivity fragmentActivity, InterfaceC921080Zy3 interfaceC921080Zy3);

    void removeEnterActionParams(FragmentActivity fragmentActivity, String str);

    /* bridge */ /* synthetic */ void removeLiveLocalRoomInfo(FragmentActivity fragmentActivity, String str);

    void removeLiveLocalRoomInfo(FragmentActivity fragmentActivity, String str, String str2);

    void removeShortTermStateListener(FragmentActivity fragmentActivity, ShortTermStateListener shortTermStateListener);

    void setLifeShareId(FragmentActivity fragmentActivity, String str);

    void setShortTermState(FragmentActivity fragmentActivity, ShortTermState shortTermState);

    void toFullScreen(Activity activity, String str, Window window);

    void toHalfScreen(Activity activity, String str, Window window);
}
