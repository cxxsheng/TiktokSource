package com.bytedance.android.live.platformplayer.layout;

import X.C0ZP4;
import X.C903220ZOr;
import X.C903270ZOw;
import android.content.Context;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.functions.Function0;

/* loaded from: classes16.dex */
public interface LayoutContextCollect {

    public static final class DefaultImpls {
        public static int getMarginTop(LayoutContextCollect layoutContextCollect) {
            return -1;
        }

        public static int getScreenWidth(LayoutContextCollect layoutContextCollect) {
            return -1;
        }
    }

    Function0<ExtraLayoutData> LIZ();

    C903270ZOw LIZIZ();

    C903220ZOr LIZJ();

    Function0<ExtraLayoutData> LIZLLL();

    Context getActivityContext();

    DataCenter getDataCenter();

    ILivePlayerClient getLivePlayerClient();

    int getMarginTop();

    ILivePlayerPosition getPreviewPlayerPosition();

    Room getRoom();

    int getScreenHeight();

    int getScreenWidth();

    LiveMode getStreamType();

    StreamUrl getStreamUrl();

    C0ZP4 getUseScene();

    int getVideoHeight();

    int getVideoWidth();

    boolean isPortrait();

    void onPlayerEvent(LivePlayerEvent livePlayerEvent);
}
