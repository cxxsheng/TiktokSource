package X;

import com.bytedance.live.livelink.kmp.api.base.video.VideoDataType;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.opengl.GLThreadManager;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.LinkedHashMap;
import javax.microedition.khronos.egl.EGLContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P0z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642260P0z extends C0P10 implements LiveCore.ILiveCoreVideoFrameAvailableListener {
    @Override // X.C0P1S, X.C0P1W
    public final void init() {
        C0P1U.LIZ(this);
    }

    @Override // X.C0P1S, X.C0P1W
    public final void release() {
        C0P1U.LIZLLL(this);
    }

    @Override // X.C0P1S, X.C0P1W
    public final void start() {
        C0P1U.LJFF(this);
        C0P1E c0p1eLJIJJLI = this.a.LJIJJLI();
        if (c0p1eLJIJJLI != null) {
            c0p1eLJIJJLI.LJ(this);
        }
    }

    @Override // X.C0P1S, X.C0P1W
    public final void stop() {
        C0P1U.LJI(this);
        C0P1E c0p1eLJIJJLI = this.a.LJIJJLI();
        if (c0p1eLJIJJLI != null) {
            c0p1eLJIJJLI.LIZIZ(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C642260P0z(final InterfaceC642470P1u linkService) {
        new C0P1S(linkService) { // from class: X.0P10
            public final String f;

            @Override // X.C0P1W
            public final String getName() {
                return this.f;
            }

            @Override // X.C0P1S, X.C0P1W
            public final void pause() {
                C0P1U.LIZIZ(this);
            }

            @Override // X.C0P1S, X.C0P1W
            public final void resume() {
                C0P1U.LJ(this);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(linkService);
                Intrinsics.checkNotNullParameter(linkService, "linkService");
                this.f = "VideoPublishCaptureNode";
            }

            @Override // X.C0P1S, X.C0P1W
            public final void LIZJ(C0P0K frame) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                C0P1U.LIZJ(this, frame);
            }
        };
        Intrinsics.checkNotNullParameter(linkService, "linkService");
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore.ILiveCoreVideoFrameAvailableListener
    public final void onI420FrameAvailable(ByteBuffer byteBuffer, int i, int i2, long j, Object... extraDatas) {
        Intrinsics.checkNotNullParameter(extraDatas, "extraDatas");
        if (byteBuffer != null) {
            VideoDataType videoDataType = VideoDataType.I420;
            C0P0H c0p0h = new C0P0H(byteBuffer);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("extra_datas", Arrays.copyOf(extraDatas, extraDatas.length));
            C0P1U.LIZJ(this, new C0P0K(false, videoDataType, c0p0h, i, i2, j, linkedHashMap));
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.ITextureFrameAvailableListener
    public final void onTextureFrameAvailable(EGLContext eGLContext, int i, boolean z, int i2, int i3, long j, float[] fArr, Object... extraDatas) {
        Intrinsics.checkNotNullParameter(extraDatas, "extraDatas");
        VideoDataType videoDataType = VideoDataType.Texture;
        C629640Og3 c629640Og3 = new C629640Og3(eGLContext, GLThreadManager.getEGLContext(), i, z, fArr);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("extra_datas", Arrays.copyOf(extraDatas, extraDatas.length));
        C0P1U.LIZJ(this, new C0P0K(false, videoDataType, c629640Og3, i2, i3, j, linkedHashMap));
    }
}
