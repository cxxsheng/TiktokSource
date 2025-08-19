package X;

import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.bridge.method.abs.GetUserInfoResultModel;
import com.bytedance.android.annie.service.userinfo.IUserInfoService;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mzl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421860mzl extends AbstractC1414750moI<JsonObject, GetUserInfoResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0oiC] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String bizKey = context.getBizKey();
        Intrinsics.checkNotNullExpressionValue(bizKey, "context.bizKey");
        IUserInfoService iUserInfoService = (IUserInfoService) Annie.LJIIIZ(IUserInfoService.class, bizKey);
        GetUserInfoResultModel getUserInfoResultModel = new GetUserInfoResultModel();
        iUserInfoService.hasLogin();
        getUserInfoResultModel.LIZ(GetUserInfoResultModel.Code.Success);
        getUserInfoResultModel.LIZJ("Call Success !");
        getUserInfoResultModel.LIZIZ(Boolean.FALSE);
        getUserInfoResultModel.LIZLLL(new Object() { // from class: X.0oiC

            @SerializedName("shortID")
            public String LIZ;

            @SerializedName("userID")
            public String LIZIZ;

            @SerializedName("secUserID")
            public String LIZJ;

            @SerializedName("nickName")
            public String LIZLLL;

            @SerializedName("avatarURL")
            public String LJ;

            @SerializedName("isBoundPhone")
            public Boolean LJFF;
        });
        finishWithResult(getUserInfoResultModel);
    }
}
