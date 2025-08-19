package com.bytedance.android.live.base.model.user;

import X.C946040acJ;
import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public class LiveAnchorRankHonor {

    @SerializedName("honor_title")
    public String honorTitle;

    @SerializedName("icon_url")
    public IImageModel iconUrl;
    public C946040acJ liveLifeHonorInfo;

    public boolean needShow() {
        if (getLiveLifeHonorInfo() != null && this.iconUrl != null) {
            return true;
        }
        return false;
    }

    public C946040acJ getLiveLifeHonorInfo() {
        C946040acJ c946040acJ = this.liveLifeHonorInfo;
        if (c946040acJ != null) {
            return c946040acJ;
        }
        if (TextUtils.isEmpty(this.honorTitle)) {
            return null;
        }
        try {
            C946040acJ c946040acJ2 = (C946040acJ) GsonHelper.get().fromJson(this.honorTitle, C946040acJ.class);
            this.liveLifeHonorInfo = c946040acJ2;
            return c946040acJ2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ba.mo.us.liv362", "glivlifhoni", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
