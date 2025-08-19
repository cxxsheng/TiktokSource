package com.bytedance.android.live.misc;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.vs.player.VSPlayerServiceImpl;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;

/* loaded from: classes34.dex */
public class LiveService$$livereplay {
    public static void registerP0Service() {
    }

    public static void registerP2Service() {
    }

    public static void registerP1Service() {
        ServiceManager.registerService(IVSPlayerService.class, new VSPlayerServiceImpl());
    }

    public static void registerService() {
        ServiceManager.registerService(IVSPlayerService.class, new VSPlayerServiceImpl());
    }
}
