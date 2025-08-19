package X;

import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImNetMonitorReportSettings;
import com.ss.android.ugc.aweme.im.sdk.game.IMGameApi;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImNetMonitorInterceptor;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.166V, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C166V {
    public static final IMGameApi LIZ;

    static {
        String str;
        if (LocalTest.get().enableBoe()) {
            str = "i.snssdk.com.boe-gateway.byted.org";
        } else {
            str = "i.snssdk.com";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(str);
        sb.append("/tfe/route/");
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(StringBuilderCache.release(sb));
        if (ImNetMonitorReportSettings.LIZ()) {
            iBuilderCreateBuilder.addInterceptor(new ImNetMonitorInterceptor());
        }
        Object objCreate = iBuilderCreateBuilder.build().create(IMGameApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (IMGameApi) objCreate;
    }
}
