package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.others.LiveNotice;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G08, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G08 {
    public static final /* synthetic */ C0G08 LIZ = new C0G08();

    public static LiveNotice LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(LiveNotice.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (LiveNotice) objCreate;
    }
}
