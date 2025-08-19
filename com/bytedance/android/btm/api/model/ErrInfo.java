package com.bytedance.android.btm.api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class ErrInfo {
    public final Function1<JSONObject, Unit> categoryCallback;
    public final int errorCode;
    public final String msg;
    public final String type;

    private Object[] getObjects() {
        return new Object[]{this.categoryCallback, Integer.valueOf(this.errorCode), this.msg, this.type};
    }

    public final ErrInfo copy(Function1<? super JSONObject, Unit> function1, int i, String str, String str2) {
        return new ErrInfo(function1, i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ErrInfo) {
            return CheckNpe.checkEqual(((ErrInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ErrInfo:%s,%s,%s,%s", getObjects());
    }

    public final Function1<JSONObject, Unit> getCategoryCallback() {
        return this.categoryCallback;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getType() {
        return this.type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ErrInfo(Function1<? super JSONObject, Unit> function1, int i, String str, String str2) {
        this.categoryCallback = function1;
        this.errorCode = i;
        this.msg = str;
        this.type = str2;
    }
}
