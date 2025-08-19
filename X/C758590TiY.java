package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TiY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758590TiY extends AbstractC758520TiR {
    public final Bitmap LIZIZ;
    public final InfiniPackData LIZJ;
    public final C0SG4 LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C758590TiY(Bitmap previewBitMap, InfiniPackData pack, C0SG4 c0sg4) {
        super("PACK_URL_SAVE");
        Intrinsics.checkNotNullParameter(previewBitMap, "previewBitMap");
        Intrinsics.checkNotNullParameter(pack, "pack");
        this.LIZIZ = previewBitMap;
        this.LIZJ = pack;
        this.LIZLLL = c0sg4;
    }
}
