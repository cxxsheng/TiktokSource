package X;

import com.ss.android.ugc.aweme.shortvideo.xbiz.XBizEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LCF, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LCF extends XBizEvent {
    public final String LIZJ;
    public final String LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0LCF(String str, String shootWay, String rawSchema) {
        super(str);
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(rawSchema, "rawSchema");
        this.LIZJ = shootWay;
        this.LIZLLL = rawSchema;
    }
}
