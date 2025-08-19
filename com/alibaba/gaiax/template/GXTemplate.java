package com.alibaba.gaiax.template;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXTemplate {
    public final String biz;
    public final String css;
    public final String dataBind;
    public final String id;
    public final String js;
    public final String layer;
    public String type;
    public final String version;

    public final String getBiz() {
        return this.biz;
    }

    public final String getCss() {
        return this.css;
    }

    public final String getDataBind() {
        return this.dataBind;
    }

    public final String getId() {
        return this.id;
    }

    public final String getJs() {
        return this.js;
    }

    public final String getLayer() {
        return this.layer;
    }

    public final String getType() {
        return this.type;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.biz.hashCode()) * 31) + this.version.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GXTemplate(id='");
        sb.append(this.id);
        sb.append("', biz='");
        sb.append(this.biz);
        sb.append("', version=");
        sb.append(this.version);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(GXTemplate.class, cls)) {
            return false;
        }
        if (obj != null) {
            GXTemplate gXTemplate = (GXTemplate) obj;
            if (!(!Intrinsics.areEqual(this.id, gXTemplate.id)) && !(!Intrinsics.areEqual(this.biz, gXTemplate.biz)) && !(!Intrinsics.areEqual(this.version, gXTemplate.version))) {
                return true;
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.alibaba.gaiax.template.GXTemplate");
    }

    public GXTemplate(String id, String biz, String version, String layer, String css, String dataBind, String js) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(layer, "layer");
        Intrinsics.checkNotNullParameter(css, "css");
        Intrinsics.checkNotNullParameter(dataBind, "dataBind");
        Intrinsics.checkNotNullParameter(js, "js");
        this.id = id;
        this.biz = biz;
        this.version = version;
        this.layer = layer;
        this.css = css;
        this.dataBind = dataBind;
        this.js = js;
        this.type = "";
    }
}
