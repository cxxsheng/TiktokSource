package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basicmodule.bytesync.NearbyByteSyncManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.refresh.experiment.NearbyByteSyncRefreshSettings;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994750bss implements InterfaceC1005820cAj {
    public static final boolean LIZ;
    public static final CopyOnWriteArrayList<C989600bkZ> LIZIZ;

    @Override // X.InterfaceC1005820cAj
    public final String getTag() {
        return null;
    }

    static {
        C994750bss c994750bss = new C994750bss();
        LIZIZ = new CopyOnWriteArrayList<>();
        if (!LIZ) {
            NearbyByteSyncRefreshSettings.LIZ.getClass();
            if (NearbyByteSyncRefreshSettings.LIZLLL) {
                LIZ = true;
                NearbyByteSyncManager.LIZ.LIZ(8, c994750bss);
            }
        }
    }

    @Override // X.InterfaceC1005820cAj
    public final void LIZ(String str, NearbySyncData syncData, LifeNoticeStruct noticeStruct) {
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        Intrinsics.checkNotNullParameter(noticeStruct, "noticeStruct");
        String rawData = noticeStruct.getRawData();
        if (rawData != null && rawData.length() != 0 && 0 == 0) {
            try {
                C989620bkb c989620bkb = (C989620bkb) C09E0.LIZ().fromJson(noticeStruct.getRawData(), C989620bkb.class);
                if (c989620bkb != null) {
                    c989620bkb.LJIIJ(noticeStruct.getLogId());
                    Iterator<C989600bkZ> it = LIZIZ.iterator();
                    while (it.hasNext()) {
                        it.next().LIZLLL(c989620bkb, 1);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.dia.ref.sou.byt17", "chanddes2sho1me", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
