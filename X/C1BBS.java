package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BBS, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BBS {
    public static final void LIZIZ(EventMapBuilder eventMapBuilder, final InterfaceC2205021BBp ctx) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        eventMapBuilder.appendParam(ctx.LIZ().LIZ.LIZIZ(new C1BBY() { // from class: X.1BBW
            @Override // X.C1BBY
            public final C20294814Ml LIZ() {
                return ctx.LIZ();
            }

            @Override // X.C1BBY
            public final C1BCP LIZJ() {
                return ctx.LIZJ();
            }

            @Override // X.C1BBY
            public final String getEventType() {
                return ctx.getEventType();
            }
        }));
    }

    public static final void LIZ(EventMapBuilder eventMapBuilder, InterfaceC2205021BBp ctx) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        eventMapBuilder.appendParam("enter_from", ctx.getEventType());
        eventMapBuilder.appendParam("process_id", ctx.LIZJ().LIZJ);
        eventMapBuilder.appendParam("enter_method", ctx.LIZJ().LIZIZ);
        String str = ctx.LIZJ().LIZ;
        if (str != null && str.length() > 0) {
            eventMapBuilder.appendParam("previous_page", str);
        }
    }
}
