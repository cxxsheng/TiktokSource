package com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder;

import X.C1612190rwk;
import X.C1612450rxA;
import X.C1612790rxi;
import X.C1613010ry4;
import X.C1613840rzP;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C945080aal;
import X.C952260amL;
import X.InterfaceC1162204Zt;
import X.InterfaceC1612480rxD;
import X.InterfaceC1612780rxh;
import X.InterfaceC1708806fr;
import Y.AConsumerS119S0100000_32;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.room.api.userinfo.INavigationProxyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.widget.rollingTextView.RollingTextView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.EnvDetectWindow;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class DiggHolder extends CommonTabHolder {
    public static final int n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15");
    public static final int o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#b3ffffff");
    public C1613010ry4 h;
    public boolean i;
    public Disposable j;
    public RollingTextView k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f6167m;

    public static int LJIJ(long j) {
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return 0;
        }
        if (j < 100000000) {
            return 10000;
        }
        return EnvDetectWindow.WINDOW_MASK;
    }

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
    public final void LJIILJJIL() {
        super.LJIILJJIL();
        this.i = false;
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        this.j = null;
        Disposable disposable2 = this.f6167m;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.f6167m = null;
    }

    public final int LJIIZILJ() {
        InterfaceC1612780rxh diggContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLIZLLL;
        INavigationProxyService iNavigationProxyService = (INavigationProxyService) ServiceManager.getService(INavigationProxyService.class);
        if (iNavigationProxyService != null && (diggContext = iNavigationProxyService.getDiggContext()) != null && (interfaceC1162204ZtLIZLLL = diggContext.LIZLLL(this.b)) != null && interfaceC1162204ZtLIZLLL.getValue().booleanValue()) {
            return n;
        }
        return o;
    }

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
    public final void LJIIJ() {
        InterfaceC1612780rxh diggContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLIZLLL;
        Observable<Boolean> observableOnValueChanged;
        LJIILL("like_cnt");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id._10e_res_0x7f0ab5e9);
        Disposable disposableSubscribe = null;
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof RollingTextView)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        RollingTextView rollingTextView = (RollingTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.k = rollingTextView;
        if (rollingTextView != null) {
            if (DataCenterMiddlewareExKt.isMiddlewareAnchor(this.b, false)) {
                rollingTextView.LIZIZ(1, 12.0f);
            } else {
                rollingTextView.LIZIZ(1, 8.0f);
            }
            rollingTextView.setTextColor(o);
        }
        INavigationProxyService iNavigationProxyService = (INavigationProxyService) ServiceManager.getService(INavigationProxyService.class);
        if (iNavigationProxyService != null && (diggContext = iNavigationProxyService.getDiggContext()) != null && (interfaceC1162204ZtLIZLLL = diggContext.LIZLLL(this.b)) != null && (observableOnValueChanged = interfaceC1162204ZtLIZLLL.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 103), 85));
        }
        this.f6167m = disposableSubscribe;
    }

    public final void LJIJI(InterfaceC1708806fr interfaceC1708806fr) {
        Observable<Long> observableO6 = interfaceC1708806fr.O6();
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.j = observableO6.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 101), 85));
    }

    public static C1612790rxi LJIILLIIL(long j) {
        int iLJIJ = LJIJ(j);
        if (iLJIJ != 0) {
            if (iLJIJ != 10000) {
                if (iLJIJ != 100000000) {
                    return new C1612790rxi(String.valueOf(j), "");
                }
                String strLIZ = C952260amL.LIZ(Double.valueOf((j * 1.0d) / EnvDetectWindow.WINDOW_MASK));
                Intrinsics.checkNotNullExpressionValue(strLIZ, "downRoundingFormatForDouble(...)");
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f115347);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                return new C1612790rxi(strLIZ, strLJJIII);
            }
            String strLIZ2 = C952260amL.LIZ(Double.valueOf((j * 1.0d) / 10000));
            Intrinsics.checkNotNullExpressionValue(strLIZ2, "downRoundingFormatForDouble(...)");
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f115349);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            return new C1612790rxi(strLIZ2, strLJJIII2);
        }
        return new C1612790rxi(String.valueOf(j), "");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(X.C1613010ry4 r5) {
        /*
            r4 = this;
            r4.h = r5
            boolean r0 = r4.i
            if (r0 != 0) goto L42
            r1 = 1
            r4.i = r1
            r2 = 0
            if (r5 == 0) goto L6e
            boolean r0 = r5.LIZJ
            if (r0 != r1) goto L14
            int r0 = r5.LIZLLL
            if (r0 == r1) goto L18
        L14:
            boolean r0 = r5.LIZJ
            if (r0 != 0) goto L6e
        L18:
            java.lang.Class<com.bytedance.android.live.room.api.userinfo.INavigationProxyService> r0 = com.bytedance.android.live.room.api.userinfo.INavigationProxyService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.room.api.userinfo.INavigationProxyService r0 = (com.bytedance.android.live.room.api.userinfo.INavigationProxyService) r0
            if (r0 == 0) goto L62
            X.0rxh r1 = r0.getDiggContext()
            if (r1 == 0) goto L62
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r4.b
            X.04Zy r1 = r1.LIZJ(r0)
            if (r1 == 0) goto L62
            java.lang.Object r0 = r1.getValue()
            X.06fr r0 = (X.InterfaceC1708806fr) r0
            if (r0 == 0) goto L43
            r4.LJIJI(r0)
            long r0 = r0.getDiggCount()
        L3f:
            r4.LJIJJLI(r0)
        L42:
            return
        L43:
            io.reactivex.Observable r3 = r1.onValueChanged()
            if (r3 == 0) goto L62
            kotlin.jvm.internal.ALambdaS916S0100000_32 r2 = new kotlin.jvm.internal.ALambdaS916S0100000_32
            r0 = 102(0x66, float:1.43E-43)
            r2.<init>(r4, r0)
            Y.AConsumerS119S0100000_32 r1 = new Y.AConsumerS119S0100000_32
            r0 = 85
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r3.subscribe(r1)
            if (r1 == 0) goto L62
            io.reactivex.disposables.CompositeDisposable r0 = r4.f
            com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LIZIZ(r1, r0)
        L62:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r4.a
            if (r0 == 0) goto L6b
            long r0 = r0.getDiggCount()
            goto L3f
        L6b:
            r0 = 0
            goto L3f
        L6e:
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r0 = ""
            r1[r2] = r0
            r0 = 2131841862(0x7f115346, float:1.9317044E38)
            java.lang.String r0 = X.C1621630sBy.LJJIIJ(r0, r1)
            X.C1613840rzP.LJ(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.DiggHolder.LJIIIZ(X.0ry4):void");
    }

    public final void LJIJJLI(long j) {
        C1612190rwk c1612190rwkZG0;
        if (DataCenterMiddlewareExKt.isMiddlewareAnchor(this.b, false)) {
            C1613010ry4 c1613010ry4 = this.h;
            if (c1613010ry4 != null && c1613010ry4.LIZLLL == 1) {
                C1612790rxi c1612790rxiLJIILLIIL = LJIILLIIL(j);
                String str = c1612790rxiLJIILLIIL.LIZ;
                String str2 = c1612790rxiLJIILLIIL.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(str2);
                String strRelease = StringBuilderCache.release(sb);
                InterfaceC1612480rxD interfaceC1612480rxDLIZ = C1612450rxA.LIZ();
                if (interfaceC1612480rxDLIZ != null && (c1612190rwkZG0 = interfaceC1612480rxDLIZ.zG0()) != null) {
                    C1612190rwk.Zk1(c1612190rwkZG0, strRelease, null, 2);
                }
                RollingTextView rollingTextView = this.k;
                if (rollingTextView != null) {
                    rollingTextView.LIZ(str, LJIJJ(j, this.l));
                }
                C1613840rzP.LJ(this, str2);
            }
        } else {
            C1612790rxi c1612790rxiLJIILLIIL2 = LJIILLIIL(j);
            String str3 = c1612790rxiLJIILLIIL2.LIZ;
            String str4 = c1612790rxiLJIILLIIL2.LIZIZ;
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f115348);
            if (strLJJIII == null) {
                strLJJIII = "";
            }
            RollingTextView rollingTextView2 = this.k;
            if (rollingTextView2 != null) {
                rollingTextView2.LIZ(str3, LJIJJ(j, this.l));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str4);
            sb2.append(strLJJIII);
            C1613840rzP.LJ(this, StringBuilderCache.release(sb2));
        }
        this.l = j;
    }

    public final boolean LJIJJ(long j, long j2) {
        InterfaceC1612780rxh diggContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLIZLLL;
        INavigationProxyService iNavigationProxyService = (INavigationProxyService) ServiceManager.getService(INavigationProxyService.class);
        if ((iNavigationProxyService == null || (diggContext = iNavigationProxyService.getDiggContext()) == null || (interfaceC1162204ZtLIZLLL = diggContext.LIZLLL(this.b)) == null || interfaceC1162204ZtLIZLLL.getValue().booleanValue()) && LJIJ(j) == LJIJ(j2)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiggHolder(DataCenter dataCenter, View itemView, IRoom iRoom) {
        super(dataCenter, itemView, iRoom);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
