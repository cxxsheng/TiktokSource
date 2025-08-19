package com.bytedance.android.livehostapi.business.model.emoji;

import X.C07QO;
import X.InterfaceC1583820rCz;
import android.graphics.drawable.Drawable;

/* loaded from: classes27.dex */
public class BaseEmoji implements C07QO {
    public String description;
    public Drawable drawable;
    public int iconId;
    public boolean isLatestUseEmoji;
    public boolean isRecommendEmoji;
    public String localFilePath;
    public float recommendScore;
    public Type type = Type.SmallEmoji;
    public int position = -1;

    public enum Type implements InterfaceC1583820rCz {
        DummyEmoji,
        SmallEmoji,
        DeleteEmoji,
        SelfEmoji
    }

    @Override // X.C07QO
    public String getDescription() {
        return this.description;
    }

    public Drawable getDrawable() {
        return this.drawable;
    }

    @Override // X.C07QO
    public int getIconId() {
        return this.iconId;
    }

    public String getLocalFilePath() {
        return this.localFilePath;
    }

    @Override // X.C07QO
    public int getPosition() {
        return this.position;
    }

    public Type getType() {
        return this.type;
    }

    @Override // X.C07QO
    public boolean isLatestUseEmoji() {
        return this.isLatestUseEmoji;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setDrawable(Drawable drawable) {
        this.drawable = drawable;
    }

    public void setIconId(int i) {
        this.iconId = i;
    }

    public void setLocalFilePath(String str) {
        this.localFilePath = str;
    }

    public void setType(Type type) {
        this.type = type;
    }
}
