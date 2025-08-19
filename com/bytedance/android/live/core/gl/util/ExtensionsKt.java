package com.bytedance.android.live.core.gl.util;

import X.C1895460zJd;
import android.content.Context;
import android.opengl.GLSurfaceView;
import com.bytedance.android.live.core.gl.core.scene.Scene;
import com.bytedance.android.live.core.gl.primitive.Color;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ExtensionsKt {
    public static final void initSurfaceTransparent(GLSurfaceView gLSurfaceView, Context context, Scene scene, Color backgroundColor) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(gLSurfaceView, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Object tag = gLSurfaceView.getTag(R.id.l8u);
        if ((tag instanceof Boolean) && (bool = (Boolean) tag) != null && bool.booleanValue()) {
            return;
        }
        gLSurfaceView.setEGLContextClientVersion(3);
        gLSurfaceView.setZOrderOnTop(true);
        gLSurfaceView.setEGLConfigChooser(8, 8, 8, 8, 16, 0);
        gLSurfaceView.getHolder().setFormat(1);
        C1895460zJd c1895460zJd = new C1895460zJd(context, backgroundColor);
        c1895460zJd.c = scene;
        scene.LIZ(c1895460zJd.a);
        gLSurfaceView.setRenderer(c1895460zJd);
        gLSurfaceView.setTag(R.id.l8u, Boolean.TRUE);
    }
}
