package X;

import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.ss.android.ugc.aweme.minigame_impl.merge.permission.MglServerPermissionApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CZv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236801CZv {
    public static final /* synthetic */ C2236801CZv LIZ = new C2236801CZv();

    public static MglServerPermissionApi LIZ() {
        Object objCreate = RetrofitFactoryExtKt.createRetrofit("https://minigame.zijieapi.com/mgplatform").create(MglServerPermissionApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (MglServerPermissionApi) objCreate;
    }
}
