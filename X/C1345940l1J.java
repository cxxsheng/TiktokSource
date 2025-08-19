package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.o.collect.core.BaseCollectPresenter;
import com.ss.android.ugc.aweme.o.collect.core.CollectAction;
import com.ss.android.ugc.aweme.o.collect.core.CollectUIModule;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS437S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l1J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1345940l1J {
    public static CollectUIModule LIZ() {
        C1345930l1I c1345930l1I = new C1345930l1I("visual_speech", R.id._4x__res_0x7f0ac879, "ai_to_text");
        AFLambdaS437S0000000_24 uiAdvance = AFLambdaS437S0000000_24.get$arr$(11);
        Intrinsics.checkNotNullParameter(uiAdvance, "uiAdvance");
        c1345930l1I.LJI = uiAdvance;
        c1345930l1I.LIZ(new C1341630kuM());
        c1345930l1I.LIZ(new BaseCollectPresenter() { // from class: X.0kyU
            public final C1344170kyS j = new InterfaceC1341570kuG() { // from class: X.0kyS
                @Override // X.InterfaceC1341570kuG
                public final void LIZJ(CollectAction action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                }

                @Override // X.InterfaceC1341570kuG
                public final void LIZLLL(CollectAction action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                }

                @Override // X.InterfaceC1341570kuG
                public final void LJ(Map<String, String> mobExtra) {
                    Intrinsics.checkNotNullParameter(mobExtra, "mobExtra");
                }

                @Override // X.InterfaceC1341570kuG
                public final void LJFF(CollectAction action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                }

                @Override // X.InterfaceC1341570kuG
                public final void LIZ(CollectAction action) {
                    C19VI c19vi;
                    MutableLiveData<Boolean> mutableLiveData;
                    Intrinsics.checkNotNullParameter(action, "action");
                    QModel qModel = this.LIZ.g;
                    Fragment fragment = null;
                    if (qModel instanceof C19VI) {
                        c19vi = (C19VI) qModel;
                    } else {
                        c19vi = null;
                    }
                    if (c19vi != null) {
                        fragment = c19vi.a;
                    }
                    C19VF c19vfLIZ = C1344180kyT.LIZ(fragment);
                    if (c19vfLIZ != null && (mutableLiveData = c19vfLIZ.f4513m) != null) {
                        mutableLiveData.setValue(Boolean.TRUE);
                    }
                }

                @Override // X.InterfaceC1341570kuG
                public final void LIZIZ(Aweme aweme, CollectAction collectAction) {
                    C1341590kuI.LIZ(aweme, collectAction);
                }

                @Override // X.InterfaceC1341570kuG
                public final void LJI(CollectAction action, Aweme aweme, InterfaceC1319840kLD params, EventMapBuilder builder) {
                    Intrinsics.checkNotNullParameter(action, "action");
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(builder, "builder");
                }
            };

            @Override // com.ss.android.ugc.aweme.o.collect.core.BaseCollectPresenter
            public final InterfaceC1341570kuG LJJIJ() {
                return this.j;
            }
        });
        return c1345930l1I.LIZIZ();
    }
}
