package Y;

import X.C559630LqQ;
import X.C970110bF8;
import X.C970130bFA;
import X.C970460bFh;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeRegistry;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSocialEffectSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.ugc.aweme.ImSocialBaseData;
import com.ss.ugc.aweme.ImSocialEffectModel;
import com.ss.ugc.aweme.ImSocialRequestType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS142S0400000_23;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class ACallableS57S0300000_23 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042 A[Catch: all -> 0x00b7, TryCatch #0 {all -> 0x00b7, blocks: (B:3:0x000c, B:8:0x0026, B:10:0x002a, B:17:0x0042, B:18:0x004a, B:20:0x0051, B:22:0x0057, B:23:0x005b, B:27:0x0083, B:29:0x008b, B:30:0x0094, B:32:0x009d, B:34:0x00a3, B:35:0x00a7, B:12:0x0034, B:14:0x003a), top: B:41:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$0(Y.ACallableS57S0300000_23 r15) {
        /*
            java.lang.Object r2 = r15.l0
            com.bytedance.ies.bullet.core.kit.bridge.BridgeRegistry r2 = (com.bytedance.ies.bullet.core.kit.bridge.BridgeRegistry) r2
            java.lang.Object r6 = r15.l1
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r5 = r15.l2
            org.json.JSONObject r5 = (org.json.JSONObject) r5
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lb7
            r3.<init>()     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r1 = "action"
            java.lang.String r0 = "jsb_invoke"
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r1 = "type"
            java.lang.String r0 = "bullet"
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> Lb7
            r9 = 0
            if (r2 == 0) goto L23
            goto L26
        L23:
            r4 = r9
        L24:
            r7 = r9
            goto L3e
        L26:
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r1 = r2.c     // Catch: java.lang.Throwable -> Lb7
            if (r1 == 0) goto L23
            java.lang.Class<com.bytedance.ies.bullet.core.container.IBulletContainer> r0 = com.bytedance.ies.bullet.core.container.IBulletContainer.class
            java.lang.Object r4 = r1.provideInstance(r0)     // Catch: java.lang.Throwable -> Lb7
            com.bytedance.ies.bullet.core.container.IBulletContainer r4 = (com.bytedance.ies.bullet.core.container.IBulletContainer) r4     // Catch: java.lang.Throwable -> Lb7
            if (r4 == 0) goto L24
            com.bytedance.ies.bullet.service.base.IKitViewService r0 = r4.getKitView()     // Catch: java.lang.Throwable -> Lb7
            if (r0 == 0) goto L24
            android.view.View r7 = r0.realView()     // Catch: java.lang.Throwable -> Lb7
        L3e:
            java.lang.String r1 = "container"
            if (r7 == 0) goto L7f
            java.lang.Class r0 = r7.getClass()     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r0 = r0.getCanonicalName()     // Catch: java.lang.Throwable -> Lb7
        L4a:
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> Lb7
            X.0pUC r2 = X.C1517610pUC.LIZ     // Catch: java.lang.Throwable -> Lb7
            if (r4 == 0) goto L7d
            com.bytedance.ies.bullet.core.BulletContext r0 = r4.getBulletContext()     // Catch: java.lang.Throwable -> Lb7
            if (r0 == 0) goto L7d
            android.content.Context r0 = r0.getContext()     // Catch: java.lang.Throwable -> Lb7
        L5b:
            r2.getClass()     // Catch: java.lang.Throwable -> Lb7
            X.C1517610pUC.LIZIZ(r0, r3)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r1 = "landing"
            java.util.ArrayList r7 = X.C1517610pUC.LIZJ(r2, r7)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r8 = ","
            r11 = 0
            r14 = 62
            r10 = r9
            r12 = r9
            r13 = r9
            r15 = r9
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r7, r8, r9, r10, r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> Lb7
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> Lb7
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lb7
            r2.<init>()     // Catch: java.lang.Throwable -> Lb7
            goto L81
        L7d:
            r0 = r9
            goto L5b
        L7f:
            r0 = r9
            goto L4a
        L81:
            if (r6 == 0) goto L94
            boolean r0 = r6.isEmpty()     // Catch: java.lang.Throwable -> Lb7
            r0 = r0 ^ 1
            if (r0 == 0) goto L94
            java.lang.String r1 = "name"
            java.lang.Object r0 = r6.get(r11)     // Catch: java.lang.Throwable -> Lb7
            r2.put(r1, r0)     // Catch: java.lang.Throwable -> Lb7
        L94:
            java.lang.String r0 = "params"
            r2.put(r0, r5)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r1 = "url"
            if (r4 == 0) goto Lb5
            android.net.Uri r0 = r4.getCurrentUri()     // Catch: java.lang.Throwable -> Lb7
            if (r0 == 0) goto Lb5
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lb7
        La7:
            r2.put(r1, r0)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r0 = "hybrid_security_monitor"
            com.bytedance.apm.ApmAgent.monitorEvent(r0, r3, r9, r2)     // Catch: java.lang.Throwable -> Lb7
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lb7
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lb7
            goto Lca
        Lb5:
            r0 = r9
            goto La7
        Lb7:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.sec.pro13.DouyinProvider$DouyinMonitorProcessor$handle$1"
            java.lang.String r0 = "call-xLWZpok"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        Lca:
            kotlin.Result r0 = kotlin.Result.m1865boximpl(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS57S0300000_23.call$0(Y.ACallableS57S0300000_23):java.lang.Object");
    }

    public static final Object call$1(ACallableS57S0300000_23 aCallableS57S0300000_23) throws InterruptedException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (((ImSocialEffectModel) aCallableS57S0300000_23.l0) == null) {
            Function1 function1 = (Function1) aCallableS57S0300000_23.l1;
            C970110bF8 c970110bF8 = new C970110bF8();
            c970110bF8.LIZIZ = -1;
            function1.invoke(c970110bF8);
            IMLog2.LIZJ(IMModuleTag.IM_MEDIA, "imSocialEffectModel is null!");
        } else {
            try {
                List list = (List) aCallableS57S0300000_23.l2;
                int i = 1;
                if (list != null && !list.isEmpty()) {
                    IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "getImSpecificData start", null);
                    int size = ((List) aCallableS57S0300000_23.l2).size();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    CountDownLatch countDownLatch = new CountDownLatch(size);
                    ArrayList arrayList = new ArrayList();
                    List<ImSocialRequestType> list2 = (List) aCallableS57S0300000_23.l2;
                    ImSocialEffectModel imSocialEffectModel = (ImSocialEffectModel) aCallableS57S0300000_23.l0;
                    for (ImSocialRequestType imSocialRequestType : list2) {
                        switch (C970130bFA.LIZ[imSocialRequestType.ordinal()]) {
                            case 1:
                                arrayList.add(imSocialRequestType);
                                break;
                            case 2:
                                final ALambdaS142S0400000_23 aLambdaS142S0400000_23 = new ALambdaS142S0400000_23(imSocialEffectModel, (ImSocialEffectModel) linkedHashMap, (Map<ImSocialRequestType, ImSocialBaseData>) imSocialRequestType, (ImSocialRequestType) countDownLatch, (CountDownLatch) 7);
                                Task.callInBackground(new Callable() { // from class: X.01VV
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        try {
                                            aLambdaS142S0400000_23.invoke();
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ef.ImSocialEffectRepository$getAsyncData$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("getAsyncData error ");
                                            sb.append(e);
                                            C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                                break;
                            case 3:
                                final ALambdaS142S0400000_23 aLambdaS142S0400000_232 = new ALambdaS142S0400000_23(imSocialEffectModel, (ImSocialEffectModel) linkedHashMap, (Map<ImSocialRequestType, ImSocialBaseData>) imSocialRequestType, (ImSocialRequestType) countDownLatch, (CountDownLatch) 8);
                                Task.callInBackground(new Callable() { // from class: X.01VV
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        try {
                                            aLambdaS142S0400000_232.invoke();
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ef.ImSocialEffectRepository$getAsyncData$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("getAsyncData error ");
                                            sb.append(e);
                                            C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                                break;
                            case 4:
                                final ALambdaS142S0400000_23 aLambdaS142S0400000_233 = new ALambdaS142S0400000_23(imSocialEffectModel, (ImSocialEffectModel) linkedHashMap, (Map<ImSocialRequestType, ImSocialBaseData>) imSocialRequestType, (ImSocialRequestType) countDownLatch, (CountDownLatch) 9);
                                Task.callInBackground(new Callable() { // from class: X.01VV
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        try {
                                            aLambdaS142S0400000_233.invoke();
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ef.ImSocialEffectRepository$getAsyncData$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("getAsyncData error ");
                                            sb.append(e);
                                            C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                                break;
                            case 5:
                            case 6:
                                final ALambdaS142S0400000_23 aLambdaS142S0400000_234 = new ALambdaS142S0400000_23(imSocialEffectModel, (ImSocialEffectModel) linkedHashMap, (Map<ImSocialRequestType, ImSocialBaseData>) imSocialRequestType, (ImSocialRequestType) countDownLatch, (CountDownLatch) 10);
                                Task.callInBackground(new Callable() { // from class: X.01VV
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        try {
                                            aLambdaS142S0400000_234.invoke();
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ef.ImSocialEffectRepository$getAsyncData$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("getAsyncData error ");
                                            sb.append(e);
                                            C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                                break;
                            default:
                                C559630LqQ.LJFF("unknown type", false, false, false, 14);
                                countDownLatch.countDown();
                                break;
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        final ALambdaS142S0400000_23 aLambdaS142S0400000_235 = new ALambdaS142S0400000_23((ImSocialEffectModel) aCallableS57S0300000_23.l0, (ImSocialEffectModel) arrayList, (List<ImSocialRequestType>) countDownLatch, (CountDownLatch) linkedHashMap, (Map<ImSocialRequestType, ImSocialBaseData>) 11);
                        Task.callInBackground(new Callable() { // from class: X.01VV
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                try {
                                    aLambdaS142S0400000_235.invoke();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ef.ImSocialEffectRepository$getAsyncData$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("getAsyncData error ");
                                    sb.append(e);
                                    C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                    countDownLatch.await(ImSocialEffectSetting.LIZ().LIZJ(), TimeUnit.SECONDS);
                    long count = countDownLatch.getCount();
                    if (linkedHashMap.size() == size) {
                        i = 0;
                    } else if (!(!linkedHashMap.isEmpty())) {
                        i = -1;
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getImSpecificData await finish, cost ");
                    sb.append(jCurrentTimeMillis2);
                    sb.append(", count ");
                    sb.append(count);
                    sb.append(", code ");
                    sb.append(i);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    Function1 function12 = (Function1) aCallableS57S0300000_23.l1;
                    C970110bF8 c970110bF82 = new C970110bF8();
                    c970110bF82.LIZIZ = i;
                    c970110bF82.LIZ = linkedHashMap;
                    function12.invoke(c970110bF82);
                    C970460bFh.LIZ(i, jCurrentTimeMillis2, null, (List) aCallableS57S0300000_23.l2, linkedHashMap);
                } else {
                    Function1 function13 = (Function1) aCallableS57S0300000_23.l1;
                    C970110bF8 c970110bF83 = new C970110bF8();
                    c970110bF83.LIZIZ = -1;
                    function13.invoke(c970110bF83);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ef.ImSocialEffectRepository$getImSocialEffectData$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getImSpecificData error ");
                sb2.append(e);
                C559630LqQ.LJFF(StringBuilderCache.release(sb2), false, false, false, 14);
                Function1 function14 = (Function1) aCallableS57S0300000_23.l1;
                C970110bF8 c970110bF84 = new C970110bF8();
                c970110bF84.LIZIZ = -1;
                function14.invoke(c970110bF84);
                C970460bFh.LIZ(-1, System.currentTimeMillis() - jCurrentTimeMillis, e.getMessage(), (List) aCallableS57S0300000_23.l2, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS57S0300000_23(Object obj, BridgeRegistry bridgeRegistry, List<String> list, JSONObject jSONObject) {
        this.$t = jSONObject;
        this.l0 = obj;
        this.l1 = bridgeRegistry;
        this.l2 = list;
    }
}
