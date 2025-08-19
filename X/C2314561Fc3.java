package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.RemoteAssetModel;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.EpABConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fc3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314561Fc3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(HashMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        EpABConfig.INSTANCE.getClass();
        boolean z = EpABConfig.LJIIL;
        if (z) {
            params.put("allow_remote_asset", String.valueOf(z ? 1 : 0));
        }
    }

    public static void LIZIZ(EffectConfig effectConfig, List effectList, List list) {
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        EpABConfig.INSTANCE.getClass();
        if (!EpABConfig.LJIIL) {
            return;
        }
        if (list != null && !list.isEmpty()) {
            C2314821FcT.LIZ.getClass();
            if (list != null && !list.isEmpty()) {
                Iterator it = ((ArrayList) effectList).iterator();
                while (it.hasNext()) {
                    List<RemoteAssetModel> remote_asset_list = ((Effect) it.next()).getRemote_asset_list();
                    if (remote_asset_list != null) {
                        for (RemoteAssetModel remoteAssetModel : remote_asset_list) {
                            if (remoteAssetModel.getFile_uri().length() > 0) {
                                C2314821FcT c2314821FcT = C2314821FcT.LIZ;
                                String file_uri = remoteAssetModel.getFile_uri();
                                c2314821FcT.getClass();
                                List<String> listLIZ = C2314821FcT.LIZ(file_uri, list);
                                if (listLIZ == null) {
                                    listLIZ = new ArrayList<>();
                                }
                                remoteAssetModel.setFile_url(listLIZ);
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = effectList.iterator();
        while (it2.hasNext()) {
            List<RemoteAssetModel> remote_asset_list2 = ((Effect) it2.next()).getRemote_asset_list();
            if (remote_asset_list2 == null) {
                remote_asset_list2 = CollectionsKt__CollectionsKt.emptyList();
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, remote_asset_list2);
        }
        C2314821FcT c2314821FcT2 = C2314821FcT.LIZ;
        String str = effectConfig.LJIIL;
        List list2 = CollectionsKt___CollectionsKt.toList(arrayList);
        c2314821FcT2.getClass();
        C2314821FcT.LJII(str, list2);
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            RemoteAssetModel remoteAssetModel2 = (RemoteAssetModel) next;
            if (remoteAssetModel2.getFile_url() != null) {
                List<String> file_url = remoteAssetModel2.getFile_url();
                Intrinsics.checkNotNull(file_url);
                if (file_url.isEmpty()) {
                }
            }
            arrayList2.add(next);
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            arrayList3.add(((RemoteAssetModel) it4.next()).getId());
        }
        C2315661Fdp.LIZ.LIZIZ(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3), true, null);
    }
}
