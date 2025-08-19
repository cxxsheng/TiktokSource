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
import X.C17N0;
import X.C17NE;
import X.C17O1;
import X.C17R6;
import X.C17R9;
import X.C183P;
import X.C21070817Qx;
import X.C21092817Zj;
import X.C21092917Zk;
import X.C21142717hm;
import X.C2467809ez;
import X.C658270Pl8;
import X.C960020ayr;
import X.InterfaceC15980067j;
import X.InterfaceC1624450sGW;
import X.InterfaceC1642330sjM;
import X.ViewOnTouchListenerC1131350fRC;
import Y.AConsumerS130S0100000_43;
import android.animation.AnimatorSet;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.goldboxentrance.api.EntranceResult;
import com.bytedance.android.goldboxentrance.api.TreasureTouchItem;
import com.bytedance.android.goldboxentrance.container.GoldCoinEntranceWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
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
import kotlin.jvm.internal.ALambdaS1027S0100000_43;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes39.dex */
public final class GoldCoinEntranceWidget extends LiveRecyclableWidget implements View.OnClickListener {
    public static final int k = C1621630sBy.LIZJ(30.0f);
    public static final int l = C1621630sBy.LIZJ(30.0f);
    public C1636850saW a;
    public Disposable b;
    public ViewOnTouchListenerC1131350fRC c;
    public ConstraintLayout d;
    public C17MI e;
    public Disposable f;
    public final CompositeDisposable g = new CompositeDisposable();
    public final List<ImageView> h = new ArrayList();
    public final List<AnimatorSet> i = new ArrayList();
    public final boolean j = ((IGiftService) C1486800ogV.LIZ(IGiftService.class)).getIsNewGiftPanel();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d411a;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void Kg() {
        ViewOnTouchListenerC1131350fRC viewOnTouchListenerC1131350fRC = this.c;
        if (viewOnTouchListenerC1131350fRC != null) {
            C1638160scd.LIZLLL(viewOnTouchListenerC1131350fRC);
            View view = this.contentView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) view, viewOnTouchListenerC1131350fRC);
        }
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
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
                singleZk1.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 27), 64), new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 28), 64));
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Jg(this, view);
        } else {
            OperateMonitor.onClick(view, GoldCoinEntranceWidget.class.getName());
            Jg(this, view);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        Pair pairLIZ = C183P.LIZ(AFLambdaS341S0000000_43.get$arr$(5));
        this.a = (C1636850saW) pairLIZ.getFirst();
        this.b = (Disposable) pairLIZ.getSecond();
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        boolean zBooleanValue;
        float f;
        float f2;
        ConstraintLayout.LayoutParams layoutParams;
        C960020ayr c960020ayr;
        long roomId;
        IRoom room;
        float f3;
        float f4;
        Boolean bool;
        DataCenter dataCenter = this.dataCenter;
        int i = 1;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        C17R9 c17r9 = C17R9.LIZ;
        C17R9.LJ = C17R9.LJFF;
        C17R9.LJFF = zBooleanValue;
        this.d = new ConstraintLayout(this.containerView.getContext());
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-1, -1);
        layoutParams2.rightToRight = 0;
        layoutParams2.topToTop = 0;
        layoutParams2.bottomToBottom = 0;
        if (zBooleanValue) {
            f = 120.0f;
        } else {
            f = 85.0f;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = C1621630sBy.LIZJ(f);
        if (zBooleanValue) {
            f2 = 49.0f;
        } else {
            f2 = 45.0f;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = C1621630sBy.LIZJ(f2);
        ConstraintLayout constraintLayout = this.d;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("goldCoinContainer");
            constraintLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, layoutParams2);
        View view = this.contentView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) view;
        ConstraintLayout constraintLayout3 = this.d;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("goldCoinContainer");
            constraintLayout3 = null;
        }
        viewGroup.addView(constraintLayout3);
        Context context = this.containerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ViewOnTouchListenerC1131350fRC viewOnTouchListenerC1131350fRC = new ViewOnTouchListenerC1131350fRC(context);
        if (C17R6.LIZIZ()) {
            layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
        } else {
            layoutParams = new ConstraintLayout.LayoutParams(C1621630sBy.LIZJ(80.0f), C1621630sBy.LIZJ(90.0f));
        }
        layoutParams.rightToRight = 0;
        layoutParams.bottomToBottom = 0;
        Preference preference = C17N0.LIZLLL;
        KProperty<?>[] kPropertyArr = C17N0.LIZ;
        if (((Number) ((Pair) preference.getValue(null, kPropertyArr[2])).getFirst()).intValue() == 0) {
            c960020ayr = new C960020ayr(0.0f, 0.0f);
        } else if (((Number) ((Pair) preference.getValue(null, kPropertyArr[2])).getFirst()).intValue() != C17R9.LIZLLL()) {
            Float fValueOf = Float.valueOf(-1.0f);
            C17N0.LIZLLL(new Pair(fValueOf, fValueOf));
            C17N0.LIZJ(new Pair(Integer.valueOf(C17R9.LIZLLL()), Boolean.FALSE));
            c960020ayr = new C960020ayr(0.0f, 0.0f);
        } else {
            Pair<Float, Float> pairLIZ = C17N0.LIZ();
            if (pairLIZ.getFirst().floatValue() != -1.0f && pairLIZ.getSecond().floatValue() != -1.0f) {
                float fFloatValue = pairLIZ.getSecond().floatValue();
                if (C17R9.LJFF != C17R9.LJ) {
                    ALogger.d("GoldBoxPositionCtl", "screen orientation was changed!");
                    if (!C17R9.LJFF) {
                        fFloatValue /= 3.62f;
                    } else {
                        fFloatValue *= 3.62f;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get init pos, marginB: ");
                sb.append(fFloatValue);
                ALogger.d("GoldBoxPositionCtl", StringBuilderCache.release(sb));
                c960020ayr = new C960020ayr(pairLIZ.getFirst().floatValue(), fFloatValue);
            } else {
                c960020ayr = new C960020ayr(0.0f, 0.0f);
            }
        }
        float f5 = c960020ayr.LIZ;
        if (f5 == 0.0f && c960020ayr.LIZIZ == 0.0f) {
            if (zBooleanValue) {
                f3 = 4.0f;
            } else {
                f3 = 5.0f;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = C1621630sBy.LIZJ(f3);
            if (zBooleanValue) {
                f4 = 95.0f;
            } else {
                f4 = 30.0f;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = C1621630sBy.LIZJ(f4);
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = (int) f5;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (int) c960020ayr.LIZIZ;
        }
        C17R9.LJ(((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewOnTouchListenerC1131350fRC, layoutParams);
        float f6 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        viewOnTouchListenerC1131350fRC.f = 0.0f;
        viewOnTouchListenerC1131350fRC.g = 0.0f;
        viewOnTouchListenerC1131350fRC.h = f6;
        viewOnTouchListenerC1131350fRC.i = 0.0f;
        viewOnTouchListenerC1131350fRC.LIZ(viewOnTouchListenerC1131350fRC.getX(), viewOnTouchListenerC1131350fRC.getY(), 0);
        viewOnTouchListenerC1131350fRC.setOnPositionChangedListener(c17r9);
        viewOnTouchListenerC1131350fRC.setOnDragUpListener(c17r9);
        ConstraintLayout constraintLayout4 = this.d;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("goldCoinContainer");
            constraintLayout4 = null;
        }
        constraintLayout4.addView(viewOnTouchListenerC1131350fRC);
        this.c = viewOnTouchListenerC1131350fRC;
        do {
            ImageView imageView = new ImageView(this.contentView.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ConstraintLayout.LayoutParams(k, l));
            imageView.setImageResource(R.drawable.__res_0x7f087100);
            imageView.setAlpha(0.0f);
            imageView.setVisibility(8);
            View view2 = this.contentView;
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) view2).addView(imageView);
            i++;
            ((ArrayList) this.h).add(imageView);
        } while (i <= 4);
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.17RD
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ConstraintLayout constraintLayout5 = this.a.d;
                if (constraintLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("goldCoinContainer");
                    constraintLayout5 = null;
                }
                final GoldCoinEntranceWidget goldCoinEntranceWidget = this.a;
                TimonTransmit.android_view_View_post(constraintLayout5, new Runnable() { // from class: X.17RB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ConstraintLayout constraintLayout6 = goldCoinEntranceWidget.d;
                        ConstraintLayout constraintLayout7 = null;
                        if (constraintLayout6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("goldCoinContainer");
                            constraintLayout6 = null;
                        }
                        ViewTreeObserver viewTreeObserver = constraintLayout6.getViewTreeObserver();
                        if (viewTreeObserver != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
                        }
                        C17R9 c17r92 = C17R9.LIZ;
                        ConstraintLayout constraintLayout8 = goldCoinEntranceWidget.d;
                        if (constraintLayout8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("goldCoinContainer");
                            constraintLayout8 = null;
                        }
                        float width = constraintLayout8.getWidth();
                        ConstraintLayout constraintLayout9 = goldCoinEntranceWidget.d;
                        if (constraintLayout9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("goldCoinContainer");
                        } else {
                            constraintLayout7 = constraintLayout9;
                        }
                        float height = constraintLayout7.getHeight();
                        C17R9.LIZIZ = Float.valueOf(width);
                        C17R9.LIZJ = Float.valueOf(height);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("set ParentView Param, with: ");
                        sb2.append(C17R9.LIZIZ);
                        sb2.append(",height: ");
                        sb2.append(C17R9.LIZJ);
                        ALogger.d("GoldBoxPositionCtl", StringBuilderCache.release(sb2));
                    }
                });
            }
        };
        ConstraintLayout constraintLayout5 = this.d;
        if (constraintLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("goldCoinContainer");
        } else {
            constraintLayout2 = constraintLayout5;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(constraintLayout2.getViewTreeObserver(), onGlobalLayoutListener);
        if (C21070817Qx.LIZ("taskCenter")) {
            C17O1 c17o1 = (C17O1) C658270Pl8.LIZ(C17O1.class);
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.k6()) != null) {
                roomId = room.getRoomId();
            } else {
                roomId = 0;
            }
            c17o1.Rq(roomId, EntranceResult.class, new ALambdaS874S0100000_43(this, 14), null, new ALambdaS1027S0100000_43(this, 1), null, this.g);
            return;
        }
        th();
    }

    public static void Jg(GoldCoinEntranceWidget goldCoinEntranceWidget, View view) {
        String simpleName;
        goldCoinEntranceWidget.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(goldCoinEntranceWidget.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.gol16.con.GoldCoinEntranceWidget", "com_bytedance_android_goldboxentrance_container_GoldCoinEntranceWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Lg(DataCenter dataCenter, String str, C0AHN c0ahn) {
        Uri uriCreateH5SchemeByUrl;
        List<TreasureTouchItem> list;
        List<C2467809ez> list2;
        if (this.context != null) {
            if (str != null) {
                Uri EMPTY = Uri.EMPTY;
                Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
                C21142717hm c21142717hm = null;
                String str2 = "0";
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "webcast_lynxview", false, 2, (Object) null)) {
                    C1641610siC c1641610siC = new C1641610siC(str);
                    C1641610siC c1641610siCLIZLLL = c1641610siC.LIZLLL("url");
                    C17R9 c17r9 = C17R9.LIZ;
                    if (C17R9.LJFF != C17R9.LJ) {
                        c1641610siCLIZLLL.LIZIZ("orientation_changed", ProfileManager.VERSION);
                    }
                    if (this.j) {
                        str2 = ProfileManager.VERSION;
                    }
                    c1641610siCLIZLLL.LIZIZ("gift_panel_new_architecture", str2);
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
                    C17R9 c17r92 = C17R9.LIZ;
                    if (C17R9.LJFF != C17R9.LJ) {
                        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                        builderBuildUpon.appendQueryParameter("orientation_changed", ProfileManager.VERSION);
                        if (this.j) {
                            str2 = ProfileManager.VERSION;
                        }
                        builderBuildUpon.appendQueryParameter("gift_panel_new_architecture", str2);
                        str = builderBuildUpon.toString();
                        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
                    }
                    uriCreateH5SchemeByUrl = AnnieHelper.createH5SchemeByUrl(str);
                }
                if (((Boolean) C17R6.LJ.getValue(null, C17R6.LIZ[3])).booleanValue()) {
                    C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
                    Context context = this.context;
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    C21092917Zk c21092917ZkIC0 = c17ai.IC0(context, uriCreateH5SchemeByUrl, new ALambdaS927S0100000_43((Function0) null, (Function0<Unit>) 22));
                    if (c21092917ZkIC0 != 0) {
                        View view = c21092917ZkIC0.d;
                        uh(view);
                        C21092817Zj c21092817Zj = c21092917ZkIC0.e;
                        if (c21092817Zj != null) {
                            c21092817Zj.load(null, null);
                        }
                        ViewOnTouchListenerC1131350fRC viewOnTouchListenerC1131350fRC = this.c;
                        if (viewOnTouchListenerC1131350fRC != null) {
                            viewOnTouchListenerC1131350fRC.addView(view, 0);
                        }
                        c21142717hm = c21092917ZkIC0;
                    }
                    this.e = c21142717hm;
                } else {
                    C17AI c17ai2 = (C17AI) C1486800ogV.LIZ(C17AI.class);
                    Context context2 = this.context;
                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                    C21142717hm c21142717hmBD = c17ai2.bD(context2, uriCreateH5SchemeByUrl, new ALambdaS927S0100000_43((Function0) null, (Function0<Unit>) 25));
                    if (c21142717hmBD != null) {
                        View view2 = (View) c21142717hmBD.b;
                        uh(view2);
                        C17NE<?> c17neM8 = c21142717hmBD.m8();
                        if (c17neM8 != null) {
                            ((C1546310qEU) c17neM8).load(null, null);
                        }
                        ViewOnTouchListenerC1131350fRC viewOnTouchListenerC1131350fRC2 = this.c;
                        if (viewOnTouchListenerC1131350fRC2 != null) {
                            viewOnTouchListenerC1131350fRC2.addView(view2, 0);
                        }
                        c21142717hm = c21142717hmBD;
                    }
                    this.e = c21142717hm;
                }
            }
            this.f = ((InterfaceC1624450sGW) C658270Pl8.LIZ(InterfaceC1624450sGW.class)).cardStateDispatcher(dataCenter).LIZ().LIZ().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 26), 64));
        }
    }
}
