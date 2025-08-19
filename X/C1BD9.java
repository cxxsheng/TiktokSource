package X;

import android.view.View;
import com.bytedance.ies.sight.SightBuilder;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hubble.feed.mob.MobExtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BD9, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BD9 extends AbstractC2204171B8i {
    public C1BGL b;
    public int a = -1;
    public final Map<Integer, Aweme> c = new LinkedHashMap();

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.a = getCardContext().LIZ();
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        SightBuilder sightBuilderLIZLLL = MobExtKt.LIZLLL(getPageContext().getFragment());
        sightBuilderLIZLLL.repeatId(new InterfaceC2206281BGl() { // from class: X.1BDR
            @Override // X.InterfaceC2206281BGl
            public final Object provide() {
                return MobExtKt.LJ(this.LIZ.getAweme(), "search_stats");
            }
        });
        C1BGL c1bglBuild = sightBuilderLIZLLL.build(itemView);
        this.b = c1bglBuild;
        if (c1bglBuild != null) {
            c1bglBuild.LIZJ(new InterfaceC2206271BGk() { // from class: X.0i0W
                @Override // X.InterfaceC2206271BGk
                public final void LIZ(int i) {
                    if (i > 66) {
                        C1BD9 c1bd9 = this.LIZ;
                        if (!Intrinsics.areEqual(((LinkedHashMap) c1bd9.c).get(Integer.valueOf(c1bd9.a)), this.LIZ.getCardContext().l) && this.LIZ.getCardContext().l != null) {
                            C1BD9 c1bd92 = this.LIZ;
                            c1bd92.c.put(Integer.valueOf(c1bd92.a), this.LIZ.getCardContext().l);
                            this.LIZ.getPageContext().M70(new C1229580hzd(this.LIZ.getCardContext().l), IDispatcher.EventType.NONE);
                        }
                    }
                }
            });
        }
        C1BGL c1bgl = this.b;
        if (c1bgl != null) {
            c1bgl.LIZLLL(new InterfaceC2206221BGf() { // from class: X.1BDF
                @Override // X.InterfaceC2206221BGf
                public final void LIZ(boolean z, AbstractC1298010jm0 reason) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    if (!z) {
                        C1BD9 c1bd9 = this.LIZ;
                        c1bd9.c.remove(Integer.valueOf(c1bd9.a));
                    }
                }
            });
        }
    }
}
