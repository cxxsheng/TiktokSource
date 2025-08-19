package X;

import android.view.View;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggAction;
import com.ss.android.ugc.aweme.feed.widget.DiggAnimationView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import com.ss.android.ugc.aweme.metrics.LikeVideoEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.14Bg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20265714Bg extends C20265814Bh {
    public final EntranceParam d;

    @Override // X.C20265814Bh
    public final InterfaceC20267514By T() {
        return new InterfaceC20267514By() { // from class: X.14A4
            @Override // X.InterfaceC20267514By
            public final void LIZIZ(DiggAction action) {
                Intrinsics.checkNotNullParameter(action, "action");
            }

            @Override // X.InterfaceC20267514By
            public final void LJII(DiggAction action) {
                Intrinsics.checkNotNullParameter(action, "action");
            }

            @Override // X.InterfaceC20267514By
            public final void LIZLLL(Aweme aweme, DiggAction diggAction) {
                C14A5.LJI(aweme, diggAction);
            }

            @Override // X.InterfaceC20267514By
            public final void LJFF(Aweme aweme, DiggAction diggAction) {
                C14A5.LJFF(aweme, diggAction);
            }

            @Override // X.InterfaceC20267514By
            public final void LJIIIIZZ(Aweme aweme, DiggAction diggAction) {
                C14A5.LIZIZ(aweme, diggAction);
            }

            @Override // X.InterfaceC20267514By
            public final void LIZ(Aweme aweme, DiggAction diggAction, Throwable th) {
                C14A5.LJ(aweme, diggAction);
            }

            @Override // X.InterfaceC20267514By
            public final void LJ(Aweme aweme, DiggAction diggAction, Throwable th) {
                C14A5.LIZ(aweme, diggAction);
            }

            @Override // X.InterfaceC20267514By
            public final void LIZJ(Aweme aweme, DiggAction diggAction, EventJsonBuilder eventJsonBuilder, String str, String str2) {
                C14A5.LIZLLL(aweme, diggAction, eventJsonBuilder, str, str2);
            }

            @Override // X.InterfaceC20267514By
            public final void LJI(Aweme aweme, DiggAction action, LikeVideoEvent event, String enterFrom, String enterMethod) {
                int iLIZ;
                String str;
                String str2;
                String str3;
                C20140813kZ c20140813kZ;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                C14A5.LIZJ(aweme, action, event, enterFrom, enterMethod);
                C20265714Bg c20265714Bg = this.LIZ;
                Object obj = c20265714Bg.c;
                if ((obj instanceof C20140813kZ) && (c20140813kZ = (C20140813kZ) obj) != null) {
                    iLIZ = c20140813kZ.LIZ();
                } else {
                    iLIZ = 0;
                }
                event.LIZLLL("is_recommend", String.valueOf(iLIZ));
                EntranceParam entranceParam = c20265714Bg.d;
                String str4 = "";
                if (entranceParam == null || (str = entranceParam.f10979m) == null) {
                    str = "";
                }
                event.LIZLLL("model_name", str);
                event.LIZLLL("is_background_mode", C404380Fmb.LJFF(AppMonitor.INSTANCE.isAppBackground()));
                event.appendExtraParams(C8357038e.LIZ(c20265714Bg.d));
                event.appendExtraParams(C01IR.LIZ(C13MB.LIZ(AppContextManager.INSTANCE.getApplicationContext())));
                EntranceParam entranceParam2 = c20265714Bg.d;
                if (entranceParam2 == null || (str2 = entranceParam2.a) == null) {
                    str2 = "";
                }
                event.LJJL = str2;
                if (entranceParam2 != null && (str3 = entranceParam2.b) != null) {
                    str4 = str3;
                }
                event.LIZLLL("previous_method", str4);
            }
        };
    }

    public C20265714Bg(EntranceParam entranceParam) {
        this.d = entranceParam;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDiggCountUpdateEvent(C1348350l5C event) {
        String aid;
        DiggAnimationView diggAnimationView;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1666690tMe interfaceC1666690tMe = this.c;
        if (interfaceC1666690tMe != null && (aweme = interfaceC1666690tMe.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid, event.LIZ)) {
            return;
        }
        C1062680deR value = U().al1().getValue();
        if (value != null && value.LIZIZ) {
            return;
        }
        U().Yk1(getQContext().activity(), "click_double_like", null);
        View view = getQuery().find(R.id.f55).view();
        if ((view instanceof DiggAnimationView) && (diggAnimationView = (DiggAnimationView) view) != null) {
            diggAnimationView.LJ(diggAnimationView, false);
        }
    }

    @Override // X.C20265814Bh
    public final void W(QModel model, InterfaceC1666690tMe diggParams) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(diggParams, "diggParams");
        super.W(model, diggParams);
        EventBusWrapper.register(this);
    }

    @Override // X.C20265814Bh
    public final void X(QModel model, InterfaceC1666690tMe diggParams) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(diggParams, "diggParams");
        super.X(model, diggParams);
        EventBusWrapper.unregister(this);
    }
}
