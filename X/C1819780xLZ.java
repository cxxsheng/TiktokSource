package X;

import Y.ACallableS423S0100000_36;
import Y.AContinuationS681S0100000_36;
import bolts.Task;
import com.bytedance.android.xr.common.notification.XrNotificationRequestManager;
import com.bytedance.android.xr.impl.notification.MissCallNotificationUtils;
import com.bytedance.android.xr.impl.notification.MissCallNotificationWidget;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.xrsdk_api.base.notification.IXrNotificationApi;
import com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget;
import com.bytedance.android.xr.xrsdk_api.model.MissCallSource;
import com.bytedance.android.xr.xrsdk_api.model.VoipMissCallInfo;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrMissCallSafeSetting;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xLZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1819780xLZ implements IXrNotificationApi {
    public static final C1819780xLZ LIZ = new C1819780xLZ();

    @Override // com.bytedance.android.xr.xrsdk_api.base.notification.IXrNotificationApi
    public final void needHideMissCallNotification() {
        MissCallNotificationUtils.LIZ.getClass();
        if (XrMissCallSafeSetting.LIZ()) {
            XrNotificationRequestManager xrNotificationRequestManager = XrNotificationRequestManager.LIZ;
            xrNotificationRequestManager.getClass();
            C1819860xLh c1819860xLh = XrNotificationRequestManager.LIZJ;
            AbstractC1820110xM6 abstractC1820110xM6 = null;
            if (c1819860xLh != null) {
                abstractC1820110xM6 = c1819860xLh.LIZ;
            }
            if ((abstractC1820110xM6 instanceof MissCallNotificationWidget) && abstractC1820110xM6 != null) {
                xrNotificationRequestManager.LJIIIIZZ(c1819860xLh);
            }
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.notification.IXrNotificationApi
    public final void showMissCallNotification(VoipMissCallInfo missCallInfo) {
        Intrinsics.checkNotNullParameter(missCallInfo, "missCallInfo");
        MissCallNotificationUtils.LIZ.getClass();
        MissCallNotificationUtils.LIZ(missCallInfo, null);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.notification.IXrNotificationApi
    public final void showNotification(NotificationWidget content) {
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        InterfaceC1817040xH9 interfaceC1817040xH9LJ = XrHostUtils.LJ();
        if (interfaceC1817040xH9LJ != null) {
            interfaceC1817040xH9LJ.LJIIJ(new C1820140xM9(content));
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.notification.IXrNotificationApi
    public final void onColdStartPullMissCalls(List<VoipMissCallInfo> list) {
        MissCallNotificationUtils missCallNotificationUtils = MissCallNotificationUtils.LIZ;
        if (MissCallNotificationUtils.LJ == null) {
            missCallNotificationUtils.getClass();
            MissCallNotificationUtils.LJ = Boolean.valueOf(((InterfaceC1815200xEB) MissCallNotificationUtils.LIZLLL.getValue()).getBoolean("xr_miss_call_clear_data", false));
        } else {
            missCallNotificationUtils.getClass();
        }
        if (Intrinsics.areEqual(MissCallNotificationUtils.LJ, Boolean.FALSE)) {
            Boolean bool = Boolean.TRUE;
            MissCallNotificationUtils.LJ = bool;
            missCallNotificationUtils.getClass();
            ((InterfaceC1815200xEB) MissCallNotificationUtils.LIZLLL.getValue()).LIZ(bool, "xr_miss_call_clear_data");
            return;
        }
        if (list == null || list.size() == 0) {
            return;
        }
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        for (VoipMissCallInfo voipMissCallInfo : list) {
            voipMissCallInfo.setIntimacy(size);
            voipMissCallInfo.setSource(MissCallSource.COLD_START.getValue());
            arrayList.add(voipMissCallInfo.getSecUid());
            size--;
        }
        Task.callInBackground(new ACallableS423S0100000_36(arrayList, 2)).continueWith(new AContinuationS681S0100000_36(list, 0), Task.UI_THREAD_EXECUTOR);
    }
}
