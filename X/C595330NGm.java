package X;

import android.util.Pair;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NGm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595330NGm {
    public static final String LIZ = "5fb33cde3ebff01c8433ddc22aac0816";

    static {
        GeckoGlobalManager.inst().syncGlobalSettings();
    }

    public static void LIZ(List channels) {
        Intrinsics.checkNotNullParameter(channels, "channels");
        ArrayList arrayList = new ArrayList();
        String strLIZ = C407901bW.LIZ();
        if (strLIZ != null && strLIZ.length() != 0) {
            Iterator it = channels.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                File file = new File(strLIZ);
                String str2 = LIZ;
                if (ResLoadUtils.checkExist(file, str2, str)) {
                    GeckoUtils.getChannelPath(str2, str);
                } else {
                    arrayList.add(str);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        GeckoClient geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(LIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new CheckRequestBodyModel.TargetChannel((String) it2.next()));
        }
        linkedHashMap.put(LIZ, CollectionsKt___CollectionsKt.toList(arrayList2));
        OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
        optionCheckUpdateParams.setChannelUpdatePriority(3);
        optionCheckUpdateParams.setListener(new GeckoUpdateListener() { // from class: X.0O0h
            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onUpdateFinish() {
                super.onUpdateFinish();
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onUpdateFailed(String str3, Throwable th) {
                super.onUpdateFailed(str3, th);
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onUpdateSuccess(String str3, long j) {
                super.onUpdateSuccess(str3, j);
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onCheckRequestIntercept(int i, Map<String, List<Pair<String, Long>>> map, Throwable th) {
                super.onCheckRequestIntercept(i, map, th);
            }
        });
        if (geckoClientFromRegister != null) {
            geckoClientFromRegister.checkUpdateMulti((String) null, linkedHashMap, optionCheckUpdateParams);
        }
    }
}
