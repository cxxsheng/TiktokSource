package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i0i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1230250i0i {
    public static final void LIZ(EventMapBuilder eventMapBuilder, C2CardContext ctx) {
        String aid;
        String authorUid;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        eventMapBuilder.appendParam("enter_from", ctx.c.getArguments().LJ.getValue());
        Aweme aweme = ctx.l;
        Integer numValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilder.appendParam("group_id", aid);
        Aweme aweme2 = ctx.l;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilder.appendParam("author_id", authorUid);
        Aweme aweme3 = ctx.l;
        if (aweme3 != null) {
            numValueOf = Integer.valueOf(aweme3.getAwemeType());
        }
        eventMapBuilder.appendParam("aweme_type", numValueOf);
        eventMapBuilder.appendParam("client_rank", String.valueOf(ctx.LIZ() + 1));
    }
}
