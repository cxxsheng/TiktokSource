package X;

import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.popup.PopUpService;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pwF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1535000pwF {
    public static List LIZLLL() {
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPopupsStack:");
        List<AbsPopupFragment> list = PopUpService.popupsStack;
        sb.append(list);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPopup");
        return CollectionsKt___CollectionsKt.reversed(list);
    }

    public static void LIZ(AbsPopupFragment popup) {
        Intrinsics.checkNotNullParameter(popup, "popup");
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createBulletPopup:");
        sb.append(popup);
        sb.append(",popupStack:");
        List<AbsPopupFragment> list = PopUpService.popupsStack;
        sb.append(list);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPopup");
        list.add(popup);
    }

    public static AbsPopupFragment LIZIZ(String containerId) {
        Object next;
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Iterator<T> it = PopUpService.popupsStack.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((AbsPopupFragment) next).getContainerId(), containerId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (AbsPopupFragment) next;
    }

    public static AbsPopupFragment LIZJ(String containerId) {
        Object next;
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Iterator<T> it = PopUpService.pendingDestroyPopupsStack.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((AbsPopupFragment) next).getContainerId(), containerId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (AbsPopupFragment) next;
    }
}
