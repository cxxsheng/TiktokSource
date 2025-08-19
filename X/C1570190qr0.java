package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0qr0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570190qr0 {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        CardStruct cardStructLIZIZ;
        if (aweme == null || AwemeRawAdExtensions.LIZIZ(aweme) == null || (cardStructLIZIZ = AnonymousClass1938.LIZIZ(aweme)) == null || cardStructLIZIZ.getCardType() != 17) {
            return false;
        }
        return true;
    }
}
