package com.bytedance.android.goldboxentrance.container;

import X.C0AHN;
import X.C0XNL;
import X.C1486800ogV;
import X.C1546310qEU;
import X.C15979067i;
import X.C1621630sBy;
import X.C1636850saW;
import X.C1638160scd;
import X.C1641610siC;
import X.C17AI;
import X.C17MI;
import X.C17NE;
import X.C17R6;
import X.C17RA;
import X.C183P;
import X.C21092817Zj;
import X.C21092917Zk;
import X.C21142717hm;
import X.C2467809ez;
import X.C658270Pl8;
import X.InterfaceC1131400fRH;
import X.InterfaceC15980067j;
import X.InterfaceC1624450sGW;
import X.InterfaceC1642330sjM;
import X.ViewOnTouchListenerC1147700frZ;
import Y.AConsumerS130S0100000_43;
import android.animation.AnimatorSet;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.goldboxentrance.api.TreasureTouchItem;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes39.dex */
public final class GoldCoinEntranceWidgetNew extends LiveRecyclableWidget implements View.OnClickListener, InterfaceC1131400fRH, Observer<KVData> {
    public static final int o = C1621630sBy.LIZJ(30.0f);
    public static final int p = C1621630sBy.LIZJ(30.0f);
    public C1636850saW a;
    public Disposable b;
    public ViewOnTouchListenerC1147700frZ c;
    public ConstraintLayout d;
    public C17MI e;
    public Disposable f;
    public final CompositeDisposable g = new CompositeDisposable();
    public final List<ImageView> h = new ArrayList();
    public final List<AnimatorSet> i = new ArrayList();
    public final boolean j = ((IGiftService) C1486800ogV.LIZ(IGiftService.class)).getIsNewGiftPanel();
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f5533m;
    public int n;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d411a;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void Kg() {
        ViewOnTouchListenerC1147700frZ viewOnTouchListenerC1147700frZ = this.c;
        if (viewOnTouchListenerC1147700frZ != null) {
            C1638160scd.LIZLLL(viewOnTouchListenerC1147700frZ);
        }
        View view = this.contentView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) view, this.c);
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        ViewOnTouchListenerC1147700frZ viewOnTouchListenerC1147700frZ = this.c;
        if (viewOnTouchListenerC1147700frZ != null) {
            viewOnTouchListenerC1147700frZ.o = null;
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    public final void Ig() {
        Iterator<AnimatorSet> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
        List<ImageView> list = this.h;
        if (!list.isEmpty()) {
            Iterator<ImageView> it2 = list.iterator();
            while (it2.hasNext()) {
                it2.next().setVisibility(8);
            }
        }
        ((ArrayList) this.i).clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        C17MI c17mi = this.e;
        if (c17mi != null) {
            c17mi.dispose();
        }
        this.e = null;
        Ig();
        ((ArrayList) this.h).clear();
        this.g.dispose();
    }

    public final void th() {
        IRoom room;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.k6()) != null && this.a != null) {
            String ownerUserIdString = room.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            Single singleZk1 = C1636850saW.Zk1(room.getId(), ownerUserIdString);
            if (singleZk1 != null) {
                singleZk1.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 36), 65), new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 37), 65));
            }
        }
    }

    @Override // X.InterfaceC1131400fRH
    public final void f2(float f) {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Jg(this, view);
        } else {
            OperateMonitor.onClick(view, GoldCoinEntranceWidgetNew.class.getName());
            Jg(this, view);
        }
    }

    public final void uh(View view) {
        FrameLayout.LayoutParams layoutParams;
        view.setBackgroundColor(0);
        view.setVisibility(0);
        if (C17R6.LIZIZ()) {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        } else {
            layoutParams = new FrameLayout.LayoutParams(C1621630sBy.LIZJ(80.0f), C1621630sBy.LIZJ(90.0f));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Integer num;
        int iIntValue;
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            String key = kVData.getKey();
            if (key.hashCode() == 1357974048 && key.equals("cmd_normal_gift_layout_after_adjust_pos") && (num = (Integer) kVData.getData()) != null && (iIntValue = num.intValue()) > 0) {
                int iLIZJ = iIntValue + (C1621630sBy.LIZJ(46.0f) * 2);
                ViewOnTouchListenerC1147700frZ viewOnTouchListenerC1147700frZ = this.c;
                if (viewOnTouchListenerC1147700frZ != null) {
                    viewOnTouchListenerC1147700frZ.setGiftTrayBottomMargin(iLIZJ);
                }
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        Pair pairLIZ = C183P.LIZ(AFLambdaS341S0000000_43.get$arr$(6));
        this.a = (C1636850saW) pairLIZ.getFirst();
        this.b = (Disposable) pairLIZ.getSecond();
        this.f5533m = UIUtils.getScreenWidth(this.context.getApplicationContext());
        this.n = UIUtils.getScreenHeight(this.context.getApplicationContext());
        if (C17R6.LIZ().LIZ()) {
            this.dataCenter.observe("cmd_normal_gift_layout_after_adjust_pos", this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x027b  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r19) {
        /*
            Method dump skipped, instructions count: 1061
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.goldboxentrance.container.GoldCoinEntranceWidgetNew.onLoad(java.lang.Object[]):void");
    }

    public static void Jg(GoldCoinEntranceWidgetNew goldCoinEntranceWidgetNew, View view) {
        String simpleName;
        goldCoinEntranceWidgetNew.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(goldCoinEntranceWidgetNew.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gol16.con.GoldCoinEntranceWidgetNew", "com_bytedance_android_goldboxentrance_container_GoldCoinEntranceWidgetNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Lg(DataCenter dataCenter, String str, C0AHN c0ahn) {
        Uri uriCreateH5SchemeByUrl;
        List<TreasureTouchItem> list;
        List<C2467809ez> list2;
        String string = str;
        if (this.context != null) {
            if (string != null) {
                Uri EMPTY = Uri.EMPTY;
                Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
                C21142717hm c21142717hm = null;
                String str2 = "0";
                if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "webcast_lynxview", false, 2, (Object) null)) {
                    C1641610siC c1641610siC = new C1641610siC(string);
                    C1641610siC c1641610siCLIZLLL = c1641610siC.LIZLLL("url");
                    C17RA c17ra = C17RA.LIZ;
                    if (C17RA.LJFF != C17RA.LJ) {
                        c1641610siCLIZLLL.LIZIZ("orientation_changed", ProfileManager.VERSION);
                    }
                    if (this.j) {
                        str2 = ProfileManager.VERSION;
                    }
                    c1641610siCLIZLLL.LIZIZ("gift_panel_new_architecture", str2);
                    int i = this.l;
                    if (i == 1) {
                        c1641610siCLIZLLL.LIZIZ("pendant_position", "left");
                    } else if (i == 2) {
                        c1641610siCLIZLLL.LIZIZ("pendant_position", "right");
                    }
                    Gson gson = new Gson();
                    if (c0ahn != null) {
                        list = c0ahn.LIZIZ;
                    } else {
                        list = null;
                    }
                    String json = GsonProtectorUtils.toJson(gson, list);
                    if (c0ahn != null) {
                        list2 = c0ahn.LIZJ;
                    } else {
                        list2 = null;
                    }
                    String json2 = GsonProtectorUtils.toJson(gson, list2);
                    c1641610siC.LIZIZ("entrance_data", json);
                    c1641610siC.LIZIZ("alien_rules", json2);
                    uriCreateH5SchemeByUrl = c1641610siC.LIZJ();
                } else {
                    C17RA c17ra2 = C17RA.LIZ;
                    if (C17RA.LJFF != C17RA.LJ) {
                        Uri.Builder builderBuildUpon = Uri.parse(string).buildUpon();
                        builderBuildUpon.appendQueryParameter("orientation_changed", ProfileManager.VERSION);
                        if (this.j) {
                            str2 = ProfileManager.VERSION;
                        }
                        builderBuildUpon.appendQueryParameter("gift_panel_new_architecture", str2);
                        int i2 = this.l;
                        if (i2 == 1) {
                            builderBuildUpon.appendQueryParameter("pendant_position", "left");
                        } else if (i2 == 2) {
                            builderBuildUpon.appendQueryParameter("pendant_position", "right");
                        }
                        string = builderBuildUpon.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    }
                    uriCreateH5SchemeByUrl = AnnieHelper.createH5SchemeByUrl(string);
                }
                if (((Boolean) C17R6.LJ.getValue(null, C17R6.LIZ[3])).booleanValue()) {
                    C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
                    Context context = this.context;
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    C21092917Zk c21092917ZkIC0 = c17ai.IC0(context, uriCreateH5SchemeByUrl, new ALambdaS927S0100000_43((Function0) null, (Function0<Unit>) 31));
                    if (c21092917ZkIC0 != 0) {
                        View view = c21092917ZkIC0.d;
                        uh(view);
                        C21092817Zj c21092817Zj = c21092917ZkIC0.e;
                        if (c21092817Zj != null) {
                            c21092817Zj.load(null, null);
                        }
                        ViewOnTouchListenerC1147700frZ viewOnTouchListenerC1147700frZ = this.c;
                        if (viewOnTouchListenerC1147700frZ != null) {
                            viewOnTouchListenerC1147700frZ.addView(view, 0);
                        }
                        c21142717hm = c21092917ZkIC0;
                    }
                    this.e = c21142717hm;
                } else {
                    C17AI c17ai2 = (C17AI) C1486800ogV.LIZ(C17AI.class);
                    Context context2 = this.context;
                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                    C21142717hm c21142717hmBD = c17ai2.bD(context2, uriCreateH5SchemeByUrl, new ALambdaS927S0100000_43((Function0) null, (Function0<Unit>) 34));
                    if (c21142717hmBD != null) {
                        View view2 = (View) c21142717hmBD.b;
                        uh(view2);
                        C17NE<?> c17neM8 = c21142717hmBD.m8();
                        if (c17neM8 != null) {
                            ((C1546310qEU) c17neM8).load(null, null);
                        }
                        ViewOnTouchListenerC1147700frZ viewOnTouchListenerC1147700frZ2 = this.c;
                        if (viewOnTouchListenerC1147700frZ2 != null) {
                            viewOnTouchListenerC1147700frZ2.addView(view2, 0);
                        }
                        c21142717hm = c21142717hmBD;
                    }
                    this.e = c21142717hm;
                }
            }
            this.f = ((InterfaceC1624450sGW) C658270Pl8.LIZ(InterfaceC1624450sGW.class)).cardStateDispatcher(dataCenter).LIZ().LIZ().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 35), 65));
        }
    }
}
