package com.bytedance.android.ecom.arch.slice.render.event.performance;

import X.C0CQM;
import android.os.SystemClock;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.event.SlcEventHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes32.dex */
public final class SlcCreateViewEvent {
    public static final C0CQM Companion = new Object() { // from class: X.0CQM
    };
    public long createViewTime;
    public long endTime;
    public boolean firstScreen;
    public int geckoErrorCode;
    public long geckoVersion;
    public boolean hitTemplateCache;
    public boolean hitViewCache;
    public long loadTemplateTime;
    public long startTime;
    public boolean success = true;
    public String errorCode = "";

    public final long getCreateViewTime$slice_render_release() {
        return this.createViewTime;
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final boolean getFirstScreen() {
        return this.firstScreen;
    }

    public final int getGeckoErrorCode() {
        return this.geckoErrorCode;
    }

    public final long getGeckoVersion() {
        return this.geckoVersion;
    }

    public final boolean getHitViewCache() {
        return this.hitViewCache;
    }

    public final long getLoadTemplateTime$slice_render_release() {
        return this.loadTemplateTime;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    private final long getTotalTime() {
        return this.endTime - this.startTime;
    }

    public final void start() {
        this.startTime = SystemClock.elapsedRealtime();
    }

    public final void end() {
        this.endTime = SystemClock.elapsedRealtime();
        this.createViewTime = getTotalTime() - this.loadTemplateTime;
    }

    public final void setCreateViewTime$slice_render_release(long j) {
        this.createViewTime = j;
    }

    public final void setFirstScreen(boolean z) {
        this.firstScreen = z;
    }

    public final void setGeckoErrorCode(int i) {
        this.geckoErrorCode = i;
    }

    public final void setGeckoVersion(long j) {
        this.geckoVersion = j;
    }

    public final void setHitViewCache(boolean z) {
        this.hitViewCache = z;
    }

    public final void setLoadTemplateTime$slice_render_release(long j) {
        this.loadTemplateTime = j;
    }

    public final void setSuccess(boolean z) {
        this.success = z;
    }

    public final void errorCode(String str) {
        this.errorCode = str;
        this.success = false;
    }

    public final void loadTemplateEnd(boolean z) {
        this.hitTemplateCache = z;
        this.loadTemplateTime = SystemClock.elapsedRealtime() - this.startTime;
    }

    public final Map<String, Object> buildParams(SlcTemplateContext slcTemplateContext, boolean z) {
        String str;
        HashMap map = new HashMap();
        SlcEventHelper slcEventHelper = SlcEventHelper.INSTANCE;
        Long lValueOf = Long.valueOf(getTotalTime());
        Boolean boolValueOf = Boolean.valueOf(this.success);
        slcEventHelper.getClass();
        SlcEventHelper.LIZ(slcTemplateContext, map, lValueOf, boolValueOf);
        if (z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("is_background", str);
        map.put("first_screen", Integer.valueOf(this.firstScreen ? 1 : 0));
        map.put("hit_view_cache", Integer.valueOf(this.hitViewCache ? 1 : 0));
        map.put("hit_template_cache", Integer.valueOf(this.hitTemplateCache ? 1 : 0));
        map.put("error_code", this.errorCode);
        map.put("gecko_version", String.valueOf(this.geckoVersion));
        map.put("gecko_error_code", Integer.valueOf(this.geckoErrorCode));
        map.put("load_template_time", Long.valueOf(this.loadTemplateTime));
        map.put("create_view_time", Long.valueOf(this.createViewTime));
        return map;
    }
}
