package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.api.ChatStorageCleanServiceImpl;
import com.ss.android.ugc.aweme.im.service.chatstorage.IChatStorageService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05kR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1482405kR {
    public static final /* synthetic */ C1482405kR LIZ = new C1482405kR();

    public static IChatStorageService LIZ() {
        IChatStorageService iChatStorageServiceLJII;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IChatStorageService.class, false);
        if (serviceFromMap != null) {
            iChatStorageServiceLJII = (IChatStorageService) serviceFromMap;
        } else {
            iChatStorageServiceLJII = ChatStorageCleanServiceImpl.LJII();
        }
        Intrinsics.checkNotNullExpressionValue(iChatStorageServiceLJII, "getService(...)");
        return iChatStorageServiceLJII;
    }
}
