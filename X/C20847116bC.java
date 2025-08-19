package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.SubscribeInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16bC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20847116bC {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(SubscribeInfo subscribeInfo) {
        List<String> listSubList = null;
        if (subscribeInfo != null) {
            List<String> localAvatarUrl = subscribeInfo.getLocalAvatarUrl();
            if (localAvatarUrl != null && localAvatarUrl.size() > 1) {
                Intrinsics.checkNotNull(localAvatarUrl);
                listSubList = localAvatarUrl.subList(1, localAvatarUrl.size());
            }
            subscribeInfo.setLocalAvatarUrl(listSubList);
        }
    }

    @JvmStatic
    public static final void LIZJ(SubscribeInfo subscribeInfo) {
        List<String> urlList;
        String str;
        List<String> listListOf;
        List<String> localAvatarUrl = null;
        if (subscribeInfo != null) {
            localAvatarUrl = subscribeInfo.getLocalAvatarUrl();
        }
        UrlModel urlModel = C0FQE.LIZIZ().avatar168x168;
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null && C1748690vUu.LIZIZ(urlList) && (str = urlList.get(0)) != null && subscribeInfo != null) {
            if (localAvatarUrl != null && !localAvatarUrl.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                arrayList.addAll(localAvatarUrl);
                listListOf = arrayList;
            } else {
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(str);
            }
            subscribeInfo.setLocalAvatarUrl(listListOf);
        }
    }

    public static List LIZ(List list) {
        if (list != null && !list.isEmpty()) {
            int size = 4;
            if (list.size() < 4) {
                size = list.size();
            }
            List listSubList = list.subList(0, size);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSubList) {
                if (C1748690vUu.LIZIZ(((C964700b6P) obj).LIZ())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                List<String> listLIZ = ((C964700b6P) it.next()).LIZ();
                Intrinsics.checkNotNull(listLIZ);
                arrayList2.add(listLIZ.get(0));
            }
            return arrayList2;
        }
        return null;
    }
}
