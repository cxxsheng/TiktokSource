package X;

import android.app.Activity;
import android.content.SharedPreferences;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.blender.base.core.reload.BlenderReloadUtil;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.prefetchv2.PrefetchConfigKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS33S0600000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1EGJ, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EGJ extends C029E implements AnonymousClass0294 {
    public C20306614Qz LIZIZ;
    public final ConcurrentHashMap<String, InterfaceC542101xA> LIZJ;

    @Override // X.AnonymousClass0294
    public final C20306614Qz LJJJJLI() {
        return this.LIZIZ;
    }

    @Override // X.C029E, X.C0OLA
    public final void destory() {
        super.destory();
        this.LIZIZ = null;
        this.LIZJ.clear();
    }

    @Override // X.AnonymousClass0294
    public final InterfaceC542101xA LJJIL(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.LIZJ.get(name);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1EGJ(List list, WeakReference blenderContext) {
        super(blenderContext);
        Intrinsics.checkNotNullParameter(blenderContext, "blenderContext");
        ConcurrentHashMap<String, InterfaceC542101xA> concurrentHashMap = new ConcurrentHashMap<>();
        this.LIZJ = concurrentHashMap;
        InterfaceC542101xA interfaceC542101xA = new InterfaceC542101xA() { // from class: X.1EGL
            public static void LIZJ(C1EGP c1egp, C533101vi c533101vi) {
                JSONObject jSONObjectLJJJIL;
                try {
                    InterfaceC5809028e interfaceC5809028e = (InterfaceC5809028e) c1egp.getService(InterfaceC5809028e.class);
                    JSONObject jSONObjectLJI = null;
                    if (interfaceC5809028e != null) {
                        jSONObjectLJJJIL = interfaceC5809028e.LJJJIL();
                    } else {
                        jSONObjectLJJJIL = null;
                    }
                    C1EGO c1ego = (C1EGO) c1egp.getService(C1EGO.class);
                    if (c1ego != null) {
                        jSONObjectLJI = c1ego.LJI();
                    }
                    JSONObject jSONObject = new JSONObject();
                    if (jSONObjectLJJJIL != null) {
                        StringExtensionsKt.LIZIZ(jSONObject, jSONObjectLJJJIL);
                    }
                    if (jSONObjectLJI != null) {
                        StringExtensionsKt.LIZIZ(jSONObject, jSONObjectLJI);
                    }
                    c533101vi.LIZ(PrefetchConfigKt.toStringMap(jSONObject));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.hy.br.ato.se.con54", "gperl", "java/lang/Throwable", ProfileManager.VERSION);
                    Logger.LIZIZ("[engine][container] getPerformanceLog error", th);
                    c533101vi.onError("获取性能数据失败");
                }
            }

            public final void LIZLLL(Map map, C1EGP c1egp, final C533101vi c533101vi) {
                BlenderReloadUtil.LJ(map, c1egp, new ALambdaS33S0600000_49((C1EGU) c1egp.getService(C1EGU.class), this, (AnonymousClass0294) c1egp.getService(AnonymousClass0294.class), (AnonymousClass0292) c1egp.getService(AnonymousClass0292.class), c1egp, c533101vi, 1), new Function1<Throwable, Unit>() { // from class: com.bytedance.android.blender.base.core.hybrid.bridge.atom.service.ContainerBaseService$reload$2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        Throwable it = th;
                        Intrinsics.checkNotNullParameter(it, "it");
                        c533101vi.onError("reload error");
                        return Unit.INSTANCE;
                    }
                });
            }

            public static void LIZIZ(C1EGP c1egp, IBDXBridgeContext iBDXBridgeContext, C533101vi c533101vi) {
                DialogFragment dialogFragment;
                Activity ownerActivity = iBDXBridgeContext.getOwnerActivity();
                C1EGC c1egc = (C1EGC) c1egp.getService(C1EGC.class);
                String sessionId = c1egp.LJ();
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                Reference reference = (Reference) ((LinkedHashMap) C2032807r1.LIZ).get(sessionId);
                if (reference != null) {
                    dialogFragment = (DialogFragment) reference.get();
                } else {
                    dialogFragment = null;
                }
                if (c1egc != null && c1egc.LIZ()) {
                    if (dialogFragment != null) {
                        dialogFragment.dismissAllowingStateLoss();
                        c533101vi.LIZ(MapsKt__MapsKt.emptyMap());
                    }
                    c533101vi.onError("action [close] match no fragment");
                    return;
                }
                if (ownerActivity != null) {
                    ownerActivity.finish();
                    c533101vi.LIZ(MapsKt__MapsKt.emptyMap());
                } else {
                    c533101vi.onError("action [close] match no activity");
                }
            }

            public static void LJFF(Map map, IBDXBridgeContext iBDXBridgeContext, C533101vi c533101vi) {
                SharedPreferences.Editor editorPutString;
                if (map == null) {
                    c533101vi.onError("setStorage params is null");
                    return;
                }
                Activity context = iBDXBridgeContext.getOwnerActivity();
                Object obj = map.get("key");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj;
                Object obj2 = map.get("value");
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) obj2;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.content.Context");
                Intrinsics.checkNotNullParameter(context, "context");
                SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "js_kv_methods_20191113", 0).edit();
                if (editorEdit != null && (editorPutString = editorEdit.putString(str, str2)) != null) {
                    editorPutString.apply();
                }
                c533101vi.LIZ(map);
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x004c, code lost:
            
                if (r0 != false) goto L26;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LJ(java.util.Map r6, X.C1EGP r7, com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r8, X.C533101vi r9) {
                /*
                    java.lang.String r2 = "alwaysCloseAfterOpen"
                    if (r6 == 0) goto Lc
                    java.lang.String r0 = "replaceType"
                    java.lang.Object r1 = r6.get(r0)
                    if (r1 != 0) goto Ld
                Lc:
                    r1 = r2
                Ld:
                    r3 = 0
                    if (r6 == 0) goto L2c
                    java.lang.String r0 = "schema"
                    java.lang.Object r0 = r6.get(r0)
                    if (r0 == 0) goto L2c
                    java.lang.String r6 = r0.toString()
                L1c:
                    r5 = 1
                    r4 = 0
                    if (r6 == 0) goto L2e
                    int r0 = r6.length()
                    if (r0 != 0) goto L2e
                    java.lang.String r0 = "action [replace] schema is empty"
                    r9.onError(r0)
                    return
                L2c:
                    r6 = r3
                    goto L1c
                L2e:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
                    java.lang.String r2 = "null cannot be cast to non-null type android.content.Context"
                    if (r0 == 0) goto L56
                    com.bytedance.android.ec.base.router.ECRouterManager r1 = com.bytedance.android.ec.base.router.ECRouterManager.INSTANCE
                    android.app.Activity r0 = r8.getOwnerActivity()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
                    if (r6 == 0) goto L45
                    android.net.Uri r3 = android.net.Uri.parse(r6)
                L45:
                    boolean r0 = r1.open(r0, r3, r4, r4)
                    LIZIZ(r7, r8, r9)
                L4c:
                    if (r0 == 0) goto L96
                L4e:
                    java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
                    r9.LIZ(r0)
                    return
                L56:
                    java.lang.String r0 = "alwaysCloseBeforeOpen"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L75
                    LIZIZ(r7, r8, r9)
                    com.bytedance.android.ec.base.router.ECRouterManager r1 = com.bytedance.android.ec.base.router.ECRouterManager.INSTANCE
                    android.app.Activity r0 = r8.getOwnerActivity()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
                    if (r6 == 0) goto L70
                    android.net.Uri r3 = android.net.Uri.parse(r6)
                L70:
                    boolean r0 = r1.open(r0, r3, r4, r4)
                    goto L4c
                L75:
                    java.lang.String r0 = "onlyCloseAfterOpenSucceed"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L96
                    com.bytedance.android.ec.base.router.ECRouterManager r1 = com.bytedance.android.ec.base.router.ECRouterManager.INSTANCE
                    android.app.Activity r0 = r8.getOwnerActivity()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
                    if (r6 == 0) goto L8c
                    android.net.Uri r3 = android.net.Uri.parse(r6)
                L8c:
                    boolean r0 = r1.open(r0, r3, r4, r4)
                    if (r0 != r5) goto L4c
                    LIZIZ(r7, r8, r9)
                    goto L4e
                L96:
                    java.lang.String r0 = "action [replace] open schema failed"
                    r9.onError(r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1EGL.LJ(java.util.Map, X.1EGP, com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, X.01vi):void");
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
             */
            @Override // X.InterfaceC542101xA
            public final void LIZ(C413401cP atomModel, C1EGP blenderContext2, IBDXBridgeContext bridgeContext, C533101vi callback) {
                Intrinsics.checkNotNullParameter(atomModel, "atomModel");
                Intrinsics.checkNotNullParameter(blenderContext2, "blenderContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    String str = atomModel.LIZ;
                    switch (str.hashCode()) {
                        case -1823360534:
                            if (str.equals("getPerformanceLog")) {
                                LIZJ(blenderContext2, callback);
                                return;
                            }
                            break;
                        case -934641255:
                            if (str.equals("reload")) {
                                LIZLLL(atomModel.LIZIZ, blenderContext2, callback);
                                return;
                            }
                            break;
                        case 94756344:
                            if (str.equals("close")) {
                                LIZIZ(blenderContext2, bridgeContext, callback);
                                return;
                            }
                            break;
                        case 1089391545:
                            if (str.equals("setStorage")) {
                                LJFF(atomModel.LIZIZ, bridgeContext, callback);
                                return;
                            }
                            break;
                        case 1094496948:
                            if (str.equals("replace")) {
                                LJ(atomModel.LIZIZ, blenderContext2, bridgeContext, callback);
                                return;
                            }
                            break;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("containerBaseService match no action ");
                    sb.append(atomModel.LIZ);
                    callback.onError(StringBuilderCache.release(sb));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.bl.ba.co.hy.br.ato.se.con54", "exe", "java/lang/Exception", ProfileManager.VERSION);
                    Logger.LIZIZ("[engine][container] execute error", e);
                    callback.onError("ContainerBaseService execute error");
                }
            }
        };
        if (LJJIL("containerBase") == null) {
            concurrentHashMap.put("containerBase", interfaceC542101xA);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                String name = (String) pair.getFirst();
                Object instance = pair.getSecond();
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(instance, "instance");
                if (LJJIL(name) == null) {
                    this.LIZJ.put(name, instance);
                }
            }
        }
    }
}
