package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0usQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724830usQ {
    public static final HashMap<String, Integer> LIZ;

    static {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("pic", 27);
        map.put(UGCMonitor.TYPE_VIDEO, 30);
        map.put("audio", 17);
        LIZ = map;
    }

    public static void LIZ(String fileType, boolean z, InterfaceC559030LpS interfaceC559030LpS) {
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("failed!!! fileType=");
            sb.append(fileType);
            sb.append(" extraParams=");
            sb.append(interfaceC559030LpS);
            IMLog.LIZJ(StringBuilderCache.release(sb));
        }
        interfaceC559030LpS.LJJIFFI("file_type", fileType).LJIL(z ? 1 : 0, "is_success");
        C1866710yZG.LJFF("im_file_download", interfaceC559030LpS.builder());
    }

    public static void LIZIZ(String fileType, boolean z, InterfaceC559030LpS interfaceC559030LpS) {
        Map<String, String> mapBuilder;
        C1849320y7D c1849320y7DLJJIFFI;
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        if (interfaceC559030LpS != null && (c1849320y7DLJJIFFI = interfaceC559030LpS.LJJIFFI("file_type", fileType)) != null) {
            c1849320y7DLJJIFFI.LJIL(z ? 1 : 0, "is_success");
        }
        Map<String, String> mapBuilder2 = null;
        if (!z) {
            Integer num = LIZ.get(fileType);
            if (num != null) {
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("send_status", "failure");
                c1849320y7D.LJIL(num.intValue(), "real_message_type");
                c1849320y7D.LJIL(-233, "status_code");
                c1849320y7D.LJIL(4, "raw_check_code");
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                c1849320y7D.LJIL(platformAbility.getPad().LIZJ() ? 1 : 0, "is_watch_chat_together_status");
                platformAbility.getMobEvent().LIZJ();
                C1866710yZG.LJFF("send_message_response", c1849320y7D.builder());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("failed!!! fileType=");
            sb.append(fileType);
            sb.append(" extraParams=");
            if (interfaceC559030LpS != null) {
                mapBuilder = interfaceC559030LpS.builder();
            } else {
                mapBuilder = null;
            }
            sb.append(mapBuilder);
            IMLog.LIZJ(StringBuilderCache.release(sb));
        }
        if (interfaceC559030LpS != null) {
            mapBuilder2 = interfaceC559030LpS.builder();
        }
        C1866710yZG.LJFF("im_file_upload", mapBuilder2);
    }
}
