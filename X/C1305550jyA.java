package X;

import android.content.Context;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.teen.api.ITeenCreationRecordService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0jyA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305550jyA implements ITeenCreationRecordService {
    public static final C1305550jyA LIZIZ = new C1305550jyA();
    public final /* synthetic */ ITeenCreationRecordService LIZ;

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenCreationRecordService
    public final void checkAndJumpToRecord(Context context, String funcTabName, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(funcTabName, "funcTabName");
        this.LIZ.checkAndJumpToRecord(context, funcTabName, str, str2, str3, str4, str5, str6, str7, str8);
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenCreationRecordService
    public final IInterceptor getVideoRecordInterceptor() {
        return this.LIZ.getVideoRecordInterceptor();
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenCreationRecordService
    public final boolean worksBeenPublished() {
        return this.LIZ.worksBeenPublished();
    }

    public C1305550jyA() {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        this.LIZ = (ITeenCreationRecordService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(ITeenCreationRecordService.class));
    }
}
