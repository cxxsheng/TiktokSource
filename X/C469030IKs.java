package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.TTVideoEngineImpl;
import com.ss.ttvideoengine.source.strategy.CodecStrategy;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* renamed from: X.0IKs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C469030IKs implements InterfaceC470350IPu {
    public final TTVideoEngineImpl LIZ;

    @Override // X.InterfaceC470350IPu
    public final void type() {
    }

    @Override // X.InterfaceC470350IPu
    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AbstractC468780IJt.LJFF(this.LIZ));
        sb.append("_");
        sb.append("CodecStrategy");
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC470350IPu
    public final void LIZ() throws Throwable {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLIZIZ = LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVideoModel vid = ");
            sb.append((String) null);
            sb.append(", videoModel = ");
            sb.append((Object) null);
            sb.append(", resolution = ");
            sb.append((Object) null);
            TTVideoEngineLog.d(strLIZIZ, StringBuilderCache.release(sb));
        }
        this.LIZ.getClass();
        this.LIZ.configResolution(null);
    }

    public C469030IKs(TTVideoEngineImpl tTVideoEngineImpl) {
        this.LIZ = tTVideoEngineImpl;
    }

    public final void LIZLLL(CodecStrategy.Dimension dimension) {
        if (dimension == null) {
            return;
        }
        this.LIZ.setStringOption(1000, dimension.encodeType);
        if (dimension.decoder == 1) {
            this.LIZ.setIntOption(7, 1);
            if (TextUtils.equals(dimension.encodeType, "bytevc1")) {
                this.LIZ.setAsyncInit(true, 1);
                return;
            } else {
                if (!TextUtils.equals(dimension.encodeType, "h264")) {
                    return;
                }
                this.LIZ.setAsyncInit(true, 0);
                return;
            }
        }
        this.LIZ.setIntOption(7, 0);
    }

    @Override // X.InterfaceC470350IPu
    public final void LIZJ(String str, CodecStrategy.Dimension dimension) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLIZIZ = LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVideoID vid = ");
            sb.append(str);
            sb.append(", playAuthToken = ");
            sb.append((String) null);
            sb.append(", dimension = ");
            sb.append(dimension);
            TTVideoEngineLog.d(strLIZIZ, StringBuilderCache.release(sb));
        }
        this.LIZ.setVideoID(str);
        this.LIZ.setPlayAuthToken(null);
        if (dimension != null) {
            LIZLLL(dimension);
            this.LIZ.setIntOption(670, 0);
        }
    }
}
