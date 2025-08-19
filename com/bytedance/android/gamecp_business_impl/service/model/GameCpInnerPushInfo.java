package com.bytedance.android.gamecp_business_impl.service.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameCpInnerPushInfo extends BannerInfo {
    public final String buttonText;
    public final String content;
    public final String gameId;
    public final String gameName;
    public final String iconUrl;
    public final String title;

    public final GameCpInnerPushInfo copy(String str, String str2, String str3, String str4, String str5, String str6) {
        return new GameCpInnerPushInfo(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameCpInnerPushInfo)) {
            return false;
        }
        GameCpInnerPushInfo gameCpInnerPushInfo = (GameCpInnerPushInfo) obj;
        return Intrinsics.areEqual(this.title, gameCpInnerPushInfo.title) && Intrinsics.areEqual(this.content, gameCpInnerPushInfo.content) && Intrinsics.areEqual(this.buttonText, gameCpInnerPushInfo.buttonText) && Intrinsics.areEqual(this.iconUrl, gameCpInnerPushInfo.iconUrl) && Intrinsics.areEqual(this.gameId, gameCpInnerPushInfo.gameId) && Intrinsics.areEqual(this.gameName, gameCpInnerPushInfo.gameName);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.content;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.buttonText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.iconUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.gameId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.gameName;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameCpInnerPushInfo(title=");
        sb.append(this.title);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", buttonText=");
        sb.append(this.buttonText);
        sb.append(", iconUrl=");
        sb.append(this.iconUrl);
        sb.append(", gameId=");
        sb.append(this.gameId);
        sb.append(", gameName=");
        sb.append(this.gameName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getGameId() {
        return this.gameId;
    }

    public final String getGameName() {
        return this.gameName;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public GameCpInnerPushInfo() {
        this("", "", "立即前往", "", "", "");
    }

    public GameCpInnerPushInfo(String str, String str2, String str3, String str4, String str5, String str6) {
        this.title = str;
        this.content = str2;
        this.buttonText = str3;
        this.iconUrl = str4;
        this.gameId = str5;
        this.gameName = str6;
    }
}
