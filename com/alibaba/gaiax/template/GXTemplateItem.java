package com.alibaba.gaiax.template;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXTemplateItem {
    public String bizId;
    public String bundle;
    public final Context context;
    public boolean isLocal;
    public final String templateId;
    public String templateVersion;

    public final GXTemplateItem copy(Context context, String bizId, String templateId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        return new GXTemplateItem(context, bizId, templateId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GXTemplateItem)) {
            return false;
        }
        GXTemplateItem gXTemplateItem = (GXTemplateItem) obj;
        return Intrinsics.areEqual(this.context, gXTemplateItem.context) && Intrinsics.areEqual(this.bizId, gXTemplateItem.bizId) && Intrinsics.areEqual(this.templateId, gXTemplateItem.templateId);
    }

    public int hashCode() {
        Context context = this.context;
        int iHashCode = (context != null ? context.hashCode() : 0) * 31;
        String str = this.bizId;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.templateId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String getBizId() {
        return this.bizId;
    }

    public final String getBundle() {
        return this.bundle;
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final String getTemplateVersion() {
        return this.templateVersion;
    }

    public final boolean isLocal() {
        return this.isLocal;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GXTemplateItem(context=");
        sb.append(this.context);
        sb.append(", bizId='");
        sb.append(this.bizId);
        sb.append("', templateId='");
        sb.append(this.templateId);
        sb.append("', templateVersion='");
        sb.append(this.templateVersion);
        sb.append('\'');
        return StringBuilderCache.release(sb);
    }

    public final void setLocal(boolean z) {
        this.isLocal = z;
    }

    public final void setBizId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bizId = str;
    }

    public final void setBundle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bundle = str;
    }

    public final void setTemplateVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.templateVersion = str;
    }

    public GXTemplateItem(Context context, String bizId, String templateId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        this.context = context;
        this.bizId = bizId;
        this.templateId = templateId;
        this.bundle = "";
        this.templateVersion = "";
    }
}
