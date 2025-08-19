package com.bytedance.android.livehostapi.business.castscreen.bean;

import X.C2265101DeT;
import X.C2265121DeV;
import X.InterfaceC940070aSg;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class LiveCastPlayInfo implements InterfaceC940070aSg {
    public static final C2265121DeV Companion = new Object() { // from class: X.1DeV
    };
    public boolean autoPlay;
    public C2265101DeT coverInfo;
    public long duration;
    public int from;
    public boolean onlySupportXsg;
    public int sceneId;
    public int urlExpire;
    public int videoType;
    public String title = "";
    public String videoId = "";
    public Long startPosition = 0L;
    public LiveCastPlayConfig playConfig = new LiveCastPlayConfig();
    public final List<LiveCastResolutionInfo> resolutionInfoList = new ArrayList();
    public String targetResolution = "";
    public String targetResolutionText = "";
    public LiveCastLiveInfo liveInfo = new LiveCastLiveInfo();
    public String albumId = "";
    public final List<String> xsgOnlyResolutionInfoList = new ArrayList();
    public JSONObject logExtra = new JSONObject();
    public HashMap<String, Object> extras = new HashMap<>();

    public final String getAlbumId() {
        return this.albumId;
    }

    public final boolean getAutoPlay() {
        return this.autoPlay;
    }

    public final C2265101DeT getCoverInfo() {
        return this.coverInfo;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final HashMap<String, Object> getExtras() {
        return this.extras;
    }

    public final int getFrom() {
        return this.from;
    }

    public final LiveCastLiveInfo getLiveInfo() {
        return this.liveInfo;
    }

    public final JSONObject getLogExtra() {
        return this.logExtra;
    }

    public final boolean getOnlySupportXsg() {
        return this.onlySupportXsg;
    }

    public final LiveCastPlayConfig getPlayConfig() {
        return this.playConfig;
    }

    public final List<LiveCastResolutionInfo> getResolutionInfoList() {
        return this.resolutionInfoList;
    }

    public final int getSceneId() {
        return this.sceneId;
    }

    public final Long getStartPosition() {
        return this.startPosition;
    }

    public final String getTargetResolution() {
        return this.targetResolution;
    }

    public final String getTargetResolutionText() {
        return this.targetResolutionText;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getUrlExpire() {
        return this.urlExpire;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final int getVideoType() {
        return this.videoType;
    }

    public final List<String> getXsgOnlyResolutionInfoList() {
        return this.xsgOnlyResolutionInfoList;
    }

    public int hashCode() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.title);
        sb.append(this.videoId);
        sb.append(getUrlByResolution(this.targetResolution));
        return StringBuilderCache.release(sb).hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCastPlayInfo{videoId: ");
        sb.append(this.videoId);
        sb.append(", title: ");
        sb.append(this.title);
        sb.append(", startPosition: ");
        sb.append(this.startPosition);
        sb.append(", playConfig: ");
        sb.append(this.playConfig);
        sb.append(", targetResolution: ");
        sb.append(this.targetResolution);
        sb.append(", resolutionInfoList: ");
        sb.append(this.resolutionInfoList);
        sb.append(", videoType: ");
        sb.append(this.videoType);
        sb.append(", liveInfo: ");
        sb.append(this.liveInfo);
        sb.append(", extras: ");
        sb.append(this.extras);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setAlbumId(String str) {
        this.albumId = str;
    }

    public final void setAutoPlay(boolean z) {
        this.autoPlay = z;
    }

    public final void setCoverInfo(C2265101DeT c2265101DeT) {
        this.coverInfo = c2265101DeT;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setFrom(int i) {
        this.from = i;
    }

    public final void setOnlySupportXsg(boolean z) {
        this.onlySupportXsg = z;
    }

    public final void setSceneId(int i) {
        this.sceneId = i;
    }

    public final void setStartPosition(Long l) {
        this.startPosition = l;
    }

    public final void setTargetResolution(String str) {
        this.targetResolution = str;
    }

    public final void setTargetResolutionText(String str) {
        this.targetResolutionText = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUrlExpire(int i) {
        this.urlExpire = i;
    }

    public final void setVideoId(String str) {
        this.videoId = str;
    }

    public final void setVideoType(int i) {
        this.videoType = i;
    }

    public final void setExtras(HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extras = map;
    }

    public final void setLiveInfo(LiveCastLiveInfo liveCastLiveInfo) {
        Intrinsics.checkNotNullParameter(liveCastLiveInfo, "<set-?>");
        this.liveInfo = liveCastLiveInfo;
    }

    public final void setLogExtra(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<set-?>");
        this.logExtra = jSONObject;
    }

    public final void setPlayConfig(LiveCastPlayConfig liveCastPlayConfig) {
        Intrinsics.checkNotNullParameter(liveCastPlayConfig, "<set-?>");
        this.playConfig = liveCastPlayConfig;
    }

    public final LiveCastPlayInfo addResolutionInfo(LiveCastResolutionInfo resolutionInfo) {
        Intrinsics.checkNotNullParameter(resolutionInfo, "resolutionInfo");
        this.resolutionInfoList.add(resolutionInfo);
        return this;
    }

    public final String getUrlByResolution(String str) {
        if (str == null) {
            str = this.targetResolution;
        }
        LiveCastResolutionInfo liveCastResolutionInfoTargetResolutionInfo = targetResolutionInfo(str);
        if (liveCastResolutionInfoTargetResolutionInfo != null) {
            return liveCastResolutionInfoTargetResolutionInfo.getUrl();
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LiveCastPlayInfo)) {
            return false;
        }
        LiveCastPlayInfo liveCastPlayInfo = (LiveCastPlayInfo) obj;
        if (!Intrinsics.areEqual(this.title, liveCastPlayInfo.title) || !Intrinsics.areEqual(this.videoId, liveCastPlayInfo.videoId) || !Intrinsics.areEqual(getUrlByResolution(this.targetResolution), liveCastPlayInfo.getUrlByResolution(liveCastPlayInfo.targetResolution))) {
            return false;
        }
        return true;
    }

    public final LiveCastResolutionInfo targetResolutionInfo(String str) {
        Object next;
        Iterator<T> it = getResolutionInfoList().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((LiveCastResolutionInfo) next).getResolution(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (LiveCastResolutionInfo) next;
    }

    @Override // X.InterfaceC940070aSg
    public boolean liveProxyCacheEquals(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!(other instanceof LiveCastPlayInfo)) {
            return false;
        }
        LiveCastPlayInfo liveCastPlayInfo = (LiveCastPlayInfo) other;
        if (!Intrinsics.areEqual(this.title, liveCastPlayInfo.title) || !Intrinsics.areEqual(this.videoId, liveCastPlayInfo.videoId) || this.from != liveCastPlayInfo.from || !Intrinsics.areEqual(this.startPosition, liveCastPlayInfo.startPosition) || !Intrinsics.areEqual(this.playConfig, liveCastPlayInfo.playConfig) || !Intrinsics.areEqual(this.resolutionInfoList, liveCastPlayInfo.resolutionInfoList) || !Intrinsics.areEqual(this.targetResolution, liveCastPlayInfo.targetResolution) || this.urlExpire != liveCastPlayInfo.urlExpire || !Intrinsics.areEqual(this.targetResolutionText, liveCastPlayInfo.targetResolutionText) || this.videoType != liveCastPlayInfo.videoType || !Intrinsics.areEqual(this.albumId, liveCastPlayInfo.albumId) || this.sceneId != liveCastPlayInfo.sceneId || this.onlySupportXsg != liveCastPlayInfo.onlySupportXsg || this.duration != liveCastPlayInfo.duration || !Intrinsics.areEqual(this.extras, liveCastPlayInfo.extras)) {
            return false;
        }
        return true;
    }
}
