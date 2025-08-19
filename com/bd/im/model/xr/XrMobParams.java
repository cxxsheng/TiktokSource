package com.bd.im.model.xr;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrMobParams implements Serializable {
    public String enterFrom;
    public String enterMethod;
    public String hangupCode;
    public String previousPageEnterMethod;

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getHangupCode() {
        return this.hangupCode;
    }

    public final String getPreviousPageEnterMethod() {
        return this.previousPageEnterMethod;
    }

    public final void setHangupCode(String str) {
        this.hangupCode = str;
    }

    public final void setPreviousPageEnterMethod(String str) {
        this.previousPageEnterMethod = str;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }

    public XrMobParams(String enterFrom, String enterMethod, String str, String str2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.enterFrom = enterFrom;
        this.enterMethod = enterMethod;
        this.previousPageEnterMethod = str;
        this.hangupCode = str2;
    }
}
