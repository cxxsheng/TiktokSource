package com.bytedance.android.live.room.api;

import X.C0PHY;
import X.C1423060n1h;
import X.C1427140n8H;
import X.C1484160ocF;
import X.C14NT;
import X.C1585380rFV;
import X.InterfaceC1259104pW;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.annie.api.bridge.IShareInfoProvider;
import com.bytedance.android.live.base.model.data.GroupPhotoJumpDetail;
import com.bytedance.android.live.browser.jsbridge.base.ShareLiveResultModel;
import com.bytedance.android.live.room.api.share.ILiveMiddlewareShareService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livehostapi.business.depend.share.LiveWebShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.shareinter.LiveIMSharePostscriptConfig;
import com.bytedance.android.livehostapi.business.shareinter.LiveIMShareTitleWithConListConfig;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.live.room.share.LiveShareService")
/* loaded from: classes25.dex */
public interface ILiveShareService extends ILiveMiddlewareShareService {
    void addShareContactsListComponent(LiveIMShareTitleWithConListConfig liveIMShareTitleWithConListConfig);

    InterfaceC1259104pW addSharePostscriptComponent(LiveIMSharePostscriptConfig liveIMSharePostscriptConfig);

    void cacheMob(Context context, Map<String, String> map);

    boolean enableFilterBusinessAccount();

    C1585380rFV getContactUserObjById(String str);

    String getIMContactConversationId(C1585380rFV c1585380rFV);

    void getQrCodeFromUrl(int i, String str, String str2, Function1<? super String, Unit> function1);

    BaseStatefulMethod<LiveWebShareParams, Object> getShareFullParamsMethod();

    BaseStatefulMethod<C1423060n1h, Object> getShareInfoMethod(IShareInfoProvider iShareInfoProvider);

    BaseStatefulMethod<C0PHY, ShareLiveResultModel> getShareLiveMethod();

    IJavaMethod getShareMethod(WeakReference<Context> weakReference, IShareInfoProvider iShareInfoProvider);

    BaseStatefulMethod<LiveWebShareParams, Object> getSharePanelMethod(IShareInfoProvider iShareInfoProvider);

    Pair<Boolean, String> getSharePanelMoreText();

    BaseStatelessMethod<JSONObject, JSONObject> getShareScreenMethod();

    Map<String, String> getToUserConversationId(C1585380rFV c1585380rFV);

    boolean isShareAvailable(Activity activity, String str);

    boolean openInstallApp(Context context, String str);

    void promotion(Activity activity, ShareParams shareParams);

    void reportLiveShareEvent(String str, Map<String, String> map);

    @Override // com.bytedance.android.live.room.api.share.ILiveMiddlewareShareService
    Single<C1427140n8H> share(C1484160ocF c1484160ocF, String str, LiveShareType liveShareType, C14NT c14nt);

    Disposable showGroupPhotoDialog(Context context, GroupPhotoJumpDetail groupPhotoJumpDetail, DataCenter dataCenter);
}
