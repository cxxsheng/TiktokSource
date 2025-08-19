package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfigProvider;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01dV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C420201dV implements SceneStoreConfigProvider {
    public static final List<SceneStoreConfig> LIZIZ = new ArrayList();

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfigProvider
    public final List<SceneStoreConfig> getConfigs() {
        return LIZIZ;
    }

    static {
        SceneStoreConfigProvider.LIZ.getClass();
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_scene_store_SceneStoreConfigProvider = MonsterSingleTon.com_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_scene_store_SceneStoreConfigProvider(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_scene_store_SceneStoreConfigProvider, "getServices(...)");
        Iterator it = setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_scene_store_SceneStoreConfigProvider.iterator();
        while (it.hasNext()) {
            ((ArrayList) LIZIZ).addAll(((SceneStoreConfigProvider) it.next()).getConfigs());
        }
    }
}
