package X;

import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.SimpleDataFetchListenerWrapper;
import com.bytedance.bdp.appbase.service.protocol.permission.PermissionService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.event.Event;
import com.tt.miniapphost.util.TimeMeter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J6X, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C0J6X extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C490710J6c c490710J6c = new C490710J6c(apiInvokeInfo);
        final C490720J6d c490720J6d = (C490720J6d) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        final long jCurrentMillis = TimeMeter.currentMillis();
        BdpPermission bdpPermission = MiniAppPermissions.USER_PROFILE;
        Event.Builder builder = Event.builder("mp_get_user_profile", c490720J6d.LIZ, null, null);
        builder.kv("with_credentials", Boolean.TRUE);
        builder.kv("force", c490710J6c.LIZ);
        builder.flush();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("force = ");
        sb.append(c490710J6c.LIZ.booleanValue());
        BdpLogger.d("GetUserProfileApiHandle", StringBuilderCache.release(sb));
        ((UserInfoManager) c490720J6d.LIZ.getService(UserInfoManager.class)).getServerUserInfo(bdpPermission, true, ((PermissionService) c490720J6d.LIZ.getService(PermissionService.class)).hasWhiteListApiPermission(c490720J6d.getApiName()), false, false, new SimpleDataFetchListenerWrapper<C0J6U>(jCurrentMillis) { // from class: X.0J6W
            public final /* synthetic */ long LIZIZ;

            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
            public final void onSuccess(Object obj) {
                C0J6U data = (C0J6U) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                C490720J6d c490720J6d2 = this.LIZ;
                C490760J6h c490760J6h = new C490760J6h();
                c490760J6h.LIZ.put("userInfo", data.LIZ);
                c490760J6h.LIZ.put("rawData", data.LIZIZ);
                c490760J6h.LIZ.put("encryptedData", data.LIZJ);
                c490760J6h.LIZ.put("iv", data.LIZLLL);
                c490760J6h.LIZ.put("signature", data.LJ);
                c490760J6h.LIZ.put("cloudId", data.LJFF);
                c490720J6d2.callbackOk(c490760J6h.LIZ);
                Event.Builder builder2 = Event.builder("mp_get_user_profile_result", this.LIZ.LIZ, null, null);
                builder2.kv("duration", Long.valueOf(TimeMeter.currentMillis() - this.LIZIZ));
                builder2.flush();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.LIZ);
                this.LIZIZ = jCurrentMillis;
            }
        });
    }

    public C0J6X(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
