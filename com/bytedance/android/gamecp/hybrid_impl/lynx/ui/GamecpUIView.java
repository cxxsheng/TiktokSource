package com.bytedance.android.gamecp.hybrid_impl.lynx.ui;

import X.C0UVJ;
import X.C1753206n1;
import X.C19650711ni;
import X.C19697411vF;
import X.C19697511vG;
import X.C19718911yi;
import X.C1EWE;
import X.C646030PFm;
import X.InterfaceC1759490vmK;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.ITrackService;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.utils.GameCPSafeConvertUtils;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.behavior.ui.view.UIView;
import com.lynx.tasm.event.EventsListener;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GamecpUIView extends UIView implements InterfaceC1759490vmK {
    public static final C19697511vG Companion = new Object() { // from class: X.11vG
    };
    public static final boolean fixRouteError;
    public static final boolean optDurationTrack;
    public boolean enableEvent;
    public boolean enableViewTrackEvent;
    public float exposeAreaRatio;
    public Map<String, ? extends Object> lastViewTrackParams;
    public Rect limitCheckArea;
    public boolean needResetNode;
    public int trackAction;
    public float trackDuration;
    public int trackModuleType;
    public String trackName;
    public boolean trackPageHasShow;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.11vG] */
    static {
        C19697411vF c19697411vF = new SettingKey<C0UVJ>() { // from class: X.11vF
            {
                new C0UVJ(true, true);
                new C0UVJ(true, true);
            }
        };
        fixRouteError = c19697411vF.getValue().LIZ();
        optDurationTrack = c19697411vF.getValue().LIZJ();
    }

    @Override // com.lynx.tasm.behavior.ui.view.UIView
    public AndroidView onCreateView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C19718911yi(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GamecpUIView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.trackName = "";
        this.trackModuleType = 1;
        this.exposeAreaRatio = 0.5f;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        if (map != null) {
            this.enableEvent = map.containsKey("onViewAppear");
            this.enableViewTrackEvent = map.containsKey("onTrackActionTrigger");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View, java.lang.Object] */
    @LynxUIMethod
    public final void getRouteParams(Callback callback) {
        ITrackService iTrackServiceLLLILZ;
        Intrinsics.checkNotNullParameter(callback, "callback");
        HashMap map = new HashMap();
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null && (iTrackServiceLLLILZ = iGameCPService.LLLILZ()) != 0) {
            ?? view = getView();
            Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
            iTrackServiceLLLILZ.LJJJJLI(view, map);
        }
        callback.invoke(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)));
    }

    private final Rect convertToRect(Map<String, ? extends Object> map) {
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        try {
            C1EWE.LIZIZ(6, "GamecpUIView", "checkArea " + map);
            Rect rect = new Rect();
            Float fLIZJ = GameCPSafeConvertUtils.LIZJ(map.get("screenMarginLeft"));
            if (fLIZJ != null) {
                fFloatValue = fLIZJ.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            Float fLIZJ2 = GameCPSafeConvertUtils.LIZJ(map.get("screenMarginTop"));
            if (fLIZJ2 != null) {
                fFloatValue2 = fLIZJ2.floatValue();
            } else {
                fFloatValue2 = 0.0f;
            }
            Float fLIZJ3 = GameCPSafeConvertUtils.LIZJ(map.get("checkAreaWidth"));
            if (fLIZJ3 != null) {
                fFloatValue3 = fLIZJ3.floatValue();
            } else {
                fFloatValue3 = 0.0f;
            }
            Float fLIZJ4 = GameCPSafeConvertUtils.LIZJ(map.get("checkAreaHeight"));
            if (fLIZJ4 != null) {
                fFloatValue4 = fLIZJ4.floatValue();
            } else {
                fFloatValue4 = 0.0f;
            }
            if (fFloatValue3 > 0.0f && fFloatValue4 > 0.0f) {
                rect.left = (int) UtilityKotlinExtentionsKt.LIZIZ(fFloatValue);
                rect.top = (int) UtilityKotlinExtentionsKt.LIZIZ(fFloatValue2);
                rect.right = rect.left + ((int) UtilityKotlinExtentionsKt.LIZIZ(fFloatValue3));
                rect.bottom = rect.top + ((int) UtilityKotlinExtentionsKt.LIZIZ(fFloatValue4));
            }
            return rect;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.ly.ui.gam49", "con1trec16", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    private final void sendLynxCardType(String str) {
        String str2;
        int iLastIndexOf$default;
        String strSubstring;
        int iLastIndexOf$default2;
        if (C19650711ni.LIZ.getValue().LIZLLL()) {
            str2 = "anniex";
        } else {
            str2 = "webcast";
        }
        try {
            Uri uri = Uri.parse(getLynxContext().getTemplateUrl());
            String path = uri.getPath();
            if (path != null) {
                iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) path, "/", 0, false, 6, (Object) null);
            } else {
                iLastIndexOf$default = 0;
            }
            String path2 = uri.getPath();
            String strSubstring2 = null;
            if (path2 != null) {
                strSubstring = path2.substring(0, iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                iLastIndexOf$default2 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strSubstring, "/", 0, false, 6, (Object) null);
            } else {
                strSubstring = null;
                iLastIndexOf$default2 = 0;
            }
            if (strSubstring != null) {
                strSubstring2 = strSubstring.substring(iLastIndexOf$default2 + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            }
            HostProxy.getHostService().getLogService().logV3("dygame_lynx_introduce_card_type_event", MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", str), TuplesKt.to("card_type", str2), TuplesKt.to("pid", strSubstring2)));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.ly.ui.gam49", "senlycarty", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v66, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [android.view.View, java.lang.Object] */
    @LynxProp(name = "tracker-node")
    public final void setTrackData(ReadableMap params) {
        String string;
        int iIntValue;
        String str;
        String string2;
        int iIntValue2;
        Map map;
        Map map2;
        boolean zBooleanValue;
        Map<String, ? extends Object> map3;
        boolean zBooleanValue2;
        boolean z;
        C19718911yi c19718911yi;
        final C19718911yi c19718911yi2;
        final boolean z2;
        Map<String, ? extends Object> map4;
        C19718911yi c19718911yi3;
        ITrackService iTrackServiceLLLILZ;
        IGameCPService iGameCPService;
        ITrackService iTrackServiceLLLILZ2;
        Map<String, ? extends Object> viewTrackData;
        ITrackService iTrackServiceLLLILZ3;
        Boolean bool;
        Float fLIZJ;
        String str2;
        Boolean bool2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap<String, Object> mapAsHashMap = params.asHashMap();
        Object obj = mapAsHashMap.get("actions");
        String strLIZ = null;
        if ((obj instanceof String) && (str4 = (String) obj) != null) {
            string = StringsKt__StringsKt.trim((CharSequence) str4).toString();
        } else {
            string = null;
        }
        Integer numLIZLLL = GameCPSafeConvertUtils.LIZLLL(string);
        if (numLIZLLL != null) {
            iIntValue = numLIZLLL.intValue();
        } else {
            iIntValue = 0;
        }
        this.trackAction = iIntValue;
        Object obj2 = mapAsHashMap.get("name");
        if (obj2 instanceof String) {
            str = (String) obj2;
        } else {
            str = null;
        }
        String str5 = "";
        if (str == null) {
            str = "";
        }
        Object obj3 = mapAsHashMap.get("type");
        if ((obj3 instanceof String) && (str3 = (String) obj3) != null) {
            string2 = StringsKt__StringsKt.trim((CharSequence) str3).toString();
        } else {
            string2 = null;
        }
        Integer numLIZLLL2 = GameCPSafeConvertUtils.LIZLLL(string2);
        if (numLIZLLL2 != null) {
            iIntValue2 = numLIZLLL2.intValue();
        } else {
            iIntValue2 = 1;
        }
        this.trackModuleType = iIntValue2;
        Object obj4 = mapAsHashMap.get("attribute");
        if (!(obj4 instanceof Map) || (map = (Map) obj4) == null) {
            map = new HashMap();
        }
        Object obj5 = mapAsHashMap.get("routeParams");
        if (!(obj5 instanceof Map) || (map2 = (Map) obj5) == null) {
            map2 = new HashMap();
        }
        Object obj6 = mapAsHashMap.get("needRouteAttribute");
        if ((obj6 instanceof Boolean) && (bool2 = (Boolean) obj6) != null) {
            zBooleanValue = bool2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Object obj7 = mapAsHashMap.get("exposeAreaRatio");
        if ((obj7 instanceof String) && (str2 = (String) obj7) != null) {
            str5 = str2;
        }
        String string3 = StringsKt__StringsKt.trim((CharSequence) str5).toString();
        if (!TextUtils.isEmpty(string3) && (fLIZJ = GameCPSafeConvertUtils.LIZJ(string3)) != null) {
            float fFloatValue = fLIZJ.floatValue();
            if (fFloatValue > 0.0f && fFloatValue < 1.0f) {
                this.exposeAreaRatio = fFloatValue;
            }
        }
        Object obj8 = mapAsHashMap.get("limitCheckArea");
        if (!(obj8 instanceof Map) || (map3 = (Map) obj8) == null) {
            map3 = new HashMap<>();
        }
        if (!map3.isEmpty()) {
            this.limitCheckArea = convertToRect(map3);
        }
        Object obj9 = mapAsHashMap.get("needResetNode");
        if ((obj9 instanceof Boolean) && (bool = (Boolean) obj9) != null) {
            zBooleanValue2 = bool.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        this.needResetNode = zBooleanValue2;
        if (zBooleanValue2) {
            IGameCPService iGameCPService2 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService2 != null && (iTrackServiceLLLILZ3 = iGameCPService2.LLLILZ()) != 0) {
                ?? view = getView();
                Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
                viewTrackData = iTrackServiceLLLILZ3.getViewTrackData(view);
            } else {
                viewTrackData = null;
            }
            this.lastViewTrackParams = viewTrackData;
        }
        Object obj10 = mapAsHashMap.get("useCustomCommonParams");
        if (obj10 == null) {
            obj10 = Boolean.FALSE;
        }
        if (Intrinsics.areEqual(GameCPSafeConvertUtils.LIZIZ(obj10), Boolean.TRUE) && (iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class)) != null && (iTrackServiceLLLILZ2 = iGameCPService.LLLILZ()) != 0) {
            T view2 = getView();
            Intrinsics.checkNotNullExpressionValue(view2, "getView(...)");
            ?? view3 = getView();
            Intrinsics.checkNotNullExpressionValue(view3, "getView(...)");
            Object obj11 = mapAsHashMap.get("customCommonParams");
            if (obj11 != null) {
                strLIZ = C1753206n1.LIZ(obj11);
            }
            iTrackServiceLLLILZ2.LLIIJI(view2, view3, str, map, map2, zBooleanValue, strLIZ);
        }
        IGameCPService iGameCPService3 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService3 != null && (iTrackServiceLLLILZ = iGameCPService3.LLLILZ()) != 0) {
            ?? view4 = getView();
            Intrinsics.checkNotNullExpressionValue(view4, "getView(...)");
            iTrackServiceLLLILZ.LJJJJIZL(view4, str, iIntValue2, map, map2, zBooleanValue);
        }
        int i = this.trackAction;
        if ((i & 1) <= 0 && (i & 2) <= 0) {
            z = true;
        } else {
            T view5 = getView();
            if ((view5 instanceof C19718911yi) && (c19718911yi2 = (C19718911yi) view5) != null) {
                final float f = this.exposeAreaRatio;
                if (this.needResetNode && (map4 = this.lastViewTrackParams) != null && (!map4.isEmpty())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                final Rect rect = this.limitCheckArea;
                z = true;
                UtilityKotlinExtentionsKt.LJI(0L, false, false, new Function0<Unit>() { // from class: com.bytedance.android.gamecp.hybrid_impl.lynx.ui.GamecpView$monitorViewAppear$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r7v0, types: [X.0vmJ] */
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        ITrackService iTrackServiceLLLILZ4;
                        IGameCPService iGameCPService4 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
                        if (iGameCPService4 != null && (iTrackServiceLLLILZ4 = iGameCPService4.LLLILZ()) != 0) {
                            C19718911yi c19718911yi4 = c19718911yi2;
                            float f2 = f;
                            boolean z3 = z2;
                            Rect rect2 = rect;
                            final InterfaceC1759490vmK interfaceC1759490vmK = this;
                            iTrackServiceLLLILZ4.LJJIJIL(c19718911yi4, f2, false, z3, rect2, new Function2<Boolean, Float, Unit>() { // from class: X.0vmJ
                                @Override // kotlin.jvm.functions.Function2
                                public final Unit invoke(Boolean bool3, Float f3) {
                                    interfaceC1759490vmK.onViewAppear(bool3.booleanValue(), f3.floatValue());
                                    return Unit.INSTANCE;
                                }
                            });
                        }
                        return Unit.INSTANCE;
                    }
                });
            } else {
                z = true;
            }
            if (this.trackModuleType == 0 && (this.trackAction & 2) > 0) {
                T view6 = getView();
                if ((view6 instanceof C19718911yi) && (c19718911yi = (C19718911yi) view6) != null) {
                    UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS870S0100000_39(c19718911yi, 154));
                }
            }
        }
        if (fixRouteError && (this.trackAction & 4) > 0) {
            T view7 = getView();
            if ((view7 instanceof C19718911yi) && (c19718911yi3 = (C19718911yi) view7) != null) {
                c19718911yi3.a = z;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.view.View] */
    private final void fillCommonParams(ITrackService iTrackService, HashMap<String, Object> map) {
        Map<String, String> mapLJJIIZI;
        String string;
        HashMap map2;
        Object obj;
        try {
            if (getView() != 0) {
                Object obj2 = map.get("attr");
                if (!(obj2 instanceof HashMap) || (map2 = (HashMap) obj2) == null || (obj = map2.get("unique_key")) == null || (string = obj.toString()) == null) {
                    string = "";
                }
                mapLJJIIZI = iTrackService.LJJJJZI(getView(), string);
            } else {
                mapLJJIIZI = iTrackService.LJJIIZI();
            }
            Intrinsics.checkNotNull(mapLJJIIZI, "null cannot be cast to non-null type kotlin.collections.Map<out kotlin.String, kotlin.Any>");
            map.putAll(mapLJJIIZI);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.ly.ui.gam49", "fil1comp", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, java.lang.Object] */
    @LynxUIMethod
    public final void getAllReportParams(ReadableMap params, Callback callback) {
        ITrackService iTrackServiceLLLILZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        HashMap map = new HashMap();
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null && (iTrackServiceLLLILZ = iGameCPService.LLLILZ()) != 0) {
            ?? view = getView();
            Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
            iTrackServiceLLLILZ.LJJIZ(view, map, MapsKt__MapsKt.emptyMap(), false);
        }
        callback.invoke(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View, java.lang.Object] */
    @LynxUIMethod
    public final void updateAttribute(ReadableMap params, Callback callback) {
        Map map;
        ITrackService iTrackServiceLLLILZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object obj = params.asHashMap().get("attribute");
        if (!(obj instanceof Map) || (map = (Map) obj) == null) {
            map = new HashMap();
        }
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null && (iTrackServiceLLLILZ = iGameCPService.LLLILZ()) != 0) {
            ?? view = getView();
            Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
            iTrackServiceLLLILZ.LJJJ(view, map);
        }
        callback.invoke(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v27, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View, java.lang.Object] */
    @LynxUIMethod
    public final void getReportTrackModel(ReadableMap params, Callback callback) {
        Map map;
        String str;
        int iIntValue;
        boolean zBooleanValue;
        ITrackService iTrackServiceLLLILZ;
        ITrackService iTrackServiceLLLILZ2;
        IGameCPService iGameCPService;
        ITrackService iTrackServiceLLLILZ3;
        Boolean bool;
        String string;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        HashMap<String, Object> mapAsHashMap = params.asHashMap();
        Object obj = mapAsHashMap.get("customParams");
        String strLJJLIIIJILLIZJL = null;
        if (!(obj instanceof Map) || (map = (Map) obj) == null) {
            map = new HashMap();
        }
        Object obj2 = mapAsHashMap.get("action");
        if (obj2 instanceof String) {
            str = (String) obj2;
        } else {
            str = null;
        }
        if (str != null && (string = StringsKt__StringsKt.trim((CharSequence) str).toString()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        Object obj3 = mapAsHashMap.get("isResult");
        if ((obj3 instanceof Boolean) && (bool = (Boolean) obj3) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if ((!map.isEmpty()) && (iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class)) != null && (iTrackServiceLLLILZ3 = iGameCPService.LLLILZ()) != 0) {
            ?? view = getView();
            Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
            iTrackServiceLLLILZ3.LJJJ(view, map);
        }
        IGameCPService iGameCPService2 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService2 != null && (iTrackServiceLLLILZ2 = iGameCPService2.LLLILZ()) != 0) {
            ?? view2 = getView();
            Intrinsics.checkNotNullExpressionValue(view2, "getView(...)");
            strLJJLIIIJILLIZJL = iTrackServiceLLLILZ2.LJJLIIIJILLIZJL(iIntValue, view2, zBooleanValue);
        }
        HashMap map2 = new HashMap();
        IGameCPService iGameCPService3 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService3 != null && (iTrackServiceLLLILZ = iGameCPService3.LLLILZ()) != 0) {
            ?? view3 = getView();
            Intrinsics.checkNotNullExpressionValue(view3, "getView(...)");
            iTrackServiceLLLILZ.LJJIZ(view3, map2, MapsKt__MapsKt.emptyMap(), zBooleanValue);
        }
        HashMap map3 = new HashMap();
        map3.put("eventName", strLJJLIIIJILLIZJL);
        map3.put("action", Integer.valueOf(iIntValue));
        map3.put("reportParams", map2);
        callback.invoke(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map3)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.view.View, java.lang.Object] */
    @LynxUIMethod
    public final void reportTrack(ReadableMap params, Callback callback) {
        Map map;
        String str;
        int iIntValue;
        boolean zBooleanValue;
        ITrackService iTrackServiceLLLILZ;
        Boolean bool;
        String string;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        HashMap<String, Object> mapAsHashMap = params.asHashMap();
        Object obj = mapAsHashMap.get("customParams");
        if (!(obj instanceof Map) || (map = (Map) obj) == null) {
            map = new HashMap();
        }
        Object obj2 = mapAsHashMap.get("action");
        if (obj2 instanceof String) {
            str = (String) obj2;
        } else {
            str = null;
        }
        if (str != null && (string = StringsKt__StringsKt.trim((CharSequence) str).toString()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        Object obj3 = mapAsHashMap.get("isResult");
        if ((obj3 instanceof Boolean) && (bool = (Boolean) obj3) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
        Map mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        if ((iIntValue & 1) <= 0) {
            mapEmptyMap = map;
            map = mapEmptyMap2;
        }
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null && (iTrackServiceLLLILZ = iGameCPService.LLLILZ()) != 0) {
            ?? view = getView();
            Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
            iTrackServiceLLLILZ.LJLLLLLL(view, iIntValue, zBooleanValue, map, mapEmptyMap, this.trackDuration);
        }
        callback.invoke(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00de  */
    @Override // X.InterfaceC1759490vmK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onViewAppear(boolean r18, float r19) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.hybrid_impl.lynx.ui.GamecpUIView.onViewAppear(boolean, float):boolean");
    }
}
