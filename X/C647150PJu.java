package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.OpenGameCPPhotoAlbumResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0PJu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C647150PJu extends AbstractC667300Pzh<C647160PJv, OpenGameCPPhotoAlbumResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0PJt] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) throws JSONException {
        C647160PJv params = (C647160PJv) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("openGameCPPhotoAlbum", json);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("max_image_count", params.LIZLLL());
            jSONObject.put("privacy_cert", params.LJFF());
            jSONObject.put("bottom_view_title", params.LIZ());
            jSONObject.put("next_button_title", params.LJ());
            jSONObject.put("limit_tips", params.LIZIZ());
            jSONObject.put("selected_image_count", params.LJI());
            jSONObject.put("max_file_size", params.LIZJ());
            ?? r3 = new InterfaceC647180PJx() { // from class: X.0PJt
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v0, types: [X.0PJw] */
                /* JADX WARN: Type inference failed for: r7v0, types: [X.0PJs, java.lang.Object] */
                @Override // X.InterfaceC647180PJx
                public final void onSuccess(List<? extends JSONObject> list) {
                    Intrinsics.checkNotNullParameter(list, "list");
                    ArrayList arrayList = new ArrayList();
                    C647150PJu c647150PJu = this.LIZ;
                    for (JSONObject jSONObject2 : list) {
                        c647150PJu.getClass();
                        if (jSONObject2 != null) {
                            ?? r7 = new Object() { // from class: X.0PJs

                                @SerializedName("rawDataWithBase64")
                                public String LIZ;

                                @SerializedName("thumbnailWithBase64")
                                public String LIZIZ;

                                @SerializedName("rawDataUrl")
                                public String LIZJ;

                                @SerializedName("height")
                                public Number LIZLLL;

                                @SerializedName("width")
                                public Number LJ;

                                public final void LIZ(Number number) {
                                    this.LIZLLL = number;
                                }

                                public final void LIZIZ(String str) {
                                    this.LIZJ = str;
                                }

                                public final void LIZJ(Number number) {
                                    this.LJ = number;
                                }
                            };
                            try {
                                r7.LIZIZ(jSONObject2.optString("uri"));
                                r7.LIZ(Integer.valueOf(jSONObject2.optInt("height")));
                                r7.LIZJ(Integer.valueOf(jSONObject2.optInt("width")));
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.js.gam80", "git", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            arrayList.add(r7);
                        }
                    }
                    ?? r32 = new Object() { // from class: X.0PJw

                        @SerializedName("selectedPhotoArray")
                        public List<C647130PJs> LIZ;

                        public final void LIZ(List<C647130PJs> list2) {
                            this.LIZ = list2;
                        }
                    };
                    r32.LIZ(arrayList);
                    C647150PJu c647150PJu2 = this.LIZ;
                    OpenGameCPPhotoAlbumResultModel openGameCPPhotoAlbumResultModel = new OpenGameCPPhotoAlbumResultModel();
                    openGameCPPhotoAlbumResultModel.LIZ(OpenGameCPPhotoAlbumResultModel.Code.Success);
                    openGameCPPhotoAlbumResultModel.LIZIZ(r32);
                    c647150PJu2.finishWithResult(openGameCPPhotoAlbumResultModel);
                }
            };
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != 0) {
                Context context2 = context.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                iGameCPService.t(context2, jSONObject, r3);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.hyb.js.gam80", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            OpenGameCPPhotoAlbumResultModel openGameCPPhotoAlbumResultModel = new OpenGameCPPhotoAlbumResultModel();
            openGameCPPhotoAlbumResultModel.LIZ(OpenGameCPPhotoAlbumResultModel.Code.Failed);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("error_reason", "client crash");
            openGameCPPhotoAlbumResultModel.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            finishWithResult(openGameCPPhotoAlbumResultModel);
        }
    }
}
