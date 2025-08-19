package com.bytedance.android.live.search.impl.search.model;

import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveSearchResultParam implements Serializable, Cloneable {
    public boolean isHintSearch;
    public int rankInList;
    public String realSearchWord;
    public String enterMethod = "normal_search";
    public String enterFrom = "";
    public HashMap<String, String> extra = new HashMap<>();
    public HashMap<String, String> logExtra = new HashMap<>();
    public String keyword = "";

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final HashMap<String, String> getExtra() {
        return this.extra;
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public final HashMap<String, String> getLogExtra() {
        return this.logExtra;
    }

    public final int getRankInList() {
        return this.rankInList;
    }

    public final String getRealSearchWord() {
        return this.realSearchWord;
    }

    public final boolean isHintSearch() {
        return this.isHintSearch;
    }

    public Object clone() {
        return super.clone();
    }

    public final void setHintSearch(boolean z) {
        this.isHintSearch = z;
    }

    public final void setKeyword(String str) {
        this.keyword = str;
    }

    public final void setRankInList(int i) {
        this.rankInList = i;
    }

    public final void setRealSearchWord(String str) {
        this.realSearchWord = str;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }

    public final void setExtra(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extra = map;
    }

    public final void setLogExtra(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.logExtra = map;
    }
}
