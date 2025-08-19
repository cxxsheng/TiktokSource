package X;

import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenLogUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.GuidePageController$1;
import com.bytedance.android.livesdk.widget.GuidePageController$2;
import com.bytedance.android.livesdk.widget.LiveGuidePageViewModel;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.06X5, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06X5 implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int d = 0;
    public final LayerContext a;
    public final LiveGuidePageViewModel b;
    public final CompositeDisposable c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onCleared();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onCleared() {
        ALogger.d("LiveGuidePage", "controller onCleared");
        this.c.dispose();
    }

    public final void onEvent(final C06X9 c06x9) {
        ALogger.d("LiveGuidePage", "receive event LiveShowGuideEvent");
        InterfaceC1664406Wx interfaceC1664406Wx = new InterfaceC1664406Wx() { // from class: X.06X7
            @Override // X.InterfaceC1664406Wx
            public final void LIZ() {
            }

            @Override // X.InterfaceC1664406Wx
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1664406Wx
            public final void LIZJ(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC1664406Wx
            public final void onGuideShow() {
                Context context;
                C06X9 c06x92 = c06x9;
                String str = c06x92.LIZJ;
                if (str != null && !StringsKt__StringsKt.isBlank(str) && c06x92.LIZLLL != null) {
                    LayerContext layerContext = this.a;
                    if (layerContext != null) {
                        context = layerContext.LIZ;
                    } else {
                        context = null;
                    }
                    SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(context);
                    C06X9 c06x93 = c06x9;
                    sharedPrefHelperLIZIZ.LJIIIZ(c06x93.LIZLLL, c06x93.LIZJ);
                    sharedPrefHelperLIZIZ.LIZ();
                }
                Long l = c06x9.LJI;
                if (l != null) {
                    Intrinsics.checkNotNull(l);
                    if (l.longValue() > 0) {
                        LiveGuidePageViewModel liveGuidePageViewModel = this.b;
                        Long l2 = c06x9.LJI;
                        Intrinsics.checkNotNull(l2);
                        liveGuidePageViewModel.bl1(l2.longValue());
                    }
                }
            }
        };
        C06X3 c06x3 = new C06X3(c06x9.LIZ, c06x9.LIZIZ);
        c06x3.LIZLLL = c06x9.LJFF;
        c06x3.LIZJ = c06x9.LJ;
        c06x3.LJ = c06x9.LJII;
        this.b.cl1(c06x3, interfaceC1664406Wx);
    }

    public final void onEvent(final C06XB c06xb) {
        Context context;
        long jLongValue;
        boolean z;
        boolean z2;
        ALogger.d("LiveGuidePage", "receive event ShowClearGuideEvent");
        LayerContext layerContext = this.a;
        if (layerContext != null) {
            context = layerContext.LIZ;
        } else {
            context = null;
        }
        final SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(context);
        C04YG c04yg = RoomContext.R9;
        long jLongValue2 = 0;
        if (C04YG.LIZLLL(c04yg, null, 0L, 3) != null) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
            Intrinsics.checkNotNull(roomContextLIZLLL);
            if (roomContextLIZLLL.LJI().getValue().booleanValue()) {
                return;
            }
        }
        int i = C060T.LIZ[c06xb.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 || ClearScreenHelper.LIZ()) {
                    return;
                }
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119399);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = "live.pref.PREF_CLEARSCREEN_ENTRANCE_GUIDE";
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                if (TextUtils.equals(c06xb.LIZIZ, "3")) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11939a);
                    objectRef.element = "live.pref.PREF_CLEARSCREEN_PERFORMANCE_POWER_GUIDE";
                    booleanRef.element = true;
                } else if (TextUtils.equals(c06xb.LIZIZ, "4")) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11939b);
                    objectRef.element = "live.pref.PREF_CLEARSCREEN_PERFORMANCE_STALL_GUIDE";
                    booleanRef.element = true;
                }
                InterfaceC1664406Wx interfaceC1664406Wx = new InterfaceC1664406Wx() { // from class: X.06X6
                    @Override // X.InterfaceC1664406Wx
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC1664406Wx
                    public final void LIZIZ() {
                    }

                    @Override // X.InterfaceC1664406Wx
                    public final void LIZJ(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                    }

                    @Override // X.InterfaceC1664406Wx
                    public final void onGuideShow() {
                        ALogger.d("LiveGuidePage", "展示清屏引导");
                        SharedPrefHelper sharedPrefHelper = sharedPrefHelperLIZIZ;
                        sharedPrefHelper.LJIIIZ(1, objectRef.element);
                        sharedPrefHelper.LIZ();
                        if (booleanRef.element) {
                            sharedPrefHelperLIZIZ.LJIIIZ(Long.valueOf(System.currentTimeMillis()), "live.pref.PREF_CLEARSCREEN_PERFORMANCE_TIMESTAMP");
                        }
                        HashMap map = new HashMap();
                        map.put("trigger_condition", c06xb.LIZIZ);
                        ClearScreenLogUtils.Companion.LIZJ("livesdk_screen_clear_remind", map);
                        this.b.bl1(5L);
                    }
                };
                C06XC c06xc = C06XC.LIZ;
                Intrinsics.checkNotNull(strLJJIII);
                C06X3 c06x3 = new C06X3(c06xc, strLJJIII);
                C06XD c06xd = new C06XD();
                c06xd.LIZIZ = true;
                c06xd.LIZ = "swipe_right.zip";
                c06x3.LIZJ = c06xd;
                this.b.cl1(c06x3, interfaceC1664406Wx);
                return;
            }
            if (!C06TI.LIZ()) {
                ALogger.i("LiveGuidePage", "进房点击清屏引导无法展示");
                return;
            }
            C06XD c06xd2 = new C06XD();
            c06xd2.LIZIZ = true;
            c06xd2.LIZ = "tap_check_mode.zip";
            C06XC c06xc2 = C06XC.LIZ;
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11af6a);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            C06X9 c06x9 = new C06X9(c06xc2, strLJJIII2);
            c06x9.LJI = 10L;
            c06x9.LJ = c06xd2;
            PluginProperty<String> pluginProperty = C06TI.LIZ;
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) C06TI.LIZIZ());
            mutableList.add(0, Long.valueOf(System.currentTimeMillis()));
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(mutableList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, strJoinToString$default);
            onEvent(c06x9);
            return;
        }
        if (!ClearScreenHelper.LJIIJJI().LIZJ()) {
            Long l = C06X8.LIZ.LIZ().get(C06X8.LIZ());
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (jLongValue >= ClearScreenHelper.LJIIJ().LJI()) {
                z = true;
            } else {
                z = false;
            }
            Long lLIZ = C06X8.LIZIZ.LIZ();
            if (lLIZ != null && C1911507Ty.LIZ(lLIZ.longValue())) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z3 = !z2;
            if (!z && !z3) {
                ALogger.i("LiveGuidePage", "点击清屏引导无法展示，正处于频控中");
                return;
            }
        }
        C06XD c06xd3 = new C06XD();
        c06xd3.LIZIZ = true;
        c06xd3.LIZ = "tap_check_mode.zip";
        C06XC c06xc3 = C06XC.LIZ;
        String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11af6a);
        Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
        C06X9 c06x92 = new C06X9(c06xc3, strLJJIII3);
        c06x92.LJI = 10L;
        c06x92.LJ = c06xd3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live.pref.PREF_SINGLE_TAP_CLEARSCREEN_ENTRANCE_GUIDE");
        sb.append(C06X8.LIZ());
        c06x92.LIZJ = StringBuilderCache.release(sb);
        c06x92.LIZLLL = 1;
        PluginProperty<Map<String, Long>> pluginProperty2 = C06X8.LIZ;
        Map<String, Long> mapLIZ = pluginProperty2.LIZ();
        String strLIZ = C06X8.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "<get-curUid>(...)");
        Long l2 = pluginProperty2.LIZ().get(C06X8.LIZ());
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        mapLIZ.put(strLIZ, Long.valueOf(jLongValue2 + 1));
        PluginProperty<Long> pluginProperty3 = C06X8.LIZIZ;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        pluginProperty3.getClass();
        C289910BHu.LJ(pluginProperty3, lValueOf);
        onEvent(c06x92);
    }

    public final <T> void LIZ(Class<T> cls, Function1<? super T, Unit> function1) {
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) function1, 630)), this.c);
    }

    public C06X5(LayerContext layerContext, C1663806Wr tetris, LiveGuidePageViewModel viewModel) {
        Context context;
        Intrinsics.checkNotNullParameter(tetris, "tetris");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = layerContext;
        this.b = viewModel;
        Boolean value = C06XA.LIZ.getValue();
        this.c = new CompositeDisposable();
        if (value.booleanValue()) {
            LIZ(C06XB.class, new GuidePageController$1(this));
            LIZ(C06X9.class, new GuidePageController$2(this));
            if (layerContext != null) {
                context = layerContext.LIZ;
            } else {
                context = null;
            }
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            if (fragmentActivity != null) {
                ((C04ZS) ViewModelProviders.of(fragmentActivity).get(C04ZS.class)).c.observe(tetris, new AObjectS143S0100000_3(this, 135));
            }
        }
    }
}
