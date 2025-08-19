package X;

import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.SimpleDataFetchListenerWrapper;
import com.bytedance.bdp.appbase.service.protocol.permission.PermissionService;
import com.bytedance.bdp.cpapi.impl.handler.account.helper.GetUserInfoHelper;
import com.tt.miniapp.event.Event;
import com.tt.miniapphost.util.TimeMeter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J6S, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C0J6S extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        final String str;
        C490700J6b c490700J6b = new C490700J6b(apiInvokeInfo);
        final C490730J6e c490730J6e = (C490730J6e) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        final long jCurrentMillis = TimeMeter.currentMillis();
        BdpPermission bdpPermission = MiniAppPermissions.USER_INFO;
        GetUserInfoHelper getUserInfoHelper = GetUserInfoHelper.INSTANCE;
        BdpAppContext context = c490730J6e.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        boolean zIsGetUserInfoNewLogic = getUserInfoHelper.isGetUserInfoNewLogic(context);
        if (zIsGetUserInfoNewLogic) {
            str = "anonymous";
        } else {
            str = "real";
        }
        Boolean bool = c490700J6b.LIZ;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.withCredentials");
        final boolean zBooleanValue = bool.booleanValue();
        Event.Builder builder = Event.builder("mp_get_user_info", c490730J6e.LIZ, null, null);
        builder.kv("user_info_type", str);
        builder.kv("with_credentials", Boolean.valueOf(zBooleanValue));
        builder.flush();
        ((UserInfoManager) c490730J6e.LIZ.getService(UserInfoManager.class)).getServerUserInfo(bdpPermission, zBooleanValue, ((PermissionService) c490730J6e.LIZ.getService(PermissionService.class)).hasWhiteListApiPermission(c490730J6e.getApiName()), zIsGetUserInfoNewLogic, true, new SimpleDataFetchListenerWrapper<C0J6U>(jCurrentMillis, str, zBooleanValue) { // from class: X.0J6T
            public final /* synthetic */ long LIZIZ;
            public final /* synthetic */ String LIZJ;
            public final /* synthetic */ boolean LIZLLL;

            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
            public final void onSuccess(Object obj) {
                C0J6U data = (C0J6U) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                C490730J6e c490730J6e2 = this.LIZ;
                C490750J6g c490750J6g = new C490750J6g();
                c490750J6g.LIZ.put("userInfo", data.LIZ);
                c490750J6g.LIZ.put("rawData", data.LIZIZ);
                c490750J6g.LIZ.put("encryptedData", data.LIZJ);
                c490750J6g.LIZ.put("iv", data.LIZLLL);
                c490750J6g.LIZ.put("signature", data.LJ);
                c490750J6g.LIZ.put("cloudId", data.LJFF);
                c490730J6e2.callbackOk(c490750J6g.LIZ);
                Event.Builder builder2 = Event.builder("mp_get_user_info_result", this.LIZ.LIZ, null, null);
                builder2.kv("duration", Long.valueOf(TimeMeter.currentMillis() - this.LIZIZ));
                builder2.kv("user_info_type", this.LIZJ);
                builder2.kv("with_credentials", Boolean.valueOf(this.LIZLLL));
                builder2.flush();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.LIZ);
                this.LIZIZ = jCurrentMillis;
                this.LIZJ = str;
                this.LIZLLL = zBooleanValue;
            }
        });
    }

    public C0J6S(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
