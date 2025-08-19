package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10NT, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10NT extends AbstractC1022410cbU {
    public final UrlStruct LJJ;
    public final String LJJI;
    public final Integer LJJIFFI;
    public final String LJJII;
    public final boolean LJJIII;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10NT(int i, UrlStruct urlStruct, String str, Integer num, String content) {
        super("homepage_familiar", i, Integer.valueOf(R.color.__res_0x7f060156), Integer.valueOf(R.color.ConstTextInverse), 2096952);
        Intrinsics.checkNotNullParameter(content, "content");
        this.LJJ = urlStruct;
        this.LJJI = str;
        this.LJJIFFI = num;
        this.LJJII = content;
        this.LJJIII = true;
    }
}
