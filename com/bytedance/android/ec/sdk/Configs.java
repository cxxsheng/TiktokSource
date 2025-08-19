package com.bytedance.android.ec.sdk;

/* loaded from: classes53.dex */
public final class Configs {
    public static boolean debug;
    public static boolean pdpPreload;
    public static final Configs INSTANCE = new Configs();
    public static boolean initAB = true;

    public final boolean getDebug() {
        return debug;
    }

    public final boolean getInitAB() {
        return initAB;
    }

    public final boolean getPdpPreload() {
        return pdpPreload;
    }

    public final void setDebug(boolean z) {
        debug = z;
    }

    public final void setInitAB(boolean z) {
        initAB = z;
    }

    public final void setPdpPreload(boolean z) {
        pdpPreload = z;
    }
}
