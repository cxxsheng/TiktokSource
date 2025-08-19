package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.openplatform_ofg_api.jsbridge.entity.InvokeStatus;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS3S5000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pcb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522820pcb implements InterfaceC1522850pce {
    public final List<InterfaceC1522850pce> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1522850pce[]{new InterfaceC1522850pce() { // from class: X.02i6
        @Override // X.InterfaceC1522850pce
        public final String LIZJ(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return "second";
        }

        @Override // X.InterfaceC1522850pce
        public final String LIZ(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            C656702aY c656702aY = C656402aV.LIZ;
            C657002ab c657002abLIZIZ = C656402aV.LIZIZ(url);
            if (c657002abLIZIZ != null) {
                return c657002abLIZIZ.LIZIZ();
            }
            return null;
        }

        @Override // X.InterfaceC1522850pce
        public final boolean shouldIntercept(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            C656702aY c656702aY = C656402aV.LIZ;
            if (C656402aV.LIZIZ(url) != null) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC1522850pce
        public final C1522860pcf LIZIZ(String url, String methodName, JSONObject params) {
            ArrayList arrayList;
            String[] strArrLIZLLL;
            List<String> listFilterNotNull;
            String[] strArrLIZ;
            List<String> listFilterNotNull2;
            String[] strArrLIZ2;
            List<String> listFilterNotNull3;
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(methodName, "methodName");
            Intrinsics.checkNotNullParameter(params, "params");
            C656702aY c656702aY = C656402aV.LIZ;
            C657002ab c657002abLIZIZ = C656402aV.LIZIZ(url);
            boolean z = false;
            if (c657002abLIZIZ != null && (strArrLIZ2 = c657002abLIZIZ.LIZ()) != null && (listFilterNotNull3 = ArraysKt___ArraysKt.filterNotNull(strArrLIZ2)) != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull3, 10));
                for (String strSubstring : listFilterNotNull3) {
                    if (StringsKt__StringsJVMKt.startsWith$default(strSubstring, "ofg.", false, 2, null)) {
                        strSubstring = strSubstring.substring(4);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    }
                    arrayList.add(strSubstring);
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (Intrinsics.areEqual(str, methodName)) {
                        C703402i5.LIZJ("SecondPartyJsbProcessor", "can't invoke: jsb in second party blacklist");
                        return new C1522860pcf(InvokeStatus.CAN_NOT_INVOKE, 1002);
                    }
                    if (StringsKt__StringsJVMKt.startsWith$default(str, "@", z, 2, null)) {
                        try {
                            String strSubstring2 = str.substring(1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            if (Pattern.matches(strSubstring2, methodName)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("can't invoke: jsb in second party blacklist, match pattern ");
                                String strSubstring3 = str.substring(1);
                                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                                sb.append(strSubstring3);
                                C703402i5.LIZJ("SecondPartyJsbProcessor", StringBuilderCache.release(sb));
                                return new C1522860pcf(InvokeStatus.CAN_NOT_INVOKE, 1002);
                            }
                            continue;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ope5.j.jsb1.sec17", "caninv1", "java/lang/Exception", ProfileManager.VERSION);
                            C703402i5.LIZIZ("SecondPartyJsbProcessor", ExceptionsKt__ExceptionsKt.stackTraceToString(e), null);
                        }
                    }
                    z = false;
                }
            }
            C656702aY c656702aYLIZ = C656402aV.LIZ();
            if (c656702aYLIZ != null && (strArrLIZ = c656702aYLIZ.LIZ()) != null && (listFilterNotNull2 = ArraysKt___ArraysKt.filterNotNull(strArrLIZ)) != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull2, 10));
                for (String strSubstring4 : listFilterNotNull2) {
                    if (StringsKt__StringsJVMKt.startsWith$default(strSubstring4, "ofg.", false, 2, null)) {
                        strSubstring4 = strSubstring4.substring(4);
                        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                    }
                    arrayList2.add(strSubstring4);
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(it2.next(), methodName)) {
                        C703402i5.LIZJ("SecondPartyJsbProcessor", "can invoke: global whitelist has permission");
                        return new C1522860pcf(InvokeStatus.CAN_INVOKE, 0);
                    }
                }
            }
            C656702aY c656702aY2 = C656402aV.LIZ;
            C657002ab c657002abLIZIZ2 = C656402aV.LIZIZ(url);
            if (c657002abLIZIZ2 != null && (strArrLIZLLL = c657002abLIZIZ2.LIZLLL()) != null && (listFilterNotNull = ArraysKt___ArraysKt.filterNotNull(strArrLIZLLL)) != null) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
                for (String strSubstring5 : listFilterNotNull) {
                    if (StringsKt__StringsJVMKt.startsWith$default(strSubstring5, "ofg.", false, 2, null)) {
                        strSubstring5 = strSubstring5.substring(4);
                        Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                    }
                    arrayList3.add(strSubstring5);
                }
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    String str2 = (String) it3.next();
                    if (Intrinsics.areEqual(str2, methodName)) {
                        C703402i5.LIZJ("SecondPartyJsbProcessor", "can invoke: inner company host has permission");
                        return new C1522860pcf(InvokeStatus.CAN_INVOKE, 0);
                    }
                    if (StringsKt__StringsJVMKt.startsWith$default(str2, "@", false, 2, null)) {
                        try {
                            String strSubstring6 = str2.substring(1);
                            try {
                                Intrinsics.checkNotNullExpressionValue(strSubstring6, "substring(...)");
                                if (Pattern.matches(strSubstring6, methodName)) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("can invoke: inner company host has permission, match pattern ");
                                    try {
                                        String strSubstring7 = str2.substring(1);
                                        Intrinsics.checkNotNullExpressionValue(strSubstring7, "substring(...)");
                                        sb2.append(strSubstring7);
                                        C703402i5.LIZJ("SecondPartyJsbProcessor", StringBuilderCache.release(sb2));
                                    } catch (Exception e2) {
                                        e = e2;
                                    }
                                    try {
                                        return new C1522860pcf(InvokeStatus.CAN_INVOKE, 0);
                                    } catch (Exception e3) {
                                        e = e3;
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ope5.j.jsb1.sec17", "caninv1", "java/lang/Exception", ProfileManager.VERSION);
                                        C703402i5.LIZIZ("SecondPartyJsbProcessor", ExceptionsKt__ExceptionsKt.stackTraceToString(e), null);
                                    }
                                } else {
                                    continue;
                                }
                            } catch (Exception e4) {
                                e = e4;
                            }
                        } catch (Exception e5) {
                            e = e5;
                        }
                    }
                }
            }
            C703402i5.LIZJ("SecondPartyJsbProcessor", "can not invoke: inner company host has no permission");
            return new C1522860pcf(InvokeStatus.CAN_NOT_INVOKE_BUT_DO_NOT_INTERCEPT, 1001);
        }
    }, new InterfaceC1522850pce() { // from class: X.0pcl
        @Override // X.InterfaceC1522850pce
        public final String LIZJ(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return "third";
        }

        @Override // X.InterfaceC1522850pce
        public final boolean shouldIntercept(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return C0IVO.LIZIZ.containsKey(C0IVO.LIZ(url));
        }

        @Override // X.InterfaceC1522850pce
        public final String LIZ(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return C0IVO.LIZIZ.get(C0IVO.LIZ(url));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.InterfaceC1522850pce
        public final C1522860pcf LIZIZ(String url, String methodName, JSONObject params) {
            boolean z;
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(methodName, "methodName");
            Intrinsics.checkNotNullParameter(params, "params");
            String key = C0IVO.LIZ(url);
            C0IVP c0ivp = C0IVO.LIZ;
            c0ivp.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            ArrayList<String> arrayList = c0ivp.LIZ.get(key);
            int i = 1004;
            try {
                String string = JSONObjectProtectorUtils.getString(params, "client_key");
                String str = C0IVO.LIZIZ.get(C0IVO.LIZ(url));
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = "douyin";
                }
                ALambdaS3S5000000_31 aLambdaS3S5000000_31 = new ALambdaS3S5000000_31(methodName, url, str, string, (String) callScope.getCallResult().value, 0);
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
                aLambdaS3S5000000_31.invoke(eventJsonBuilderNewBuilder);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_third_jsb_hit", eventJsonBuilderNewBuilder.build(), "com.ss.android.ugc.aweme.openplatform_ofg_impl.jsbridge.jsbprocessor.ThridPartyJsbAuthorizeManager", "com.ss.android.ugc.aweme.openplatform_ofg_impl.jsbridge.jsbprocessor.ThridPartyJsbAuthorizeManager", "mobEvent", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "0");
                boolean zLJIIJ = OpenPlatformServiceImpl.LJJIII().LJIIJ();
                if (!Intrinsics.areEqual(methodName, "showOpenAuth") && !Intrinsics.areEqual(methodName, "jumpOpenAuthPage")) {
                    z = false;
                } else {
                    z = true;
                }
                if (zLJIIJ && z && !Intrinsics.areEqual(string, str)) {
                    return new C1522860pcf(InvokeStatus.CAN_NOT_INVOKE, 1004);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ope5.j.jsb1.thr4", "caninv1", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showOpenAuth or jumpOpenAuthPage check error: ");
                sb.append(e.getMessage());
                C703402i5.LIZJ("JsbridgeAuthenticationManager", StringBuilderCache.release(sb));
            }
            if (arrayList != null && arrayList.contains(methodName)) {
                C703402i5.LIZJ("JsbridgeAuthenticationManager", "can invoke: have permission");
                return new C1522860pcf(InvokeStatus.CAN_INVOKE, 0);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("can not invoke: openJsbList = ");
            sb2.append(arrayList);
            sb2.append("; url = ");
            sb2.append(url);
            C703402i5.LIZJ("JsbridgeAuthenticationManager", StringBuilderCache.release(sb2));
            if (arrayList == null) {
                i = 1003;
            }
            return new C1522860pcf(InvokeStatus.CAN_NOT_INVOKE, i);
        }
    }});

    @Override // X.InterfaceC1522850pce
    public final String LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        for (InterfaceC1522850pce interfaceC1522850pce : this.LIZ) {
            if (interfaceC1522850pce.shouldIntercept(url)) {
                return interfaceC1522850pce.LIZ(url);
            }
        }
        return null;
    }

    @Override // X.InterfaceC1522850pce
    public final String LIZJ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        for (InterfaceC1522850pce interfaceC1522850pce : this.LIZ) {
            if (interfaceC1522850pce.shouldIntercept(url)) {
                return interfaceC1522850pce.LIZJ(url);
            }
        }
        return "unknown";
    }

    @Override // X.InterfaceC1522850pce
    public final boolean shouldIntercept(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            if (((InterfaceC1522850pce) it.next()).shouldIntercept(url)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1522850pce
    public final C1522860pcf LIZIZ(String url, String methodName, JSONObject params) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(params, "params");
        for (InterfaceC1522850pce interfaceC1522850pce : this.LIZ) {
            if (interfaceC1522850pce.shouldIntercept(url)) {
                return interfaceC1522850pce.LIZIZ(url, methodName, params);
            }
        }
        return new C1522860pcf(InvokeStatus.CAN_INVOKE, 0);
    }
}
