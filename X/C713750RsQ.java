package X;

import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0RsQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C713750RsQ {
    public String LIZIZ;
    public String LIZJ;
    public NLETrackSlot LIZLLL;
    public long LJI;
    public long LJII;
    public int LJIIIIZZ;
    public final BaseStickerParams.Type LIZ = BaseStickerParams.Type.NATIVE_COMPILE;
    public float LJ = 1.0f;
    public float LJFF = 1.0f;
    public Map<String, String> LJIIIZ = MapsKt__MapsKt.emptyMap();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStickerCompileParams(path=");
        sb.append(this.LIZIZ);
        sb.append(')');
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }
}
