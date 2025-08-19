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
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxEnv;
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

/* renamed from: X.1FnJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321541FnJ extends FrameLayout {
    public String a;
    public InterfaceC2321561FnL b;
    public final Map<String, Object> c;
    public final boolean d;
    public final int e;
    public final int f;
    public Map<String, Object> g;
    public InterfaceC2321571FnM h;
    public final long i;
    public int j;
    public List<AbstractC1511050pJc> k;
    public List<AbstractC1511000pJX> l;

    /* renamed from: m, reason: collision with root package name */
    public String f4882m;
    public final C2321551FnK n;

    public final Map<String, Object> getData() {
        return this.g;
    }

    public final List<AbstractC1511050pJc> getJsbMethodList() {
        return this.k;
    }

    public final InterfaceC2321571FnM getListener() {
        return this.h;
    }

    public final int getLoadStatus() {
        return this.j;
    }

    public final List<AbstractC1511000pJX> getSyncJsbMethodList() {
        return this.l;
    }

    public final String getUniqueKey() {
        return this.a;
    }

    public final void LJ() {
        InterfaceC2321561FnL interfaceC2321561FnL = this.b;
        if (interfaceC2321561FnL != null) {
            interfaceC2321561FnL.updateGlobalProps();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        LIZIZ();
        super.onDetachedFromWindow();
    }

    public final void LIZLLL() {
        this.j = 0;
        InterfaceC2321561FnL interfaceC2321561FnL = this.b;
        if (interfaceC2321561FnL != null) {
            interfaceC2321561FnL.release();
        }
    }

    public final boolean LIZIZ() {
        String queryParameter;
        int i;
        View view;
        Object objCreateFailure;
        if (getVisibility() != 0 || this.d || TextUtils.isEmpty(this.f4882m)) {
            return false;
        }
        Uri uri = Uri.parse(this.f4882m);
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
        InterfaceC2321561FnL interfaceC2321561FnL = this.b;
        if (interfaceC2321561FnL == null || (view = interfaceC2321561FnL.getView()) == null || !view.isAttachedToWindow()) {
            return false;
        }
        try {
            int iPx2dip = UIUtils.px2dip(getContext(), view.getHeight());
            if (iPx2dip < i) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("type", ProfileManager.VERSION);
                String str3 = this.f4882m;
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
                C2340411Gce.LIZ("live_life_lynx_view_load_exception", linkedHashMap, true);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.l.ly.liv669", "chvsi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LiveLifeSaaSUtil.LJ().e("LiveLocalLifeLynxView", thM1869exceptionOrNullimpl);
        }
        return true;
    }

    public final void setData(Map<String, Object> map) {
        this.g = map;
    }

    public final void setJsbMethodList(List<AbstractC1511050pJc> list) {
        this.k = list;
    }

    public final void setListener(InterfaceC2321571FnM interfaceC2321571FnM) {
        this.h = interfaceC2321571FnM;
    }

    public final void setLoadStatus(int i) {
        this.j = i;
    }

    public final void setSyncJsbMethodList(List<AbstractC1511000pJX> list) {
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

    public final void LIZJ(AbstractC1511000pJX syncJsbMethod) {
        Intrinsics.checkNotNullParameter(syncJsbMethod, "syncJsbMethod");
        if (this.l == null) {
            this.l = new ArrayList();
        }
        List<AbstractC1511000pJX> list = this.l;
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
                CatcherTrace.reportThrowable(e, "c.b.lo.l.ly.liv669", "com_bytedance_locallife_live_lynx_LiveLocalLifeLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void onEvent(String name, List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        InterfaceC2321561FnL interfaceC2321561FnL = this.b;
        if (interfaceC2321561FnL != null) {
            interfaceC2321561FnL.onEvent(name, list);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.1FnK] */
    public C2321541FnJ(int i, Context context, String uniqueKey) {
        Map<String, Object> mapEmptyMap;
        Map<String, Object> mapEmptyMap2;
        int iIntValue;
        int iIntValue2;
        super(context, null, 0);
        uniqueKey = (i & 8) != 0 ? "" : uniqueKey;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.a = uniqueKey;
        C2343681Ghv c2343681GhvLJFF = C2342301Gfh.LJFF();
        Map<String, Object> mapLJJIL = c2343681GhvLJFF != null ? c2343681GhvLJFF.LJJIL() : null;
        this.c = mapLJJIL;
        if (mapLJJIL == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        } else {
            mapEmptyMap = mapLJJIL;
        }
        Integer numLIZIZ = C1511100pJh.LIZIZ("enable_tracker", mapEmptyMap);
        this.d = numLIZIZ == null || numLIZIZ.intValue() != 1;
        if (mapLJJIL == null) {
            mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        } else {
            mapEmptyMap2 = mapLJJIL;
        }
        Integer numLIZIZ2 = C1511100pJh.LIZIZ("cell_min_height", mapEmptyMap2);
        if (numLIZIZ2 != null) {
            iIntValue = numLIZIZ2.intValue();
        } else {
            iIntValue = 128;
        }
        this.e = iIntValue;
        Integer numLIZIZ3 = C1511100pJh.LIZIZ("topbar_min_height", mapLJJIL == null ? MapsKt__MapsKt.emptyMap() : mapLJJIL);
        if (numLIZIZ3 != null) {
            iIntValue2 = numLIZIZ3.intValue();
        } else {
            iIntValue2 = 44;
        }
        this.f = iIntValue2;
        this.i = System.currentTimeMillis();
        this.n = new InterfaceC2329381Fzx() { // from class: X.1FnK
            @Override // X.InterfaceC2329381Fzx
            public final void onDestroy() {
            }

            @Override // X.InterfaceC2329381Fzx
            public final boolean onPageUpdate() {
                return this.LIZ.LIZIZ();
            }

            @Override // X.InterfaceC2329381Fzx
            public final void onSuccess(String str) {
                String containerId;
                View view;
                ViewGroup viewGroup;
                this.LIZ.setLoadStatus(2);
                InterfaceC2321561FnL interfaceC2321561FnL = this.LIZ.b;
                String str2 = "";
                if (interfaceC2321561FnL == null || (containerId = interfaceC2321561FnL.getContainerId()) == null) {
                    containerId = "";
                }
                ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                contextProviderFactory.registerWeakHolder(C2321541FnJ.class, this.LIZ);
                C1509930pHo.LIZIZ(contextProviderFactory, containerId);
                InterfaceC2321571FnM listener = this.LIZ.getListener();
                if (listener != null) {
                    listener.onSuccess();
                }
                InterfaceC2321561FnL interfaceC2321561FnL2 = this.LIZ.b;
                if (interfaceC2321561FnL2 != null && (view = interfaceC2321561FnL2.getView()) != null) {
                    C2321541FnJ c2321541FnJ = this.LIZ;
                    ViewParent parent = view.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                    }
                    c2321541FnJ.addView(view, -1, -1);
                }
                String str3 = this.LIZ.f4882m;
                if (str3 != null) {
                    str2 = str3;
                }
                C1511310pK2.LIZ(System.currentTimeMillis() - this.LIZ.i, str2, null, str, true);
            }

            @Override // X.InterfaceC2329381Fzx
            public final void onFail(String msg, String str) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                this.LIZ.setLoadStatus(3);
                InterfaceC2321571FnM listener = this.LIZ.getListener();
                if (listener != null) {
                    listener.onFail(msg);
                }
                String str2 = this.LIZ.f4882m;
                if (str2 == null) {
                    str2 = "";
                }
                C1511310pK2.LIZ(System.currentTimeMillis() - this.LIZ.i, str2, msg, str, false);
            }

            @Override // X.InterfaceC2329381Fzx
            public final void LIZ(String msg, String str) {
                String lynxVersion;
                Intrinsics.checkNotNullParameter(msg, "msg");
                String str2 = this.LIZ.f4882m;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                LynxEnv lynxEnvInst = LynxEnv.inst();
                if (lynxEnvInst != null && (lynxVersion = lynxEnvInst.getLynxVersion()) != null) {
                    str3 = lynxVersion;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("url", str2);
                linkedHashMap.put("message", msg);
                linkedHashMap.put("sdk_version", str3);
                if (str == null || str.length() == 0) {
                    C2340481Gcl.LIZ.getClass();
                    str = C2340481Gcl.LJ();
                }
                linkedHashMap.put("gecko_id", str);
                C1015280cPz.LIZJ("live_life_lynx_view_js_error", MapsKt__MapsKt.toMap(linkedHashMap));
            }
        };
        C2321621FnR.LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C2321541FnJ r7, java.lang.String r8, java.util.Map r9, int r10, int r11) {
        /*
            r0 = r11 & 2
            if (r0 == 0) goto L5
            r9 = 0
        L5:
            r0 = r11 & 4
            if (r0 == 0) goto La
            r10 = 0
        La:
            r7.f4882m = r8
            X.1FnL r0 = r7.b
            if (r0 != 0) goto L5b
            if (r8 == 0) goto L5b
            int r0 = r8.length()
            if (r0 == 0) goto L5b
            X.1FnK r6 = r7.n
            android.content.Context r5 = r7.getContext()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            java.lang.String r0 = "liveLocalLifeLynxViewCallback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r2 = "live_life_lynx_annie_x"
            java.lang.Class r1 = java.lang.Boolean.TYPE     // Catch: java.lang.Throwable -> L42
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L42
            java.lang.Object r0 = com.bytedance.locallife.live.util.LiveLifeSaaSUtil.LJII(r1, r0, r2)     // Catch: java.lang.Throwable -> L42
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L4e
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L42
            if (r0 != 0) goto L4e
            goto L54
        L42:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.lo.l.ex.LiveLifeLynxAnnieXExperiment"
            java.lang.String r0 = "enableAnnieX"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L4e:
            X.1Fzv r0 = new X.1Fzv
            r0.<init>(r6, r8, r5, r10)
            goto L59
        L54:
            X.1Fzz r0 = new X.1Fzz
            r0.<init>(r6, r8, r5, r10)
        L59:
            r7.b = r0
        L5b:
            X.1FnL r0 = r7.b
            if (r0 == 0) goto L62
            r0.LIZ(r8, r9)
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2321541FnJ.LIZ(X.1FnJ, java.lang.String, java.util.Map, int, int):void");
    }
}
