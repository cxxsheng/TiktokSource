package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.platform.collect.base.CollectClient;
import com.ss.android.ugc.aweme.platform.collect.imp.music.IMusicCardCollectService;
import com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardClientBuilderServiceImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kto, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1341290kto {
    public static final CollectClient LIZ(String tag, Function1 block) {
        IMusicCardCollectService iMusicCardCollectServiceLIZIZ;
        Intrinsics.checkNotNullParameter(CollectClient.LJJ, "<this>");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(block, "block");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicCardCollectService.class, false);
        if (serviceFromMap != null) {
            iMusicCardCollectServiceLIZIZ = (IMusicCardCollectService) serviceFromMap;
        } else {
            iMusicCardCollectServiceLIZIZ = MusicCardClientBuilderServiceImpl.LIZIZ();
        }
        C1341010ktM c1341010ktMLIZ = iMusicCardCollectServiceLIZIZ.LIZ();
        block.invoke(c1341010ktMLIZ);
        return c1341010ktMLIZ.LIZJ(tag);
    }
}
