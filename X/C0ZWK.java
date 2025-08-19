package X;

import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ZWK, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZWK {
    public final ILivePlayerClient LIZ;
    public final LiveRequest LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;

    public C0ZWK(ILivePlayerClient player, LiveRequest request) {
        long jLongValue;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(request, "request");
        this.LIZ = player;
        this.LIZIZ = request;
        this.LIZJ = player.context().LIZIZ.LIZ();
        this.LIZLLL = player.context().LIZJ.LIZ();
        Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(player.identifier());
        if (longOrNull2 != null) {
            jLongValue = longOrNull2.longValue();
        } else {
            String str = (String) CollectionsKt___CollectionsKt.getOrNull(StringsKt__StringsKt.split$default((CharSequence) player.identifier(), new String[]{"@T"}, false, 0, 6, (Object) null), 0);
            if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
        }
        this.LJ = jLongValue;
    }
}
