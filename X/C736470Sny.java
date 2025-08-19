package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.gamora.editor.v2.sticker.service.StickerContainerType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736470Sny {
    public final String LIZ;
    public final StickerContainerType LIZIZ;
    public final C736460Snx LIZJ;
    public final C736460Snx LIZLLL;
    public final PreviewRenderInfo LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C736470Sny)) {
            return false;
        }
        C736470Sny c736470Sny = (C736470Sny) obj;
        return Intrinsics.areEqual(this.LIZ, c736470Sny.LIZ) && this.LIZIZ == c736470Sny.LIZIZ && Intrinsics.areEqual(this.LIZJ, c736470Sny.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c736470Sny.LIZLLL) && Intrinsics.areEqual(this.LJ, c736470Sny.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        PreviewRenderInfo previewRenderInfo = this.LJ;
        return iHashCode + (previewRenderInfo == null ? 0 : previewRenderInfo.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerConfig(from=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", dealerSize=");
        sb.append(this.LIZJ);
        sb.append(", surfaceSize=");
        sb.append(this.LIZLLL);
        sb.append(", canvasSize=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C736470Sny(StickerContainerType type, C736460Snx dealerSize, C736460Snx surfaceSize, PreviewRenderInfo previewRenderInfo) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(dealerSize, "dealerSize");
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        this.LIZ = "init";
        this.LIZIZ = type;
        this.LIZJ = dealerSize;
        this.LIZLLL = surfaceSize;
        this.LJ = previewRenderInfo;
    }
}
