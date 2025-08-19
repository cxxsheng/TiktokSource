package Y;

import X.AbstractC2294401Ekd;
import X.C0B2E;
import X.C0XNL;
import X.C1472005il;
import X.C1E0C;
import X.C1ENV;
import X.C1EP4;
import X.C2277581Dyb;
import X.C2277641Dyh;
import X.C2277701Dyn;
import X.C2277931DzA;
import X.C785720UlD;
import X.InterfaceC1162704Zy;
import X.InterfaceC2284461ENd;
import X.InterfaceC2294551Eks;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.FormatLiveScriptEntryUI;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.utils.DoubleClickUtil;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xelement.picker.LynxPickerView;
import com.bytedance.ies.xelement.viewpager.LynxTabBarView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.text.ParseException;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes46.dex */
public class ACListenerS60S0200000_49 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void onClick$5(ACListenerS60S0200000_49 aCListenerS60S0200000_49, View view) {
        ((DuxToast.onLoadingCancelListener) aCListenerS60S0200000_49.l0).LIZ((PopupToast) aCListenerS60S0200000_49.l1);
    }

    public static final void onClick$6(ACListenerS60S0200000_49 aCListenerS60S0200000_49, View view) {
        LynxTabBarView.m562updatedTabbarCustomView$lambda3((LynxTabBarView) aCListenerS60S0200000_49.l0, (Ref.ObjectRef) aCListenerS60S0200000_49.l1, view);
    }

    public static final void onClick$8(ACListenerS60S0200000_49 aCListenerS60S0200000_49, View view) throws ParseException {
        LynxPickerView.m527createView$lambda2$lambda1((LynxPickerView) aCListenerS60S0200000_49.l0, (Context) aCListenerS60S0200000_49.l1, view);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ParseException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
        }
    }

    public ACListenerS60S0200000_49(C1ENV c1env, int i) {
        this.$t = i;
        this.l0 = c1env;
        this.l1 = null;
    }

    public static final void onClick$0(ACListenerS60S0200000_49 aCListenerS60S0200000_49, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS60S0200000_49, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS60S0200000_49.class.getName());
            LIZ$0(aCListenerS60S0200000_49, view);
        }
    }

    public static final void onClick$1(ACListenerS60S0200000_49 aCListenerS60S0200000_49, View view) {
        C1ENV c1env = (C1ENV) aCListenerS60S0200000_49.l0;
        MutableLiveData mutableLiveData = (MutableLiveData) aCListenerS60S0200000_49.l1;
        if (mutableLiveData != null) {
            c1env.getClass();
            mutableLiveData.postValue(Boolean.TRUE);
        } else {
            InterfaceC2284461ENd<T> interfaceC2284461ENd = c1env.a.k;
            if (interfaceC2284461ENd == 0) {
                return;
            }
            interfaceC2284461ENd.retry();
        }
    }

    public static final void onClick$2(ACListenerS60S0200000_49 aCListenerS60S0200000_49, View view) {
        C1EP4 c1ep4 = (C1EP4) aCListenerS60S0200000_49.l0;
        c1ep4.k2(1, (FeedItem) aCListenerS60S0200000_49.l1);
        c1ep4.j2(MiPushMessage.KEY_TITLE);
    }

    public static final void onClick$3(ACListenerS60S0200000_49 aCListenerS60S0200000_49, View view) {
        C1EP4 c1ep4 = (C1EP4) aCListenerS60S0200000_49.l0;
        c1ep4.k2(2, (FeedItem) aCListenerS60S0200000_49.l1);
        c1ep4.j2("image");
    }

    public static final void onClick$7(ACListenerS60S0200000_49 aCListenerS60S0200000_49, View view) {
        AbstractC2294401Ekd this$0 = (AbstractC2294401Ekd) aCListenerS60S0200000_49.l0;
        TabLayout.Tab tabView = (TabLayout.Tab) aCListenerS60S0200000_49.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(tabView, "$tabView");
        InterfaceC2294551Eks interfaceC2294551Eks = this$0.r;
        if (interfaceC2294551Eks != null) {
            interfaceC2294551Eks.LIZ(tabView);
        }
    }

    public static final void onClick$4(ACListenerS60S0200000_49 aCListenerS60S0200000_49, View view) {
        C0B2E c0b2e;
        C1EP4 c1ep4 = (C1EP4) aCListenerS60S0200000_49.l0;
        FeedItem feedItem = (FeedItem) aCListenerS60S0200000_49.l1;
        c1ep4.k2(3, feedItem);
        if (feedItem != null && (c0b2e = feedItem.item) != null && (c0b2e instanceof HotsoonAd) && !TextUtils.equals(((HotsoonAd) c0b2e).LJI(), "app")) {
            c1ep4.j2("more_button");
        }
    }

    public static void LIZ$0(ACListenerS60S0200000_49 aCListenerS60S0200000_49, View view) {
        String strLJIIIIZZ;
        Long lLJFF;
        FormatLivePlayInfo value;
        C2277581Dyb interactPlayData;
        C2277701Dyn c2277701DynLIZIZ;
        List<C2277641Dyh> listLIZIZ;
        String strLIZIZ;
        FormatLivePlayInfo value2;
        C2277581Dyb interactPlayData2;
        C2277701Dyn c2277701DynLIZIZ2;
        List<C2277641Dyh> listLIZIZ2;
        C2277641Dyh c2277641Dyh;
        FormatLivePlayInfo value3;
        C2277581Dyb interactPlayData3;
        C2277701Dyn c2277701DynLIZIZ3;
        aCListenerS60S0200000_49.getClass();
        if (!DoubleClickUtil.isDoubleClick(view.getId())) {
            TransmitHandler transmitHandler = FormatUtil.LIZ;
            Context context = ((View) aCListenerS60S0200000_49.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C2277931DzA c2277931DzA = ((FormatLiveScriptEntryUI) aCListenerS60S0200000_49.l1).getLiveServiceLogic().c;
            if (c2277931DzA != null) {
                if (C785720UlD.LIZ.getValue().booleanValue()) {
                    strLJIIIIZZ = C1E0C.LIZ().LIZLLL();
                } else {
                    strLJIIIIZZ = C1E0C.LIZ().LJIIIIZZ();
                }
                HashMap map = new HashMap();
                InterfaceC1162704Zy<FormatLivePlayInfo> interfaceC1162704ZyOl1 = c2277931DzA.ol1();
                if (interfaceC1162704ZyOl1 != null && (value3 = interfaceC1162704ZyOl1.getValue()) != null && (interactPlayData3 = value3.getInteractPlayData()) != null && (c2277701DynLIZIZ3 = interactPlayData3.LIZIZ()) != null) {
                    lLJFF = c2277701DynLIZIZ3.LJFF();
                } else {
                    lLJFF = null;
                }
                map.put("script_id", String.valueOf(lLJFF));
                map.put("is_audience", ProfileManager.VERSION);
                map.put("enter_from", "avatar_live");
                map.put("enter_method", "production_icon");
                InterfaceC1162704Zy<FormatLivePlayInfo> interfaceC1162704ZyOl12 = c2277931DzA.ol1();
                if (interfaceC1162704ZyOl12 != null && (value = interfaceC1162704ZyOl12.getValue()) != null && (interactPlayData = value.getInteractPlayData()) != null && (c2277701DynLIZIZ = interactPlayData.LIZIZ()) != null && (listLIZIZ = c2277701DynLIZIZ.LIZIZ()) != null && (!listLIZIZ.isEmpty())) {
                    InterfaceC1162704Zy<FormatLivePlayInfo> interfaceC1162704ZyOl13 = c2277931DzA.ol1();
                    if (interfaceC1162704ZyOl13 == null || (value2 = interfaceC1162704ZyOl13.getValue()) == null || (interactPlayData2 = value2.getInteractPlayData()) == null || (c2277701DynLIZIZ2 = interactPlayData2.LIZIZ()) == null || (listLIZIZ2 = c2277701DynLIZIZ2.LIZIZ()) == null || (c2277641Dyh = listLIZIZ2.get(0)) == null || (strLIZIZ = c2277641Dyh.LIZIZ()) == null) {
                        strLIZIZ = "";
                    }
                    map.put("cover_image_url", strLIZIZ);
                }
                map.put("play_id", c2277931DzA.zl1().getValue());
                ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context, C1472005il.LIZIZ(strLJIIIIZZ, map));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS60S0200000_49.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.nocleanscreen.FormatLiveScriptEntryUI$onViewCreated$1", "com_bytedance_android_format_live_rips_interaction_nocleanscreen_FormatLiveScriptEntryUI$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS60S0200000_49(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
