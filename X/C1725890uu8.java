package X;

import com.ss.android.ugc.aweme.im.sdk.chat.model.TickleConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TickleResource;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.sdk.resource.ResourceConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uu8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725890uu8 {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZIZ() {
        List<TickleConfig> listLJLIIL;
        ResourceConfig resourceConfig = IMResourceManager.LIZLLL;
        if (resourceConfig == null) {
            IMKevaConfig.Companion.getClass();
            resourceConfig = (ResourceConfig) C1750190vXK.LIZ().readByParcel("key_im_resource_config", ResourceConfig.class, true);
        }
        ArrayList arrayList = null;
        if (resourceConfig != null && (listLJLIIL = resourceConfig.LJLIIL()) != null) {
            arrayList = new ArrayList();
            for (Object obj : listLJLIIL) {
                if (Intrinsics.areEqual(((TickleConfig) obj).getConfigType(), "specified_animation")) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public static boolean LIZJ(String str) {
        List listLIZIZ = LIZIZ();
        if (listLIZIZ != null) {
            for (Object obj : listLIZIZ) {
                List<String> emojiList = ((TickleConfig) obj).getEmojiList();
                if (emojiList != null && CollectionsKt___CollectionsKt.contains(emojiList, str)) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public static TickleResource LIZ(String str) {
        Object next;
        List<TickleResource> resourceList;
        Object next2;
        List listLIZIZ = LIZIZ();
        if (listLIZIZ != null) {
            Iterator it = listLIZIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    List<String> emojiList = ((TickleConfig) next2).getEmojiList();
                    if (emojiList != null && emojiList.contains(str)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            TickleConfig tickleConfig = (TickleConfig) next2;
            if (tickleConfig != null) {
                List<TickleResource> resourceList2 = tickleConfig.getResourceList();
                if (resourceList2 == null) {
                    return null;
                }
                return (TickleResource) CollectionsKt___CollectionsKt.firstOrNull((List) resourceList2);
            }
        }
        ResourceConfig resourceConfig = IMResourceManager.LIZLLL;
        if (resourceConfig == null) {
            IMKevaConfig.Companion.getClass();
            resourceConfig = (ResourceConfig) C1750190vXK.LIZ().readByParcel("key_im_resource_config", ResourceConfig.class, true);
            if (resourceConfig == null) {
                return null;
            }
        }
        List<TickleConfig> listLJLIIL = resourceConfig.LJLIIL();
        if (listLJLIIL == null) {
            return null;
        }
        Iterator<T> it2 = listLJLIIL.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (Intrinsics.areEqual(((TickleConfig) next).getConfigType(), "universal_animation")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        TickleConfig tickleConfig2 = (TickleConfig) next;
        if (tickleConfig2 == null || (resourceList = tickleConfig2.getResourceList()) == null) {
            return null;
        }
        return (TickleResource) CollectionsKt___CollectionsKt.firstOrNull((List) resourceList);
    }
}
