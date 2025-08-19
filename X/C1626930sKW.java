package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.live.base.model.ShortTouchArea;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.LynxThreadStrategy;
import com.bytedance.android.live.core.activity.ActivityHybridMonitor$ContainerType;
import com.bytedance.android.live.core.activity.ActivityMonitor;
import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.UriUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.lynx.api.AbsJsb2MethodFinder;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushClient;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS25S2300000_32;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS98S1300000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0sKW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1626930sKW extends AbstractC1627740sLp<Integer> {
    public final ShortTouchArea j;
    public final DataCenter k;
    public InterfaceC1614920s19 l;

    /* renamed from: m, reason: collision with root package name */
    public C1627020sKf f3513m;
    public C05WW n;
    public InterfaceC1626910sKU o;
    public C1614130rzs p;
    public C1615240s1f q;
    public C619740OCj r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public final int f3514t;
    public long u;
    public final Boolean v;

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final void onClick() {
    }

    @Override // X.AbstractC1627740sLp, X.AbstractC1627750sLq, com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final int getIconHeight() {
        return this.f3514t;
    }

    @Override // X.AbstractC1627740sLp, X.AbstractC1627750sLq, com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final int getIconWidth() {
        return this.s;
    }

    @Override // X.AbstractC1627750sLq, com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final long LJJIFFI() {
        return this.j.LJIIL;
    }

    @Override // X.AbstractC1627750sLq, com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final boolean LJJ() {
        if (this.j.LJIIJJI != 0) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1627750sLq, com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final String LJJIII() {
        String str = this.j.LJIIJ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public void LJJIZ() {
        InterfaceC1614920s19 interfaceC1614920s19 = this.l;
        if (interfaceC1614920s19 != null) {
            interfaceC1614920s19.registerMethod("changeShortTouchSize", new BaseStatefulMethod.Provider() { // from class: X.0sKo
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new AbstractC1409760mgF<C1410870mi2, Object>(this.a) { // from class: X.0sKa
                        public final C1626930sKW a;

                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                        public final void onTerminate() {
                        }

                        {
                            Intrinsics.checkNotNullParameter(commonIconModel, "commonIconModel");
                            this.a = commonIconModel;
                        }

                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                        public final void invoke(Object obj, CallContext context) {
                            C1627350sLC c1627350sLC;
                            InterfaceC1702406ep<? extends Object> interfaceC1702406epLJIJJLI;
                            C1410870mi2 params = (C1410870mi2) obj;
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(context, "context");
                            Integer numLIZ = params.LIZ();
                            if (numLIZ != null) {
                                int iIntValue = numLIZ.intValue();
                                if (iIntValue > 0) {
                                    C1626930sKW c1626930sKW = this.a;
                                    int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(iIntValue);
                                    if (iLJIIJ != c1626930sKW.s) {
                                        if (iLJIIJ != 0) {
                                            c1626930sKW.s = iLJIIJ;
                                        }
                                        C05WW c05ww = c1626930sKW.n;
                                        if (c05ww != null) {
                                            if (c05ww.getParent() instanceof ViewGroup) {
                                                Object parent = c05ww.getParent();
                                                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                                                ViewGroup.LayoutParams layoutParams = ((View) parent).getLayoutParams();
                                                if (layoutParams != null) {
                                                    layoutParams.width = c1626930sKW.s;
                                                    Object parent2 = c05ww.getParent();
                                                    Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                                                    View view = (View) parent2;
                                                    Intrinsics.checkNotNullParameter(view, "view");
                                                    view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 1073741824), 0, c1626930sKW.s), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 1073741824), 0, c1626930sKW.f3514t));
                                                }
                                            }
                                            c05ww.requestLayout();
                                        }
                                        InterfaceC1613830rzO interfaceC1613830rzOLIZLLL = C1689206ch.LIZLLL(c1626930sKW.getDataContext());
                                        Object value = null;
                                        if (interfaceC1613830rzOLIZLLL != null && (interfaceC1702406epLJIJJLI = interfaceC1613830rzOLIZLLL.LJIJJLI()) != null) {
                                            value = interfaceC1702406epLJIJJLI.getValue();
                                        }
                                        if ((value instanceof C1627350sLC) && (c1627350sLC = (C1627350sLC) value) != null) {
                                            c1627350sLC.Zk1(CollectionsKt___CollectionsKt.toList(c1627350sLC.c));
                                        }
                                    }
                                    finishWithSuccess();
                                    return;
                                }
                                finishWithFailure();
                                return;
                            }
                            finishWithFailure();
                        }
                    };
                }
            });
        }
        InterfaceC1614920s19 interfaceC1614920s192 = this.l;
        if (interfaceC1614920s192 != null) {
            interfaceC1614920s192.registerMethod("changeSTTempState", new BaseStatefulMethod.Provider() { // from class: X.0sKs
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    final C1626930sKW c1626930sKW = this.a;
                    return new AbstractC1410940mi9<C1627170sKu, Object>(c1626930sKW) { // from class: X.0sKt
                        public final C1626930sKW a;

                        {
                            Intrinsics.checkNotNullParameter(c1626930sKW, "commonIconModel");
                            this.a = c1626930sKW;
                        }

                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                        public final void invoke(Object obj, CallContext context) {
                            long jLongValue;
                            C1627170sKu params = (C1627170sKu) obj;
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(context, "context");
                            String strLIZJ = params.LIZJ();
                            if (strLIZJ != null) {
                                int iHashCode = strLIZJ.hashCode();
                                if (iHashCode != -690213213) {
                                    if (iHashCode != -338834319) {
                                        if (iHashCode == 635343428 && strLIZJ.equals("showNormal")) {
                                            Integer numLIZIZ = params.LIZIZ();
                                            if (numLIZIZ != null) {
                                                numLIZIZ.intValue();
                                                C1626930sKW c1626930sKW2 = this.a;
                                                if (c1626930sKW2.l == null) {
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append("id:");
                                                    sb.append(c1626930sKW2.j.LIZ);
                                                    sb.append(",showCommonToNormalState common icon modle is recycled");
                                                    ALogger.i("CommonIconModel", StringBuilderCache.release(sb));
                                                    return;
                                                }
                                                c1626930sKW2.showNormalState();
                                                return;
                                            }
                                            return;
                                        }
                                    } else if (strLIZJ.equals("showTemp")) {
                                        Integer numLIZIZ2 = params.LIZIZ();
                                        if (numLIZIZ2 == null) {
                                            return;
                                        }
                                        numLIZIZ2.intValue();
                                        C1626930sKW c1626930sKW3 = this.a;
                                        if (c1626930sKW3.l == null) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("id:");
                                            sb2.append(c1626930sKW3.j.LIZ);
                                            sb2.append(",changeCommonToTempWidth common icon modle is recycled");
                                            ALogger.i("CommonIconModel", StringBuilderCache.release(sb2));
                                            return;
                                        }
                                        c1626930sKW3.LJFF();
                                        return;
                                    }
                                } else if (strLIZJ.equals(MiPushClient.COMMAND_REGISTER)) {
                                    Integer numLIZIZ3 = params.LIZIZ();
                                    if (numLIZIZ3 == null) {
                                        return;
                                    }
                                    int iIntValue = numLIZIZ3.intValue();
                                    C1626930sKW c1626930sKW4 = this.a;
                                    Long lLIZ = params.LIZ();
                                    if (lLIZ != null) {
                                        jLongValue = lLIZ.longValue();
                                    } else {
                                        jLongValue = 0;
                                    }
                                    if (c1626930sKW4.l == null) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("id:");
                                        sb3.append(c1626930sKW4.j.LIZ);
                                        sb3.append(",registerCommonShowTempState common icon modle is recycled");
                                        ALogger.i("CommonIconModel", StringBuilderCache.release(sb3));
                                        return;
                                    }
                                    c1626930sKW4.LJIILL(iIntValue, jLongValue);
                                    return;
                                }
                            }
                            finishWithFailure(new Exception("ChangeSTTempStateMethod no this type"));
                        }
                    };
                }
            });
        }
    }

    @Override // X.AbstractC1627750sLq, X.InterfaceC1627420sLJ
    public final void onPause() throws JSONException {
        C1627020sKf c1627020sKf = this.f3513m;
        if (c1627020sKf != null) {
            c1627020sKf.onPause();
        }
        ALogger.d("CommonIconModel", "on pause");
        LJJJI(false);
    }

    @Override // X.AbstractC1627750sLq, X.InterfaceC1627420sLJ
    public final void onResume() throws JSONException {
        C1627020sKf c1627020sKf = this.f3513m;
        if (c1627020sKf != null) {
            c1627020sKf.onResume();
        }
        ALogger.d("CommonIconModel", "on resume");
        LJJJI(true);
    }

    @Override // X.AbstractC1627750sLq, com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final void onAppear() {
        C619000O9n c619000O9n;
        InterfaceC1614920s19 interfaceC1614920s19 = this.l;
        if (interfaceC1614920s19 != null) {
            interfaceC1614920s19.sendJsEvent("hybird_shortTouch_appear", new JSONObject());
        }
        C05WW c05ww = this.n;
        if (c05ww != null) {
            C619740OCj c619740OCj = this.r;
            if (c619740OCj != null && (c619000O9n = c619740OCj.h) != null) {
                c619000O9n.LIZLLL();
            }
            Context context = getContext();
            ShortTouchArea shortTouchArea = this.j;
            C619740OCj c619740OCj2 = new C619740OCj(context, c05ww, shortTouchArea.LJIIIZ, shortTouchArea.LIZ, shortTouchArea.LJ, this.k);
            this.r = c619740OCj2;
            c619740OCj2.LIZ();
        }
    }

    @Override // X.AbstractC1627750sLq, com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final void LIZIZ() throws JSONException {
        if (this.l == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("id:");
            sb.append(this.j.LIZ);
            sb.append(",onHideTempState common icon modle is recycled");
            ALogger.i("CommonIconModel", StringBuilderCache.release(sb));
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "hide");
        jSONObject.put("strategy", LJJJIL(this.j));
        InterfaceC1614920s19 interfaceC1614920s19 = this.l;
        if (interfaceC1614920s19 != null) {
            interfaceC1614920s19.sendJsEvent("hybrid_tempShortTouch", jSONObject);
        }
    }

    @Override // X.AbstractC1627750sLq
    public final void LJJIIJ() {
        long roomId;
        IRoom iRoom;
        InterfaceC1626910sKU interfaceC1626910sKU = this.o;
        if (interfaceC1626910sKU != null) {
            interfaceC1626910sKU.LIZ(this);
        }
        this.p = new C1614130rzs("a100.a100.a113.a100", "CommonIconModel");
        DataCenter dataCenter = this.k;
        C1615240s1f c1615240s1f = null;
        if (dataCenter != null && (iRoom = (IRoom) dataCenter.get("data_room", (String) null)) != null) {
            roomId = iRoom.getRoomId();
        } else {
            roomId = 0;
        }
        this.u = roomId;
        if (LiveInfraSettingKeys.LIVE_ACTIVIY_TIME_MONITOR_SWITCH.getValue().booleanValue()) {
            c1615240s1f = new C1615240s1f(roomId, 2);
        }
        this.q = c1615240s1f;
        if (c1615240s1f != null) {
            c1615240s1f.LIZLLL("ST_ICONMODEL_ONCREATE");
        }
    }

    public final C05WW LJJIJIIJI() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1615240s1f c1615240s1f = this.q;
        if (c1615240s1f != null) {
            c1615240s1f.LIZLLL("GET_ICON_VIEW");
        }
        C05WW c05ww = new C05WW(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c05ww, new FrameLayout.LayoutParams(-1, -1));
        this.n = c05ww;
        String strLJJIJIIJIL = LJJIJIIJIL(this.j.LJFF.LIZ);
        LJJIJLIJ(this.j.LJFF.LIZJ, strLJJIJIIJIL, LJJIJIIJIL(this.j.LJFF.LIZIZ), new C1626940sKX(this, strLJJIJIIJIL, jCurrentTimeMillis));
        return this.n;
    }

    public final void LJJJ() {
        InterfaceC1627490sLQ currentView = getCurrentView();
        Intrinsics.checkNotNull(currentView, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.CommonIconTemplate");
        C05WW c05ww = (C05WW) currentView;
        Animator animator = c05ww.a;
        if (animator != null) {
            animator.end();
            c05ww.a = null;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(c05ww, "rotation", Arrays.copyOf(new float[]{0.0f, 15.0f, -15.0f, 15.0f, -15.0f, 15.0f, -15.0f, 0.0f}, 8)).setDuration(700L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        ObjectAnimator objectAnimatorClone = duration.clone();
        Intrinsics.checkNotNullExpressionValue(objectAnimatorClone, "clone(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(duration);
        animatorSet.play(objectAnimatorClone).after(1000L);
        AnimatorUtilsKt.doOnEnd(animatorSet, new ALambdaS886S0100000_2(c05ww, 92));
        animatorSet.start();
        c05ww.a = animatorSet;
    }

    @Override // X.AbstractC1627750sLq, com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final void onDestroy() {
        C619000O9n c619000O9n;
        View viewLIZ;
        ViewGroup viewGroup;
        View viewLIZ2;
        ViewGroup viewGroup2;
        InterfaceC1614920s19 interfaceC1614920s19 = this.l;
        if (interfaceC1614920s19 != null && (viewLIZ2 = interfaceC1614920s19.LIZ()) != null) {
            ViewParent parent = viewLIZ2.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, viewLIZ2);
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLIZ2, null);
        }
        InterfaceC1614920s19 interfaceC1614920s192 = this.l;
        if (interfaceC1614920s192 != null) {
            interfaceC1614920s192.release();
        }
        this.l = null;
        this.n = null;
        C1627020sKf c1627020sKf = this.f3513m;
        if (c1627020sKf != null) {
            InterfaceC1614920s19 interfaceC1614920s193 = c1627020sKf.d;
            if (interfaceC1614920s193 != null && (viewLIZ = interfaceC1614920s193.LIZ()) != null) {
                ViewParent parent2 = viewLIZ.getParent();
                if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewLIZ);
                }
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLIZ, null);
            }
            InterfaceC1614920s19 interfaceC1614920s194 = c1627020sKf.d;
            if (interfaceC1614920s194 != null) {
                interfaceC1614920s194.release();
            }
            c1627020sKf.d = null;
        }
        C619740OCj c619740OCj = this.r;
        if (c619740OCj != null && (c619000O9n = c619740OCj.h) != null) {
            c619000O9n.LIZLLL();
        }
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public /* bridge */ /* synthetic */ InterfaceC1627490sLQ LJIIIIZZ(Object obj) {
        return LJJIJIL(((Number) obj).intValue());
    }

    public C05WW LJJIJIL(int i) {
        if (i == 0) {
            return LJJIJIIJI();
        }
        return null;
    }

    public final boolean LJJIIZI(String str) {
        try {
            if (UriUtils.optInteger(Uri.parse(str), "load_taro", 1) != 0) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.sho11.com73", "chdis4lotar1", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.AbstractC1627750sLq, com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final void LJIJ(int i) throws JSONException {
        if (this.l == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("id:");
            sb.append(this.j.LIZ);
            sb.append(",onShowTempState common icon modle is recycled");
            ALogger.i("CommonIconModel", StringBuilderCache.release(sb));
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "show");
        jSONObject.put("strategy", i);
        InterfaceC1614920s19 interfaceC1614920s19 = this.l;
        if (interfaceC1614920s19 != null) {
            interfaceC1614920s19.sendJsEvent("hybrid_tempShortTouch", jSONObject);
        }
    }

    public final void LJJIJ(final Function0 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        if (C1614510s0U.LIZ.getValue().booleanValue()) {
            GlobalHandler.post(CMCIdentifyGen.genRoomIdentify(this.k), new Runnable() { // from class: X.0JZi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function.invoke();
                }
            });
        } else {
            function.invoke();
        }
    }

    public final void LJJJI(boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("visible", z);
            InterfaceC1614920s19 interfaceC1614920s19 = this.l;
            if (interfaceC1614920s19 != null) {
                interfaceC1614920s19.sendJsEvent("H5_visibilityChange", jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.sho11.com73", "senvisjse", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final Map<String, Object> LJJJJ(ShortTouchArea shortTouchArea) {
        try {
            JSONObject jSONObjectLIZ = C916080Zpz.LIZ(shortTouchArea);
            jSONObjectLIZ.put("current_time", String.valueOf(TimeUtil.LIZJ()));
            return C916080Zpz.LIZLLL(jSONObjectLIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vie2.sho11.com73", "trenma", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("CommonIconModel", th);
            return null;
        }
    }

    public final String LJJIJIIJIL(String str) {
        String requestId;
        String idStr;
        String idString;
        IBaseUser owner;
        String str2 = "";
        if (str == null) {
            return "";
        }
        IRoom iRoom = (IRoom) this.k.get("data_room", (String) null);
        Uri.Builder builderAppendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("request_page", "top").appendQueryParameter("enter_from_merge", C18452074l.LIZJ()).appendQueryParameter("enter_method", C18452074l.LIZLLL()).appendQueryParameter("action_type", C18452074l.LIZIZ());
        if (iRoom == null || (requestId = iRoom.getRequestId()) == null) {
            requestId = "";
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("request_id", requestId);
        if (iRoom == null || (idStr = iRoom.getIdStr()) == null) {
            idStr = "";
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("room_id", idStr);
        if (iRoom == null || (owner = iRoom.getOwner()) == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("anchor_id", idString);
        String currentUserIdStr = C1684706by.LIZ().getCurrentUserIdStr();
        if (currentUserIdStr != null) {
            str2 = currentUserIdStr;
        }
        Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("user_id", str2).appendQueryParameter("mix_container_bid", "live_short_touch");
        Intrinsics.checkNotNullExpressionValue(builderAppendQueryParameter5, "appendQueryParameter(...)");
        String string = builderAppendQueryParameter5.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final JSONObject LJJJIL(ShortTouchArea shortTouchArea) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", shortTouchArea.LIZ);
        jSONObject.put("priority", shortTouchArea.LIZIZ);
        jSONObject.put("min_webcast_sdk_version", shortTouchArea.LIZJ);
        jSONObject.put("current_time", String.valueOf(TimeUtil.LIZJ()));
        jSONObject.put("short_touch_type", shortTouchArea.LIZLLL);
        if (shortTouchArea.LJFF != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("short_touch_url", shortTouchArea.LJFF.LIZ);
            jSONObject2.put("short_touch_fallback_url", shortTouchArea.LJFF.LIZIZ);
            jSONObject2.put("container_type", shortTouchArea.LJFF.LIZJ);
            jSONObject2.put("width", shortTouchArea.LJFF.LIZLLL);
            jSONObject2.put("height", shortTouchArea.LJFF.LJ);
            jSONObject2.put("img_url", shortTouchArea.LJFF.LJFF);
            jSONObject2.put("jump_schema", shortTouchArea.LJFF.LJII);
            jSONObject2.put("show_animation", shortTouchArea.LJFF.LJIIIIZZ);
            jSONObject2.put("animation_type", shortTouchArea.LJFF.LJIIIZ);
            if (shortTouchArea.LJFF.LJIIJJI != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = shortTouchArea.LJFF.LJIIJJI.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject2.put("sub_item_list", jSONArray);
            }
            jSONObject.put("short_touch_info", jSONObject2);
        }
        C266340APd c266340APd = shortTouchArea.LJI;
        if (c266340APd != null) {
            jSONObject.put("short_touch_big_card", C916080Zpz.LIZIZ(c266340APd));
        }
        Object obj = shortTouchArea.LJII;
        if (obj != null) {
            jSONObject.put("container_payload", obj);
        }
        String str = (String) this.k.get("data_pangle_scheme_params", "");
        if (str != null && str.length() > 0) {
            jSONObject.put("extra_pangle_params", str);
        }
        return jSONObject;
    }

    public final void LJJIJL(String str, final InterfaceC1627130sKq interfaceC1627130sKq) {
        C1486590ogA c1486590ogA = new C1486590ogA();
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        c1486590ogA.LJII((Activity) context, str, new IBaseBrowserService.PageFinishedListener() { // from class: X.0sKm
            @Override // com.bytedance.android.live.browser.IBaseBrowserService.PageFinishedListener
            public final void onPageFinished(WebView webView, String url) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                Intrinsics.checkNotNullParameter(url, "url");
                interfaceC1627130sKq.onLoadSuccess();
            }
        }, new IBaseBrowserService.PageErrorListener() { // from class: X.0sKh
            @Override // com.bytedance.android.live.browser.IBaseBrowserService.PageErrorListener
            public final void onReceiveError(WebView webView, String url, String msg) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(msg, "msg");
                int code = ActivityMonitor.ActivityStatusCode.UNKNOWN_CODE.getCode();
                ActivityHybridMonitor$ContainerType activityHybridMonitor$ContainerType = ActivityHybridMonitor$ContainerType.LYNX;
                C1626930sKW c1626930sKW = this.LIZ;
                C944770aaG.LIZIZ(code, "onFallback->onReceiveError", activityHybridMonitor$ContainerType, GeckoXAdapter.INVALID_BUCKET_ID, c1626930sKW.g, String.valueOf(c1626930sKW.u), url, null, 0L);
            }
        }, "");
        View viewLIZ = c1486590ogA.LIZ();
        if (viewLIZ != null) {
            viewLIZ.setBackgroundColor(0);
        }
        c1486590ogA.loadUrl(str);
        interfaceC1627130sKq.LIZIZ(c1486590ogA);
    }

    public final void LJJIL(String str, JSONObject jSONObject) {
        Object objCreateFailure;
        if (this.v.booleanValue()) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("event_name", str);
                jSONObject2.put("event_info", jSONObject);
                LiveTraceLogger.inst().LJIIL("ttlive_short_touch", jSONObject2);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vie2.sho11.com73", "l", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
            }
            Result.m1865boximpl(objCreateFailure);
            return;
        }
        HashMap map = new HashMap();
        map.put("event_name", str);
        map.put("event_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        LiveTraceLogger.inst().LJIIJJI("ttlive_short_touch", map);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00db, code lost:
    
        if ((!r0) == false) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b  */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.0sKY] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1627450sLM LJIJJ(java.lang.Object r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1626930sKW.LJIJJ(java.lang.Object, java.lang.Object):X.0sLM");
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final void LJJII(Object obj, Object obj2, InterfaceC1627490sLQ interfaceC1627490sLQ) {
        if (((Number) obj2).intValue() == 2) {
            LJJIIJZLJL();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1626930sKW(ShortTouchArea info, DataCenter dataCenter, int i) {
        int iLJIIJ;
        super(Integer.valueOf(i), info.LIZ);
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.j = info;
        this.k = dataCenter;
        C266370APg c266370APg = info.LJFF;
        if (c266370APg != null) {
            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(c266370APg.LIZLLL);
        } else {
            iLJIIJ = 0;
        }
        this.s = iLJIIJ;
        C266370APg c266370APg2 = info.LJFF;
        this.f3514t = c266370APg2 != null ? UtilityKotlinExtentionsKt.LJIIJ(c266370APg2.LJ) : 0;
        this.v = C1414440mnn.LIZ.getValue();
    }

    public void LJJIJLIJ(int i, final String url, final String fallbackUrl, final C1626940sKX callback) {
        AbsJsb2MethodFinder absJsb2MethodFinderProvideJsb2MethodFinder;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fallbackUrl, "fallbackUrl");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (i == 1) {
            if (C1408270mdq.LIZ.getValue().booleanValue()) {
                C1615240s1f c1615240s1f = this.q;
                if (c1615240s1f != null) {
                    c1615240s1f.LIZLLL("CREATE_HYBRID_VIEW_START");
                }
                C1615240s1f c1615240s1f2 = this.q;
                if (c1615240s1f2 != null) {
                    c1615240s1f2.LJIIIIZZ = "LYNX";
                }
                ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).initAnnie();
                C1486590ogA c1486590ogA = new C1486590ogA();
                Context activity = getContext();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
                Map<String, Object> mapLJJJJ = LJJJJ(this.j);
                LJJIIZI(url);
                LynxThreadStrategy threadStrategy = LynxThreadStrategy.ALL_ON_UI;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(threadStrategy, "threadStrategy");
                Uri uriLJIIJJI = C1486590ogA.LJIIJJI(AnnieHelper.createLynxSchemeByUrl(url), url);
                uriLJIIJJI.buildUpon().appendQueryParameter("lynx_thread", "0");
                IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBaseBrowserService.class);
                AnnieXLynxView annieXLynxViewCreateLynxView = null;
                if (iBaseBrowserService != null) {
                    absJsb2MethodFinderProvideJsb2MethodFinder = iBaseBrowserService.provideJsb2MethodFinder();
                } else {
                    absJsb2MethodFinderProvideJsb2MethodFinder = null;
                }
                c1486590ogA.LJ = absJsb2MethodFinderProvideJsb2MethodFinder;
                AnnieXLynxModel annieXLynxModelLJIIIIZZ = c1486590ogA.LJIIIIZZ(uriLJIIJJI, url, mapLJJJJ);
                if (annieXLynxModelLJIIIIZZ != null) {
                    annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, activity, annieXLynxModelLJIIIIZZ);
                }
                c1486590ogA.LIZIZ = annieXLynxViewCreateLynxView;
                AbsJsb2MethodFinder absJsb2MethodFinder = c1486590ogA.LJ;
                if (absJsb2MethodFinder != null && annieXLynxViewCreateLynxView != null) {
                    annieXLynxViewCreateLynxView.addCustomMethodFinder(absJsb2MethodFinder, 0);
                }
                C1615240s1f c1615240s1f3 = this.q;
                if (c1615240s1f3 != null) {
                    c1615240s1f3.LIZLLL("CREATE_HYBRID_VIEW_END");
                }
                callback.LIZIZ(c1486590ogA);
                LJJIJ(new ALambdaS25S2300000_32(this, c1486590ogA, url, fallbackUrl, callback, 0));
                return;
            }
            C1615240s1f c1615240s1f4 = this.q;
            if (c1615240s1f4 != null) {
                c1615240s1f4.LIZLLL("CREATE_HYBRID_VIEW_START");
            }
            C1615240s1f c1615240s1f5 = this.q;
            if (c1615240s1f5 != null) {
                c1615240s1f5.LJIIIIZZ = "LYNX";
            }
            C1486590ogA c1486590ogA2 = new C1486590ogA();
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            LJJIIZI(url);
            c1486590ogA2.LIZJ((Activity) context, url, LynxThreadStrategy.ALL_ON_UI, new C1486500og1() { // from class: X.0sKb
                @Override // X.C1486500og1
                public final void LIZ() {
                    TransmitHandler transmitHandler = new TransmitHandler();
                    QmiHandler.setName2(transmitHandler, "CommonIconModel$loadHybridComponent$2_onFallback");
                    final C1626930sKW c1626930sKW = this.LIZ;
                    final String str = fallbackUrl;
                    final InterfaceC1627130sKq interfaceC1627130sKq = callback;
                    transmitHandler.post(new Runnable() { // from class: X.0sKk
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c1626930sKW.LJJIJL(str, interfaceC1627130sKq);
                            C944770aaG.LIZ(ActivityMonitor.ActivityStatusCode.SUCCESS.getCode(), Integer.valueOf(c1626930sKW.g), String.valueOf(c1626930sKW.u), str);
                        }
                    });
                    int code = ActivityMonitor.ActivityStatusCode.UNKNOWN_CODE.getCode();
                    ActivityHybridMonitor$ContainerType activityHybridMonitor$ContainerType = ActivityHybridMonitor$ContainerType.LYNX;
                    C1626930sKW c1626930sKW2 = this.LIZ;
                    C944770aaG.LIZIZ(code, "onFallback", activityHybridMonitor$ContainerType, GeckoXAdapter.INVALID_BUCKET_ID, c1626930sKW2.g, String.valueOf(c1626930sKW2.u), url, null, 0L);
                }

                @Override // X.C1486500og1
                public final void LJFF(View lynxView) {
                    Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                    callback.onLoadSuccess();
                    this.LIZ.LJJJI(true);
                    C1615240s1f c1615240s1f6 = this.LIZ.q;
                    if (c1615240s1f6 != null) {
                        c1615240s1f6.LIZLLL("ON_PAGE_FINISHED");
                        if (c1615240s1f6.LIZLLL == 2) {
                            c1615240s1f6.LJI();
                        }
                    }
                }
            });
            C1615240s1f c1615240s1f6 = this.q;
            if (c1615240s1f6 != null) {
                c1615240s1f6.LIZLLL("CREATE_HYBRID_VIEW_END");
            }
            LJJIJ(new ALambdaS25S2300000_32(this, c1486590ogA2, url, callback, fallbackUrl, 1));
            return;
        }
        C1615240s1f c1615240s1f7 = this.q;
        if (c1615240s1f7 != null) {
            c1615240s1f7.LIZLLL("CREATE_HYBRID_VIEW_START");
        }
        C1615240s1f c1615240s1f8 = this.q;
        if (c1615240s1f8 != null) {
            c1615240s1f8.LJIIIIZZ = "H5";
        }
        C1486590ogA c1486590ogA3 = new C1486590ogA();
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
        c1486590ogA3.LJII((Activity) context2, url, new IBaseBrowserService.PageFinishedListener() { // from class: X.0sKi
            @Override // com.bytedance.android.live.browser.IBaseBrowserService.PageFinishedListener
            public final void onPageFinished(WebView webView, String url2) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                Intrinsics.checkNotNullParameter(url2, "url");
                callback.onLoadSuccess();
                this.LJJJI(true);
                C1615240s1f c1615240s1f9 = this.q;
                if (c1615240s1f9 != null) {
                    c1615240s1f9.LIZLLL("ON_PAGE_FINISHED");
                    if (c1615240s1f9.LIZLLL == 2) {
                        c1615240s1f9.LJI();
                    }
                }
            }
        }, new IBaseBrowserService.PageErrorListener() { // from class: X.0sKg
            @Override // com.bytedance.android.live.browser.IBaseBrowserService.PageErrorListener
            public final void onReceiveError(WebView webView, String url2, String msg) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                Intrinsics.checkNotNullParameter(url2, "url");
                Intrinsics.checkNotNullParameter(msg, "msg");
                int code = ActivityMonitor.ActivityStatusCode.UNKNOWN_CODE.getCode();
                ActivityHybridMonitor$ContainerType activityHybridMonitor$ContainerType = ActivityHybridMonitor$ContainerType.WEB;
                C1626930sKW c1626930sKW = this.LIZ;
                C944770aaG.LIZIZ(code, "onReceiveError", activityHybridMonitor$ContainerType, GeckoXAdapter.INVALID_BUCKET_ID, c1626930sKW.g, String.valueOf(c1626930sKW.u), url2, null, 0L);
            }
        }, "a100.a100.a113.a100");
        View viewLIZ = c1486590ogA3.LIZ();
        if (viewLIZ != null) {
            viewLIZ.setBackgroundColor(0);
        }
        C1615240s1f c1615240s1f9 = this.q;
        if (c1615240s1f9 != null) {
            c1615240s1f9.LIZLLL("CREATE_HYBRID_VIEW_END");
        }
        LJJIJ(new ALambdaS98S1300000_32(this, c1486590ogA3, url, callback, 1));
    }
}
