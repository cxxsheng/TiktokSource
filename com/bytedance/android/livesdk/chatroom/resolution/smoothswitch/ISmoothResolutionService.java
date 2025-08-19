package com.bytedance.android.livesdk.chatroom.resolution.smoothswitch;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.chatroom.resolution.smoothswitch.SmoothResolutionServiceImpl")
/* loaded from: classes16.dex */
public interface ISmoothResolutionService extends IService {
    void init();

    int smoothSwitchResolution(String str, int i, int i2, String str2, Long l);

    /* renamed from: com.bytedance.android.livesdk.chatroom.resolution.smoothswitch.ISmoothResolutionService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ int smoothSwitchResolution$default(ISmoothResolutionService iSmoothResolutionService, String str, int i, int i2, String str2, Long l, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 16) != 0) {
                    l = null;
                }
                return iSmoothResolutionService.smoothSwitchResolution(str, i, i2, str2, l);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: smoothSwitchResolution");
        }
    }
}
