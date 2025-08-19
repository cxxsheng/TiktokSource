package com.bytedance.android.ecom.arch.slice.render;

/* loaded from: classes32.dex */
public final class SlcCreateViewResult {
    public SlcTemplateViewInfo LIZ;
    public final ISlcElement LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public final String geckoErrorMsg;
    public final long geckoVersion;
    public final boolean isHitCache;

    public SlcCreateViewResult() {
        this(null, null, false, 0L, null, null, 2047);
    }

    public final String getErrorCode() {
        return this.LJ;
    }

    public final String getGeckoErrorMsg() {
        return this.geckoErrorMsg;
    }

    public final long getGeckoVersion() {
        return this.geckoVersion;
    }

    public final String getLoadFrom() {
        return this.LIZJ;
    }

    public final boolean getSuccess() {
        return this.LIZLLL;
    }

    public final SlcTemplateViewInfo getViewInfo() {
        return this.LIZ;
    }

    public final boolean isHitCache() {
        return this.isHitCache;
    }

    public final void setErrorCode(String str) {
        this.LJ = str;
    }

    public SlcCreateViewResult(SlcTemplateViewInfo slcTemplateViewInfo, SlcElement slcElement, boolean z, long j, String str, String str2, int i) {
        slcTemplateViewInfo = (i & 1) != 0 ? null : slcTemplateViewInfo;
        slcElement = (i & 2) != 0 ? null : slcElement;
        z = (i & 4) != 0 ? false : z;
        j = (i & 8) != 0 ? 0L : j;
        str = (i & 32) != 0 ? null : str;
        str2 = (i & 64) != 0 ? null : str2;
        this.LIZ = slcTemplateViewInfo;
        this.LIZIZ = slcElement;
        this.isHitCache = z;
        this.geckoVersion = j;
        this.geckoErrorMsg = str;
        this.LIZJ = str2;
        this.LIZLLL = false;
        this.LJ = null;
    }
}
