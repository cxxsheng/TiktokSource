package com.alibaba.gaiax.model;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXScroll {
    public static final Companion Companion = new Companion();
    public int dx;
    public int dy;
    public int state;
    public String type = "";
    public View view;

    public static final class Companion {
    }

    public final int getDx() {
        return this.dx;
    }

    public final int getDy() {
        return this.dy;
    }

    public final int getState() {
        return this.state;
    }

    public final String getType() {
        return this.type;
    }

    public final View getView() {
        return this.view;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GXScroll(view=");
        sb.append(this.view);
        sb.append(", dx=");
        sb.append(this.dx);
        sb.append(", dy=");
        sb.append(this.dy);
        sb.append(", state=");
        sb.append(this.state);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setDx(int i) {
        this.dx = i;
    }

    public final void setDy(int i) {
        this.dy = i;
    }

    public final void setState(int i) {
        this.state = i;
    }

    public final void setView(View view) {
        this.view = view;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }
}
