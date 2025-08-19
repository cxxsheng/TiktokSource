package X;

import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CheckParamResult;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CmV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C327880CmV extends AbstractC327660Cm9<C327910CmY> {
    public final AnchorV4VM a;

    public C327880CmV(AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.a = anchorV4VM;
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final CheckParamResult<C327910CmY> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
        String str;
        Map map2;
        Map map3;
        Map map4;
        Intrinsics.checkNotNullParameter(action, "action");
        if (map != null) {
            Object obj = map.get("product_id");
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            Object obj2 = map.get("request_params");
            if (obj2 instanceof Map) {
                map2 = (Map) obj2;
            } else {
                map2 = null;
            }
            Object obj3 = map.get("dialog_show_action");
            if (obj3 instanceof Map) {
                map3 = (Map) obj3;
            } else {
                map3 = null;
            }
            C327900CmX c327900CmXLIZ = C327890CmW.LIZ(map3);
            Object obj4 = map.get("dialog_confirm_action");
            if (obj4 instanceof Map) {
                map4 = (Map) obj4;
            } else {
                map4 = null;
            }
            C327910CmY c327910CmY = new C327910CmY(str, map2, c327900CmXLIZ, C327890CmW.LIZ(map4));
            Map<String, Object> map5 = c327910CmY.LIZIZ;
            if (map5 != null && !map5.isEmpty()) {
                return CheckParamResult.Companion.normalResult(c327910CmY);
            }
        }
        return CheckParamResult.Companion.errorResult("request params is null");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0052  */
    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onHandle(com.bytedance.android.ecom.arch.slice.action.ActionContext r21, com.bytedance.android.ecom.arch.slice.action.SlcCommonAction r22, java.lang.Object r23, com.bytedance.android.ecom.arch.slice.action.ActionUIContext r24, com.bytedance.android.ecom.arch.slice.action.ExecuteContext r25) {
        /*
            r20 = this;
            r5 = r23
            X.0CmY r5 = (X.C327910CmY) r5
            java.lang.String r0 = "actionContext"
            r8 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "action"
            r9 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r11 = r25
            r10 = r24
            r6 = r20
            if (r5 == 0) goto L52
            java.util.Map<java.lang.String, java.lang.Object> r1 = r5.LIZIZ     // Catch: java.lang.Throwable -> L95
            if (r1 == 0) goto L52
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L95
            int r0 = r1.size()     // Catch: java.lang.Throwable -> L95
            int r0 = kotlin.collections.MapsKt.mapCapacity(r0)     // Catch: java.lang.Throwable -> L95
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L95
            java.util.Set r0 = r1.entrySet()     // Catch: java.lang.Throwable -> L95
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Throwable -> L95
        L33:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L95
            if (r0 == 0) goto L54
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Throwable -> L95
            r0 = r2
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L95
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L95
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L95
            java.lang.Object r0 = r2.getValue()     // Catch: java.lang.Throwable -> L95
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L95
            r4.put(r1, r0)     // Catch: java.lang.Throwable -> L95
            goto L33
        L52:
            r0 = 0
            goto L91
        L54:
            X.0Cy9 r0 = com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3Api.LIZ     // Catch: java.lang.Throwable -> L95
            kotlin.jvm.internal.ALambdaS21S0600000_7 r12 = new kotlin.jvm.internal.ALambdaS21S0600000_7     // Catch: java.lang.Throwable -> L95
            r19 = 3
            r13 = r11
            r14 = r6
            r15 = r8
            r16 = r9
            r17 = r10
            r18 = r5
            r12.<init>(r13, r14, r15, r16, r17, r18, r19)     // Catch: java.lang.Throwable -> L95
            r0.getClass()     // Catch: java.lang.Throwable -> L95
            com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3Api r0 = X.C335100Cy9.LIZIZ     // Catch: java.lang.Throwable -> L95
            if (r0 == 0) goto L8f
            io.reactivex.Observable r1 = r0.depositPresaleAppointWithParams(r4)     // Catch: java.lang.Throwable -> L95
            if (r1 == 0) goto L8f
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()     // Catch: java.lang.Throwable -> L95
            io.reactivex.Observable r1 = r1.subscribeOn(r0)     // Catch: java.lang.Throwable -> L95
            if (r1 == 0) goto L8f
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()     // Catch: java.lang.Throwable -> L95
            io.reactivex.Observable r1 = r1.observeOn(r0)     // Catch: java.lang.Throwable -> L95
            if (r1 == 0) goto L8f
            X.06AT r0 = new X.06AT     // Catch: java.lang.Throwable -> L95
            r0.<init>()     // Catch: java.lang.Throwable -> L95
            r1.subscribe(r0)     // Catch: java.lang.Throwable -> L95
        L8f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L95
        L91:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L95
            goto La8
        L95:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.sl.act1.bot1.pdp30"
            java.lang.String r0 = "oh"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        La8:
            java.lang.Throwable r2 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r2 == 0) goto Ld0
            if (r11 == 0) goto Lb3
            X.AbstractC327660Cm9.LIZ(r6, r11)
        Lb3:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "exception: "
            r1.append(r0)
            java.lang.String r0 = r2.getMessage()
            r1.append(r0)
            java.lang.String r7 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r12 = "1004"
            r13 = 0
            r14 = 64
            r15 = r13
            com.bytedance.android.ecom.arch.slice.action.CommonActionHandler.reportActionError$default(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
        Ld0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C327880CmV.onHandle(com.bytedance.android.ecom.arch.slice.action.ActionContext, com.bytedance.android.ecom.arch.slice.action.SlcCommonAction, java.lang.Object, com.bytedance.android.ecom.arch.slice.action.ActionUIContext, com.bytedance.android.ecom.arch.slice.action.ExecuteContext):void");
    }
}
