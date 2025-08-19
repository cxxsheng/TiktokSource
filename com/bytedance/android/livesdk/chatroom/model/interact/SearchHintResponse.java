package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.live.base.model.Extra;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes52.dex */
public class SearchHintResponse<T, R extends Extra> {

    @SerializedName("errno")
    public String LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public R LIZIZ;

    @SerializedName("log_id")
    public String LIZJ;

    @SerializedName("msg")
    public String LIZLLL;

    @SerializedName("data")
    public T data;
}
