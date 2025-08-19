package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.onecard.card.BdpCardLoadCallback;
import com.bytedance.bdp.app.onecard.card.BdpOneCard;
import com.bytedance.bdp.app.onecard.card.BdpOneCardService;
import com.bytedance.bdp.app.onecard.card.CallHostMethodHandler;
import com.bytedance.bdp.app.onecard.card.NativeComponent;
import com.bytedance.bdp.app.onecard.card.SendCallback;
import com.bytedance.bdp.app.onecard.extents.api.builtin.impl.ui.HideToastApi;
import com.bytedance.bdp.app.onecard.extents.api.builtin.impl.ui.ShowActionSheetApi;
import com.bytedance.bdp.app.onecard.extents.api.builtin.impl.ui.ShowModalApi;
import com.bytedance.bdp.app.onecard.extents.api.builtin.impl.ui.ShowToastApi;
import com.bytedance.bdp.app.onecard.extents.api.lynx.OnecardLynxModule;
import com.bytedance.bdp.app.onecard.host.BdpOneCardHostService;
import com.bytedance.bdp.app.onecard.init.lynx.OneCardLynxInitService;
import com.bytedance.bdp.app.onecard.meta.basic.flow.MetaFlow;
import com.bytedance.bdp.app.onecard.report.OneCardJsErrorReporter;
import com.bytedance.bdp.app.onecard.view.OneCardViewService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitor;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.lynx.jsbridge.JSModule;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxGroup;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.lynx.tasm.behavior.LynxContext;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1C8V, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C8V implements BdpOneCardService {
    public final C2229601C8d a = new Object() { // from class: X.1C8d
    };

    @Override // com.bytedance.bdp.app.onecard.card.BdpOneCardService
    public final void load(BdpOneCard bdpOneCard, String str, BdpCardLoadCallback bdpCardLoadCallback) {
        loadSchema(bdpOneCard, str, bdpCardLoadCallback);
    }

    @Override // com.bytedance.bdp.app.onecard.card.BdpOneCardService
    public final void loadSchema(final BdpOneCard bdpOneCard, String str, final BdpCardLoadCallback bdpCardLoadCallback) {
        IBdpService service = BdpManager.getInst().getService(BdpContextService.class);
        Intrinsics.checkExpressionValueIsNotNull(service, "bdpManager.getService(Bd…ntextService::class.java)");
        Application application = ((BdpContextService) service).getHostApplication();
        Intrinsics.checkExpressionValueIsNotNull(application, "application");
        final Context context = application.getApplicationContext();
        final Map<String, Object> objectStore = bdpOneCard.getObjectStore();
        final Activity activity = bdpOneCard.getActivity();
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(str);
        if (schemaInfo == null) {
            if (bdpCardLoadCallback != null) {
                bdpCardLoadCallback.onFail(2, "unknown schema", null);
                return;
            }
            return;
        }
        C2229601C8d c2229601C8d = this.a;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        c2229601C8d.getClass();
        OneCardLynxInitService oneCardLynxInitService = (OneCardLynxInitService) BdpManager.getInst().getService(OneCardLynxInitService.class);
        if (!oneCardLynxInitService.isLynxInit()) {
            oneCardLynxInitService.initLynx(context);
        }
        C1C8P c1c8p = new C1C8P();
        Object obj = objectStore.get("schema_processors");
        if (obj != null) {
            try {
                ((ArrayList) c1c8p.LIZIZ).addAll((List) obj);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.one1.v.BdpOneCardServiceImpl", "losc", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        final C1C8R c1c8rLIZ = c1c8p.LIZ(schemaInfo);
        if (c1c8rLIZ == null) {
            if (bdpCardLoadCallback != null) {
                bdpCardLoadCallback.onFail(2, "unknown schema", null);
                return;
            }
            return;
        }
        BdpLogger.d("OneCardApp", "onFindOneCard");
        if (bdpCardLoadCallback != null) {
            bdpCardLoadCallback.onStageInfo("schema_success", MapsKt__MapsKt.mapOf(TuplesKt.to("schema", str), TuplesKt.to("group_id", c1c8rLIZ.LIZLLL), TuplesKt.to("card_id", c1c8rLIZ.LJ)));
            bdpCardLoadCallback.onStageInfo("template_start", MapsKt__MapsKt.mapOf(TuplesKt.to("group_id", c1c8rLIZ.LIZLLL), TuplesKt.to("card_id", c1c8rLIZ.LJ)));
        }
        String str2 = c1c8rLIZ.LIZJ.LIZ;
        if (str2 != null) {
            C19836412cZ c19836412cZLIZ = LIZ(context, activity, objectStore, bdpOneCard.getNativeComponents(), c1c8rLIZ, new C2229621C8f(), bdpOneCard.getCallHostMethodHandler());
            objectStore.put("view", c19836412cZLIZ);
            bdpOneCard.addView(c19836412cZLIZ);
            c19836412cZLIZ.LIZ().renderTemplateUrl(str2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject()));
            if (bdpCardLoadCallback != null) {
                bdpCardLoadCallback.onSuccess(bdpOneCard, null);
                return;
            }
            return;
        }
        IBdpService service2 = BdpManager.getInst().getService(BdpInfoService.class);
        Intrinsics.checkExpressionValueIsNotNull(service2, "BdpManager.getInst().get…pInfoService::class.java)");
        BdpHostInfo hostInfo = ((BdpInfoService) service2).getHostInfo();
        C2229571C8a c2229571C8a = new C2229571C8a();
        c2229571C8a.LIZ = context;
        c2229571C8a.LIZIZ = c1c8rLIZ.LIZLLL;
        c2229571C8a.LIZJ = c1c8rLIZ.LJ;
        c2229571C8a.LIZLLL = "https://developer.toutiao.com";
        c2229571C8a.LJ = false;
        C19900012mp c19900012mp = c1c8rLIZ.LIZIZ;
        if (c19900012mp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("metaSchemaResult");
        }
        c2229571C8a.LJFF = c19900012mp.LIZIZ;
        C19900012mp c19900012mp2 = c1c8rLIZ.LIZIZ;
        if (c19900012mp2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("metaSchemaResult");
        }
        c2229571C8a.LJI = c19900012mp2.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(hostInfo, "hostInfo");
        c2229571C8a.LJII = hostInfo.getAppId();
        c2229571C8a.LJIIIIZZ = hostInfo.getVersionName();
        c2229571C8a.LJIIIZ = TypeIntrinsics.asMutableMap(objectStore.get("config_req_extras_params"));
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
        Intrinsics.checkExpressionValueIsNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, "context.cacheDir");
        String path = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.getPath(), "onecard-meta").getPath();
        Intrinsics.checkExpressionValueIsNotNull(path, "File(context.cacheDir.path, \"onecard-meta\").path");
        c2229571C8a.LJIIJ = path;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        c2229571C8a.LJIIJJI = new InterfaceC2229701C8n() { // from class: X.1C8X
            @Override // X.InterfaceC2229701C8n
            public final void LIZ(C2229621C8f c2229621C8f) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("group_id", c2229621C8f.LIZJ);
                jSONObject.put("card_id", c2229621C8f.LIZIZ);
                BdpCardLoadCallback bdpCardLoadCallback2 = bdpCardLoadCallback;
                if (bdpCardLoadCallback2 != null) {
                    bdpCardLoadCallback2.onFail(3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null);
                }
            }

            @Override // X.InterfaceC2229701C8n
            public final void LIZIZ(C2229621C8f c2229621C8f) {
                String str3 = c2229621C8f.LJII;
                if (str3 == null) {
                    str3 = "";
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                BdpCardLoadCallback bdpCardLoadCallback2 = bdpCardLoadCallback;
                if (bdpCardLoadCallback2 != null) {
                    bdpCardLoadCallback2.onStageInfo("template_success", MapsKt__MapsKt.mapOf(TuplesKt.to("group_id", c2229621C8f.LIZJ), TuplesKt.to("card_id", c2229621C8f.LIZIZ), TuplesKt.to("verify_url", str3), TuplesKt.to("time_cost", String.valueOf(jCurrentTimeMillis2))));
                }
                C1C8V c1c8v = this.LIZ;
                Context context2 = context;
                Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                Activity activity2 = activity;
                Map map = objectStore;
                List<NativeComponent> nativeComponents = bdpOneCard.getNativeComponents();
                C1C8R c1c8r = c1c8rLIZ;
                CallHostMethodHandler callHostMethodHandler = bdpOneCard.getCallHostMethodHandler();
                c1c8v.getClass();
                C19836412cZ c19836412cZLIZ2 = C1C8V.LIZ(context2, activity2, map, nativeComponents, c1c8r, c2229621C8f, callHostMethodHandler);
                objectStore.put("view", c19836412cZLIZ2);
                bdpOneCard.addView(c19836412cZLIZ2);
                byte[] bArr = c2229621C8f.LJIILIIL;
                if (bArr == null) {
                    Intrinsics.throwNpe();
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onecard/");
                sb.append(c2229621C8f.LIZJ);
                sb.append('/');
                sb.append(c2229621C8f.LIZIZ);
                c19836412cZLIZ2.LIZ().renderTemplateWithBaseUrl(bArr, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, StringBuilderCache.release(sb));
                BdpCardLoadCallback bdpCardLoadCallback3 = bdpCardLoadCallback;
                if (bdpCardLoadCallback3 != null) {
                    bdpCardLoadCallback3.onSuccess(bdpOneCard, null);
                }
            }
        };
        new MetaFlow().LJFF(c2229571C8a);
    }

    @Override // com.bytedance.bdp.app.onecard.card.BdpOneCardService
    public final void sendEvent(BdpOneCard bdpOneCard, String str, Object obj, SendCallback sendCallback) {
        C19836412cZ c19836412cZ = (C19836412cZ) bdpOneCard.getObjectStore().get("view");
        if (c19836412cZ != null) {
            if (obj instanceof JavaOnlyArray) {
                JavaOnlyArray javaOnlyArray = (JavaOnlyArray) obj;
                LynxView lynxView = c19836412cZ.b;
                if (lynxView != null) {
                    lynxView.sendGlobalEvent(str, javaOnlyArray);
                }
            } else if (obj == null) {
                JavaOnlyArray javaOnlyArray2 = new JavaOnlyArray();
                LynxView lynxView2 = c19836412cZ.b;
                if (lynxView2 != null) {
                    lynxView2.sendGlobalEvent(str, javaOnlyArray2);
                }
            }
            if (sendCallback != null) {
                sendCallback.onResult("success");
                return;
            }
            return;
        }
        if (sendCallback == null) {
            return;
        }
        sendCallback.onResult("fail");
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.1C37] */
    public static C19836412cZ LIZ(final Context context, Activity activity, Map map, List list, C1C8R c1c8r, C2229621C8f c2229621C8f, CallHostMethodHandler callHostMethodHandler) {
        OneCardViewService oneCardViewService = (OneCardViewService) BdpManager.getInst().getService(OneCardViewService.class);
        LynxViewBuilder lynxViewBuilder = new LynxViewBuilder();
        if (map.get("config_comp_factory") != null) {
            lynxViewBuilder.addBehaviors(C1570850qs4.LIZ());
        } else {
            new C1570850qs4();
            lynxViewBuilder.addBehaviors(C1570850qs4.LIZ());
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((NativeComponent) it.next()) != null) {
                arrayList.add(null);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.bdp.app.onecard.component.LynxNativeComponent");
            }
        }
        lynxViewBuilder.addBehaviors(arrayList);
        String[] strArr = (String[]) map.get("config_js_array");
        if (strArr == null) {
            strArr = new String[]{"assets://bdlynx_core.js"};
        }
        lynxViewBuilder.setLynxGroup(LynxGroup.Create("onecard", strArr));
        String str = c2229621C8f.LJII;
        if (str == null) {
            str = "";
        }
        final C1C36 c1c36 = new C1C36();
        c1c36.LIZ = context;
        C1C33 c1c33 = new C1C33();
        c1c33.LIZ = c1c8r.LIZLLL;
        c1c33.LIZIZ = c1c8r.LJ;
        c1c36.LIZJ(C1C33.class, c1c33);
        C1C3H c1c3h = new C1C3H();
        c1c3h.LIZ = callHostMethodHandler;
        c1c36.LIZJ(C1C3H.class, c1c3h);
        C1C3K c1c3k = new C1C3K();
        C1C3J c1c3j = c1c8r.LIZ;
        if (c1c3j == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apiSchemaResult");
        }
        c1c3k.LIZ = c1c3j.LIZIZ;
        c1c3k.LIZIZ = c1c8r;
        c1c36.LIZJ(C1C3K.class, c1c3k);
        C1C34 c1c34 = new C1C34();
        C19900012mp c19900012mp = c1c8r.LIZIZ;
        if (c19900012mp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("metaSchemaResult");
        }
        c1c34.LIZ = c19900012mp.LIZIZ;
        c1c34.LIZIZ = str;
        c1c36.LIZJ(C1C34.class, c1c34);
        C1809540x53 c1809540x53 = new C1809540x53();
        c1809540x53.LIZ = activity;
        c1c36.LIZJ(C1809540x53.class, c1809540x53);
        C1809630x5C c1809630x5C = new C1809630x5C();
        c1809630x5C.LIZ = new ToastManager();
        c1c36.LIZJ(C1809630x5C.class, c1809630x5C);
        c1c36.LIZJ.put(InterfaceC2228241C2x.class, new InterfaceC2228241C2x() { // from class: X.0pSS
            public LynxContext LIZ;

            @Override // X.C1C29
            public final void inject(Object obj) {
                if (obj != null) {
                    this.LIZ = (LynxContext) obj;
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.lynx.tasm.behavior.LynxContext");
            }

            @Override // X.InterfaceC2228241C2x
            public final void LIZ(List<String> list2) {
                LynxContext lynxContext = this.LIZ;
                if (lynxContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lynxContext");
                }
                JSModule jSModule = lynxContext.getJSModule("BDLynxAPIModule");
                if (jSModule != null) {
                    JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
                    if (list2.size() > 0) {
                        for (Object obj : list2) {
                            if (obj instanceof Boolean) {
                                javaOnlyArray.pushBoolean(((Boolean) obj).booleanValue());
                            } else if (obj instanceof String) {
                                javaOnlyArray.pushString((String) obj);
                            } else if (obj instanceof Integer) {
                                javaOnlyArray.pushInt(((Number) obj).intValue());
                            } else if (obj instanceof Double) {
                                javaOnlyArray.pushDouble(((Number) obj).doubleValue());
                            } else if (obj instanceof Void) {
                                javaOnlyArray.pushNull();
                            }
                        }
                    }
                    jSModule.fire("trigger", javaOnlyArray);
                }
            }
        });
        lynxViewBuilder.registerModule("BDLynxModule", OnecardLynxModule.class, new C1C28(new C1C25(c1c36) { // from class: X.1C37
            public final List<C1C39> LIZ;
            public final C1C36 LIZIZ;

            @Override // X.C1C25, X.C1C29
            public final void inject(Object obj) {
                Object obj2 = ((LinkedHashMap) this.LIZIZ.LIZJ).get(InterfaceC2228241C2x.class);
                if (obj2 != null) {
                    ((C1C29) ((C1C35) obj2)).inject(obj);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type T");
            }

            {
                this.LIZIZ = c1c36;
                c1c36.LIZJ(C2228261C2z.class, new C2228261C2z());
                c1c36.LIZJ(C1C3B.class, new C1C3B());
                this.LIZ = CollectionsKt__CollectionsKt.mutableListOf(new C1C39(c1c36) { // from class: X.1C3F
                    @Override // X.C1C39
                    public final String LIZ(String str2) {
                        return "async";
                    }

                    {
                        List listListOf = CollectionsKt__CollectionsJVMKt.listOf("callHostMethod");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
                    @Override // X.C1C39
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZJ(java.util.Map<java.lang.String, ? extends java.lang.Object> r7, final X.InterfaceC1809530x52 r8) throws org.json.JSONException {
                        /*
                            r6 = this;
                            X.1C36 r1 = r6.LIZIZ
                            java.lang.Class<X.0x53> r0 = X.C1809540x53.class
                            X.0x54 r2 = r1.LIZIZ(r0)
                            X.0x53 r2 = (X.C1809540x53) r2
                            X.1C36 r1 = r6.LIZIZ
                            java.lang.Class<X.1C3H> r0 = X.C1C3H.class
                            X.0x54 r5 = r1.LIZIZ(r0)
                            X.1C3H r5 = (X.C1C3H) r5
                            android.app.Activity r4 = r2.LIZ
                            X.0pTQ r1 = new X.0pTQ
                            r1.<init>(r7)
                            java.lang.String r0 = "method"
                            java.lang.String r3 = r1.LIZLLL(r0)
                            if (r7 == 0) goto L47
                            java.lang.String r0 = "extra"
                            java.lang.Object r2 = r7.get(r0)
                            boolean r0 = r2 instanceof org.json.JSONObject
                            if (r0 == 0) goto L3c
                            org.json.JSONObject r2 = (org.json.JSONObject) r2
                        L2f:
                            com.bytedance.bdp.app.onecard.card.CallHostMethodHandler r1 = r5.LIZ
                            if (r1 == 0) goto L3b
                            X.1C3G r0 = new X.1C3G
                            r0.<init>()
                            r1.callHostMethodAsync(r4, r3, r2, r0)
                        L3b:
                            return
                        L3c:
                            boolean r0 = r2 instanceof java.util.Map
                            if (r0 == 0) goto L47
                            java.util.Map r2 = (java.util.Map) r2
                            org.json.JSONObject r2 = X.C1517130pTQ.LIZIZ(r2)
                            goto L2f
                        L47:
                            r2 = 0
                            goto L2f
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1C3F.LIZJ(java.util.Map, X.0x52):void");
                    }
                }, new C2228211C2u(c1c36), new C1C39(c1c36) { // from class: X.1C38
                    @Override // X.C1C39
                    public final String LIZ(String str2) {
                        return "async";
                    }

                    {
                        List listListOf = CollectionsKt__CollectionsJVMKt.listOf("operateRequestTask");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
                    @Override // X.C1C39
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZJ(java.util.Map<java.lang.String, ? extends java.lang.Object> r9, X.InterfaceC1809530x52 r10) throws org.json.JSONException {
                        /*
                            r8 = this;
                            X.0pTQ r3 = new X.0pTQ
                            r3.<init>(r9)
                            org.json.JSONObject r4 = new org.json.JSONObject
                            r4.<init>()
                            r2 = 0
                            if (r9 == 0) goto L46
                            java.lang.String r0 = "requestTaskId"
                            java.lang.Object r1 = r9.get(r0)
                            boolean r0 = r1 instanceof java.lang.Integer
                            if (r0 != 0) goto L18
                            r1 = 0
                        L18:
                            java.lang.Integer r1 = (java.lang.Integer) r1
                            if (r1 == 0) goto L46
                            int r7 = r1.intValue()
                        L20:
                            java.lang.String r0 = "operationType"
                            java.lang.String r6 = r3.LIZLLL(r0)
                            java.lang.String r5 = "abort"
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r5)
                            r0 = r0 ^ 1
                            java.lang.String r3 = "operateRequestTask"
                            if (r0 == 0) goto L48
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            r1.append(r6)
                            java.lang.String r0 = " is invalid"
                            r1.append(r0)
                            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                            X.C1C39.LIZIZ(r2, r3, r0, r4)
                            return
                        L46:
                            r7 = 0
                            goto L20
                        L48:
                            X.1C36 r1 = r8.LIZIZ
                            java.lang.Class<X.1C2z> r0 = X.C2228261C2z.class
                            X.0x54 r2 = r1.LIZIZ(r0)
                            X.1C2z r2 = (X.C2228261C2z) r2
                            int r1 = r6.hashCode()
                            r0 = 92611376(0x5852330, float:1.2520186E-35)
                            if (r1 != r0) goto L6a
                            boolean r0 = r6.equals(r5)
                            if (r0 == 0) goto L6a
                            com.bytedance.bdp.serviceapi.defaults.network.BdpRequest r0 = r2.LIZ(r7)
                            if (r0 == 0) goto L6a
                            r0.cancel()
                        L6a:
                            X.C1C39.LJ(r3, r4)
                            if (r10 == 0) goto L76
                            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r4)
                            r10.invoke(r0)
                        L76:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1C38.LIZJ(java.util.Map, X.0x52):void");
                    }
                }, new C1C30(c1c36), new C1C3P(c1c36), new C1C3P(c1c36), new C1C3N(c1c36), new C1C3O(c1c36), new C1C3L(c1c36), new C1C3Q(c1c36), new C2228041C2d(c1c36), new C1C3D(c1c36), new C1C39(c1c36) { // from class: X.0x5A
                    @Override // X.C1C39
                    public final String LIZ(String str2) {
                        return "async";
                    }

                    {
                        List listListOf = CollectionsKt__CollectionsJVMKt.listOf("getGeneralInfo");
                    }

                    @Override // X.C1C39
                    public final void LIZJ(Map<String, ? extends Object> map2, final InterfaceC1809530x52 interfaceC1809530x52) {
                        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0x59
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                JSONObject jSONObject = new JSONObject();
                                JSONObject netCommonParams = ((BdpOneCardHostService) BdpManager.getInst().getService(BdpOneCardHostService.class)).getNetCommonParams();
                                if (netCommonParams != null && netCommonParams.length() != 0) {
                                    jSONObject.put("info", netCommonParams);
                                    getClass();
                                    C1C39.LJ("getGeneralInfo", jSONObject);
                                    InterfaceC1809530x52 interfaceC1809530x522 = interfaceC1809530x52;
                                    if (interfaceC1809530x522 != null) {
                                        interfaceC1809530x522.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                        return;
                                    }
                                    return;
                                }
                                getClass();
                                C1C39.LIZIZ(21100, "getGeneralInfo", "get net common params fail", jSONObject);
                                InterfaceC1809530x52 interfaceC1809530x523 = interfaceC1809530x52;
                                if (interfaceC1809530x523 != null) {
                                    interfaceC1809530x523.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                }
                            }
                        });
                    }
                }, new C1C39(c1c36) { // from class: X.1C3I
                    @Override // X.C1C39
                    public final String LIZ(String str2) {
                        return SyncSampleEntry.TYPE;
                    }

                    {
                        List listListOf = CollectionsKt__CollectionsJVMKt.listOf("getLaunchOptionsSync");
                    }

                    @Override // X.C1C39
                    public final String LIZLLL(Map<String, ? extends Object> map2) throws JSONException {
                        C1C8R c1c8r2 = ((C1C3K) this.LIZIZ.LIZIZ(C1C3K.class)).LIZIZ;
                        if (c1c8r2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onecardSchemaInfo");
                        }
                        C1C3J c1c3j2 = c1c8r2.LIZ;
                        if (c1c3j2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("apiSchemaResult");
                        }
                        String str2 = c1c3j2.LIZ;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "");
                        if (str2 == null) {
                            jSONObject.put("query", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject()));
                        } else {
                            jSONObject.put("query", str2);
                        }
                        C1C39.LJ("getLaunchOptionsSync", jSONObject);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "result.toString()");
                        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    }
                }, new C1C39(c1c36) { // from class: X.0x6n
                    @Override // X.C1C39
                    public final String LIZ(String str2) {
                        return "async";
                    }

                    {
                        List listListOf = CollectionsKt__CollectionsJVMKt.listOf("navigateToMiniProgram");
                    }

                    @Override // X.C1C39
                    public final void LIZJ(Map<String, ? extends Object> map2, InterfaceC1809530x52 interfaceC1809530x52) throws JSONException {
                        String schema;
                        JSONObject jSONObject = new JSONObject();
                        if (map2 == null) {
                            C1C39.LIZIZ(0, "navigateToMiniProgram", "params is null", jSONObject);
                            if (interfaceC1809530x52 != null) {
                                interfaceC1809530x52.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                return;
                            }
                            return;
                        }
                        C1C33 c1c332 = (C1C33) this.LIZIZ.LIZIZ(C1C33.class);
                        String strLIZIZ = c1c332.LIZIZ();
                        String strLIZ = c1c332.LIZ();
                        SchemaInfo schemaInfo = ((C1C3K) this.LIZIZ.LIZIZ(C1C3K.class)).LIZ;
                        if (schemaInfo == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("schemaInfo");
                        }
                        C1517130pTQ c1517130pTQ = new C1517130pTQ(map2);
                        String strLIZLLL = c1517130pTQ.LIZLLL("appId");
                        String strLIZLLL2 = c1517130pTQ.LIZLLL("startPage");
                        c1517130pTQ.LIZLLL("extraData");
                        String strLJ = c1517130pTQ.LJ("versionType", "current");
                        c1517130pTQ.LIZLLL("callFrom");
                        c1517130pTQ.LIZLLL("location");
                        if ((!Intrinsics.areEqual(strLJ, "latest")) && (!Intrinsics.areEqual(strLJ, "current"))) {
                            C1C39.LIZIZ(0, "navigateToMiniProgram", "versionType invalid", jSONObject);
                        }
                        SchemaInfo.Builder builder = new SchemaInfo.Builder();
                        builder.appId(strLIZLLL);
                        builder.startPage(strLIZLLL2);
                        builder.scene(schemaInfo.getScene());
                        JSONObject bdpLog = schemaInfo.getBdpLog();
                        if (bdpLog != null) {
                            builder.bdpLog(bdpLog);
                        }
                        C19HS.LIZJ("oc_api_naviminiapp_call", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("group_id", strLIZIZ), TuplesKt.to("card_id", strLIZ), TuplesKt.to(Scene.SCENE_SERVICE, schemaInfo.getScene())));
                        SchemaInfo schemaInfoBuild = builder.build();
                        BdpPlatformService bdpPlatformService = (BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class);
                        if (schemaInfoBuild != null) {
                            schema = schemaInfoBuild.toSchema();
                        } else {
                            schema = null;
                        }
                        bdpPlatformService.open(schema, null, null);
                        C1C39.LJ("navigateToMiniProgram", jSONObject);
                        if (interfaceC1809530x52 != null) {
                            interfaceC1809530x52.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        }
                    }
                }, new C1C39(c1c36) { // from class: X.0x6m
                    @Override // X.C1C39
                    public final String LIZ(String str2) {
                        return "async";
                    }

                    {
                        List listListOf = CollectionsKt__CollectionsJVMKt.listOf("openSchema");
                    }

                    @Override // X.C1C39
                    public final void LIZJ(Map<String, ? extends Object> map2, InterfaceC1809530x52 interfaceC1809530x52) throws JSONException {
                        String schema;
                        JSONObject jSONObject = new JSONObject();
                        if (map2 == null) {
                            C1C39.LIZIZ(0, "openSchema", "params is null", jSONObject);
                            if (interfaceC1809530x52 != null) {
                                interfaceC1809530x52.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                return;
                            }
                            return;
                        }
                        C1C33 c1c332 = (C1C33) this.LIZIZ.LIZIZ(C1C33.class);
                        String strLIZIZ = c1c332.LIZIZ();
                        String strLIZ = c1c332.LIZ();
                        SchemaInfo schemaInfo = ((C1C3K) this.LIZIZ.LIZIZ(C1C3K.class)).LIZ;
                        if (schemaInfo == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("schemaInfo");
                        }
                        String strLIZLLL = new C1517130pTQ(map2).LIZLLL("schema");
                        if (Intrinsics.areEqual(strLIZLLL, "")) {
                            C1C39.LIZIZ(0, "openSchema", "schema is illegal", jSONObject);
                            if (interfaceC1809530x52 != null) {
                                interfaceC1809530x52.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                return;
                            }
                            return;
                        }
                        Uri uri = Uri.parse(strLIZLLL);
                        Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
                        String host = uri.getHost();
                        boolean zEquals = TextUtils.equals("microapp", host);
                        boolean zEquals2 = TextUtils.equals("microgame", host);
                        if (!zEquals && !zEquals2) {
                            ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openSchema(this.LIZIZ.LIZ(), strLIZLLL);
                        } else {
                            SchemaInfo schemaInfoBuild = new SchemaInfo.Builder(strLIZLLL).build();
                            C19HS.LIZJ("oc_api_open_schema", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("group_id", strLIZIZ), TuplesKt.to("card_id", strLIZ), TuplesKt.to(Scene.SCENE_SERVICE, schemaInfo.getScene())));
                            BdpPlatformService bdpPlatformService = (BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class);
                            if (schemaInfoBuild != null) {
                                schema = schemaInfoBuild.toSchema();
                            } else {
                                schema = null;
                            }
                            bdpPlatformService.open(schema, null, null);
                        }
                        C1C39.LJ("openSchema", jSONObject);
                        if (interfaceC1809530x52 != null) {
                            interfaceC1809530x52.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        }
                    }
                }, new ShowToastApi(c1c36), new ShowModalApi(c1c36), new ShowActionSheetApi(c1c36), new HideToastApi(c1c36));
            }

            /* JADX WARN: Code restructure failed: missing block: B:10:0x002b, code lost:
            
                return "";
             */
            @Override // X.C1C25
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String LIZIZ(java.lang.String r5, java.util.Map<java.lang.String, ? extends java.lang.Object> r6, X.InterfaceC1809530x52 r7) {
                /*
                    r4 = this;
                    java.util.List<X.1C39> r0 = r4.LIZ
                    java.util.Iterator r1 = r0.iterator()
                L6:
                    boolean r0 = r1.hasNext()
                    java.lang.String r3 = ""
                    if (r0 == 0) goto L2b
                    java.lang.Object r2 = r1.next()
                    X.1C39 r2 = (X.C1C39) r2
                    java.util.List<java.lang.String> r0 = r2.LIZ
                    boolean r0 = r0.contains(r5)
                    if (r0 == 0) goto L6
                    java.lang.String r1 = r2.LIZ(r5)
                    java.lang.String r0 = "async"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L2c
                    r2.LIZJ(r6, r7)
                L2b:
                    return r3
                L2c:
                    java.lang.String r3 = r2.LIZLLL(r6)
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1C37.LIZIZ(java.lang.String, java.util.Map, X.0x52):java.lang.String");
            }
        }));
        final String str2 = c1c8r.LIZLLL;
        final String str3 = c1c8r.LJ;
        final BdpAppStatusListener bdpAppStatusListener = (BdpAppStatusListener) map.get("config_view_listener");
        LynxViewClient lynxViewClient = new LynxViewClient(context, str2, str3, bdpAppStatusListener) { // from class: X.1C8Z
            public int a;
            public int b;
            public int c;
            public final Context d;
            public final String e;
            public final String f;
            public final BdpAppStatusListener g;

            @Override // com.lynx.tasm.LynxViewClient
            public final void onFirstScreen() throws JSONException {
                C19HS.LIZJ("oc_template_render_firstscreen", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("group_id", this.e), TuplesKt.to("card_id", this.f)));
                BdpAppStatusListener bdpAppStatusListener2 = this.g;
                if (!(bdpAppStatusListener2 instanceof AbstractC2229591C8c)) {
                    bdpAppStatusListener2 = null;
                }
                AbstractC2229591C8c abstractC2229591C8c = (AbstractC2229591C8c) bdpAppStatusListener2;
                if (abstractC2229591C8c != null) {
                    abstractC2229591C8c.LIZ();
                }
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onLoadSuccess() throws JSONException {
                BdpLogger.i("OneCardApp", "onLoadSuccess");
                int i = this.a + 1;
                this.a = i;
                C19HS.LIZJ("oc_template_render_success", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("group_id", this.e), TuplesKt.to("card_id", this.f), TuplesKt.to("count", Integer.valueOf(i))));
                BdpAppStatusListener bdpAppStatusListener2 = this.g;
                if (bdpAppStatusListener2 != null) {
                    bdpAppStatusListener2.onLaunchFinish(0, "", null);
                }
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onPageUpdate() throws JSONException {
                int i = this.b + 1;
                this.b = i;
                C19HS.LIZJ("oc_template_render_update", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("group_id", this.e), TuplesKt.to("card_id", this.f), TuplesKt.to("count", Integer.valueOf(i))));
                BdpAppStatusListener bdpAppStatusListener2 = this.g;
                if (!(bdpAppStatusListener2 instanceof AbstractC2229591C8c)) {
                    bdpAppStatusListener2 = null;
                }
                AbstractC2229591C8c abstractC2229591C8c = (AbstractC2229591C8c) bdpAppStatusListener2;
                if (abstractC2229591C8c != null) {
                    abstractC2229591C8c.LIZIZ();
                }
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onPageStart(String str4) throws JSONException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPageStart: ");
                sb.append(str4);
                BdpLogger.i("OneCardApp", StringBuilderCache.release(sb));
                C19HS.LIZJ("oc_template_render_start", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("group_id", this.e), TuplesKt.to("card_id", this.f)));
            }

            @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
            public final void onReceivedError(LynxError lynxError) throws JSONException {
                String msg;
                int errorCode;
                String msg2;
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceivedError: ");
                if (lynxError != null) {
                    msg = lynxError.getMsg();
                } else {
                    msg = null;
                }
                sb.append(msg);
                objArr[0] = StringBuilderCache.release(sb);
                BdpLogger.i("OneCardApp", objArr);
                if (lynxError != null) {
                    errorCode = lynxError.getErrorCode();
                    if (lynxError.getErrorCode() == 201) {
                        Lazy lazy = OneCardJsErrorReporter.LIZ;
                        final Context context2 = this.d;
                        final String msg3 = lynxError.getMsg();
                        final String str4 = this.e;
                        final String str5 = this.f;
                        BdpThreadUtil.runOnWorkIO(new Runnable() { // from class: X.0olq
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    Lazy lazy2 = OneCardJsErrorReporter.LIZ;
                                    OneCardJsErrorReporter.LIZ(context2, msg3, str4, str5);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.one1.rep1.OneCardJsErrorReporter$reportJsError$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("lynx_errorcode", lynxError.getErrorCode());
                    jSONObject.put("lynx_errormsg", lynxError.getMsg());
                    BdpMonitor bdpMonitorLIZIZ = C492450JCu.LIZ.LIZIZ(this.d);
                    if (bdpMonitorLIZIZ != null) {
                        bdpMonitorLIZIZ.monitorEvent("oc_lynx_error", jSONObject, null, null);
                    }
                } else {
                    errorCode = 0;
                }
                this.c++;
                String str6 = this.e;
                String str7 = this.f;
                if (lynxError == null || (msg2 = lynxError.getMsg()) == null) {
                    msg2 = "lynx render error";
                }
                C19HS.LIZJ("oc_template_render_error", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("group_id", str6), TuplesKt.to("card_id", str7), TuplesKt.to(MiPushCommandMessage.KEY_REASON, msg2), TuplesKt.to("count", Integer.valueOf(this.c)), TuplesKt.to("err_no", Integer.valueOf(errorCode))));
            }

            {
                this.d = context;
                this.e = str2;
                this.f = str3;
                this.g = bdpAppStatusListener;
            }
        };
        ImageInterceptor imageInterceptorCreateLynxImageInterceptor = oneCardViewService.createLynxImageInterceptor(c2229621C8f.LJIILJJIL);
        if (activity != null) {
            context = activity;
        }
        return oneCardViewService.createOneCardView(context, lynxViewBuilder, lynxViewClient, imageInterceptorCreateLynxImageInterceptor);
    }
}
