package X;

import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.ImAdvancedNoticeStatusResponse;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.1Cub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249621Cub {
    public ImAdvancedNoticeStatusResponse LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;

    public final boolean LIZ() {
        Long longOrNull;
        String str = this.LIZLLL;
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null && longOrNull.longValue() > 0) {
            return true;
        }
        return false;
    }
}
