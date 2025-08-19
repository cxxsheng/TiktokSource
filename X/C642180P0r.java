package X;

import com.bytedance.live.livelink.kmp.api.base.video.VideoDataType;
import com.bytedance.live.livelink.kmp.api.core.video.VideoPipelineType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bytertc.engine.data.VideoBufferType;
import com.ss.bytertc.engine.data.VideoPixelFormat;
import com.ss.bytertc.engine.video.IVideoFrame;
import com.ss.bytertc.engine.video.IVideoSink;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P0r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642180P0r implements IVideoSink {
    public final InterfaceC642470P1u a;
    public final String b;
    public boolean c;
    public boolean d;
    public int e;
    public int f;
    public final C640430OxS g;
    public final InterfaceC642720P2t h;

    @Override // com.ss.bytertc.engine.video.IVideoSink
    public final int getRenderElapse() {
        return 0;
    }

    public final void LIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interactId=");
        sb.append(this.b);
        sb.append(" setRenderAble ");
        sb.append(z);
        C0P9S.LIZJ("Video_RtcVideoSubscribeSinkWrapper", StringBuilderCache.release(sb));
        this.d = z;
    }

    @Override // com.ss.bytertc.engine.video.IVideoSink
    public final void onFrame(final IVideoFrame frame) {
        C0P1Y c0p1yLJIJJ;
        C0P1W c0p1wLJ;
        VideoDataType videoDataType;
        InterfaceC629630Og2 c629640Og3;
        Intrinsics.checkNotNullParameter(frame, "frame");
        if (this.e != frame.width()) {
            this.e = frame.width();
        }
        if (this.f != frame.height()) {
            this.f = frame.height();
        }
        if (!this.c && this.d && frame.width() > 0 && frame.height() > 0 && (c0p1yLJIJJ = this.a.LJIJJ()) != null && (c0p1wLJ = c0p1yLJIJJ.LJ(VideoPipelineType.VIDEO_RTC_SUBSCRIBE_PIPELINE, "VideoSubscribeReceiverNode")) != null) {
            if (frame.bufferType() == VideoBufferType.GL_TEXTURE) {
                videoDataType = VideoDataType.Texture;
            } else if (frame.pixelFormat() == VideoPixelFormat.I420) {
                videoDataType = VideoDataType.I420;
            } else if (frame.pixelFormat() == VideoPixelFormat.NV12) {
                videoDataType = VideoDataType.Nv12;
            } else {
                videoDataType = VideoDataType.Texture;
            }
            if (frame.pixelFormat() == VideoPixelFormat.I420) {
                c629640Og3 = new C0P0H(this.g.LIZ(frame));
            } else if (frame.pixelFormat() == VideoPixelFormat.NV12) {
                this.g.getClass();
                int iWidth = frame.width();
                int iHeight = frame.height();
                int i = iWidth * iHeight;
                int i2 = (((iWidth + 1) / 2) * ((iHeight + 1) / 2) * 2) + i;
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i2);
                Intrinsics.checkNotNullExpressionValue(byteBufferAllocateDirect, "allocateDirect(bufferSize)");
                ByteBuffer byteBufferPlaneData = frame.planeData(0);
                Intrinsics.checkNotNullExpressionValue(byteBufferPlaneData, "videoFrame.planeData(0)");
                ByteBuffer byteBufferPlaneData2 = frame.planeData(1);
                Intrinsics.checkNotNullExpressionValue(byteBufferPlaneData2, "videoFrame.planeData(1)");
                int iPlaneStride = frame.planeStride(0);
                int iPlaneStride2 = frame.planeStride(1);
                int i3 = i / 4;
                byteBufferPlaneData.rewind();
                byte[] bArr = new byte[i2];
                for (int i4 = 0; i4 < iHeight; i4++) {
                    for (int i5 = 0; i5 < iWidth; i5++) {
                        bArr[(i4 * iWidth) + i5] = byteBufferPlaneData.get((i4 * iPlaneStride) + i5);
                    }
                }
                byteBufferPlaneData2.rewind();
                for (int i6 = 0; i6 < i3; i6++) {
                    int i7 = iWidth / 2;
                    int i8 = ((i6 / i7) * iPlaneStride2) + ((i6 % i7) * 2);
                    bArr[i + i6] = byteBufferPlaneData2.get(i8);
                    bArr[i + i3 + i6] = byteBufferPlaneData2.get(i8 + 1);
                }
                byteBufferAllocateDirect.put(bArr);
                byteBufferAllocateDirect.position(0);
                c629640Og3 = new C0P0H(byteBufferAllocateDirect);
            } else {
                boolean z = true;
                frame.addRef();
                int iTextureId = frame.textureId();
                if (frame.pixelFormat() != VideoPixelFormat.TEXTURE_OES) {
                    z = false;
                }
                c629640Og3 = new C629640Og3(null, null, iTextureId, z, frame.textureMatrix());
            }
            int iWidth2 = frame.width();
            int iHeight2 = frame.height();
            long jTimestampUs = 1000 * frame.timestampUs();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("interact_id", this.b);
            if (frame.bufferType() == VideoBufferType.GL_TEXTURE) {
                linkedHashMap.put("release_task", new Runnable() { // from class: X.0P0s
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        frame.releaseRef();
                    }
                });
            }
            c0p1wLJ.LIZJ(new C0P0K(false, videoDataType, c629640Og3, iWidth2, iHeight2, jTimestampUs, linkedHashMap));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C642180P0r(X.InterfaceC642470P1u r6, com.ss.bytertc.engine.UserInfo r7) {
        /*
            r5 = this;
            java.lang.String r0 = "linkService"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "userInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5.<init>()
            r5.a = r6
            r4 = 1
            r5.d = r4
            java.lang.String r1 = r7.uid
            java.lang.String r0 = "userInfo.uid"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r5.b = r1
            X.0P1Y r0 = r6.LJIJJ()
            r2 = 0
            if (r0 == 0) goto L59
            X.0P1O r0 = r0.LJFF()
            if (r0 == 0) goto L59
            X.0P0e r1 = r0.LIZLLL(r1)
        L2c:
            boolean r0 = r1 instanceof X.InterfaceC642720P2t
            if (r0 != 0) goto L31
            r1 = r2
        L31:
            r5.h = r1
            X.0OxS r3 = new X.0OxS
            X.0P1M r2 = r6.LIZ()
            if (r2 == 0) goto L57
            X.0P32 r1 = r2.LIZ
            java.lang.String r0 = "enableVideoFrameMemOpt"
            java.lang.Object r1 = X.C0P1F.LIZ(r2, r1, r0)
            boolean r0 = r1 instanceof java.lang.Boolean
            if (r0 == 0) goto L57
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L57
            boolean r0 = r1.booleanValue()
            if (r0 != r4) goto L57
        L51:
            r3.<init>(r4)
            r5.g = r3
            return
        L57:
            r4 = 0
            goto L51
        L59:
            r1 = r2
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C642180P0r.<init>(X.0P1u, com.ss.bytertc.engine.UserInfo):void");
    }
}
