package com.bytedance.android.annie.bridge.method;

import X.AbstractC667110PzO;
import X.AbstractC667130PzQ;
import X.AbstractC667140PzR;
import X.C647260PKf;
import X.C647280PKh;
import X.C647310PKk;
import android.content.SharedPreferences;
import com.bytedance.android.annie.bridge.method.abs.GetStorageItemResultModel;
import com.bytedance.android.annie.bridge.method.abs.RemoveStorageItemResultModel;
import com.bytedance.android.annie.bridge.method.abs.SetStorageItemResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes8.dex */
public final class StorageMethods {
    public static final /* synthetic */ int LIZ = 0;

    public static final class RemoveStorageItemMethod extends AbstractC667140PzR<C647260PKf, RemoveStorageItemResultModel> {
        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
        public void invoke(C647260PKf params, CallContext context) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(context, "context");
            String strLIZIZ = params.LIZIZ();
            if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
                String strLIZIZ2 = params.LIZIZ();
                String strLIZ = params.LIZ();
                if (strLIZ == null) {
                    strLIZ = "js_kv_methods_20191113";
                }
                RemoveStorageItemResultModel removeStorageItemResultModel = new RemoveStorageItemResultModel();
                removeStorageItemResultModel.LIZ(RemoveStorageItemResultModel.Code.Success);
                removeStorageItemResultModel.LIZIZ("SUCCESS");
                SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context.getContext(), strLIZ, 0).edit();
                Intrinsics.checkNotNullExpressionValue(editorEdit, "context.context.getShare…text.MODE_PRIVATE).edit()");
                if (editorEdit.remove(strLIZIZ2).commit()) {
                    finishWithResult(removeStorageItemResultModel);
                    return;
                } else {
                    finishWithFailure();
                    return;
                }
            }
            finishWithFailure();
        }
    }

    public static final class GetStorageItemMethod extends AbstractC667130PzQ<C647280PKh, GetStorageItemResultModel> {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0098  */
        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void invoke(X.C647280PKh r6, com.bytedance.ies.web.jsbridge2.CallContext r7) {
            /*
                r5 = this;
                java.lang.String r0 = "params"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                java.lang.String r0 = "context"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                com.bytedance.android.annie.bridge.method.abs.GetStorageItemResultModel r2 = new com.bytedance.android.annie.bridge.method.abs.GetStorageItemResultModel
                r2.<init>()
                java.lang.String r4 = r6.LIZIZ()
                java.lang.String r0 = r6.LIZIZ()
                r3 = 0
                if (r0 == 0) goto L9c
                boolean r0 = kotlin.text.StringsKt.isBlank(r0)
                if (r0 != 0) goto L9c
                java.lang.String r1 = r6.LIZ()
                if (r1 != 0) goto L28
                java.lang.String r1 = "js_kv_methods_20191113"
            L28:
                android.content.Context r0 = r7.getContext()
                android.content.SharedPreferences r1 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r0, r1, r3)
                java.lang.String r0 = "context.context.getShare…iz, Context.MODE_PRIVATE)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                com.bytedance.android.annie.bridge.method.abs.GetStorageItemResultModel$Code r0 = com.bytedance.android.annie.bridge.method.abs.GetStorageItemResultModel.Code.Success
                r2.LIZ(r0)
                r0 = 0
                java.lang.String r1 = r1.getString(r4, r0)
                if (r1 == 0) goto L65
                com.google.gson.Gson r4 = new com.google.gson.Gson
                r4.<init>()
                java.lang.Class<com.bytedance.android.annie.bridge.method.StorageValue> r0 = com.bytedance.android.annie.bridge.method.StorageValue.class
                java.lang.Object r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r4, r1, r0)
                com.bytedance.android.annie.bridge.method.StorageValue r0 = (com.bytedance.android.annie.bridge.method.StorageValue) r0
                java.lang.String r3 = r0.getValue()
                java.lang.String r0 = r0.getType()
                com.bytedance.android.annie.bridge.method.StorageDataType r0 = com.bytedance.android.annie.bridge.method.StorageDataType.valueOf(r0)
                int[] r1 = X.C647300PKj.LIZ
                int r0 = r0.ordinal()
                r0 = r1[r0]
                switch(r0) {
                    case 1: goto L6e;
                    case 2: goto L77;
                    case 3: goto L80;
                    case 4: goto L96;
                    case 5: goto L89;
                    case 6: goto L90;
                    default: goto L65;
                }
            L65:
                java.lang.String r0 = "SUCCESS"
                r2.LIZJ(r0)
                r5.finishWithResult(r2)
                return
            L6e:
                boolean r0 = java.lang.Boolean.parseBoolean(r3)
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
                goto L96
            L77:
                int r0 = java.lang.Integer.parseInt(r3)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
                goto L96
            L80:
                double r0 = java.lang.Double.parseDouble(r3)
                java.lang.Double r3 = java.lang.Double.valueOf(r0)
                goto L96
            L89:
                java.lang.Class<java.util.List> r0 = java.util.List.class
                java.lang.Object r3 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r4, r3, r0)
                goto L96
            L90:
                java.lang.Class<java.util.Map> r0 = java.util.Map.class
                java.lang.Object r3 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r4, r3, r0)
            L96:
                if (r3 == 0) goto L65
                r2.LIZIZ(r3)
                goto L65
            L9c:
                r5.finishWithFailure()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.bridge.method.StorageMethods.GetStorageItemMethod.invoke(X.0PKh, com.bytedance.ies.web.jsbridge2.CallContext):void");
        }
    }

    public static final class SetStorageItemMethod extends AbstractC667110PzO<C647310PKk, SetStorageItemResultModel> {
        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
        public void invoke(C647310PKk params, CallContext context) {
            Object objCreateFailure;
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(context, "context");
            String strLIZJ = params.LIZJ();
            if (strLIZJ != null && !StringsKt__StringsKt.isBlank(strLIZJ)) {
                String strLIZ = params.LIZ();
                if (strLIZ == null) {
                    strLIZ = "js_kv_methods_20191113";
                }
                SetStorageItemResultModel setStorageItemResultModel = new SetStorageItemResultModel();
                setStorageItemResultModel.LIZ(SetStorageItemResultModel.Code.Success);
                setStorageItemResultModel.LIZIZ("SUCCESS");
                Object objLIZIZ = params.LIZIZ();
                if (objLIZIZ != null) {
                    Gson gson = new Gson();
                    try {
                        if (objLIZIZ instanceof Boolean) {
                            objCreateFailure = gson.toJson(new StorageValue("Boolean", objLIZIZ.toString()));
                        } else if (objLIZIZ instanceof Integer) {
                            objCreateFailure = gson.toJson(new StorageValue("Int", objLIZIZ.toString()));
                        } else if (objLIZIZ instanceof Double) {
                            objCreateFailure = gson.toJson(new StorageValue("Number", objLIZIZ.toString()));
                        } else if (objLIZIZ instanceof String) {
                            objCreateFailure = gson.toJson(new StorageValue("String", objLIZIZ.toString()));
                        } else if (objLIZIZ instanceof List) {
                            String json = gson.toJson(objLIZIZ);
                            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(value)");
                            objCreateFailure = gson.toJson(new StorageValue("List", json));
                        } else if (objLIZIZ instanceof Map) {
                            String json2 = gson.toJson(objLIZIZ);
                            Intrinsics.checkNotNullExpressionValue(json2, "gson.toJson(value)");
                            objCreateFailure = gson.toJson(new StorageValue("Map", json2));
                        } else {
                            objCreateFailure = "";
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ann.br.met.sto36", "wravawty", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    String str = (String) objCreateFailure;
                    if (str != null) {
                        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context.getContext(), strLIZ, 0).edit();
                        Intrinsics.checkNotNullExpressionValue(editorEdit, "context.context.getShare…text.MODE_PRIVATE).edit()");
                        if (editorEdit.putString(params.LIZJ(), str).commit()) {
                            finishWithResult(setStorageItemResultModel);
                            return;
                        } else {
                            finishWithFailure();
                            return;
                        }
                    }
                }
                finishWithFailure();
                return;
            }
            finishWithFailure();
        }
    }
}
