package X;

import com.ss.android.ugc.aweme.share.command.UrlStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cbA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022210cbA extends AbstractC1022410cbU {
    public final UrlStruct LJJ;
    public final String LJJI;
    public final Integer LJJIFFI;
    public final String LJJII;

    public /* synthetic */ C1022210cbA(String str, int i, UrlStruct urlStruct, String str2, int i2) {
        this(str, (i2 & 2) != 0 ? 5 : i, (i2 & 4) != 0 ? null : urlStruct, null, null, str2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1022210cbA(String tabId, int i, UrlStruct urlStruct, String str, Integer num, String content) {
        super(tabId, i, null, null, 2097144);
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(content, "content");
        this.LJJ = urlStruct;
        this.LJJI = str;
        this.LJJIFFI = num;
        this.LJJII = content;
    }
}
