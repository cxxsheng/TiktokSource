package com.bytedance.android.ad.sheo.components.swiper;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SHSwiperData {
    public String text;
    public int type;
    public String url;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.type), this.text, this.url};
    }

    public final SHSwiperData copy(int i, String text, String url) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(url, "url");
        return new SHSwiperData(i, text, url);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SHSwiperData) {
            return CheckNpe.checkEqual(((SHSwiperData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SHSwiperData:%s,%s,%s", getObjects());
    }

    public final String getText() {
        return this.text;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public SHSwiperData() {
        this(0, "", "");
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public SHSwiperData(int i, String text, String url) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(url, "url");
        this.type = i;
        this.text = text;
        this.url = url;
    }
}
