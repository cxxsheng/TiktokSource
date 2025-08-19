package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JUK, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JUK extends C0JUJ {
    public final String LIZIZ;
    public final List<String> LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0JUK(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = C0JUK.class.getSimpleName();
        this.LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"jpg", "jpeg", "png", "bmp", "gif", LiveAudienceAvatarConfig.V2, LiveAudienceAvatarConfig.V1});
    }
}
