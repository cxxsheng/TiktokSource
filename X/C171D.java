package X;

import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.171D, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C171D {
    public C0ZN8 LIZ;
    public C21042017Fv LIZIZ;
    public String LIZJ;

    public final long LIZ() {
        String channelId;
        Long longOrNull;
        C21042017Fv c21042017Fv = this.LIZIZ;
        if (c21042017Fv == null || (channelId = c21042017Fv.getChannelId()) == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(channelId)) == null) {
            return 0L;
        }
        return longOrNull.longValue();
    }
}
