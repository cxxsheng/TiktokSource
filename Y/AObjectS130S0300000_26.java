package Y;

import X.C1213000hYt;
import X.C1213020hYv;
import X.C1213140hZ7;
import X.C1213190hZC;
import X.C1231180i2D;
import X.C1231190i2E;
import X.C20139813kP;
import X.InterfaceC1213200hZD;
import X.InterfaceC1213230hZG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.search.smart.common.mob.SearchSmartPitayaTrace;
import com.ss.android.ugc.aweme.search.smart.rerank.CheckStatus;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class AObjectS130S0300000_26 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObjectS130S0300000_26 aObjectS130S0300000_26, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ListenAwemeFragmentVM vm = (ListenAwemeFragmentVM) aObjectS130S0300000_26.l0;
            String strLIZIZ = ((C1231190i2E) aObjectS130S0300000_26.l1).LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            int adapterPosition = ((C1231180i2D) aObjectS130S0300000_26.l2).getAdapterPosition() + 1;
            Intrinsics.checkNotNullParameter(vm, "vm");
            EventMapBuilder eventMapBuilderLJIIIZ = C20139813kP.LJIIIZ(vm, null);
            eventMapBuilderLJIIIZ.appendParam("model_name", strLIZIZ);
            eventMapBuilderLJIIIZ.appendParam("model_rank", adapterPosition);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_model_show", eventMapBuilderLJIIIZ.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "skylightItemShow", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;Ljava/lang/String;I)V", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$2(AObjectS130S0300000_26 aObjectS130S0300000_26, Object obj) {
        C1213020hYv c1213020hYvLIZLLL;
        C1213020hYv c1213020hYvLIZLLL2;
        if (obj == CheckStatus.INTERMEDIATE_ALLOW) {
            ((C1213000hYt) ((C1213190hZC) aObjectS130S0300000_26.l0).LIZ).LJIIL.LIZJ(true);
            InterfaceC1213200hZD interfaceC1213200hZD = ((C1213140hZ7) aObjectS130S0300000_26.l1).LIZ;
            if (interfaceC1213200hZD != null && (c1213020hYvLIZLLL2 = interfaceC1213200hZD.LIZLLL()) != null) {
                c1213020hYvLIZLLL2.LIZ = null;
            }
            ((C1213190hZC) aObjectS130S0300000_26.l0).LIZ((InterfaceC1213230hZG) aObjectS130S0300000_26.l2);
            return;
        }
        if (obj != CheckStatus.FORBIDDEN_BY_OTHER_BUSINESS) {
            return;
        }
        InterfaceC1213200hZD interfaceC1213200hZD2 = ((C1213140hZ7) aObjectS130S0300000_26.l1).LIZ;
        if (interfaceC1213200hZD2 != null && (c1213020hYvLIZLLL = interfaceC1213200hZD2.LIZLLL()) != null) {
            c1213020hYvLIZLLL.LIZ = null;
        }
        ((C1213000hYt) ((C1213190hZC) aObjectS130S0300000_26.l0).LIZ).LJIIL.LIZJ(false);
        InterfaceC1213230hZG interfaceC1213230hZG = (InterfaceC1213230hZG) aObjectS130S0300000_26.l2;
        if (interfaceC1213230hZG == null) {
            return;
        }
        interfaceC1213230hZG.onFailed(SearchSmartPitayaTrace.ErrorCode.FREQUENCY_INVALID.getErrorId(), "forbidden by ad", (C1213190hZC) aObjectS130S0300000_26.l0);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$0(Y.AObjectS130S0300000_26 r4, java.lang.Object r5) {
        /*
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            r2 = 0
            if (r5 == 0) goto Lad
            java.lang.Object r3 = r4.l0
            com.ss.android.ugc.aweme.discover.tabguide.ImageGuide r3 = (com.ss.android.ugc.aweme.discover.tabguide.ImageGuide) r3
            com.ss.android.ugc.aweme.discover.tabguide.ImageGuide$ImageType r0 = r3.LJII
            if (r0 != 0) goto L3f
            com.ss.android.ugc.aweme.discover.tabguide.ImageGuide$ImageType r0 = com.ss.android.ugc.aweme.discover.tabguide.ImageGuide.ImageType.NORMAL
            r3.LJII = r0
            java.lang.Object r1 = r4.l1
            com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager r1 = (com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager) r1
            X.0giY r0 = r3.LIZIZ
            java.lang.String r0 = r0.LJIIIZ()
            int r1 = r1.z80(r0)
            r0 = -1
            if (r1 == r0) goto Lad
            java.lang.Object r0 = r4.l2
            com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout r0 = (com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout) r0
            com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout$Tab r0 = r0.getTabAt(r1)
            if (r0 == 0) goto Lb7
            android.view.View r1 = r0.getCustomView()
        L30:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.widget.SearchTabWithTagView
            if (r0 == 0) goto L3f
            com.ss.android.ugc.aweme.widget.SearchTabWithTagView r1 = (com.ss.android.ugc.aweme.widget.SearchTabWithTagView) r1
            if (r1 == 0) goto L3f
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.discover.tabguide.ImageGuide r0 = (com.ss.android.ugc.aweme.discover.tabguide.ImageGuide) r0
            r0.LJ(r1, r5)
        L3f:
            java.lang.Object r3 = r4.l0
            com.ss.android.ugc.aweme.discover.tabguide.ImageGuide r3 = (com.ss.android.ugc.aweme.discover.tabguide.ImageGuide) r3
            X.0gif r0 = r3.LJIIJ
            java.lang.String r1 = r0.LIZ()
            java.lang.String r0 = com.ss.android.ugc.aweme.discover.tabguide.DateUtils.LIZIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L8d
            X.0gif r1 = r3.LJIIJ
            int r0 = r1.LIZLLL()
            int r0 = r0 + 1
            r1.LJIIIIZZ(r0)
            X.0gif r1 = r3.LJIIJ
            int r0 = r1.LIZIZ()
            int r0 = r0 + 1
            r1.LJI(r0)
            X.0gif r1 = r3.LJIIJ
            java.lang.String r0 = com.ss.android.ugc.aweme.discover.tabguide.DateUtils.LIZIZ()
            r1.LJFF(r0)
            X.0gif r1 = r3.LJIIJ
            int r0 = r1.LJ()
            int r0 = r0 + 1
            r1.LJIIIZ(r0)
            X.0gif r1 = r3.LJIIJ
            int r0 = r1.LIZJ()
            int r0 = r0 + 1
            r1.LJII(r0)
            X.0gif r0 = r3.LJIIJ
            r3.LJFF(r0)
        L8d:
            java.lang.Object r1 = r4.l0
            com.ss.android.ugc.aweme.discover.tabguide.ImageGuide r1 = (com.ss.android.ugc.aweme.discover.tabguide.ImageGuide) r1
            X.0giY r0 = r1.LIZIZ
            boolean r0 = r0.LJIIJJI
            if (r0 == 0) goto Lad
            com.ss.android.ugc.aweme.search.tabguide.TabGuideMobHelper r3 = com.ss.android.ugc.aweme.search.tabguide.TabGuideMobHelper.LIZ
            kotlin.Lazy r0 = r1.LJIILIIL
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.search.tabguide.model.IconInfo r1 = (com.ss.android.ugc.aweme.search.tabguide.model.IconInfo) r1
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.discover.tabguide.ImageGuide r0 = (com.ss.android.ugc.aweme.discover.tabguide.ImageGuide) r0
            java.lang.String r0 = r0.LIZ
            r3.getClass()
            com.ss.android.ugc.aweme.search.tabguide.TabGuideMobHelper.LIZ(r1, r0, r2)
        Lad:
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.discover.tabguide.ImageGuide r0 = (com.ss.android.ugc.aweme.discover.tabguide.ImageGuide) r0
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<android.graphics.Bitmap> r0 = r0.LJFF
            r0.removeObserver(r4)
            return
        Lb7:
            r1 = r2
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS130S0300000_26.onChanged$0(Y.AObjectS130S0300000_26, java.lang.Object):void");
    }

    public AObjectS130S0300000_26(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
