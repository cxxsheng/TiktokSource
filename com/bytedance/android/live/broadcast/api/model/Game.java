package com.bytedance.android.live.broadcast.api.model;

import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public class Game {

    @SerializedName("game_id")
    public long gameId;

    @SerializedName("icon")
    public ImageModel icon;

    @SerializedName("name")
    public String name;

    public String toJsonString() {
        return GsonProtectorUtils.toJson(GsonHelper.get(), this);
    }

    public static Game fromJson(String str) {
        try {
            return (Game) GsonProtectorUtils.fromJson(GsonHelper.get(), str, Game.class);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.api.mo.gam107", "fj", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
