package X;

import com.bytedance.ies.nle.editor_jni.INLEBrushRuntime;
import com.bytedance.ies.nle.editor_jni.INLEEffectRuntime;
import com.bytedance.ies.nle.editor_jni.INLEExporter;
import com.bytedance.ies.nle.editor_jni.INLEFilterRuntime;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEMediaSettings;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.INLEStickerRuntime;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SQl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C725320SQl {
    public int LIZ;
    public final INLEMultiEditorMediaSession LIZIZ;

    public INLEBrushRuntime LIZ() {
        INLEMediaSession iNLEMediaSessionLJIIIZ = this.LIZIZ.LJIIIZ(this.LIZ);
        if (iNLEMediaSessionLJIIIZ != null) {
            return iNLEMediaSessionLJIIIZ.LJIIL();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBrushApi position ");
        sb.append(this.LIZ);
        sb.append(" null");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public INLEEffectRuntime LIZIZ() {
        INLEMediaSession iNLEMediaSessionLJIIIZ = this.LIZIZ.LJIIIZ(this.LIZ);
        if (iNLEMediaSessionLJIIIZ != null) {
            return iNLEMediaSessionLJIIIZ.LIZLLL();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getEffectApi position ");
        sb.append(this.LIZ);
        sb.append(" null");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public INLEExporter LIZJ() {
        INLEMediaSession iNLEMediaSessionLJIIIZ = this.LIZIZ.LJIIIZ(this.LIZ);
        if (iNLEMediaSessionLJIIIZ != null) {
            return iNLEMediaSessionLJIIIZ.LJIIJ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getExporterApi position ");
        sb.append(this.LIZ);
        sb.append(" null");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public INLEFilterRuntime LIZLLL() {
        INLEMediaSession iNLEMediaSessionLJIIIZ = this.LIZIZ.LJIIIZ(this.LIZ);
        if (iNLEMediaSessionLJIIIZ != null) {
            return iNLEMediaSessionLJIIIZ.LJ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFilterApi position ");
        sb.append(this.LIZ);
        sb.append(" null");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public INLEMediaRuntime LJ() {
        INLEMediaSession iNLEMediaSessionLJIIIZ = this.LIZIZ.LJIIIZ(this.LIZ);
        if (iNLEMediaSessionLJIIIZ != null) {
            return iNLEMediaSessionLJIIIZ.LJI();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMediaRuntimeApi position ");
        sb.append(this.LIZ);
        sb.append(" null");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public INLEMediaSettings LJFF() {
        INLEMediaSession iNLEMediaSessionLJIIIZ = this.LIZIZ.LJIIIZ(this.LIZ);
        if (iNLEMediaSessionLJIIIZ != null) {
            return iNLEMediaSessionLJIIIZ.LJFF();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMediaSettingApi position ");
        sb.append(this.LIZ);
        sb.append(" null");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public INLEMediaRuntime LJI() {
        INLEMediaSession iNLEMediaSessionLJIIIZ = this.LIZIZ.LJIIIZ(this.LIZ);
        if (iNLEMediaSessionLJIIIZ != null) {
            return iNLEMediaSessionLJIIIZ.LJI();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMediaRuntimeApi position ");
        sb.append(this.LIZ);
        sb.append(" null");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public INLEMediaSettings LJII() {
        INLEMediaSession iNLEMediaSessionLJIIIZ = this.LIZIZ.LJIIIZ(this.LIZ);
        if (iNLEMediaSessionLJIIIZ != null) {
            return iNLEMediaSessionLJIIIZ.LJFF();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMediaSettingApi position ");
        sb.append(this.LIZ);
        sb.append(" null");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public INLEPlayer LJIIIIZZ() {
        INLEMediaSession iNLEMediaSessionLJIIIZ = this.LIZIZ.LJIIIZ(this.LIZ);
        if (iNLEMediaSessionLJIIIZ != null) {
            return iNLEMediaSessionLJIIIZ.LJIIIIZZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPlayerApi position ");
        sb.append(this.LIZ);
        sb.append(" null");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public INLEStickerRuntime LJIIIZ() {
        INLEMediaSession iNLEMediaSessionLJIIIZ = this.LIZIZ.LJIIIZ(this.LIZ);
        if (iNLEMediaSessionLJIIIZ != null) {
            return iNLEMediaSessionLJIIIZ.LIZJ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getStickerApi position ");
        sb.append(this.LIZ);
        sb.append(" null");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public INLEPlayer LJIIJ() {
        INLEMediaSession iNLEMediaSessionLJIIIZ = this.LIZIZ.LJIIIZ(this.LIZ);
        if (iNLEMediaSessionLJIIIZ != null) {
            return iNLEMediaSessionLJIIIZ.LJIIIIZZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPlayerApi position ");
        sb.append(this.LIZ);
        sb.append(" null");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public INLEStickerRuntime LJIIJJI() {
        INLEMediaSession iNLEMediaSessionLJIIIZ = this.LIZIZ.LJIIIZ(this.LIZ);
        if (iNLEMediaSessionLJIIIZ != null) {
            return iNLEMediaSessionLJIIIZ.LIZJ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getStickerApi position ");
        sb.append(this.LIZ);
        sb.append(" null");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public C725320SQl(int i, INLEMultiEditorMediaSession session2) {
        Intrinsics.checkNotNullParameter(session2, "session2");
        this.LIZ = i;
        this.LIZIZ = session2;
    }
}
