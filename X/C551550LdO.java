package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.detail.ultra.DetailFeedComposerServiceImpl;
import com.ss.android.ugc.aweme.detail.ultra.DetailFeedScene;
import com.ss.android.ugc.aweme.detail.ultra.IDetailFeedComposerService;
import com.ss.android.ugc.aweme.detail.ultra.IDetailFeedFactory;
import com.ss.android.ugc.aweme.detail.ultra.config.NavigationParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.Iterator;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LdO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551550LdO {
    public static final void LIZ(DetailFeedScene scene, String from, Function1<? super NavigationParams.Builder, Unit> navigationParams) {
        Object next;
        IDetailFeedComposerService iDetailFeedComposerServiceLIZJ;
        Aweme first;
        ISimPlayer iSimPlayerLLIIJLIL;
        IPlayerManager second;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(navigationParams, "navigationParams");
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_detail_ultra_IDetailFeedFactory = MonsterSingleTon.com_ss_android_ugc_aweme_detail_ultra_IDetailFeedFactory(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_detail_ultra_IDetailFeedFactory, "getServices(...)");
        Iterator it = setCom_ss_android_ugc_aweme_detail_ultra_IDetailFeedFactory.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((IDetailFeedFactory) next).getScene() == scene) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IDetailFeedFactory iDetailFeedFactory = (IDetailFeedFactory) next;
        if (iDetailFeedFactory == null) {
            return;
        }
        NavigationParams.Builder builder = new NavigationParams.Builder();
        navigationParams.invoke(builder);
        Pair<? extends Aweme, ? extends IPlayerManager> pair = builder.LJI;
        if (pair != null && (first = pair.getFirst()) != null) {
            String value = scene.getValue();
            Pair<? extends Aweme, ? extends IPlayerManager> pair2 = builder.LJI;
            if (pair2 != null && (second = pair2.getSecond()) != null) {
                iSimPlayerLLIIJLIL = second.LLIIJLIL();
            } else {
                iSimPlayerLLIIJLIL = null;
            }
            C20073913Zm.LIZJ(first, value, null, iSimPlayerLLIIJLIL);
            builder.LJI = null;
        }
        NavigationParams navigationParams2 = new NavigationParams(scene, from, builder.LIZ, builder.LIZIZ, builder.LIZJ, builder.LIZLLL, builder.LJ, builder.LJFF);
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDetailFeedComposerService.class, false);
        if (serviceFromMap != null) {
            iDetailFeedComposerServiceLIZJ = (IDetailFeedComposerService) serviceFromMap;
        } else {
            iDetailFeedComposerServiceLIZJ = DetailFeedComposerServiceImpl.LIZJ();
        }
        iDetailFeedComposerServiceLIZJ.LIZ(navigationParams2, iDetailFeedFactory.LJIILLIIL());
    }
}
