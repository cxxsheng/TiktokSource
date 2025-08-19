package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS82S0110000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KgO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527930KgO {
    public static String LIZ = "";
    public static String LIZIZ = "";
    public static Map<String, String> LIZJ = new LinkedHashMap();

    public static void LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Creation creation = CreationDslKt.creation(AFLambdaS365S0000000_12.get$arr$(100));
        creation.setFeatureConfig(CreationDslKt.featureConfig(AFLambdaS365S0000000_12.get$arr$(101)));
        IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
        AlbumComposer album = creation.getAlbum();
        if (album == null) {
            album = new AlbumComposer(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }
        IComposerService.DefaultImpls.startAlbum$default(iComposerServiceComposerService, activity, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), null, creation.getFeatureConfig(), creation.getFlowConfig(), null, 288, null);
    }

    public static void LIZIZ(FragmentActivity activity, boolean z, List urlList) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        Creation creation = CreationDslKt.creation(AFLambdaS365S0000000_12.get$arr$(100));
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS82S0110000_12(urlList, (List<Message>) z, true)));
        IComposerService.DefaultImpls.startEditor$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService(), activity, null, null, null, null, null, null, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), null, creation.getFeatureConfig(), creation.getFlowConfig(), null, null, 25726, null);
    }
}
