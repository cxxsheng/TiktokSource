package com.bytedance.android.ec.model.playback;

import X.C620630OFu;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LogExtraData implements Serializable {
    public static final C620630OFu Companion = new Object() { // from class: X.0OFu
    };
    public static final long serialVersionUID = 1;
    public String carrierSource;
    public String eComEntranceForm;
    public String enterMethod;
    public String enterScene;
    public String entranceInfo;
    public String fragmentId;
    public Boolean fromSearch;
    public Boolean needShowAnchorPage;
    public String roomId;
    public String searchParam;
    public String searchType;
    public String sourcePage;

    public final LogExtraData copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, Boolean bool2, String str8, String str9, String str10) {
        return new LogExtraData(str, str2, str3, str4, str5, str6, str7, bool, bool2, str8, str9, str10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LogExtraData)) {
            return false;
        }
        LogExtraData logExtraData = (LogExtraData) obj;
        return Intrinsics.areEqual(this.sourcePage, logExtraData.sourcePage) && Intrinsics.areEqual(this.enterMethod, logExtraData.enterMethod) && Intrinsics.areEqual(this.eComEntranceForm, logExtraData.eComEntranceForm) && Intrinsics.areEqual(this.searchParam, logExtraData.searchParam) && Intrinsics.areEqual(this.searchType, logExtraData.searchType) && Intrinsics.areEqual(this.roomId, logExtraData.roomId) && Intrinsics.areEqual(this.entranceInfo, logExtraData.entranceInfo) && Intrinsics.areEqual(this.fromSearch, logExtraData.fromSearch) && Intrinsics.areEqual(this.needShowAnchorPage, logExtraData.needShowAnchorPage) && Intrinsics.areEqual(this.enterScene, logExtraData.enterScene) && Intrinsics.areEqual(this.carrierSource, logExtraData.carrierSource) && Intrinsics.areEqual(this.fragmentId, logExtraData.fragmentId);
    }

    public int hashCode() {
        String str = this.sourcePage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.enterMethod;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.eComEntranceForm;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.searchParam;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.searchType;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.roomId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.entranceInfo;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool = this.fromSearch;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.needShowAnchorPage;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str8 = this.enterScene;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.carrierSource;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.fragmentId;
        return iHashCode11 + (str10 != null ? str10.hashCode() : 0);
    }

    public String toString() {
        return "LogExtraData(sourcePage=" + this.sourcePage + ", enterMethod=" + this.enterMethod + ", eComEntranceForm=" + this.eComEntranceForm + ", searchParam=" + this.searchParam + ", searchType=" + this.searchType + ", roomId=" + this.roomId + ", entranceInfo=" + this.entranceInfo + ", fromSearch=" + this.fromSearch + ", needShowAnchorPage=" + this.needShowAnchorPage + ", enterScene=" + this.enterScene + ", carrierSource=" + this.carrierSource + ", fragmentId=" + this.fragmentId + ')';
    }

    public final String getCarrierSource() {
        return this.carrierSource;
    }

    public final String getEComEntranceForm() {
        return this.eComEntranceForm;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEnterScene() {
        return this.enterScene;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final String getFragmentId() {
        return this.fragmentId;
    }

    public final Boolean getFromSearch() {
        return this.fromSearch;
    }

    public final Boolean getNeedShowAnchorPage() {
        return this.needShowAnchorPage;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getSearchParam() {
        return this.searchParam;
    }

    public final String getSearchType() {
        return this.searchType;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public LogExtraData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setCarrierSource(String str) {
        this.carrierSource = str;
    }

    public final void setEComEntranceForm(String str) {
        this.eComEntranceForm = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setEnterScene(String str) {
        this.enterScene = str;
    }

    public final void setEntranceInfo(String str) {
        this.entranceInfo = str;
    }

    public final void setFragmentId(String str) {
        this.fragmentId = str;
    }

    public final void setFromSearch(Boolean bool) {
        this.fromSearch = bool;
    }

    public final void setNeedShowAnchorPage(Boolean bool) {
        this.needShowAnchorPage = bool;
    }

    public final void setRoomId(String str) {
        this.roomId = str;
    }

    public final void setSearchParam(String str) {
        this.searchParam = str;
    }

    public final void setSearchType(String str) {
        this.searchType = str;
    }

    public final void setSourcePage(String str) {
        this.sourcePage = str;
    }

    public LogExtraData(String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, Boolean bool2, String str8, String str9, String str10) {
        this.sourcePage = str;
        this.enterMethod = str2;
        this.eComEntranceForm = str3;
        this.searchParam = str4;
        this.searchType = str5;
        this.roomId = str6;
        this.entranceInfo = str7;
        this.fromSearch = bool;
        this.needShowAnchorPage = bool2;
        this.enterScene = str8;
        this.carrierSource = str9;
        this.fragmentId = str10;
    }
}
