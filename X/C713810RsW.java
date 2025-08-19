package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.editor.nlepro.operate.sticker.BaseStickerParams;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RsW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C713810RsW extends BaseStickerParams {
    public String LJIIJJI;
    public String[] LJIIL;
    public boolean LJIILIIL;
    public String LJIILJJIL;
    public boolean LJIILL;
    public String LJIILLIIL;

    public C713810RsW() {
        this(0);
    }

    @Override // com.ss.android.ugc.asve.editor.nlepro.operate.sticker.BaseStickerParams
    public final String toString() {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfoStickerParams(path=");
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
        sb.append(", buffer=");
        sb.append(this.LJIILIIL);
        sb.append(')');
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C713810RsW(BaseStickerParams.Type type) {
        super(type);
        Intrinsics.checkNotNullParameter(type, "type");
    }

    public /* synthetic */ C713810RsW(int i) {
        this(BaseStickerParams.Type.INFO);
    }
}
