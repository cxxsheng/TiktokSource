package com.alibaba.gaiax.template;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXCss {
    public static final Companion Companion = new Companion();
    public final GXFlexBox flexBox;
    public final GXStyle style;

    private Object[] getObjects() {
        return new Object[]{this.style, this.flexBox};
    }

    public final GXCss copy(GXStyle style, GXFlexBox flexBox) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(flexBox, "flexBox");
        return new GXCss(style, flexBox);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GXCss) {
            return CheckNpe.checkEqual(((GXCss) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GXCss:%s,%s", getObjects());
    }

    public final GXFlexBox getFlexBox() {
        return this.flexBox;
    }

    public final GXStyle getStyle() {
        return this.style;
    }

    public static final class Companion {
        public final GXCss create(JSONObject data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new GXCss(GXStyle.Companion.create(data), GXFlexBox.Companion.create(data));
        }

        public final GXCss createByExtend(JSONObject data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new GXCss(GXStyle.Companion.createByExtend(data), GXFlexBox.Companion.createByExtend(data));
        }

        public final GXCss create(GXCss lowPriorityCss, GXCss gXCss) {
            Intrinsics.checkNotNullParameter(lowPriorityCss, "lowPriorityCss");
            if (gXCss == null) {
                return lowPriorityCss;
            }
            return new GXCss(GXStyle.Companion.create(lowPriorityCss.getStyle(), gXCss.getStyle()), GXFlexBox.Companion.create(lowPriorityCss.getFlexBox(), gXCss.getFlexBox()));
        }
    }

    public GXCss(GXStyle style, GXFlexBox flexBox) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(flexBox, "flexBox");
        this.style = style;
        this.flexBox = flexBox;
    }
}
