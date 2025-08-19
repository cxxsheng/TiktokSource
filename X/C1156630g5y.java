package X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi;
import com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo;
import com.bytedance.ug.sdk.luckycat.impl.lynx.CloseType;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.luckycat.impl.model.ContainerType;
import com.bytedance.ug.sdk.luckycat.impl.model.PageLoadReason;
import com.bytedance.ug.sdk.luckycat.impl.model.SchemaUIConfig;
import com.bytedance.ug.sdk.luckycat.service.flower.IFlowerService;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0g5y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1156630g5y extends Fragment implements InterfaceC1150110fvS, InterfaceC1152050fya, SceneInterface {
    public FrameLayout c;
    public View d;
    public String e;
    public Uri f;
    public String g;
    public JSONObject h;
    public InterfaceC1155450g44 k;
    public boolean o;
    public final HandlerC1150100fvR p;
    public final C1157710g7i q;
    public boolean r;
    public final long s;

    /* renamed from: t, reason: collision with root package name */
    public long f2963t;
    public boolean u;
    public double v;
    public int w;
    public final Bundle j = new Bundle();
    public final Map<String, Object> l = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public final int f2962m = -1;
    public final int n = -1;

    public void _$_clearFindViewByIdCache() {
    }

    @Override // X.InterfaceC1152050fya
    public final void close(CloseType closeType) {
    }

    @Override // X.InterfaceC1152050fya
    public boolean enableAutoRetry() {
        return false;
    }

    @Override // X.InterfaceC1152050fya
    public final String getContainerID() {
        return "";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/ug/sdk/luckycat/impl/lynx/LuckyCatBulletFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LuckyCatBulletFragment";
    }

    @Override // X.InterfaceC1150110fvS
    public final void handleMsg(Message message) {
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public Map<String, Object> vV() {
        return null;
    }

    @Override // X.InterfaceC1152050fya
    public final String getCurrentUrl() {
        return this.g;
    }

    @Override // X.InterfaceC1152050fya
    public final Bundle getExtra() {
        return this.j;
    }

    @Override // X.InterfaceC1152050fya
    public InterfaceC1155450g44 getLuckyCatView() {
        return this.k;
    }

    @Override // X.InterfaceC1152050fya
    public final String getSchema() {
        return this.e;
    }

    @Override // X.InterfaceC1152050fya
    public final C1157710g7i getViewPageHook() {
        return this.q;
    }

    @Override // X.InterfaceC1152050fya
    public final boolean isPageVisible() {
        return this.o;
    }

    @Override // X.InterfaceC1152050fya
    public final boolean isTab() {
        return this.r;
    }

    @Override // X.InterfaceC1152050fya
    public final boolean isThisFragmentSelected() {
        return false;
    }

    @Override // X.InterfaceC1152050fya
    public final boolean isDebug() {
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        return luckyCatConfigManager.isDebug();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        InterfaceC1155450g44 interfaceC1155450g44 = this.k;
        if (interfaceC1155450g44 != null) {
            interfaceC1155450g44.LIZJ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C0WWY.LIZJ(this);
        QmiHandler.removeCallbacksAndMessages2(this.p, null);
        InterfaceC1155450g44 interfaceC1155450g44 = this.k;
        if (interfaceC1155450g44 != null) {
            interfaceC1155450g44.destroy();
        }
        this.c = null;
        this.k = null;
        this.d = null;
    }

    public final void uV() {
        View realView;
        C1160410gC4.LIZJ("LuckyCatBulletFragment", "addMatchParentContainerView");
        InterfaceC1155450g44 interfaceC1155450g44 = this.k;
        if (interfaceC1155450g44 != null && (realView = interfaceC1155450g44.getRealView()) != null) {
            FrameLayout frameLayout = this.c;
            if (frameLayout != null) {
                frameLayout.addView(realView, new FrameLayout.LayoutParams(-1, -1));
            }
            realView.setId(R.id.p_p_res_0x7f0a6bd4);
            SceneContextHookUtil.setViewInvokePoint(realView, "com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatBulletFragment.initLynxView()");
        }
    }

    public C1156630g5y() {
        HandlerC1150100fvR handlerC1150100fvR = new HandlerC1150100fvR(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(handlerC1150100fvR, "LuckyCatBulletFragment_<init>_mainHandler");
        this.p = handlerC1150100fvR;
        this.q = new C1157710g7i(this);
        this.s = -1L;
        this.f2963t = -1L;
        this.u = true;
        this.w = -1;
        this.s = System.currentTimeMillis();
    }

    @Override // X.InterfaceC1152050fya
    public final void onPageReady(boolean z) {
        C1160410gC4.LIZJ("LuckycatBulletContainer", "onPageReady");
    }

    public static double wV(Context context) {
        if (context != null) {
            Object systemService = context.getSystemService("window");
            if (!(systemService instanceof WindowManager)) {
                systemService = null;
            }
            WindowManager windowManager = (WindowManager) systemService;
            if (windowManager != null) {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Intrinsics.checkExpressionValueIsNotNull(defaultDisplay, "wm.defaultDisplay");
                defaultDisplay.getMetrics(new DisplayMetrics());
                return Math.sqrt(Math.pow(r8.widthPixels / r8.xdpi, 2.0d) + Math.pow(r8.heightPixels / r8.ydpi, 2.0d));
            }
            return 0.0d;
        }
        return 0.0d;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean z;
        Resources resources;
        Configuration configuration;
        super.onCreate(bundle);
        if (bundle == null) {
            z = true;
        } else {
            z = false;
        }
        this.u = z;
        if (!z) {
            C1157710g7i c1157710g7i = this.q;
            c1157710g7i.h = true;
            PageInfo pageInfo = c1157710g7i.c;
            if (pageInfo != null) {
                pageInfo.LJIIZILJ = true;
            }
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (resources = activity.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
            this.w = configuration.orientation;
        }
        this.v = wV(getContext());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate, lastOrientation=");
        sb.append(this.w);
        sb.append(", lastScreenInches = ");
        sb.append(this.v);
        C1160410gC4.LIZJ("LuckyCatBulletFragment", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1152050fya
    public final void loadUrl(PageLoadReason pageLoadReason) throws JSONException {
        String str;
        long currentTimeStamp;
        Set<String> queryParameterNames;
        InterfaceC1157170g6q interfaceC1157170g6q;
        String queryParameter;
        C1160410gC4.LIZJ("LuckycatBulletContainer", "开始加载url");
        C1155410g40 c1155410g40 = C1155410g40.b;
        Context context = getContext();
        String str2 = this.e;
        String str3 = pageLoadReason.reason;
        Intrinsics.checkExpressionValueIsNotNull(str3, "reason.reason");
        c1155410g40.injectBulletTracertCategory(context, str2, "lucky_load_reason", str3);
        Context context2 = getContext();
        String str4 = this.e;
        JSONObject jSONObject = null;
        try {
            Uri uri = Uri.parse(str4);
            if (uri != null) {
                queryParameter = uri.getQueryParameter("bullet_first_load_task_tab");
            } else {
                queryParameter = null;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.ly.luc2", "isfirlo", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!Intrinsics.areEqual(queryParameter, ProfileManager.VERSION)) {
            str = "tab";
        } else {
            str = "tab_first";
        }
        c1155410g40.injectBulletTracertCategory(context2, str4, "lucky_page_type", str);
        String str5 = this.e;
        if (str5 != null && (interfaceC1157170g6q = (InterfaceC1157170g6q) UgServiceMgr.get(InterfaceC1157170g6q.class)) != null) {
            jSONObject = interfaceC1157170g6q.getInjectData(str5, false);
        }
        InterfaceC1155450g44 interfaceC1155450g44 = this.k;
        if (interfaceC1155450g44 != null) {
            JSONObject jSONObjectLIZIZ = C451001iT.LIZIZ(C451001iT.LIZ(jSONObject), this.h);
            Intrinsics.checkExpressionValueIsNotNull(jSONObjectLIZIZ, "JsonUtils.mergeJSONObjec…jectData), extraInitData)");
            interfaceC1155450g44.LIZ(jSONObjectLIZIZ);
        }
        this.q.LJIIZILJ("all", "success");
        C1160410gC4.LIZJ("LuckycatBulletContainer", "start set global props");
        Map<String, Object> map = this.l;
        IFlowerService iFlowerService = (IFlowerService) UgServiceMgr.get(IFlowerService.class);
        if (iFlowerService != null) {
            map.putAll(iFlowerService.getGlobalProperties(getActivity()));
        }
        ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
        if (iLuckyDogService != null) {
            currentTimeStamp = iLuckyDogService.getCurrentTimeStamp();
        } else {
            currentTimeStamp = 0;
        }
        map.put("currentTime", Long.valueOf(currentTimeStamp / 1000));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Uri uri2 = this.f;
        if (uri2 != null && (queryParameterNames = uri2.getQueryParameterNames()) != null) {
            for (String str6 : queryParameterNames) {
                if (str6 != null && !StringsKt__StringsKt.isBlank(str6)) {
                    linkedHashMap.put(str6, uri2.getQueryParameter(str6));
                }
            }
        }
        if (this.g != null && (!StringsKt__StringsKt.isBlank(r0))) {
            Uri uri3 = Uri.parse(this.g);
            Intrinsics.checkExpressionValueIsNotNull(uri3, "uri");
            Set<String> queryParameterNames2 = uri3.getQueryParameterNames();
            if (queryParameterNames2 != null) {
                for (String str7 : queryParameterNames2) {
                    if (str7 != null && !StringsKt__StringsKt.isBlank(str7)) {
                        linkedHashMap.put(str7, uri3.getQueryParameter(str7));
                    }
                }
            }
        }
        map.put("queryItems", linkedHashMap);
        map.putAll(C1155430g42.LIZIZ.generateLynxGlobalProperties(getActivity()));
        Map<String, Object> mapVV = vV();
        if (mapVV != null) {
            this.l.putAll(mapVV);
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkExpressionValueIsNotNull(itKeys, "data.keys()");
        while (itKeys.hasNext()) {
            String it = itKeys.next();
            Map<String, Object> map2 = this.l;
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            map2.put(it, jSONObject.opt(it));
        }
        int i = this.f2962m;
        if (i != -1) {
            this.l.put("lynxview_width", Integer.valueOf(i));
        }
        int i2 = this.n;
        if (i2 != -1) {
            this.l.put("lynxview_height", Integer.valueOf(i2));
        }
        InterfaceC1155450g44 interfaceC1155450g442 = this.k;
        if (interfaceC1155450g442 != null) {
            interfaceC1155450g442.setGlobalProps(this.l);
        }
        String str8 = this.e;
        if (str8 != null && (!StringsKt__StringsKt.isBlank(str8))) {
            InterfaceC1155450g44 interfaceC1155450g443 = this.k;
            if (interfaceC1155450g443 != null) {
                interfaceC1155450g443.loadUrl(str8);
            }
            Uri uri4 = this.f;
            if ((uri4 == null || !uri4.getBooleanQueryParameter("disable_prefetch", false)) && !LuckyCatConfigManager.getInstance().useBulletPrefetch(str8)) {
                InterfaceC1157240g6x interfaceC1157240g6x = (InterfaceC1157240g6x) UgServiceMgr.get(InterfaceC1157240g6x.class);
                if (interfaceC1157240g6x != null) {
                    interfaceC1157240g6x.LIZIZ(C1155470g46.LJFF(str8));
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("disable prefetch. schema = ");
            sb.append(this.e);
            C1160410gC4.LIZJ("LuckyCatBulletFragment", StringBuilderCache.release(sb));
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        View realView;
        final View realView2;
        super.onConfigurationChanged(configuration);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConfigurationChanged, lastOrientation=");
        sb.append(this.w);
        sb.append(", lastScreenInches = ");
        sb.append(this.v);
        sb.append(", newOrientation=");
        sb.append(configuration.orientation);
        sb.append(", newScreenInches=");
        sb.append(wV(getContext()));
        C1160410gC4.LIZJ("LuckyCatBulletFragment", StringBuilderCache.release(sb));
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        if (!luckyCatSettingsManger.LJI()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onConfigurationChanged, settings enablePadAdapter=");
            sb2.append(luckyCatSettingsManger.LJI());
            C1160410gC4.LIZJ("LuckyCatBulletFragment", StringBuilderCache.release(sb2));
            return;
        }
        if (configuration.orientation == this.w && Math.abs(wV(getContext()) - this.v) <= 0.1d) {
            C1160410gC4.LIZJ("LuckyCatBulletFragment", "orientation and ScreenInches are not change");
            return;
        }
        if (C0WQZ.LIZ(this.e)) {
            final Pair pairLIZIZ = C0WQZ.LIZIZ(getContext(), this.e);
            if (pairLIZIZ != null && ((Number) pairLIZIZ.getFirst()).intValue() != 0 && ((Number) pairLIZIZ.getSecond()).intValue() != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("viewInfo=");
                sb3.append(((Number) pairLIZIZ.getFirst()).intValue());
                sb3.append(", ");
                sb3.append(((Number) pairLIZIZ.getSecond()).intValue());
                C1160410gC4.LIZJ("LuckyCatBulletFragment", StringBuilderCache.release(sb3));
                InterfaceC1155450g44 interfaceC1155450g44 = this.k;
                if (interfaceC1155450g44 != null && (realView2 = interfaceC1155450g44.getRealView()) != null) {
                    ViewGroup.LayoutParams layoutParams = realView2.getLayoutParams();
                    if (layoutParams != null) {
                        final FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("setLynxViewSize, preWidth=");
                        sb4.append(layoutParams2.width);
                        sb4.append(", preHeight=");
                        sb4.append(layoutParams2.height);
                        C1160410gC4.LIZJ("LuckyCatBulletFragment", StringBuilderCache.release(sb4));
                        layoutParams2.width = ((Number) pairLIZIZ.getFirst()).intValue();
                        layoutParams2.height = ((Number) pairLIZIZ.getSecond()).intValue();
                        layoutParams2.gravity = 17;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(realView2, layoutParams2);
                        TimonTransmit.android_view_View_post(realView2, new Runnable() { // from class: X.0XWm
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws NoSuchMethodException, SecurityException {
                                IKitViewService kitView;
                                View viewRealView;
                                View view = realView2;
                                if (!(view instanceof BulletCardView)) {
                                    view = null;
                                }
                                BulletCardView bulletCardView = (BulletCardView) view;
                                if (bulletCardView != null && (kitView = bulletCardView.getKitView()) != null && (viewRealView = kitView.realView()) != null) {
                                    try {
                                        Class<?> cls = viewRealView.getClass();
                                        Class<?> cls2 = Integer.TYPE;
                                        Method declaredMethod = cls.getDeclaredMethod("updateScreenMetrics", cls2, cls2);
                                        Intrinsics.checkExpressionValueIsNotNull(declaredMethod, "lynxView.javaClass.getDe…                        )");
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, viewRealView, new Object[]{pairLIZIZ.getFirst(), pairLIZIZ.getSecond()});
                                        viewRealView.requestLayout();
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ly.LuckyCatBulletFragment$padAdapterChangeLayout$$inlined$let$lambda$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                        C1160410gC4.LIZJ("LuckyCatBulletFragment", "onConfigurationChanged, not found updateScreenMetrics");
                                        View view2 = realView2;
                                        FrameLayout.LayoutParams layoutParams3 = layoutParams2;
                                        layoutParams3.width = -1;
                                        layoutParams3.height = -1;
                                        view2.requestLayout();
                                    }
                                }
                            }
                        });
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    }
                }
            }
        } else {
            C1160410gC4.LIZJ("LuckyCatBulletFragment", "onConfigurationChanged not enable adapter pad");
            InterfaceC1155450g44 interfaceC1155450g442 = this.k;
            if (interfaceC1155450g442 != null && (realView = interfaceC1155450g442.getRealView()) != null) {
                ViewGroup.LayoutParams layoutParams3 = realView.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.width = -1;
                    layoutParams3.height = -1;
                }
                realView.requestLayout();
            }
        }
        this.w = configuration.orientation;
        this.v = wV(getContext());
    }

    public final void xV(PageLoadReason pageLoadReason) {
        final Pair pairLIZIZ;
        final View realView;
        String strRelease;
        InterfaceC1155450g44 lynxView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepareEnvAndLoadPage, reason=");
        sb.append(pageLoadReason);
        C1160410gC4.LIZJ("LuckycatBulletContainer", StringBuilderCache.release(sb));
        C1160410gC4.LIZJ("LuckycatBulletContainer", "onEnvReady");
        if (this.k == null && getContext() != null) {
            FragmentActivity activity = getActivity();
            View view = null;
            if (activity != null && this.c != null) {
                ILuckyCatBulletApi iLuckyCatBulletApiLIZ = C1155410g40.b.LIZ();
                if (iLuckyCatBulletApiLIZ != null) {
                    lynxView = iLuckyCatBulletApiLIZ.getLynxView(activity, this.q);
                } else {
                    lynxView = null;
                }
                this.k = lynxView;
            }
            InterfaceC1155450g44 interfaceC1155450g44 = this.k;
            if (interfaceC1155450g44 != null) {
                interfaceC1155450g44.initView();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("settings enable=");
            LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
            sb2.append(luckyCatSettingsManger.LJI());
            sb2.append(", schema enable=");
            sb2.append(C0WQZ.LIZ(this.e));
            C1160410gC4.LIZJ("LuckyCatBulletFragment", StringBuilderCache.release(sb2));
            if (luckyCatSettingsManger.LJI() && C0WQZ.LIZ(this.e) && (pairLIZIZ = C0WQZ.LIZIZ(getContext(), this.e)) != null && ((Number) pairLIZIZ.getFirst()).intValue() != 0 && ((Number) pairLIZIZ.getSecond()).intValue() != 0) {
                InterfaceC1155450g44 interfaceC1155450g442 = this.k;
                if (interfaceC1155450g442 != null && (realView = interfaceC1155450g442.getRealView()) != null) {
                    FrameLayout frameLayout = this.c;
                    if (frameLayout != null) {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(((Number) pairLIZIZ.getFirst()).intValue(), ((Number) pairLIZIZ.getSecond()).intValue());
                        layoutParams.gravity = 17;
                        frameLayout.addView(realView, layoutParams);
                    }
                    String queryParameter = Uri.parse(this.e).getQueryParameter("container_bg_color");
                    if (queryParameter != null) {
                        try {
                            if (StringsKt__StringsJVMKt.startsWith$default(queryParameter, "#", false, 2, null)) {
                                strRelease = queryParameter.substring(1);
                                Intrinsics.checkExpressionValueIsNotNull(strRelease, "(this as java.lang.String).substring(startIndex)");
                            } else {
                                strRelease = queryParameter;
                            }
                            int length = strRelease.length();
                            if (length != 3) {
                                if (length != 6) {
                                    if (length == 8) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("#");
                                        sb3.append(StringsKt___StringsKt.takeLast(strRelease, 2));
                                        sb3.append(StringsKt___StringsKt.dropLast(strRelease, 2));
                                        strRelease = StringBuilderCache.release(sb3);
                                    }
                                } else {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("#FF");
                                    sb4.append(strRelease);
                                    strRelease = StringBuilderCache.release(sb4);
                                }
                            } else {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("#FF");
                                sb5.append(strRelease.charAt(0));
                                sb5.append(strRelease.charAt(0));
                                sb5.append(strRelease.charAt(1));
                                sb5.append(strRelease.charAt(1));
                                sb5.append(strRelease.charAt(2));
                                sb5.append(strRelease.charAt(2));
                                strRelease = StringBuilderCache.release(sb5);
                            }
                            Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strRelease));
                            if (numValueOf != null) {
                                int iIntValue = numValueOf.intValue();
                                FrameLayout frameLayout2 = this.c;
                                if (frameLayout2 != null) {
                                    frameLayout2.setBackgroundColor(iIntValue);
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ly.luc2", "gcon4bgcol", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("getContainerBgColor error, container_bg_color=");
                            sb6.append(queryParameter);
                            C1160410gC4.LIZJ("LuckyCatBulletFragment", StringBuilderCache.release(sb6));
                        }
                    }
                    realView.setId(R.id.p_p_res_0x7f0a6bd4);
                    SceneContextHookUtil.setViewInvokePoint(realView, "com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatBulletFragment.initLynxView()");
                    if (realView instanceof BulletCardView) {
                        view = realView;
                    }
                    BulletCardView bulletCardView = (BulletCardView) view;
                    if (bulletCardView != null) {
                        bulletCardView.addLifeCycleListener(new IBulletLifeCycle.Base() { // from class: X.0g4V
                            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) throws NoSuchMethodException, SecurityException {
                                IKitViewService kitView;
                                View viewRealView;
                                View realView2;
                                View realView3;
                                super.onKitViewCreate(uri, iKitViewService);
                                if (((Number) pairLIZIZ.getFirst()).intValue() != 0 && ((Number) pairLIZIZ.getSecond()).intValue() != 0) {
                                    View view2 = realView;
                                    ViewGroup.LayoutParams layoutParams2 = null;
                                    if (!(view2 instanceof BulletCardView)) {
                                        view2 = null;
                                    }
                                    BulletCardView bulletCardView2 = (BulletCardView) view2;
                                    if (bulletCardView2 != null && (kitView = bulletCardView2.getKitView()) != null && (viewRealView = kitView.realView()) != null) {
                                        try {
                                            Class<?> cls = viewRealView.getClass();
                                            Class<?> cls2 = Integer.TYPE;
                                            Method declaredMethod = cls.getDeclaredMethod("updateScreenMetrics", cls2, cls2);
                                            Intrinsics.checkExpressionValueIsNotNull(declaredMethod, "realLynxView.javaClass.g…ss.java, Int::class.java)");
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, viewRealView, new Object[]{pairLIZIZ.getFirst(), pairLIZIZ.getSecond()});
                                            viewRealView.requestLayout();
                                        } catch (Exception e2) {
                                            CatcherTrace.reportThrowable(e2, "c.b.ug.sd.lu.im.ly.LuckyCatBulletFragment$initLynxView$$inlined$apply$lambda$1", "okivc", "java/lang/Exception", ProfileManager.VERSION);
                                            C1160410gC4.LIZJ("LuckyCatBulletFragment", "initLynxView,not found updateScreenMetrics");
                                            InterfaceC1155450g44 interfaceC1155450g443 = this.k;
                                            if (interfaceC1155450g443 != null && (realView3 = interfaceC1155450g443.getRealView()) != null && (layoutParams2 = realView3.getLayoutParams()) != null) {
                                                layoutParams2.width = -1;
                                                layoutParams2.height = -1;
                                            }
                                            InterfaceC1155450g44 interfaceC1155450g444 = this.k;
                                            if (interfaceC1155450g444 != null && (realView2 = interfaceC1155450g444.getRealView()) != null) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(realView2, layoutParams2);
                                            }
                                        }
                                    }
                                }
                            }
                        });
                    }
                }
            } else {
                uV();
            }
            View view2 = this.d;
            if (view2 != null) {
                view2.bringToFront();
            }
        }
        loadUrl(pageLoadReason);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        long jLongValue;
        PageLoadReason pageLoadReason;
        String string;
        String str;
        Object objCreateFailure;
        super.onViewCreated(view, bundle);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fqe);
        Bundle arguments = getArguments();
        boolean zBooleanValue = true;
        if (arguments != null) {
            if (this.u) {
                string = arguments.getString("luckycat_lynx_bundle_scheme");
            } else {
                try {
                    Uri.Builder builderBuildUpon = Uri.parse(arguments.getString("luckycat_lynx_bundle_scheme")).buildUpon();
                    if (this.u) {
                        str = "0";
                    } else {
                        str = ProfileManager.VERSION;
                    }
                    string = builderBuildUpon.appendQueryParameter("is_recovered_page", str).toString();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.ly.luc2", "ind", "java/lang/Throwable", ProfileManager.VERSION);
                    string = arguments.getString("luckycat_lynx_bundle_scheme");
                }
            }
            this.e = string;
            try {
                objCreateFailure = Uri.parse(string);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.im.ly.luc2", "ind", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            this.f = (Uri) objCreateFailure;
            this.g = C0WOD.LIZ(this.e);
            String string2 = arguments.getString("luckycat_init_data");
            if (string2 != null && (!TextUtils.isEmpty(string2))) {
                try {
                    this.h = new JSONObject(string2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ly.luc2", "ind", "org/json/JSONException", ProfileManager.VERSION);
                    e.getMessage();
                }
            }
            boolean z = arguments.getSerializable("luckycat_schema_ui_config") instanceof SchemaUIConfig;
            this.f2963t = arguments.getLong("activity_create_timestamp", -1L);
        }
        C1157710g7i c1157710g7i = this.q;
        if (c1157710g7i != null) {
            boolean z2 = this.r;
            ContainerType containerType = ContainerType.LYNX;
            c1157710g7i.e = z2;
            c1157710g7i.g = containerType;
        }
        Bundle bundle2 = this.j;
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(luckyCatSettingsManger, "LuckyCatSettingsManger.getInstance()");
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("common", "lynx_auto_retry_interval");
        if (objLJIIJ instanceof Long) {
            jLongValue = ((Long) objLJIIJ).longValue();
        } else {
            jLongValue = 20000;
        }
        bundle2.putLong("auto_retry_interval", jLongValue);
        Bundle bundle3 = this.j;
        Object objLJIIJ2 = luckyCatSettingsManger.LJIIJ("common", "enable_lynx_hybrid_monitor");
        if (objLJIIJ2 instanceof Boolean) {
            zBooleanValue = ((Boolean) objLJIIJ2).booleanValue();
        }
        bundle3.putBoolean("enable_hybrid_monitor", zBooleanValue);
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        C1158610g9A appExtraConfig = luckyCatConfigManager.getAppExtraConfig();
        if (appExtraConfig != null) {
            this.j.putBoolean("enable_load_timeout", appExtraConfig.LJJIFFI);
            this.j.putLong("load_timeout", appExtraConfig.LJJI * 1000);
        }
        if (this.r) {
            pageLoadReason = PageLoadReason.TAB_CLICK;
        } else {
            pageLoadReason = PageLoadReason.NEW_PAGE;
        }
        xV(pageLoadReason);
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.s;
            if (j != -1) {
                jSONObject.put("fragment_create_duration", jCurrentTimeMillis - j);
            }
            long j2 = this.f2963t;
            if (j2 != -1) {
                long j3 = this.s;
                if (j3 > j2) {
                    jSONObject.put("activity_create_duration", j3 - j2);
                }
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.ug.sd.lu.im.ly.luc2", "gcon4crdu", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (this.u) {
            this.q.LIZIZ(jSONObject);
        } else {
            C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_bullet_recreate", null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        FrameLayout frameLayout = this.c;
        Object obj = null;
        if (frameLayout == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2356, viewGroup, false);
            if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = null;
            }
            ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            if (viewGroup2 instanceof FrameLayout) {
                obj = viewGroup2;
            }
            this.c = (FrameLayout) obj;
        } else {
            try {
                ViewParent parent = frameLayout.getParent();
                if (parent != null) {
                    if (parent instanceof ViewGroup) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.c);
                    }
                    obj = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(obj);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.ly.luc2", "ocv", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return this.c;
    }
}
