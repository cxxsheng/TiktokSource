package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.editor.nlepro.operate.sticker.BaseStickerParams;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RsX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C713820RsX extends BaseStickerParams {
    public String LJIIJJI;
    public final String[] LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public Integer LJIILL;
    public String LJIILLIIL;
    public Integer LJIIZILJ;
    public String LJIJ;
    public boolean LJIJI;
    public long LJIJJ;
    public long LJIJJLI;

    public C713820RsX() {
        this((String[]) null, 3);
    }

    @Override // com.ss.android.ugc.asve.editor.nlepro.operate.sticker.BaseStickerParams
    public final String toString() {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LyricStickerParams(path=");
        sb.append(this.LJIIJJI);
        sb.append(", params=");
        String[] strArr = this.LJIIL;
        if (strArr != null) {
            string = Arrays.toString(strArr);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(", srt=");
        sb.append(this.LJIILJJIL);
        sb.append(", audioStartTime=");
        sb.append(this.LJIILL);
        sb.append(", fontPath=");
        sb.append(this.LJIILLIIL);
        sb.append(", color=");
        sb.append(this.LJIIZILJ);
        sb.append(", audioSlotId=");
        sb.append(this.LJIJ);
        sb.append(", isCycle=");
        sb.append(this.LJIJI);
        sb.append(", trimIn=");
        sb.append(this.LJIJJ);
        sb.append(", trimOut=");
        sb.append(this.LJIJJLI);
        sb.append(')');
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C713820RsX(String[] strArr, int i) {
        this((String) null, (i & 2) != 0 ? null : strArr);
    }

    public C713820RsX(String str, String[] strArr) {
        super(BaseStickerParams.Type.LYRIC);
        this.LJIIJJI = str;
        this.LJIIL = strArr;
        this.LJIJI = true;
        this.LJIJJLI = -2L;
    }
}
