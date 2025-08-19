package com.bytedance.android.live.broadcast.utils;

import X.C01YD;
import X.C2359291HGy;
import X.C361001Lp;
import android.app.Activity;
import android.net.Uri;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS84S1200000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class KeyRoomInfoUtilForSaas {
    public static final KeyRoomInfoUtilForSaas LIZ = new KeyRoomInfoUtilForSaas();
    public static Function1<? super C361001Lp, Unit> LIZIZ;
    public static volatile Boolean LIZJ;

    public final synchronized void LIZJ() {
        IEnterGuideService iEnterGuideService = (IEnterGuideService) ServiceManager.getService(IEnterGuideService.class);
        if (iEnterGuideService != null) {
            iEnterGuideService.getKeyRoomInfoBizController();
        }
        LIZJ = Boolean.TRUE;
        Function1<? super C361001Lp, Unit> function1 = LIZIZ;
        if (function1 != null) {
            function1.invoke(null);
        }
    }

    public final void LIZIZ(Activity activity, Function0<Unit> afterJump) {
        Function1<? super C361001Lp, Unit> function1;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(afterJump, "afterJump");
        LIZIZ = new ALambdaS84S1200000_2(activity, (Activity) ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr(), (String) afterJump, (Function0<Unit>) 0);
        Boolean bool = LIZJ;
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            LIZJ();
        } else {
            if (bool == null || (function1 = LIZIZ) == null) {
                return;
            }
            function1.invoke(null);
        }
    }

    public static void LIZ(C361001Lp c361001Lp, Activity activity, String str) {
        String strLIZ;
        C01YD c01yd;
        List<C01YD> listLIZ = c361001Lp.LIZ();
        if (listLIZ != null && (c01yd = (C01YD) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null) {
            strLIZ = c01yd.LIZ();
        } else {
            strLIZ = null;
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(strLIZ)) {
            Uri uri = Uri.parse(strLIZ);
            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
            if (iBaseLiveActionHandler != null) {
                iBaseLiveActionHandler.handle(activity, uri);
            }
            HashMap map = new HashMap();
            map.put("anchor_id", str);
            map.put("event_page", "live_take_page");
            C2359291HGy.LIZLLL().sendLog("tobsdk_livesdk_business_info_icon_click", map, new Object[0]);
        }
    }
}
