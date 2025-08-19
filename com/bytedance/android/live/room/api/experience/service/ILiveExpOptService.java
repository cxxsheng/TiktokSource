package com.bytedance.android.live.room.api.experience.service;

import X.C06GU;
import X.C1627510sLS;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public interface ILiveExpOptService extends ILiveExpMiddlewareService {
    public static final C06GU Companion = C06GU.LIZ;

    C1627510sLS initRoomExpContext(DataCenter dataCenter, MiddlewareRoomContext middlewareRoomContext);

    /* renamed from: com.bytedance.android.live.room.api.experience.service.ILiveExpOptService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static ILiveExpOptService ins() {
            ILiveExpOptService.Companion.getClass();
            IService iServiceLJIIJ = ServiceManager.LJIIJ(ILiveExpOptService.class);
            Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
            return (ILiveExpOptService) iServiceLJIIJ;
        }
    }
}
