package com.bytedance.android.live.broadcastgame.openplatform.feature_panel.business;

import X.C1428370nAG;
import X.C1462070o2c;
import X.C1462500o3J;
import X.C1635900sYz;
import X.C2359291HGy;
import X.InterfaceC1463110o4I;
import X.InterfaceC1463480o4t;
import X.InterfaceC1951207dr;
import Y.AConsumerS117S0100000_30;
import android.text.TextUtils;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.AbsOpenFeaturePanelViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS112S1200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class OpenFeatureSearchHandler implements InterfaceC1463110o4I {
    public final /* synthetic */ C1428370nAG LIZ;
    public final AbsOpenFeaturePanelViewModel LIZIZ;
    public final InterfaceC1463480o4t LIZJ;

    @Override // X.InterfaceC1463220o4T
    public final AbsOpenFeaturePanelViewModel getViewModel() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1463110o4I
    public final LinkedList<String> LIZ() {
        return this.LIZJ.LIZ();
    }

    @Override // X.InterfaceC1463220o4T
    public final void onDestroy() {
        this.LIZJ.LIZLLL();
        this.LIZ.LIZIZ();
    }

    public OpenFeatureSearchHandler(AbsOpenFeaturePanelViewModel viewModel, InterfaceC1463480o4t model) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = new C1428370nAG();
        this.LIZIZ = viewModel;
        this.LIZJ = model;
    }

    @Override // X.InterfaceC1463110o4I
    public final void LIZLLL(String keyword, List<C1462500o3J> list) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_interactive_extension_search", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_content", keyword)), Room.class);
        this.LIZIZ.al1().LIZJ();
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            try {
                for (C1462500o3J c1462500o3J : list) {
                    String str = c1462500o3J.j;
                    if (!TextUtils.isEmpty(str) && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) keyword, false, 2, (Object) null)) {
                        arrayList.add(c1462500o3J);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.bu.ope118", "sealocfea", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("searchFeature", e.getMessage());
                this.LIZIZ.hl1(null);
            }
        }
        this.LIZIZ.hl1(arrayList);
        this.LIZJ.LIZIZ(keyword);
    }

    @Override // X.InterfaceC1463110o4I
    public final void LJ(long j, Long l, String keyword) {
        int iBW0;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        C1462070o2c.LJIIIZ(getViewModel().isInLive());
        InterfaceC1951207dr interfaceC1951207drLJI = C1635900sYz.LJI();
        if (interfaceC1951207drLJI != null) {
            iBW0 = interfaceC1951207drLJI.bW0();
        } else {
            iBW0 = 0;
        }
        Disposable disposableSubscribe = this.LIZJ.LJI(iBW0, j, l, keyword).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 686), 306), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 687), 306));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LIZ.LIZ(disposableSubscribe);
        this.LIZJ.LIZIZ(keyword);
    }

    @Override // X.InterfaceC1463110o4I
    public final void LJIIIIZZ(long j, Long l, String keyword, List<C1462500o3J> list) {
        int iBW0;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        C1462070o2c.LJIIIZ(getViewModel().isInLive());
        InterfaceC1951207dr interfaceC1951207drLJI = C1635900sYz.LJI();
        if (interfaceC1951207drLJI != null) {
            iBW0 = interfaceC1951207drLJI.bW0();
        } else {
            iBW0 = 0;
        }
        Disposable disposableSubscribe = this.LIZJ.LJIIIIZZ(iBW0, j, l, keyword).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS112S1200000_30(this, (OpenFeatureSearchHandler) list, (List<C1462500o3J>) keyword, (String) 4), 306), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 685), 306));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LIZ.LIZ(disposableSubscribe);
        this.LIZJ.LIZIZ(keyword);
    }
}
