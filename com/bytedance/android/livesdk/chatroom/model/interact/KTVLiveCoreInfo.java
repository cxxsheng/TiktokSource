package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class KTVLiveCoreInfo extends FlexModelBase<IKTVLiveCoreInfo> implements IKTVLiveCoreInfo {

    @SerializedName("live_core_info_map")
    public Map<Long, String> mLiveCoreExtInfoMap;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IKTVLiveCoreInfo
    public Map<Long, String> getLiveCoreExtInfoMap() {
        return this.mLiveCoreExtInfoMap;
    }

    public KTVLiveCoreInfo() {
        super(IKTVLiveCoreInfo.class);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KTVLiveCoreInfo{Map=");
        sb.append(this.mLiveCoreExtInfoMap);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IKTVLiveCoreInfo
    public void setLiveCoreExtInfoMap(Map<Long, String> map) {
        this.mLiveCoreExtInfoMap = map;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IKTVLiveCoreInfo
    public String getLiveCoreInfo(String str) {
        try {
            return this.mLiveCoreExtInfoMap.get(Long.valueOf(Long.parseLong(str)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.mo.int3.KTVLiveCoreInfo", "getLiveCoreInfo", "java/lang/Throwable", ProfileManager.VERSION);
            return "";
        }
    }
}
