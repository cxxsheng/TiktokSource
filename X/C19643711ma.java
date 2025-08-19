package X;

import android.content.Context;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.hybrid_impl.jsb.RegisterGamePromoteDownloadResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.internal.ALambdaS183S0101000_39;
import kotlin.jvm.internal.ALambdaS313S0300000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.11ma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19643711ma extends AbstractC1411340min<C19644011md, RegisterGamePromoteDownloadResultModel> {
    public String a = "";
    public int b;

    public static int LJIIIZ(ProgressData progressData) {
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        if (C192182100j.LIZ.getValue().booleanValue()) {
            return progressData.getDisguisedProgress();
        }
        return progressData.getProgress();
    }

    public final void LJIIL(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.b != 2 || (value.length() > 0 && !Intrinsics.areEqual(this.a, value))) {
            this.a = value;
        }
    }

    public final String LJIIJ(JsonElement jsonElement) {
        Object asString;
        Object obj = null;
        if (jsonElement == null) {
            asString = null;
        } else {
            try {
                asString = jsonElement.getAsString();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.js.reg7", "optstr", "java/lang/Throwable", ProfileManager.VERSION);
                asString = ResultKt.createFailure(th);
                Result.m1866constructorimpl(asString);
            }
        }
        Result.m1866constructorimpl(asString);
        if (!Result.m1872isFailureimpl(asString)) {
            obj = asString;
        }
        String str = (String) obj;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static Pair LJIIIIZZ(Context context, String str) {
        Object objCreateFailure;
        List<PlatformSupportPkg> listF;
        boolean z;
        try {
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null && (listF = iGameCPService.F(context, iGameCPService.J(str))) != null) {
                if (!listF.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                boolean z2 = !z;
                if (listF != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listF, 10));
                    Iterator<T> it = listF.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((PlatformSupportPkg) it.next()).getName());
                    }
                    return new Pair(Boolean.valueOf(z2), C1753206n1.LIZ(arrayList));
                }
            }
            Result.m1866constructorimpl(null);
            objCreateFailure = null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.js.reg7", "galcha2rp", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        return null;
    }

    public final void LJIILIIL(C19644011md c19644011md, CallContext callContext) {
        int iW;
        IGameCPService iGameCPService;
        JsonObject jsonObjectLIZ = c19644011md.LIZ();
        if (jsonObjectLIZ == null) {
            return;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(LJIIJ(jsonObjectLIZ.get("token")));
        if (intOrNull != null || ((iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class)) != null && (intOrNull = Integer.valueOf(iGameCPService.E())) != null)) {
            jsonObjectLIZ.addProperty("token", intOrNull);
            intRef.element = intOrNull.intValue();
        }
        IGameCPService iGameCPService2 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        Context context = callContext.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        IGameCPService iGameCPService3 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService3 != null) {
            iW = iGameCPService3.w(jsonObjectLIZ, new C19643611mZ(jsonObjectLIZ, iGameCPService2, this, context, intRef));
        } else {
            iW = 0;
        }
        intRef.element = iW;
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS183S0101000_39(this, iW, 4));
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C19644011md params = (C19644011md) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("registerGamePromoteDownload", json);
        if (params.LIZ() == null) {
            RegisterGamePromoteDownloadResultModel registerGamePromoteDownloadResultModel = new RegisterGamePromoteDownloadResultModel();
            registerGamePromoteDownloadResultModel.LIZ(RegisterGamePromoteDownloadResultModel.Code.Failed);
            finishWithResult(registerGamePromoteDownloadResultModel);
        } else if (C19641711mG.LIZ.getValue().LJII()) {
            ThreadsKt.thread$default(false, false, null, null, 0, new ALambdaS313S0300000_39(this, params, context, 21), 31, null);
        } else {
            LJIILIIL(params, context);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0062 A[PHI: r3
      0x0062: PHI (r3v2 boolean) = (r3v0 boolean), (r3v4 boolean) binds: [B:20:0x004e, B:22:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJJI(X.C19643711ma r4, android.content.Context r5, com.google.gson.JsonObject r6, int r7, int r8, int r9, int r10, java.lang.String r11, int r12) {
        /*
            r0 = r12 & 8
            r3 = 0
            if (r0 == 0) goto L6
            r8 = 0
        L6:
            r0 = r12 & 16
            if (r0 == 0) goto Lb
            r9 = 0
        Lb:
            r0 = r12 & 32
            if (r0 == 0) goto L10
            r10 = 0
        L10:
            r0 = r12 & 64
            java.lang.String r1 = ""
            if (r0 == 0) goto L17
            r11 = r1
        L17:
            r4.b = r7
            r0 = 2
            if (r7 == r0) goto L1f
            r4.LJIIL(r1)
        L1f:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L86
            r2.<init>()     // Catch: java.lang.Throwable -> L86
            java.lang.String r0 = "downStatus"
            r2.put(r0, r7)     // Catch: java.lang.Throwable -> L86
            java.lang.String r0 = "token"
            r2.put(r0, r8)     // Catch: java.lang.Throwable -> L86
            java.lang.String r0 = "process"
            r2.put(r0, r9)     // Catch: java.lang.Throwable -> L86
            java.lang.String r0 = "errorCode"
            r2.put(r0, r10)     // Catch: java.lang.Throwable -> L86
            java.lang.String r0 = "downloadRedeemText"
            r2.put(r0, r11)     // Catch: java.lang.Throwable -> L86
            r0 = 1
            if (r7 == r0) goto L6e
            java.lang.String r0 = "downloadExtra"
            com.google.gson.JsonElement r0 = r6.get(r0)     // Catch: java.lang.Throwable -> L86
            java.lang.String r0 = r4.LJIIJ(r0)     // Catch: java.lang.Throwable -> L86
            kotlin.Pair r1 = LJIIIIZZ(r5, r0)     // Catch: java.lang.Throwable -> L86
            if (r1 == 0) goto L62
            java.lang.Object r0 = r1.getFirst()     // Catch: java.lang.Throwable -> L86
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L86
            boolean r3 = r0.booleanValue()     // Catch: java.lang.Throwable -> L86
            java.lang.Object r1 = r1.getSecond()     // Catch: java.lang.Throwable -> L86
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L86
            if (r1 != 0) goto L64
        L62:
            java.lang.String r1 = "[]"
        L64:
            java.lang.String r0 = "isInstallPackage"
            r2.put(r0, r3)     // Catch: java.lang.Throwable -> L86
            java.lang.String r0 = "installedPackageName"
            r2.put(r0, r1)     // Catch: java.lang.Throwable -> L86
        L6e:
            java.lang.Class<X.11m9> r0 = X.InterfaceC19641011m9.class
            X.0PEI r1 = X.C646030PFm.LIZ(r0)     // Catch: java.lang.Throwable -> L86
            X.11m9 r1 = (X.InterfaceC19641011m9) r1     // Catch: java.lang.Throwable -> L86
            if (r1 == 0) goto L83
            java.lang.String r0 = "gamePromoterDownloadStatusEvent"
            r1.sendEventToAllJsBridges(r0, r2)     // Catch: java.lang.Throwable -> L86
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L86
        L7f:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L86
            goto L85
        L83:
            r0 = 0
            goto L7f
        L85:
            return
        L86:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.g.hyb.js.reg7"
            java.lang.String r0 = "sendowsta"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19643711ma.LJIIJJI(X.11ma, android.content.Context, com.google.gson.JsonObject, int, int, int, int, java.lang.String, int):void");
    }
}
