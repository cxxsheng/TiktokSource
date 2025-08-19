package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomService;
import com.ss.android.ugc.aweme.im.format.service.IMInternalFormatServiceImpl;
import com.ss.android.ugc.aweme.im.internal.AccessService;
import com.ss.android.ugc.aweme.im.internal.DBService;
import com.ss.android.ugc.aweme.im.internal.GroupService;
import com.ss.android.ugc.aweme.im.internal.IAccessService;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.internal.IDbService;
import com.ss.android.ugc.aweme.im.internal.IGroupService;
import com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService;
import com.ss.android.ugc.aweme.im.internal.ILegacyService;
import com.ss.android.ugc.aweme.im.internal.IMessageListService;
import com.ss.android.ugc.aweme.im.internal.INotificationService;
import com.ss.android.ugc.aweme.im.internal.IRelationService;
import com.ss.android.ugc.aweme.im.internal.LegacyService;
import com.ss.android.ugc.aweme.im.internal.MessageListService;
import com.ss.android.ugc.aweme.im.internal.NotificationService;
import com.ss.android.ugc.aweme.im.internal.RelationService;

/* renamed from: X.0vdu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1754270vdu {
    public static IAccessService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAccessService.class, false);
        if (serviceFromMap != null) {
            return (IAccessService) serviceFromMap;
        }
        return AccessService.LJIIIIZZ();
    }

    public static IChatRoomService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IChatRoomService.class, false);
        if (serviceFromMap != null) {
            return (IChatRoomService) serviceFromMap;
        }
        return ChatRoomService.LIZJ();
    }

    public static IDbService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDbService.class, false);
        if (serviceFromMap != null) {
            return (IDbService) serviceFromMap;
        }
        return DBService.LJFF();
    }

    public static IGroupService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGroupService.class, false);
        if (serviceFromMap != null) {
            return (IGroupService) serviceFromMap;
        }
        return GroupService.LIZ();
    }

    public static IIMInternalFormatService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMInternalFormatService.class, false);
        if (serviceFromMap != null) {
            return (IIMInternalFormatService) serviceFromMap;
        }
        return IMInternalFormatServiceImpl.LIZ();
    }

    public static ILegacyService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILegacyService.class, false);
        if (serviceFromMap != null) {
            return (ILegacyService) serviceFromMap;
        }
        return LegacyService.LIZLLL();
    }

    public static IMessageListService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMessageListService.class, false);
        if (serviceFromMap != null) {
            return (IMessageListService) serviceFromMap;
        }
        return MessageListService.LJJIZ();
    }

    public static INotificationService LJII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INotificationService.class, false);
        if (serviceFromMap != null) {
            return (INotificationService) serviceFromMap;
        }
        return NotificationService.LJI();
    }

    public static IRelationService LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRelationService.class, false);
        if (serviceFromMap != null) {
            return (IRelationService) serviceFromMap;
        }
        return RelationService.LJIIIIZZ();
    }
}
