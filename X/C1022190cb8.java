package X;

import com.ss.android.ugc.aweme.share.command.UrlStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cb8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022190cb8 extends AbstractC1022410cbU {
    public final UrlStruct LJJ;
    public final String LJJI;
    public final Integer LJJIFFI;
    public final String LJJII;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1022190cb8(String tabId, int i, UrlStruct urlStruct, String str, Integer num, String content) {
        super(tabId, i, null, null, 2097144);
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(content, "content");
        this.LJJ = urlStruct;
        this.LJJI = str;
        this.LJJIFFI = num;
        this.LJJII = content;
    }

    public /* synthetic */ C1022190cb8(String str, int i, UrlStruct urlStruct, String str2, Integer num, String str3, int i2) {
        this(str, i, (i2 & 4) != 0 ? null : urlStruct, (i2 & 8) != 0 ? null : str2, (i2 & 16) == 0 ? num : null, str3);
    }
}
