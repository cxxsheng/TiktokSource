package X;

import android.text.TextUtils;
import com.ss.texturerender.VideoSurface;
import com.ss.ttm.player.FrameMetadataListener;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0IK7, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0IK7 implements FrameMetadataListener {
    public final WeakReference<C468760IJr> LIZ;

    @Override // com.ss.ttm.player.FrameMetadataListener
    public final /* synthetic */ void didReceivePacket(int i, long j, long j2, Map map) {
        FrameMetadataListener.CC.$default$didReceivePacket(this, i, j, j2, map);
    }

    @Override // com.ss.ttm.player.FrameMetadataListener
    public final void frameDTSNotify(int i, long j, long j2) {
    }

    @Override // com.ss.ttm.player.FrameMetadataListener
    public final /* synthetic */ void onAbrDecisionInfo(long j, String str) {
        FrameMetadataListener.CC.$default$onAbrDecisionInfo(this, j, str);
    }

    @Override // com.ss.ttm.player.FrameMetadataListener
    public final void receiveBinarySei(ByteBuffer byteBuffer) {
    }

    @Override // com.ss.ttm.player.FrameMetadataListener
    public final void updateFrameTerminatedDTS(int i, long j, long j2) {
    }

    @Override // com.ss.ttm.player.FrameMetadataListener
    public final /* synthetic */ void willRenderFrame(int i, long j, long j2, String str) {
        FrameMetadataListener.CC.$default$willRenderFrame(this, i, j, j2, str);
    }

    public C0IK7(C468760IJr c468760IJr) {
        this.LIZ = new WeakReference<>(c468760IJr);
    }

    @Override // com.ss.ttm.player.FrameMetadataListener
    public final void onFrameAboutToBeRendered(int i, long j, long j2, Map<Integer, String> map) {
        int i2;
        VideoSurface videoSurface;
        C468760IJr c468760IJr = this.LIZ.get();
        if (c468760IJr != null && (videoSurface = c468760IJr.Y8) != null) {
            videoSurface.frameMetaCallback(j, j2, map);
        }
        if (c468760IJr.pd.LIZIZ()) {
            HashMap map2 = new HashMap();
            map2.put("type", Integer.valueOf(i));
            map2.put("pts", Long.valueOf(j));
            map2.put("wallClockTime", Long.valueOf(j2));
            map2.put("frameData", map);
            c468760IJr.pd.LJII(421, 0, 0, map2);
        } else {
            c468760IJr.h7.onFrameAboutToBeRendered(c468760IJr.bg, i, j, j2, map);
        }
        String str = map.get(69);
        if (c468760IJr.jg && !TextUtils.isEmpty(str) && (i2 = Integer.parseInt(str)) >= 0 && i2 != c468760IJr.kg) {
            c468760IJr.s7.LJJJJIZL(i2, c468760IJr.L0.LIZIZ());
            c468760IJr.kg = i2;
        }
    }
}
