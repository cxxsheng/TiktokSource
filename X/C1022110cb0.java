package X;

import com.ss.android.ugc.aweme.share.command.UrlStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cb0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022110cb0 extends AbstractC1022410cbU {
    public final UrlStruct LJJ;
    public final String LJJI;
    public final Integer LJJIFFI;
    public final String LJJII;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1022110cb0(String tabId, int i, UrlStruct urlStruct, String str, Integer num, String content) {
        super(tabId, i, null, null, 2097144);
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(content, "content");
        this.LJJ = urlStruct;
        this.LJJI = str;
        this.LJJIFFI = num;
        this.LJJII = content;
    }

    public /* synthetic */ C1022110cb0(String str, int i, UrlStruct urlStruct, Integer num, String str2, int i2) {
        this(str, i, (i2 & 4) != 0 ? null : urlStruct, (String) null, (i2 & 16) != 0 ? null : num, str2);
    }
}
