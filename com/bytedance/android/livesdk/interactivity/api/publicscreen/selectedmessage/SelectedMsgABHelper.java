package com.bytedance.android.livesdk.interactivity.api.publicscreen.selectedmessage;

import X.AbstractC1587520rIx;
import X.C1591090rOi;
import X.C1621630sBy;
import X.C1799706uW;
import X.C270180Abd;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SelectedMsgABHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(282));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(297));

    public static C1591090rOi LIZIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C1591090rOi) value;
    }

    @JvmStatic
    public static final boolean LIZJ(IRoom iRoom) {
        String str;
        Map<String, String> anchorABMap;
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!((C1799706uW) value).LIZ()) {
            return false;
        }
        if (iRoom != null && (anchorABMap = iRoom.getAnchorABMap()) != null) {
            str = anchorABMap.get("public_area_helper_ab_value");
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, ProfileManager.VERSION) && !Intrinsics.areEqual(str, "2") && !Intrinsics.areEqual(str, "3")) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZLLL(AbstractC1587520rIx<?> message) {
        IPublicScreenMessage iPublicScreenMessage;
        IPublicAreaCommon orInitPublicAreaCommon;
        Intrinsics.checkNotNullParameter(message, "message");
        T t2 = message.LIZIZ;
        if ((t2 instanceof IPublicScreenMessage) && (iPublicScreenMessage = (IPublicScreenMessage) t2) != null && (orInitPublicAreaCommon = iPublicScreenMessage.getOrInitPublicAreaCommon()) != null && orInitPublicAreaCommon.isSelected() == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJ(DataCenter dataCenter, Integer num) {
        Integer num2;
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            if (dataCenter != null && (num2 = (Integer) dataCenter.get("data_link_state", (String) 0)) != null) {
                iIntValue = num2.intValue();
            }
            return true;
        }
        if (iIntValue != 0 && !C270180Abd.LIZ(iIntValue, 32)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJFF(DataCenter dataCenter, Integer num) {
        IInteractivityInjectService iInteractivityInjectService;
        if (num == null && ((iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)) == null || (num = iInteractivityInjectService.getVideoTalkRoomSubScene(dataCenter)) == null)) {
            return false;
        }
        if (num.intValue() != 8 && num.intValue() != 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZ(boolean z, IRoom iRoom, LiveMode liveMode) {
        IRoomAuthStatus roomAuthStatus;
        if (!z || iRoom == null || (roomAuthStatus = iRoom.getRoomAuthStatus()) == null || !roomAuthStatus.isPSSelectedMessageEnable() || !LIZIZ().LIZ || liveMode != LiveMode.VIDEO) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LJI(Context context, DataCenter dataCenter, String source, String str) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (dataCenter == null) {
            return;
        }
        if (LIZ(DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false), DataCenterMiddlewareExKt.middlewareRoom(dataCenter), DataCenterMiddlewareExKt.getMiddlewareLiveMode(dataCenter)) && LJ(dataCenter, null) && LJFF(dataCenter, null)) {
            if ((str != null || (str = LIZIZ().LJI) != null) && str.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("&request_source=");
                sb.append(source);
                Uri uri = Uri.parse(StringBuilderCache.release(sb));
                IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
                if (iBaseLiveActionHandler != null) {
                    iBaseLiveActionHandler.handle(context, uri);
                    return;
                }
                return;
            }
            return;
        }
        if (LIZJ(DataCenterMiddlewareExKt.middlewareRoom(dataCenter))) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11aee0));
        } else {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11aedf));
        }
    }
}
