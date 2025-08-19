package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RsY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C713830RsY extends BaseStickerParams {
    public String a;
    public final String[] b;
    public String c;
    public String d;
    public Integer e;
    public String f;
    public Integer g;
    public String h;
    public boolean i;
    public long j;
    public long k;
    public boolean l;

    public C713830RsY() {
        this((String[]) null, 3);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams
    public final String toString() {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LyricStickerParams(path=");
        sb.append(this.a);
        sb.append(", params=");
        String[] strArr = this.b;
        if (strArr != null) {
            string = Arrays.toString(strArr);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(", srt=");
        sb.append(this.d);
        sb.append(", audioStartTime=");
        sb.append(this.e);
        sb.append(", fontPath=");
        sb.append(this.f);
        sb.append(", color=");
        sb.append(this.g);
        sb.append(", audioSlotId=");
        sb.append(this.h);
        sb.append(", isCycle=");
        sb.append(this.i);
        sb.append(", trimIn=");
        sb.append(this.j);
        sb.append(", trimOut=");
        sb.append(this.k);
        sb.append(')');
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C713830RsY(String[] strArr, int i) {
        this((String) null, (i & 2) != 0 ? null : strArr);
    }

    public C713830RsY(String str, String[] strArr) {
        super(BaseStickerParams.Type.LYRIC);
        this.a = str;
        this.b = strArr;
        this.i = true;
        this.k = -2L;
        this.l = true;
    }
}
