package com.bytedance.android.live.core.gift;

import X.InterfaceC647460PKz;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.gift.model.Gift;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.live.revenue.service.gift.GiftServiceWrapper")
/* loaded from: classes25.dex */
public interface IGiftCoreService extends IMiddlewareGiftCoreService {
    void addGiftSendResultListener(InterfaceC647460PKz interfaceC647460PKz);

    boolean allowSendToGuest();

    boolean checkGroupContainerType(int i);

    void closeGiftDialog();

    @Override // com.bytedance.android.live.core.gift.IMiddlewareGiftCoreService
    Gift findGiftById(long j);

    @Override // com.bytedance.android.live.core.gift.IMiddlewareGiftCoreService
    /* bridge */ /* synthetic */ IGift findGiftById(long j);

    @Override // com.bytedance.android.live.core.gift.IMiddlewareGiftCoreService
    ILiteGiftProtocol findLiteGiftById(long j);

    String getAssetsPath(String str, long j);

    IBaseUser getDefaultUserToSendGift();

    boolean getGiftTraySwitch();

    boolean getNeedShowGiftEffectSwitch();

    void initGiftEffectDialog();

    boolean isVSGiftIconShow(DataCenter dataCenter);

    boolean needFrequencyRoomNotifyMessage();

    void openGiftDialog(int i);

    void openGiftDialog(int i, long j, Bundle bundle, String str, long j2);

    @Override // com.bytedance.android.live.core.gift.IMiddlewareGiftCoreService
    /* synthetic */ void openGiftDialog(int i, long j, Bundle bundle, List<String> list, boolean z, String str);

    void openGiftDialog(int i, long j, String str, Bundle bundle, int i2, JSONObject jSONObject);

    @Override // com.bytedance.android.live.core.gift.IMiddlewareGiftCoreService
    /* synthetic */ void openGiftDialog(int i, long j, String str, Bundle bundle, int i2, JSONObject jSONObject, String str2);

    void openGiftDialog(int i, long j, String str, Bundle bundle, JSONObject jSONObject);

    void openGiftDialog(int i, User user);

    void openGiftDialog(String str);

    void openGiftDialog(String str, User user);

    void openInteractGiftDialog(Context context, int i, Long l, String str, Function0<Unit> function0, DialogInterface.OnDismissListener onDismissListener);

    void registerRecommendReceiver(long j, String str, Map<String, String> map, Map<String, String> map2);

    void removeGiftSendResultListener(InterfaceC647460PKz interfaceC647460PKz);

    void setDefaultUserToSendGift(User user);

    void setGiftTraySwitch(boolean z);

    void setNeedShowGiftEffectSwitch(boolean z);

    void unRegisterRecommendReceiver(String str, Map<String, String> map);
}
