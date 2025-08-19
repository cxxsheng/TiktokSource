package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.platform.collect.base.CollectClient;
import com.ss.android.ugc.aweme.platform.collect.imp.aweme.AwemeClientBuilderServiceImpl;
import com.ss.android.ugc.aweme.platform.collect.imp.aweme.AwemeCollectBuilder;
import com.ss.android.ugc.aweme.platform.collect.imp.aweme.IAwemeCollectService;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ktn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1341280ktn {
    public static final CollectClient LIZ(String tag, Function1 block) {
        IAwemeCollectService iAwemeCollectServiceLIZIZ;
        Intrinsics.checkNotNullParameter(CollectClient.LJJ, "<this>");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(block, "block");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAwemeCollectService.class, false);
        if (serviceFromMap != null) {
            iAwemeCollectServiceLIZIZ = (IAwemeCollectService) serviceFromMap;
        } else {
            iAwemeCollectServiceLIZIZ = AwemeClientBuilderServiceImpl.LIZIZ();
        }
        AwemeCollectBuilder awemeCollectBuilderLIZ = iAwemeCollectServiceLIZIZ.LIZ();
        block.invoke(awemeCollectBuilderLIZ);
        return awemeCollectBuilderLIZ.LJII(tag);
    }
}
