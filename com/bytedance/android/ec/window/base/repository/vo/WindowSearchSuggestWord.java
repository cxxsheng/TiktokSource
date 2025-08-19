package com.bytedance.android.ec.window.base.repository.vo;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class WindowSearchSuggestWord implements Serializable {

    @SerializedName("words_icon")
    public final ECUrlModel icon;

    @SerializedName("id")
    public final String id;
    public int index;

    @SerializedName("params")
    public final WindowSuggestWordParams params;
    public String trimWord;

    @SerializedName("word")
    public final String word;

    @SerializedName("words_type")
    public final String wordsType;

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.id;
    }

    public final int getIndex() {
        return this.index;
    }

    public final WindowSuggestWordParams getParams() {
        return this.params;
    }

    public final String getTrimWord() {
        return this.trimWord;
    }

    public final String getWord() {
        return this.word;
    }

    public final String getWordsType() {
        return this.wordsType;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setTrimWord(String str) {
        this.trimWord = str;
    }
}
