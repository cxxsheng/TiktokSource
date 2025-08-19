package com.bytedance.android.ec.yata.common.protocol.data;

import com.bytedance.android.ec.yata.common.biz.ability.YataHeader;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@Deprecated(message = "SDK内部API")
/* loaded from: classes53.dex */
public class BaseResponse {

    @SerializedName("status_code")
    public Integer LIZ;

    @SerializedName("status_msg")
    public String LIZIZ;

    @SerializedName("success_toast")
    public String LIZJ;
    public transient List<YataHeader> LIZLLL;

    public final List<YataHeader> getHeaders() {
        return this.LIZLLL;
    }

    public final Integer getStatusCode() {
        return this.LIZ;
    }

    public final String getStatusMsg() {
        return this.LIZIZ;
    }

    public final String getSuccessToast() {
        return this.LIZJ;
    }

    public final boolean isError() {
        Integer num = this.LIZ;
        if (num != null && num.intValue() == 0) {
            return false;
        }
        return true;
    }

    public final boolean isSuccess() {
        Integer num = this.LIZ;
        if (num != null && num.intValue() == 0) {
            return true;
        }
        return false;
    }

    public final String getLogId() {
        YataHeader yataHeader;
        YataHeader yataHeader2;
        String value;
        List<YataHeader> listLIZ = LIZ("X-Tt-Logid");
        if (listLIZ != null && (yataHeader2 = (YataHeader) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0)) != null && (value = yataHeader2.getValue()) != null) {
            return value;
        }
        List<YataHeader> listLIZ2 = LIZ("x-tt-logid");
        if (listLIZ2 != null && (yataHeader = (YataHeader) CollectionsKt___CollectionsKt.getOrNull(listLIZ2, 0)) != null) {
            return yataHeader.getValue();
        }
        return null;
    }

    public final void setHeaders(List<YataHeader> list) {
        this.LIZLLL = list;
    }

    public final void setStatusCode(Integer num) {
        this.LIZ = num;
    }

    public final void setStatusMsg(String str) {
        this.LIZIZ = str;
    }

    public final void setSuccessToast(String str) {
        this.LIZJ = str;
    }

    public final List<YataHeader> LIZ(String str) {
        List<YataHeader> list;
        List<YataHeader> list2;
        if (!StringsKt__StringsKt.isBlank(str) && (list = this.LIZLLL) != null && !list.isEmpty() && (list2 = this.LIZLLL) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                String name = ((YataHeader) obj).getName();
                Locale locale = Locale.getDefault();
                Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
                String lowerCase = str.toLowerCase(locale);
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (Intrinsics.areEqual(name, lowerCase)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }
}
