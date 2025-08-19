package com.bytedance.android.ecom.arch.slice.render.event.performance;

import X.C1896330zL2;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.event.SlcEventHelper;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes32.dex */
public final class SlcRenderErrorEvent {
    public static final C1896330zL2 Companion = new Object() { // from class: X.0zL2
    };
    public String errorCode = "";
    public String errorMsg = "";
    public int geckoErrorCode;
    public long geckoVersion;
    public boolean isBackground;

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final int getGeckoErrorCode() {
        return this.geckoErrorCode;
    }

    public final long getGeckoVersion() {
        return this.geckoVersion;
    }

    public final boolean isBackground() {
        return this.isBackground;
    }

    public final void setBackground(boolean z) {
        this.isBackground = z;
    }

    public final void setErrorCode(String str) {
        this.errorCode = str;
    }

    public final void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public final void setGeckoErrorCode(int i) {
        this.geckoErrorCode = i;
    }

    public final void setGeckoVersion(long j) {
        this.geckoVersion = j;
    }

    public final Map<String, Object> buildParam(SlcTemplateContext slcTemplateContext) {
        HashMap map = new HashMap();
        SlcEventHelper.INSTANCE.getClass();
        SlcEventHelper.LIZ(slcTemplateContext, map, null, null);
        map.put("error_code", this.errorCode);
        map.put("error_msg", this.errorMsg);
        map.put("gecko_version", String.valueOf(this.geckoVersion));
        map.put("gecko_error_code", String.valueOf(this.geckoErrorCode));
        map.put("is_background", Integer.valueOf(this.isBackground ? 1 : 0));
        return map;
    }
}
