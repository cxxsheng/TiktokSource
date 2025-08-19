package X;

import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.DisturbStatus;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.PermissionControl;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.ServiceAccount;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.Subcategory;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeChannel;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeStatus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0FTb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394760FTb {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC390210FBo) it.next()).clone());
        }
        return arrayList;
    }

    public static boolean LIZIZ(ServiceAccount serviceAccount) {
        PermissionControl permissionControl;
        if (serviceAccount != null && (permissionControl = serviceAccount.getPermissionControl()) != null && permissionControl.getSubStatus() == SubscribeStatus.SUB.getValue()) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(SubscribeChannel subscribeChannel) {
        if (subscribeChannel != null && subscribeChannel.getSubStatus() == SubscribeStatus.SUB.getValue()) {
            return true;
        }
        return false;
    }

    public static boolean LJ(Integer num) {
        int value = SubscribeStatus.SUB.getValue();
        if (num != null && num.intValue() == value) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(ServiceAccount serviceAccount) {
        PermissionControl permissionControl;
        if (serviceAccount != null && (permissionControl = serviceAccount.getPermissionControl()) != null && permissionControl.getDisturbStatus() == DisturbStatus.UN_DISTURB.getValue()) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(Subcategory subcategory) {
        List<SubscribeChannel> channelList;
        if (subcategory != null && (channelList = subcategory.getChannelList()) != null) {
            if ((channelList instanceof Collection) && channelList.isEmpty()) {
                return false;
            }
            Iterator<T> it = channelList.iterator();
            while (it.hasNext()) {
                if (LIZLLL((SubscribeChannel) it.next())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
