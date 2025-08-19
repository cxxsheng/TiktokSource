package X;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import com.bytedance.android.live.core.gl.core.RendererParams;
import com.bytedance.android.live.core.gl.core.scene.Scene;
import com.bytedance.android.live.core.gl.primitive.Color;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zJd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1895460zJd implements GLSurfaceView.Renderer {
    public final RendererParams a;
    public final Color b;
    public Scene c;

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 unused) {
        Intrinsics.checkNotNullParameter(unused, "unused");
        RendererParams rendererParams = this.a;
        if (rendererParams.LJFF) {
            rendererParams.LJ = System.currentTimeMillis();
        }
        GLES20.glClear(16640);
        Scene scene = this.c;
        if (scene != null) {
            scene.LIZIZ(this.a);
        }
        this.a.getManagers().LIZIZ.getClass();
        this.a.getManagers().getTextureManager().LIZ();
    }

    public C1895460zJd(Context context, Color backgroundColor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        this.a = new RendererParams(context);
        this.b = backgroundColor;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 unused, EGLConfig config) {
        Intrinsics.checkNotNullParameter(unused, "unused");
        Intrinsics.checkNotNullParameter(config, "config");
        Color color = this.b;
        GLES20.glClearColor(color.LIZ, color.LIZIZ, color.LIZJ, color.LIZLLL);
        GLES20.glDisable(2929);
        GLES20.glFrontFace(2305);
        GLES20.glCullFace(1029);
        RendererParams rendererParams = this.a;
        rendererParams.LIZJ++;
        Scene scene = this.c;
        if (scene != null) {
            synchronized (scene.LIZIZ) {
                int size = scene.LIZIZ.size();
                for (int i = 0; i < size; i++) {
                    scene.LIZIZ.get(i).LIZIZ(rendererParams);
                }
            }
        }
        C1895420zJZ c1895420zJZ = this.a.getManagers().LIZIZ;
        RendererParams rendererParams2 = this.a;
        c1895420zJZ.getClass();
        Intrinsics.checkNotNullParameter(rendererParams2, "rendererParams");
        for (AbstractC1895480zJf abstractC1895480zJf : c1895420zJZ.LIZ.values()) {
            Intrinsics.checkNotNullExpressionValue(abstractC1895480zJf, "next(...)");
            abstractC1895480zJf.LIZ(rendererParams2);
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 unused, int i, int i2) {
        Intrinsics.checkNotNullParameter(unused, "unused");
        this.a.getClass();
        GLES20.glViewport(0, 0, i, i2);
        Scene scene = this.c;
        if (scene != null) {
            scene.LIZJ(this.a, i, i2);
        }
    }
}
