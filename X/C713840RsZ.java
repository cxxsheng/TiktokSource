package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.editor.nlepro.operate.sticker.BaseStickerParams;

/* renamed from: X.0RsZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C713840RsZ extends BaseStickerParams {
    public String LJIIJJI;
    public float LJIIL;
    public float LJIILIIL;
    public String LJIILJJIL;

    public C713840RsZ() {
        this(0);
    }

    @Override // com.ss.android.ugc.asve.editor.nlepro.operate.sticker.BaseStickerParams
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageStickerParams(path=");
        sb.append(this.LJIIJJI);
        sb.append(", width=");
        sb.append(this.LJIIL);
        sb.append(", height=");
        sb.append(this.LJIILIIL);
        sb.append(')');
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    public C713840RsZ(int i) {
        super(BaseStickerParams.Type.IMAGE);
        this.LJIIJJI = null;
        this.LJIIL = 0.0f;
        this.LJIILIIL = 0.0f;
    }
}
