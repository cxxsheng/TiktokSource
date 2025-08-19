package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JUn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C497060JUn extends AbstractC497000JUh {
    public int LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C497060JUn(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
