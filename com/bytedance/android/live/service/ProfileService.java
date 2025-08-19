package com.bytedance.android.live.service;

import X.C06FY;
import X.C0AI0;
import X.C0ZMZ;
import X.C12M5;
import X.InterfaceC1591810rPs;
import X.InterfaceC945740abp;
import X.InterfaceC957230auM;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.profile.api.IProfileService;
import com.bytedance.android.live.profile.repository.NewProfileApi;
import com.bytedance.android.live.profile.servicewidget.ProfileServiceWidget;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateUtil;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateViewInfo;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import io.reactivex.Single;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ProfileService implements IProfileService {
    @Override // com.bytedance.android.live.profile.api.IProfileService
    public InterfaceC945740abp getLiveProfileJsFactory() {
        return new InterfaceC945740abp() { // from class: X.0abo
            @Override // X.InterfaceC945740abp
            public final Map<String, IJavaMethod> LIZ(WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("crossplatformOpenLiveProfile", new IJavaMethod(weakReference) { // from class: X.0abk
                    public final WeakReference<Context> a;

                    {
                        this.a = weakReference;
                    }

                    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
                    public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
                        JSONObject jSONObject2;
                        Context context;
                        if (jsMsg != null && jSONObject != null && jsMsg.params != null) {
                            jSONObject.put("code", 0);
                            JSONObject jSONObject3 = jsMsg.params;
                            String strOptString = jSONObject3.optString("type");
                            if (TextUtils.isEmpty(strOptString)) {
                                jSONObject.put("code", 0);
                                return;
                            }
                            if (jSONObject3.has("args")) {
                                jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject3, "args");
                            } else {
                                jSONObject2 = null;
                            }
                            if (Intrinsics.areEqual(strOptString, "profile")) {
                                if (jSONObject2 == null) {
                                    jSONObject2 = new JSONObject();
                                }
                                String strOptString2 = jSONObject2.optString("user_id");
                                if (TextUtils.isEmpty(strOptString2)) {
                                    jSONObject.put("code", 0);
                                    return;
                                }
                                String strOptString3 = jSONObject2.optString("sec_user_id");
                                if (TextUtils.isEmpty(strOptString3)) {
                                    strOptString3 = jSONObject2.optString("sec_uid");
                                }
                                String strOptString4 = jSONObject2.optString("source");
                                String strOptString5 = jSONObject2.optString("click_user_position");
                                String strOptString6 = jSONObject2.optString("vs_follow_position");
                                String strOptString7 = jSONObject2.optString("mystery_man");
                                HashMap map = new HashMap();
                                if (!TextUtils.isEmpty(strOptString3)) {
                                    map.put("sec_user_id", strOptString3);
                                }
                                if (!TextUtils.isEmpty(strOptString4)) {
                                    map.put("source", strOptString4);
                                }
                                if (!TextUtils.isEmpty(strOptString5)) {
                                    map.put("click_user_position", strOptString5);
                                }
                                if (!TextUtils.isEmpty(strOptString6)) {
                                    map.put("vs_follow_position", strOptString6);
                                }
                                if (!TextUtils.isEmpty(strOptString7)) {
                                    map.put("mystery_man", strOptString7);
                                }
                                IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class);
                                WeakReference<Context> weakReference2 = this.a;
                                if (weakReference2 != null) {
                                    context = weakReference2.get();
                                } else {
                                    context = null;
                                }
                                jSONObject.put("code", iBaseLiveActionHandler.showUserProfileExt(context, strOptString2, jSONObject2.optString("type"), map) ? 1 : 0);
                            }
                        }
                    }
                }));
            }
        };
    }

    @Override // com.bytedance.android.live.profile.api.IProfileService
    public Widget getProfileServiceWidget() {
        return new ProfileServiceWidget();
    }

    @Override // com.bytedance.android.live.profile.api.IProfileService
    public LayerDescriptor<? extends LayerContext> getProfileServiceWidgetDescriptor() {
        return new C06FY<MiddlewareBaseLayerContext>() { // from class: X.06As
            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return ProfileServiceWidget.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return true;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getProfileServiceWidget();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
            public final double audiencePortraitPriority(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return 0.1d;
            }
        };
    }

    public ProfileService() {
        ServiceManager.registerService(IProfileService.class, this);
    }

    @Override // com.bytedance.android.live.profile.api.IProfileService
    public InterfaceC957230auM createProfileOuterContext(InterfaceC1591810rPs roomContext) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        return new ProfileOuterContext(roomContext);
    }

    @Override // com.bytedance.android.live.profile.api.IProfileService
    public void onWidgetLoaded(FragmentActivity fragmentActivity) {
        if (!ProfilePreInflateUtil.LIZ()) {
            return;
        }
        if (fragmentActivity == null) {
            ALogger.e("NewUserProfile_PreLayout", "ProfileService onWidgetLoaded context is null");
            return;
        }
        C0ZMZ c0zmz = C0ZMZ.LIZ;
        Integer value = c0zmz.getValue();
        if (value != null && value.intValue() == 1) {
            ALogger.i("NewUserProfile_PreLayout", "ProfileService onWidgetLoaded isFullPreInflate");
            ProfilePreInflateUtil.LIZLLL(fragmentActivity, ArraysKt___ArraysKt.toList(ProfilePreInflateViewInfo.values()));
            return;
        }
        Integer value2 = c0zmz.getValue();
        if (value2 == null || value2.intValue() != 2) {
            return;
        }
        ALogger.i("NewUserProfile_PreLayout", "ProfileService onWidgetLoaded isLazyPreInflate");
        ProfilePreInflateViewInfo[] profilePreInflateViewInfoArrValues = ProfilePreInflateViewInfo.values();
        ArrayList arrayList = new ArrayList();
        for (ProfilePreInflateViewInfo profilePreInflateViewInfo : profilePreInflateViewInfoArrValues) {
            if (profilePreInflateViewInfo.getUsed()) {
                arrayList.add(profilePreInflateViewInfo);
            }
        }
        ProfilePreInflateUtil.LIZLLL(fragmentActivity, arrayList);
    }

    @Override // com.bytedance.android.live.profile.api.IProfileService
    public Single<C12M5<C0AI0>> uploadAnchorStickerStatus(boolean z, boolean z2) {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        long j;
        String str;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
            return null;
        }
        if (z) {
            j = 1;
        } else {
            j = 2;
        }
        if (z2) {
            str = "start_live";
        } else {
            str = null;
        }
        NewProfileApi newProfileApi = (NewProfileApi) LiveClient.get().getService(NewProfileApi.class);
        if (newProfileApi == null) {
            return null;
        }
        return newProfileApi.uploadAnchorStickerStatus(Long.parseLong(currentUserIdStr), 1L, j, str);
    }

    @Override // com.bytedance.android.live.profile.api.IProfileService
    public Single<C12M5<C0AI0>> queryAnchorStickerStatus(String anchorId, String anchorSecUid, String str) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(anchorSecUid, "anchorSecUid");
        NewProfileApi newProfileApi = (NewProfileApi) LiveClient.get().getService(NewProfileApi.class);
        if (newProfileApi != null) {
            return newProfileApi.queryAnchorStickerStatus(anchorSecUid, Long.parseLong(anchorId), str);
        }
        return null;
    }
}
