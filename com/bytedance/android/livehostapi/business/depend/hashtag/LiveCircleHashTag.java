package com.bytedance.android.livehostapi.business.depend.hashtag;

import java.io.Serializable;

/* loaded from: classes25.dex */
public class LiveCircleHashTag implements Serializable {
    public long id;
    public String name;

    public long getCircleId() {
        return this.id;
    }

    public String getCircleName() {
        return this.name;
    }

    public void setCircleId(long j) {
        this.id = j;
    }

    public LiveCircleHashTag(long j, String str) {
        this.id = j;
        this.name = str;
    }
}
