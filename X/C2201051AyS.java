package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.c2card.live.LiveCardUtilsForJingXuan;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AyS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201051AyS implements Function2<Aweme, String, Unit> {
    public final C0ME3 a;

    public C2201051AyS(C0ME3 pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        this.a = pageContext;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(Aweme aweme, String eventType) {
        Aweme aweme2 = aweme;
        Intrinsics.checkNotNullParameter(aweme2, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        String aid = aweme2.getAid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatch, dislike delete action, isDeleted = true, aid = ");
        sb.append(aid);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        if (aid != null) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS877S0100000_46(this, 906));
            C1688510tvq.LIZJ(aweme2, true);
            aweme2.setHasDislike(true);
            aweme2.update(aweme2);
            int iIndexOf = this.a.getDataContext().indexOf(aweme2);
            if (iIndexOf >= 0) {
                if (LiveCardUtilsForJingXuan.LIZIZ(aweme2)) {
                    this.a.getDataContext().remove(iIndexOf);
                    C1B63 c1b63 = this.a.getViewContext().LIZ;
                    if (c1b63 != null) {
                        c1b63.LJ();
                        return null;
                    }
                    return null;
                }
                C1B63 c1b632 = this.a.getViewContext().LIZ;
                if (c1b632 == null) {
                    return null;
                }
                c1b632.notifyItemChanged(iIndexOf);
                return null;
            }
            return null;
        }
        return null;
    }
}
