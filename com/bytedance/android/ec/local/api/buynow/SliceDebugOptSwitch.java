package com.bytedance.android.ec.local.api.buynow;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class SliceDebugOptSwitch {
    public boolean compareRefOnBind;
    public boolean disableCustomFetchSeq;
    public boolean enableFilterDisplayNone;
    public boolean enableImageOpt;
    public boolean enableInputFormat;
    public boolean enableLazyAddChildren;
    public boolean enableMeasureTwiceOpt;
    public boolean enableUse;
    public boolean enableViewPool;
    public boolean forceEnableFilterDisplayNone;
    public boolean useImageLoaderHook;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enableUse), Boolean.valueOf(this.compareRefOnBind), Boolean.valueOf(this.enableLazyAddChildren), Boolean.valueOf(this.enableMeasureTwiceOpt), Boolean.valueOf(this.enableViewPool), Boolean.valueOf(this.disableCustomFetchSeq), Boolean.valueOf(this.enableImageOpt), Boolean.valueOf(this.enableInputFormat), Boolean.valueOf(this.enableFilterDisplayNone), Boolean.valueOf(this.forceEnableFilterDisplayNone), Boolean.valueOf(this.useImageLoaderHook)};
    }

    public final SliceDebugOptSwitch copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        return new SliceDebugOptSwitch(z, z2, z3, z4, z5, z6, z7, z8, z9, z10, z11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SliceDebugOptSwitch) {
            return CheckNpe.checkEqual(((SliceDebugOptSwitch) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SliceDebugOptSwitch:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getCompareRefOnBind() {
        return this.compareRefOnBind;
    }

    public final boolean getDisableCustomFetchSeq() {
        return this.disableCustomFetchSeq;
    }

    public final boolean getEnableFilterDisplayNone() {
        return this.enableFilterDisplayNone;
    }

    public final boolean getEnableImageOpt() {
        return this.enableImageOpt;
    }

    public final boolean getEnableInputFormat() {
        return this.enableInputFormat;
    }

    public final boolean getEnableLazyAddChildren() {
        return this.enableLazyAddChildren;
    }

    public final boolean getEnableMeasureTwiceOpt() {
        return this.enableMeasureTwiceOpt;
    }

    public final boolean getEnableUse() {
        return this.enableUse;
    }

    public final boolean getEnableViewPool() {
        return this.enableViewPool;
    }

    public final boolean getForceEnableFilterDisplayNone() {
        return this.forceEnableFilterDisplayNone;
    }

    public final boolean getUseImageLoaderHook() {
        return this.useImageLoaderHook;
    }

    public SliceDebugOptSwitch() {
        this(false, false, true, false, true, false, false, false, false, false, false);
    }

    public final JSONObject getOptSwitchJSONObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("compare_ref_on_bind", this.compareRefOnBind);
        jSONObject.put("enable_lazy_add_children", this.enableLazyAddChildren);
        jSONObject.put("enable_measure_twice_opt", this.enableMeasureTwiceOpt);
        jSONObject.put("enable_view_pool", this.enableViewPool);
        jSONObject.put("disable_custom_fetch_seq", this.disableCustomFetchSeq);
        jSONObject.put("enable_image_opt", this.enableImageOpt);
        jSONObject.put("enable_input_format", this.enableInputFormat);
        jSONObject.put("enable_filter_display_none", this.enableFilterDisplayNone);
        jSONObject.put("force_enable_filter_display_none", this.forceEnableFilterDisplayNone);
        jSONObject.put("use_image_loader_hook", this.useImageLoaderHook);
        return jSONObject;
    }

    public final void setCompareRefOnBind(boolean z) {
        this.compareRefOnBind = z;
    }

    public final void setDisableCustomFetchSeq(boolean z) {
        this.disableCustomFetchSeq = z;
    }

    public final void setEnableFilterDisplayNone(boolean z) {
        this.enableFilterDisplayNone = z;
    }

    public final void setEnableImageOpt(boolean z) {
        this.enableImageOpt = z;
    }

    public final void setEnableInputFormat(boolean z) {
        this.enableInputFormat = z;
    }

    public final void setEnableLazyAddChildren(boolean z) {
        this.enableLazyAddChildren = z;
    }

    public final void setEnableMeasureTwiceOpt(boolean z) {
        this.enableMeasureTwiceOpt = z;
    }

    public final void setEnableUse(boolean z) {
        this.enableUse = z;
    }

    public final void setEnableViewPool(boolean z) {
        this.enableViewPool = z;
    }

    public final void setForceEnableFilterDisplayNone(boolean z) {
        this.forceEnableFilterDisplayNone = z;
    }

    public final void setUseImageLoaderHook(boolean z) {
        this.useImageLoaderHook = z;
    }

    public SliceDebugOptSwitch(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        this.enableUse = z;
        this.compareRefOnBind = z2;
        this.enableLazyAddChildren = z3;
        this.enableMeasureTwiceOpt = z4;
        this.enableViewPool = z5;
        this.disableCustomFetchSeq = z6;
        this.enableImageOpt = z7;
        this.enableInputFormat = z8;
        this.enableFilterDisplayNone = z9;
        this.forceEnableFilterDisplayNone = z10;
        this.useImageLoaderHook = z11;
    }
}
