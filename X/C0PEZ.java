package X;

import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.hybrid_impl.jsb.GameRegisterGameResourceDownloadResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0PEZ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PEZ extends AbstractC667370Pzo<C645660PEb, GameRegisterGameResourceDownloadResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.11R5] */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.0PE6] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        JsonElement jsonElement;
        Object asString;
        final int iE;
        C645660PEb params = (C645660PEb) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C1EWE.LIZIZ(3, "RESOURCE_DOWNLOAD_REGISTER", GsonProtectorUtils.toJson(new Gson(), params));
        if (params.LIZ() == null) {
            C1EWE.LIZIZ(6, "RESOURCE_DOWNLOAD_REGISTER", "下载信息参数不能为空");
            GameRegisterGameResourceDownloadResultModel gameRegisterGameResourceDownloadResultModel = new GameRegisterGameResourceDownloadResultModel();
            gameRegisterGameResourceDownloadResultModel.LIZ(GameRegisterGameResourceDownloadResultModel.Code.Failed);
            finishWithResult(gameRegisterGameResourceDownloadResultModel);
        }
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("联运服务未初始化完成 ");
            sb.append(params);
            C1EWE.LIZIZ(6, "RESOURCE_DOWNLOAD_REGISTER", StringBuilderCache.release(sb));
            GameRegisterGameResourceDownloadResultModel gameRegisterGameResourceDownloadResultModel2 = new GameRegisterGameResourceDownloadResultModel();
            gameRegisterGameResourceDownloadResultModel2.LIZ(GameRegisterGameResourceDownloadResultModel.Code.Failed);
            finishWithResult(gameRegisterGameResourceDownloadResultModel2);
            return;
        }
        JsonObject jsonObjectLIZ = params.LIZ();
        Object obj2 = null;
        if (jsonObjectLIZ != null) {
            jsonElement = jsonObjectLIZ.get("token");
        } else {
            jsonElement = null;
        }
        if (jsonElement == null) {
            asString = null;
        } else {
            try {
                asString = jsonElement.getAsString();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.js.reg15", "optstr", "java/lang/Throwable", ProfileManager.VERSION);
                asString = ResultKt.createFailure(th);
                Result.m1866constructorimpl(asString);
            }
        }
        Result.m1866constructorimpl(asString);
        if (!Result.m1872isFailureimpl(asString)) {
            obj2 = asString;
        }
        String str = (String) obj2;
        if (str == null) {
            str = "";
        }
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
        if (intOrNull != null) {
            iE = intOrNull.intValue();
        } else {
            iE = iGameCPService.E();
            if (jsonObjectLIZ != null) {
                jsonObjectLIZ.addProperty("token", Integer.valueOf(iE));
            }
        }
        context.getContext();
        JsonObject jsonObjectLIZ2 = params.LIZ();
        Intrinsics.checkNotNull(jsonObjectLIZ2);
        iGameCPService.LLZZJLIL(jsonObjectLIZ2, new C11R4() { // from class: X.11R5
            @Override // X.C11R4
            public final void onCancel() {
                C0PEZ c0pez = this.LIZ;
                int i = iE;
                c0pez.getClass();
                C0PEZ.LJIIIIZZ(4, i, 0, 0);
            }

            @Override // X.C11R4
            public final void onReady() {
                C0PEZ c0pez = this.LIZ;
                int i = iE;
                c0pez.getClass();
                C0PEZ.LJIIIIZZ(0, i, 0, 0);
            }

            @Override // X.C11R4
            public final void LJJI(String str2) {
                C0PEZ c0pez = this.LIZ;
                int i = iE;
                c0pez.getClass();
                C0PEZ.LJIIIIZZ(3, i, 0, 0);
            }

            @Override // X.C11R4
            public final void LJJLIIIIJ(ProgressData progressData) {
                Intrinsics.checkNotNullParameter(progressData, "progressData");
                C0PEZ c0pez = this.LIZ;
                int i = iE;
                int progress = progressData.getProgress();
                c0pez.getClass();
                C0PEZ.LJIIIIZZ(2, i, progress, 0);
            }

            @Override // X.C11R4
            public final void LJJLIIIJJI(ProgressData progressData) {
                Intrinsics.checkNotNullParameter(progressData, "progressData");
                C0PEZ c0pez = this.LIZ;
                int i = iE;
                int progress = progressData.getProgress();
                c0pez.getClass();
                C0PEZ.LJIIIIZZ(1, i, progress, 0);
            }

            @Override // X.C11R4
            public final void LJIJJ(int i) {
                this.LIZ.getClass();
                if (i != 1 && i != 2 && i != 3 && i != 4 && i != 5 && i != 6) {
                    C0PEZ c0pez = this.LIZ;
                    int i2 = iE;
                    c0pez.getClass();
                    C0PEZ.LJIIIIZZ(i, i2, 0, 0);
                }
            }

            @Override // X.C11R4
            public final void onError(int i, int i2) {
                C0PEZ c0pez = this.LIZ;
                int i3 = iE;
                c0pez.getClass();
                C0PEZ.LJIIIIZZ(5, i3, i2, i);
            }
        });
        C1EWE.LIZIZ(3, "RESOURCE_DOWNLOAD_REGISTER", "注册监听并获取 token =" + iE + ' ');
        GameRegisterGameResourceDownloadResultModel gameRegisterGameResourceDownloadResultModel3 = new GameRegisterGameResourceDownloadResultModel();
        gameRegisterGameResourceDownloadResultModel3.LIZ(GameRegisterGameResourceDownloadResultModel.Code.Success);
        ?? r2 = new Object() { // from class: X.0PE6

            @SerializedName("token")
            public Number LIZ;

            public final void LIZ(Number number) {
                this.LIZ = number;
            }
        };
        r2.LIZ(Integer.valueOf(iE));
        gameRegisterGameResourceDownloadResultModel3.LIZIZ(r2);
        finishWithResult(gameRegisterGameResourceDownloadResultModel3);
    }

    public static void LJIIIIZZ(int i, int i2, int i3, int i4) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("download_status", i);
        jSONObject.put("token", i2);
        jSONObject.put("process", i3);
        jSONObject.put("errorCode", i4);
        InterfaceC19641011m9 interfaceC19641011m9 = (InterfaceC19641011m9) C646030PFm.LIZ(InterfaceC19641011m9.class);
        if (interfaceC19641011m9 != null) {
            interfaceC19641011m9.sendEventToAllJsBridges("game.notifyResourceDownloadStatus", jSONObject);
        }
    }
}
