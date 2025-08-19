package X;

import android.content.Context;
import android.graphics.Matrix;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.live.livelink.kmp.api.base.video.VideoDataType;
import com.bytedance.live.livelink.kmp.api.base.video.ViewType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.livestreamv2.utils.GLConverter;
import com.ss.avframework.livestreamv2.utils.TinyGLTextureFrameBufferPool;
import com.ss.avframework.livestreamv2.utils.TinyTextureBufferPool;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.opengl.RenderVideoSink;
import com.ss.avframework.opengl.RendererCommon;
import java.nio.ByteBuffer;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P0e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642050P0e implements InterfaceC642720P2t {
    public final InterfaceC642470P1u LIZ;
    public final String LIZIZ;
    public View LIZJ;
    public RenderVideoSink LIZLLL;
    public boolean LJ;
    public GLConverter LJFF;
    public boolean LJI;
    public boolean LJII;

    @Override // X.InterfaceC642720P2t
    public final RenderVideoSink LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC642720P2t
    public final Object getRenderView() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC642720P2t
    public final boolean LIZLLL() {
        return !this.LJII;
    }

    @Override // X.InterfaceC642720P2t
    public final void LJ() {
        this.LJII = true;
        this.LJI = true;
    }

    @Override // X.InterfaceC642720P2t
    public final void release() {
        RenderVideoSink renderVideoSink = this.LIZLLL;
        if (renderVideoSink != null) {
            renderVideoSink.release();
        }
        this.LIZLLL = null;
        this.LJ = false;
        GLConverter gLConverter = this.LJFF;
        if (gLConverter != null) {
            gLConverter.release();
        }
        this.LJFF = null;
        this.LIZJ = null;
    }

    @Override // X.InterfaceC642720P2t
    public final boolean LIZIZ(C0P0K videoFrame) {
        Runnable runnable;
        Intrinsics.checkNotNullParameter(videoFrame, "videoFrame");
        if (!this.LJ) {
            Object obj = videoFrame.LJI.get("release_task");
            if ((obj instanceof Runnable) && (runnable = (Runnable) obj) != null) {
                runnable.run();
            }
            return false;
        }
        if (videoFrame.LIZJ instanceof C0P0H) {
            C0P1M c0p1mLIZ = this.LIZ.LIZ();
            if ((c0p1mLIZ != null && c0p1mLIZ.LJIIIZ() == 0) || videoFrame.LIZLLL % 4 != 0) {
                GLConverter gLConverter = this.LJFF;
                if (gLConverter != null) {
                    InterfaceC629630Og2 interfaceC629630Og2 = videoFrame.LIZJ;
                    Intrinsics.checkNotNull(interfaceC629630Og2, "null cannot be cast to non-null type com.bytedance.live.livelink.kmp.api.base.video.RawFrameData");
                    Object obj2 = ((C0P0H) interfaceC629630Og2).LIZ;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.nio.ByteBuffer");
                    int iConvertAndLockTexture = gLConverter.convertAndLockTexture((ByteBuffer) obj2, 1, videoFrame.LIZLLL, videoFrame.LJ);
                    VideoDataType videoDataType = VideoDataType.Texture;
                    Intrinsics.checkNotNullParameter(videoDataType, "<set-?>");
                    videoFrame.LIZIZ = videoDataType;
                    videoFrame.LIZJ = new C629640Og3(null, null, iConvertAndLockTexture, false, null);
                    Matrix matrix = new Matrix();
                    matrix.preTranslate(0.0f, 0.5f);
                    matrix.preScale(1.0f, -1.0f);
                    matrix.preTranslate(0.0f, -0.5f);
                    videoFrame.LJI.put("matrix", matrix);
                    GLConverter gLConverter2 = this.LJFF;
                    if (gLConverter2 != null) {
                        gLConverter2.unLockTexture(iConvertAndLockTexture);
                    }
                }
            } else {
                C0P1M c0p1mLIZ2 = this.LIZ.LIZ();
                if (c0p1mLIZ2 == null || c0p1mLIZ2.LJIIIZ() != 1) {
                    return false;
                }
                return true;
            }
        }
        return true;
    }

    @Override // X.InterfaceC642720P2t
    public final void LIZ(C0P0K videoFrame) {
        Runnable runnable;
        Matrix matrix;
        Intrinsics.checkNotNullParameter(videoFrame, "videoFrame");
        InterfaceC629630Og2 interfaceC629630Og2 = videoFrame.LIZJ;
        if (interfaceC629630Og2 instanceof C0P0H) {
            RenderVideoSink renderVideoSink = this.LIZLLL;
            if (renderVideoSink != null) {
                Intrinsics.checkNotNull(interfaceC629630Og2, "null cannot be cast to non-null type com.bytedance.live.livelink.kmp.api.base.video.RawFrameData");
                Object obj = ((C0P0H) interfaceC629630Og2).LIZ;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.nio.ByteBuffer");
                renderVideoSink.pushVideoFrame((ByteBuffer) obj, videoFrame.LIZLLL, videoFrame.LJ, 1, videoFrame.LJFF / 1000);
            }
        } else {
            if (this.LJI) {
                this.LJI = false;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remote user:");
                sb.append(this.LIZIZ);
                sb.append(" video start texture render");
                C0P9S.LIZJ("Video_RtcVideoSubscribeSinkHelper", StringBuilderCache.release(sb));
            }
            InterfaceC629630Og2 interfaceC629630Og22 = videoFrame.LIZJ;
            Intrinsics.checkNotNull(interfaceC629630Og22, "null cannot be cast to non-null type com.bytedance.live.livelink.kmp.api.base.video.TexFrameData");
            C629640Og3 c629640Og3 = (C629640Og3) interfaceC629630Og22;
            Object obj2 = videoFrame.LJI.get("release_task");
            if (obj2 instanceof Runnable) {
                runnable = (Runnable) obj2;
            } else {
                runnable = null;
            }
            Object obj3 = videoFrame.LJI.get("matrix");
            if (!(obj3 instanceof Matrix) || (matrix = (Matrix) obj3) == null) {
                float[] fArr = c629640Og3.LJ;
                if (fArr != null) {
                    matrix = RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr);
                } else {
                    matrix = new Matrix();
                }
            }
            if (runnable != null) {
                RenderVideoSink renderVideoSink2 = this.LIZLLL;
                if (renderVideoSink2 != null) {
                    renderVideoSink2.pushVideoFrame(c629640Og3.LIZJ, c629640Og3.LIZLLL, videoFrame.LIZLLL, videoFrame.LJ, 0, RendererCommon.convertMatrixFromAndroidGraphicsMatrix(matrix), videoFrame.LJFF / 1000, runnable);
                }
            } else {
                RenderVideoSink renderVideoSink3 = this.LIZLLL;
                if (renderVideoSink3 != null) {
                    renderVideoSink3.pushVideoFrame(c629640Og3.LIZJ, c629640Og3.LIZLLL, videoFrame.LIZLLL, videoFrame.LJ, 0, RendererCommon.convertMatrixFromAndroidGraphicsMatrix(matrix), videoFrame.LJFF / 1000);
                }
            }
        }
        int i = videoFrame.LIZLLL;
        int i2 = videoFrame.LJ;
        if (this.LJ && this.LJII) {
            this.LJII = false;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkRemoteFrameRenderAndStatics remote user:");
            sb2.append(this.LIZIZ);
            sb2.append(" video start render");
            C0P9S.LIZJ("Video_RtcVideoSubscribeSinkHelper", StringBuilderCache.release(sb2));
            InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZ.LJIILL();
            if (interfaceC642540P2bLJIILL != null) {
                interfaceC642540P2bLJIILL.LIZJ(new C0P2L(EventCategory.VIDEO_MANAGER, C642230P0w.LIZIZ, MapsKt__MapsKt.hashMapOf(TuplesKt.to("interactId", this.LIZIZ), TuplesKt.to("width", Integer.valueOf(i)), TuplesKt.to("height", Integer.valueOf(i2)))));
            }
            C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
            if (c0p3fLJIJI != null) {
                c0p3fLJIJI.LIZIZ(0L, "Video_RtcVideoSubscribeSinkHelper checkRemoteFrameRender", new ALambdaS846S0100000_15(this, 536));
            }
        }
    }

    public C642050P0e(InterfaceC642470P1u linkService, String interactId, TinyTextureBufferPool tinyTextureBufferPool, TinyGLTextureFrameBufferPool tinyGLTextureFrameBufferPool) {
        boolean zLJIIJJI;
        Context context;
        Object objLIZ;
        View surfaceView;
        Intrinsics.checkNotNullParameter(linkService, "linkService");
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        this.LJI = true;
        this.LJII = true;
        this.LIZ = linkService;
        this.LIZIZ = interactId;
        C0P1M c0p1mLIZ = linkService.LIZ();
        if (c0p1mLIZ != null) {
            c0p1mLIZ.LJIIIZ();
        }
        C0P1M c0p1mLIZ2 = linkService.LIZ();
        if (c0p1mLIZ2 != null) {
            zLJIIJJI = c0p1mLIZ2.LJIIJJI();
        } else {
            zLJIIJJI = false;
        }
        this.LJFF = new GLConverter(tinyTextureBufferPool, tinyGLTextureFrameBufferPool, GLThreadManager.getMainGlHandle());
        if (!zLJIIJJI) {
            C0P1M c0p1mLIZ3 = linkService.LIZ();
            Object objLIZ2 = (c0p1mLIZ3 == null || (objLIZ2 = C0P1F.LIZ(c0p1mLIZ3, c0p1mLIZ3.LIZ, "context")) == null) ? null : objLIZ2;
            if ((objLIZ2 instanceof Context) && (context = (Context) objLIZ2) != null) {
                C0P1M c0p1mLIZ4 = linkService.LIZ();
                if (c0p1mLIZ4 != null) {
                    objLIZ = C0P1F.LIZ(c0p1mLIZ4, c0p1mLIZ4.LIZ, "renderViewType");
                    if (!(objLIZ instanceof ViewType) || objLIZ == null) {
                        objLIZ = c0p1mLIZ4.LJJ;
                    }
                } else {
                    objLIZ = null;
                }
                if (objLIZ == ViewType.TEXTURE_VIEW) {
                    surfaceView = new TextureView(context);
                } else {
                    surfaceView = new SurfaceView(context);
                }
                this.LIZJ = surfaceView;
            } else {
                C0P9S.LIZLLL("Video_RtcVideoSubscribeSinkHelper", "Maybe livecore is being released.");
            }
        } else {
            C0P1E c0p1eLJIJJLI = linkService.LJIJJLI();
            if (c0p1eLJIJJLI != null && c0p1eLJIJJLI.LJLJJLL() != null) {
                this.LIZLLL = c0p1eLJIJJLI.LLD(interactId);
            }
        }
        if (this.LIZJ != null && linkService.LJIJJLI() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initMultiRenderView on work thread: @");
            sb.append(this);
            sb.append(" thread:");
            sb.append(ThreadMethodProxy.currentThread().getName());
            C0P9S.LIZJ("Video_RtcVideoSubscribeSinkHelper", StringBuilderCache.release(sb));
            C0P1E c0p1eLJIJJLI2 = linkService.LJIJJLI();
            this.LIZLLL = c0p1eLJIJJLI2 != null ? c0p1eLJIJJLI2.LJFF(interactId, this.LIZJ) : null;
        }
        this.LJ = true;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("new interactvideosink: uid ");
        sb2.append(interactId);
        sb2.append(", view ");
        sb2.append(this.LIZJ);
        sb2.append(", renderSink ");
        sb2.append(this.LIZLLL);
        C0P9S.LIZJ("Video_RtcVideoSubscribeSinkHelper", StringBuilderCache.release(sb2));
    }
}
