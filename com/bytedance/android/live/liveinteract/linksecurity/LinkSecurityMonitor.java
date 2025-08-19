package com.bytedance.android.live.liveinteract.linksecurity;

import X.C0C7H;
import X.C0Q6W;
import X.C1451820nm5;
import X.C1487400ohT;
import X.C1487450ohY;
import X.C1791550wc2;
import X.C297540Bef;
import X.C309360Bxj;
import X.C309430Bxq;
import X.InterfaceC1448940nhR;
import Y.AConsumerS117S0100000_30;
import Y.AOSubscribeS775S0100000_30;
import Y.AObjectS167S0100000_30;
import android.util.Log;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.utils.rxutils.WithLastTransformer;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class LinkSecurityMonitor {
    public C1487400ohT LIZ;
    public final CompositeDisposable LIZIZ = new CompositeDisposable();
    public final C1791550wc2 LIZJ = new ThreadLocal<DateFormat>() { // from class: X.0wc2
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS", Locale.CHINA);
        }
    };
    public final AObjectS167S0100000_30 LIZLLL = new AObjectS167S0100000_30(this, 49);
    public final Set<Integer> LJ = SetsKt__SetsKt.setOf((Object[]) new Integer[]{1, 2, 3, 4});

    public abstract String LJFF();

    public void LJI() {
    }

    public void LJII(ILinkPlayerInfoBridge iLinkPlayerInfoBridge, ILinkPlayerInfoBridge iLinkPlayerInfoBridge2, C1487400ohT c1487400ohT) {
        Intrinsics.checkNotNullParameter(iLinkPlayerInfoBridge2, "new");
    }

    public void LJIIIIZZ(ILinkPlayerInfoBridge iLinkPlayerInfoBridge, ILinkPlayerInfoBridge iLinkPlayerInfoBridge2, C1487400ohT c1487400ohT) {
        Intrinsics.checkNotNullParameter(iLinkPlayerInfoBridge2, "new");
    }

    public static boolean LIZIZ() {
        return ((Boolean) C0Q6W.LLZZZIL.getValue(null, C0Q6W.LIZ[230])).booleanValue();
    }

    public final void LJIIIZ() {
        DataCenter dataCenter;
        if (LIZIZ() && (dataCenter = C309360Bxj.LJIIJ().getDataCenter()) != null) {
            dataCenter.observe("cmd_anchor_broadcast_end", this.LIZLLL);
        }
    }

    public final void LJIIJJI() {
        if (!LIZIZ() || !((Boolean) C0Q6W.LLZZZZ.getValue(null, C0Q6W.LIZ[231])).booleanValue()) {
            return;
        }
        this.LIZIZ.clear();
    }

    public static void LIZ(Map map) {
        String str;
        if (!LIZIZ()) {
            return;
        }
        map.put(Scene.SCENE_SERVICE, String.valueOf(C309430Bxq.LJ()));
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null) {
            map.put("ui_layout", String.valueOf(numLJI.intValue()));
        }
        map.put("play_mode", C297540Bef.LIZIZ());
        map.put("stack_track", Log.getStackTraceString(new Throwable()));
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            str = "anchor";
        } else if (C0C7H.LJIIJ().LJIIL()) {
            str = "guest";
        } else {
            str = "user";
        }
        map.put("role", str);
        map.put("is_self_singer", String.valueOf(C309430Bxq.LJJII()));
    }

    public final void LJIIJ(DataCenter dataCenter) {
        if (!LIZIZ() || !((Boolean) C0Q6W.LLZZZZ.getValue(null, C0Q6W.LIZ[231])).booleanValue()) {
            return;
        }
        LJIIJJI();
        RxUtilKt.LIZIZ(Observable.create(new AOSubscribeS775S0100000_30(dataCenter, 5)).compose(new WithLastTransformer()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 852), 373), new AConsumerS117S0100000_30((Function1) AFLambdaS355S0000000_3.get$arr$(38), 373)), this.LIZIZ);
    }

    public final void LIZJ(String sense, Map<String, String> params, InterfaceC1448940nhR callback, C1451820nm5 config) {
        String str;
        Intrinsics.checkNotNullParameter(sense, "sense");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LIZIZ()) {
            return;
        }
        LIZ(params);
        String strLJFF = LJFF();
        DateFormat dateFormat = get();
        if (dateFormat != null) {
            str = dateFormat.format(new Date());
        } else {
            str = null;
        }
        this.LIZ = new C1487400ohT(strLJFF, sense, String.valueOf(str), params);
        C1487450ohY.LIZ.LIZIZ(LJFF(), sense, params, callback, config);
    }

    public final void LIZLLL(String sense, Map<String, String> params, InterfaceC1448940nhR callback, C1451820nm5 config) {
        String str;
        Intrinsics.checkNotNullParameter(sense, "sense");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LIZIZ()) {
            return;
        }
        LIZ(params);
        String strLJFF = LJFF();
        DateFormat dateFormat = get();
        if (dateFormat != null) {
            str = dateFormat.format(new Date());
        } else {
            str = null;
        }
        this.LIZ = new C1487400ohT(strLJFF, sense, String.valueOf(str), params);
        C1487450ohY.LIZ.LJFF(LJFF(), sense, params, callback, config);
    }

    public final void LJ(String sense, Map<String, String> params, InterfaceC1448940nhR callback, C1451820nm5 config) {
        String str;
        Intrinsics.checkNotNullParameter(sense, "sense");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LIZIZ()) {
            return;
        }
        LIZ(params);
        String strLJFF = LJFF();
        DateFormat dateFormat = get();
        if (dateFormat != null) {
            str = dateFormat.format(new Date());
        } else {
            str = null;
        }
        this.LIZ = new C1487400ohT(strLJFF, sense, String.valueOf(str), params);
        C1487450ohY.LIZ.LIZLLL(LJFF(), sense, params, callback, config);
    }
}
