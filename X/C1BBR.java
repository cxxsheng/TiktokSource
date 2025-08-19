package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.api.IC2CardService;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.CardConfig;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.mob.MobComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.1BBR, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BBR {
    public static final C1BBY LJI(final C0ME3 c0me3) {
        Intrinsics.checkNotNullParameter(c0me3, "<this>");
        MobComponent mobComponent = (MobComponent) c0me3.aU0(Reflection.getOrCreateKotlinClass(MobComponent.class));
        if (mobComponent == null) {
            return new C1BBY() { // from class: X.1BBV
                @Override // X.C1BBY
                public final String getEventType() {
                    return C569080MDn.LIZ(c0me3);
                }

                @Override // X.C1BBY
                public final C20294814Ml LIZ() {
                    return new C20294814Ml(c0me3.getArguments().LIZJ);
                }

                @Override // X.C1BBY
                public final C1BCP LIZJ() {
                    return new C1BCP((String) null, (String) null, (String) null, 15);
                }
            };
        }
        return mobComponent;
    }

    public static final C1BBY LJII(C1B8J c1b8j) {
        Intrinsics.checkNotNullParameter(c1b8j, "<this>");
        return (C1BBY) c1b8j.LJIILIIL().N20(Reflection.getOrCreateKotlinClass(MobComponent.class));
    }

    public static final C1BBI LJ(AbstractC2204171B8i abstractC2204171B8i) {
        Intrinsics.checkNotNullParameter(abstractC2204171B8i, "<this>");
        Aweme aweme = abstractC2204171B8i.getAweme();
        CardConfig cardConfigLJ = abstractC2204171B8i.getCardContext().LJ();
        String str = abstractC2204171B8i.getCardContext().j;
        long jLongValue = abstractC2204171B8i.getCardContext().i.invoke().longValue();
        int iLIZ = abstractC2204171B8i.getCardContext().LIZ();
        int iLJI = abstractC2204171B8i.getCardContext().LJI();
        C1BBY c1bbyLJI = LJI(abstractC2204171B8i.getPageContext());
        IC2CardService.LIZ.getClass();
        return new C1BBI(aweme, cardConfigLJ, str, jLongValue, iLIZ, iLJI, c1bbyLJI, IC2CardService.Companion.LIZ().LIZLLL(abstractC2204171B8i.getCardContext(), abstractC2204171B8i.getPageContext()));
    }

    public static final C1BBI LJFF(C2Card c2Card) {
        Intrinsics.checkNotNullParameter(c2Card, "<this>");
        Aweme aweme = c2Card.b;
        CardConfig cardConfigLJ = c2Card.LJIJ().LJ();
        String str = c2Card.LJIJ().j;
        long jLongValue = c2Card.LJIJ().i.invoke().longValue();
        int iLIZ = c2Card.LJIJ().LIZ();
        int iLJI = c2Card.LJIJ().LJI();
        C1BBY c1bbyLJI = LJI(c2Card.LJIL());
        IC2CardService.LIZ.getClass();
        return new C1BBI(aweme, cardConfigLJ, str, jLongValue, iLIZ, iLJI, c1bbyLJI, IC2CardService.Companion.LIZ().LIZLLL(c2Card.LJIJ(), c2Card.LJIL()));
    }

    public static final void LIZJ(EventMapBuilder eventMapBuilder, C1BBI cardMobInfo) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(cardMobInfo, "cardMobInfo");
        LIZLLL(eventMapBuilder, cardMobInfo.LJI);
        eventMapBuilder.appendParam(cardMobInfo.LJI.LIZ().LIZ.LIZ(cardMobInfo));
    }

    public static final void LIZLLL(EventMapBuilder eventMapBuilder, C1BBY pageMobInfo) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(pageMobInfo, "pageMobInfo");
        eventMapBuilder.appendParam(pageMobInfo.LIZ().LIZ.LIZIZ(pageMobInfo));
    }

    public static final void LIZIZ(EventMapBuilder eventMapBuilder, C1BBY pageMobInfo) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(pageMobInfo, "pageMobInfo");
        eventMapBuilder.appendParam("enter_from", pageMobInfo.getEventType());
        eventMapBuilder.appendParam("process_id", pageMobInfo.LIZJ().LIZJ);
        eventMapBuilder.appendParam("enter_method", pageMobInfo.LIZJ().LIZIZ);
        String str = pageMobInfo.LIZJ().LIZ;
        if (str != null && str.length() > 0) {
            eventMapBuilder.appendParam("previous_page", str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r6, X.C1BBI r7) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1BBR.LIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder, X.1BBI):void");
    }
}
