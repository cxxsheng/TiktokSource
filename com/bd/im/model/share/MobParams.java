package com.bd.im.model.share;

import X.InterfaceC1093910eSo;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class MobParams implements Serializable, InterfaceC1093910eSo {
    public final String enterFrom;
    public final String enterMethod;
    public String groupCreateType;

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getGroupCreateType() {
        return this.groupCreateType;
    }

    public MobParams() {
        this(null, null, null);
    }

    public final void setGroupCreateType(String str) {
        this.groupCreateType = str;
    }

    public MobParams(String str, String str2, String str3) {
        this.enterFrom = str;
        this.enterMethod = str2;
        this.groupCreateType = str3;
    }
}
