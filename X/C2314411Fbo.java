package X;

import bytekn.foundation.io.file.FileManager;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.RemoteAssetModel;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.cache.KNCKCacheManager;
import com.ss.ugc.effectplatform.util.EffectUtilsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fbo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314411Fbo {
    public static boolean LIZIZ(RemoteAssetModel remoteAssetModel, EffectConfig effectConfig) {
        KNCKCacheManager kNCKCacheManagerLIZ;
        C2314401Fbn c2314401FbnLIZLLL;
        Intrinsics.checkNotNullParameter(remoteAssetModel, "remoteAssetModel");
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Object obj = effectConfig.LJJIJIIJI;
        if (obj != null && (kNCKCacheManagerLIZ = C2314371Fbk.LIZ(obj)) != null && (c2314401FbnLIZLLL = kNCKCacheManagerLIZ.LIZLLL(new C2314401Fbn(remoteAssetModel))) != null) {
            FileManager fileManager = FileManager.LIZ;
            String str = c2314401FbnLIZLLL.LJFF;
            fileManager.getClass();
            if (FileManager.LIZLLL(str) && EffectUtilsKt.LIZIZ(c2314401FbnLIZLLL.LJFF)) {
                remoteAssetModel.setLocalFileSize(c2314401FbnLIZLLL.LJIIIZ);
                return true;
            }
            return false;
        }
        return false;
    }

    public static List LIZ(Effect effect, EffectConfig effectConfig) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        List<RemoteAssetModel> remote_asset_list = effect.getRemote_asset_list();
        if (remote_asset_list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : remote_asset_list) {
            RemoteAssetModel remoteAssetModel = (RemoteAssetModel) obj;
            List<String> file_url = remoteAssetModel.getFile_url();
            if (file_url == null || file_url.isEmpty() || !LIZIZ(remoteAssetModel, effectConfig)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
