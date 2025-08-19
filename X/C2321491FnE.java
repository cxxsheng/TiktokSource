package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.live.lynx.api.ILiveLocalLifeLynxService;
import com.ss.android.ugc.aweme.live.lynx.impl.LiveLocalLifeLynxServiceImpl;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1FnE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321491FnE extends FrameLayout {
    public String a;
    public InterfaceC2321501FnF b;
    public final Map<String, Object> c;
    public final boolean d;
    public final int e;
    public final int f;
    public Map<String, Object> g;
    public InterfaceC2321521FnH h;
    public final long i;
    public int j;
    public List<AbstractC1510540pIn> k;
    public List<AbstractC1510460pIf> l;

    /* renamed from: m, reason: collision with root package name */
    public String f4881m;
    public final C2321511FnG n;

    public final Map<String, Object> getData() {
        return this.g;
    }

    public final List<AbstractC1510540pIn> getJsbMethodList() {
        return this.k;
    }

    public final InterfaceC2321521FnH getListener() {
        return this.h;
    }

    public final int getLoadStatus() {
        return this.j;
    }

    public final List<AbstractC1510460pIf> getSyncJsbMethodList() {
        return this.l;
    }

    public final String getUniqueKey() {
        return this.a;
    }

    public final void LJ() {
        InterfaceC2321501FnF interfaceC2321501FnF = this.b;
        if (interfaceC2321501FnF != null) {
            interfaceC2321501FnF.updateGlobalProps();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        LIZIZ();
        super.onDetachedFromWindow();
    }

    public final void LIZLLL() {
        this.j = 0;
        InterfaceC2321501FnF interfaceC2321501FnF = this.b;
        if (interfaceC2321501FnF != null) {
            interfaceC2321501FnF.release();
        }
    }

    public final boolean LIZIZ() {
        String queryParameter;
        int i;
        View view;
        Object objCreateFailure;
        if (getVisibility() != 0 || this.d || TextUtils.isEmpty(this.f4881m)) {
            return false;
        }
        Uri uri = Uri.parse(this.f4881m);
        String str = "";
        if (uri == null || (queryParameter = uri.getQueryParameter("bundle")) == null) {
            queryParameter = "";
        }
        String str2 = "shelf_cell";
        boolean zContains$default = StringsKt__StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) "shelf_cell", false, 2, (Object) null);
        boolean zContains$default2 = StringsKt__StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) "topbar", false, 2, (Object) null);
        if (!zContains$default) {
            if (!zContains$default2) {
                return false;
            }
            i = this.f;
            str2 = "topbar";
        } else {
            i = this.e;
        }
        InterfaceC2321501FnF interfaceC2321501FnF = this.b;
        if (interfaceC2321501FnF == null || (view = interfaceC2321501FnF.getView()) == null || !view.isAttachedToWindow()) {
            return false;
        }
        try {
            int iPx2dip = UIUtils.px2dip(getContext(), view.getHeight());
            if (iPx2dip < i) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("type", ProfileManager.VERSION);
                String str3 = this.f4881m;
                if (str3 != null) {
                    str = str3;
                }
                linkedHashMap.put("url", str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lynx ");
                sb.append(str2);
                sb.append(" callback height is wrong");
                linkedHashMap.put("message", StringBuilderCache.release(sb));
                linkedHashMap.put("card_height", String.valueOf(iPx2dip));
                C2340401Gcd.LIZ("live_life_lynx_view_load_exception", linkedHashMap, true);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ly.liv669", "chvsi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALog.e("LiveLocalLifeLynxView", thM1869exceptionOrNullimpl);
        }
        return true;
    }

    public final void setData(Map<String, Object> map) {
        this.g = map;
    }

    public final void setJsbMethodList(List<AbstractC1510540pIn> list) {
        this.k = list;
    }

    public final void setListener(InterfaceC2321521FnH interfaceC2321521FnH) {
        this.h = interfaceC2321521FnH;
    }

    public final void setLoadStatus(int i) {
        this.j = i;
    }

    public final void setSyncJsbMethodList(List<AbstractC1510460pIf> list) {
        this.l = list;
    }

    public final void setUniqueKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }

    public final void setTrueHeight(int i) {
        getLayoutParams().height = i;
        requestLayout();
    }

    public final void setTrueWidth(int i) {
        getLayoutParams().width = i;
        requestLayout();
    }

    public final void LIZJ(AbstractC1510460pIf syncJsbMethod) {
        Intrinsics.checkNotNullParameter(syncJsbMethod, "syncJsbMethod");
        if (this.l == null) {
            this.l = new ArrayList();
        }
        List<AbstractC1510460pIf> list = this.l;
        if (list != null) {
            list.add(syncJsbMethod);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.ly.liv669", "com_ss_android_ugc_aweme_live_lynx_LiveLocalLifeLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void onEvent(String name, List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        InterfaceC2321501FnF interfaceC2321501FnF = this.b;
        if (interfaceC2321501FnF != null) {
            interfaceC2321501FnF.onEvent(name, list);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.1FnG] */
    public C2321491FnE(int i, Context context, String uniqueKey) {
        Map<String, Object> mapEmptyMap;
        Map<String, Object> mapEmptyMap2;
        int iIntValue;
        int iIntValue2;
        ILiveLocalLifeLynxService iLiveLocalLifeLynxServiceLIZJ;
        super(context, null, 0);
        uniqueKey = (i & 8) != 0 ? "" : uniqueKey;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.a = uniqueKey;
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        Map<String, Object> mapLJJIL = c2343671Ghu != null ? c2343671Ghu.LJJIL() : null;
        this.c = mapLJJIL;
        if (mapLJJIL == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        } else {
            mapEmptyMap = mapLJJIL;
        }
        Integer numLIZIZ = C1510510pIk.LIZIZ("enable_tracker", mapEmptyMap);
        boolean z = true;
        if (numLIZIZ != null && numLIZIZ.intValue() == 1) {
            z = false;
        }
        this.d = z;
        if (mapLJJIL == null) {
            mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        } else {
            mapEmptyMap2 = mapLJJIL;
        }
        Integer numLIZIZ2 = C1510510pIk.LIZIZ("cell_min_height", mapEmptyMap2);
        if (numLIZIZ2 != null) {
            iIntValue = numLIZIZ2.intValue();
        } else {
            iIntValue = 128;
        }
        this.e = iIntValue;
        Integer numLIZIZ3 = C1510510pIk.LIZIZ("topbar_min_height", mapLJJIL == null ? MapsKt__MapsKt.emptyMap() : mapLJJIL);
        if (numLIZIZ3 != null) {
            iIntValue2 = numLIZIZ3.intValue();
        } else {
            iIntValue2 = 44;
        }
        this.f = iIntValue2;
        this.i = System.currentTimeMillis();
        this.n = new InterfaceC2329391Fzy() { // from class: X.1FnG
            @Override // X.InterfaceC2329391Fzy
            public final void onDestroy() {
            }

            @Override // X.InterfaceC2329391Fzy
            public final boolean onPageUpdate() {
                return this.LIZ.LIZIZ();
            }

            @Override // X.InterfaceC2329391Fzy
            public final void onSuccess(String str) {
                String containerId;
                View view;
                ViewGroup viewGroup;
                this.LIZ.setLoadStatus(2);
                InterfaceC2321501FnF interfaceC2321501FnF = this.LIZ.b;
                String str2 = "";
                if (interfaceC2321501FnF == null || (containerId = interfaceC2321501FnF.getContainerId()) == null) {
                    containerId = "";
                }
                ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                contextProviderFactory.registerWeakHolder(C2321491FnE.class, this.LIZ);
                C1509930pHo.LIZIZ(contextProviderFactory, containerId);
                InterfaceC2321521FnH listener = this.LIZ.getListener();
                if (listener != null) {
                    listener.onSuccess();
                }
                InterfaceC2321501FnF interfaceC2321501FnF2 = this.LIZ.b;
                if (interfaceC2321501FnF2 != null && (view = interfaceC2321501FnF2.getView()) != null) {
                    C2321491FnE c2321491FnE = this.LIZ;
                    ViewParent parent = view.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                    }
                    c2321491FnE.addView(view, -1, -1);
                }
                String str3 = this.LIZ.f4881m;
                if (str3 != null) {
                    str2 = str3;
                }
                C1511320pK3.LIZ(System.currentTimeMillis() - this.LIZ.i, str2, null, str, true);
            }

            @Override // X.InterfaceC2329391Fzy
            public final void onFail(String msg, String str) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                this.LIZ.setLoadStatus(3);
                InterfaceC2321521FnH listener = this.LIZ.getListener();
                if (listener != null) {
                    listener.onFail(msg);
                }
                String str2 = this.LIZ.f4881m;
                if (str2 == null) {
                    str2 = "";
                }
                C1511320pK3.LIZ(System.currentTimeMillis() - this.LIZ.i, str2, msg, str, false);
            }

            @Override // X.InterfaceC2329391Fzy
            public final void LIZ(String msg, String str) {
                ILiveLocalLifeLynxService iLiveLocalLifeLynxServiceLIZJ2;
                Intrinsics.checkNotNullParameter(msg, "msg");
                String str2 = this.LIZ.f4881m;
                if (str2 == null) {
                    str2 = "";
                }
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILiveLocalLifeLynxService.class, false);
                if (serviceFromMap != null) {
                    iLiveLocalLifeLynxServiceLIZJ2 = (ILiveLocalLifeLynxService) serviceFromMap;
                } else {
                    iLiveLocalLifeLynxServiceLIZJ2 = LiveLocalLifeLynxServiceImpl.LIZJ();
                }
                String sdkVersion = iLiveLocalLifeLynxServiceLIZJ2.LIZ();
                Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("url", str2);
                linkedHashMap.put("message", msg);
                linkedHashMap.put("sdk_version", sdkVersion);
                if (str == null || str.length() == 0) {
                    LiveLocalLifeUtil.LIZ.getClass();
                    str = LiveLocalLifeUtil.LJI();
                }
                linkedHashMap.put("gecko_id", str);
                C1002310c54.LIZJ("live_life_lynx_view_js_error", MapsKt__MapsKt.toMap(linkedHashMap));
            }
        };
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILiveLocalLifeLynxService.class, false);
        if (serviceFromMap != null) {
            iLiveLocalLifeLynxServiceLIZJ = (ILiveLocalLifeLynxService) serviceFromMap;
        } else {
            iLiveLocalLifeLynxServiceLIZJ = LiveLocalLifeLynxServiceImpl.LIZJ();
        }
        iLiveLocalLifeLynxServiceLIZJ.registerLynxNativeModule();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(C2321491FnE c2321491FnE, String str, Map map, int i, int i2) {
        ILiveLocalLifeLynxService iLiveLocalLifeLynxServiceLIZJ;
        if ((i2 & 2) != 0) {
            map = null;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        c2321491FnE.f4881m = str;
        if (c2321491FnE.b == null && str != null && str.length() != 0) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILiveLocalLifeLynxService.class, false);
            if (serviceFromMap != null) {
                iLiveLocalLifeLynxServiceLIZJ = (ILiveLocalLifeLynxService) serviceFromMap;
            } else {
                iLiveLocalLifeLynxServiceLIZJ = LiveLocalLifeLynxServiceImpl.LIZJ();
            }
            C2321511FnG c2321511FnG = c2321491FnE.n;
            Context context = c2321491FnE.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c2321491FnE.b = iLiveLocalLifeLynxServiceLIZJ.LIZIZ(c2321511FnG, str, context, i);
        }
        InterfaceC2321501FnF interfaceC2321501FnF = c2321491FnE.b;
        if (interfaceC2321501FnF != 0) {
            interfaceC2321501FnF.LIZ(str, map);
        }
    }
}
