package X;

import android.os.Bundle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.PreConnectConfig;
import com.bytedance.android.livesdkapi.player.preload.model.PlayerPreloadRequest;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Avo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class RunnableC282690Avo implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C282710Avq a;
    public final /* synthetic */ C282550Ava b;
    public final /* synthetic */ C281670AuA c;

    public RunnableC282690Avo(C282710Avq c282710Avq, C282550Ava c282550Ava, C281670AuA c281670AuA) {
        this.a = c282710Avq;
        this.b = c282550Ava;
        this.c = c281670AuA;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C282700Avp c282700Avp;
        C04JT c04jtLIZJ;
        C282700Avp c282700Avp2;
        String stringBinderData;
        IRoomModuleService iRoomModuleService;
        ILiveSplitEnterRoomUtils liveSplitEnterRoomUtils;
        C282710Avq c282710Avq = this.a;
        C282700Avp c282700Avp3 = new C282700Avp(this.b);
        c282700Avp3.LJI = this.c.LJ;
        c282710Avq.LIZLLL = c282700Avp3;
        if (this.b.LIZLLL && (iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)) != null && (liveSplitEnterRoomUtils = iRoomModuleService.getLiveSplitEnterRoomUtils()) != null) {
            liveSplitEnterRoomUtils.LIZ(Long.valueOf(Long.parseLong(this.c.LIZLLL)));
        }
        C282700Avp c282700Avp4 = this.a.LIZLLL;
        String str = "";
        if (c282700Avp4 != null) {
            C281670AuA enterParams = this.c;
            Intrinsics.checkNotNullParameter(enterParams, "enterParams");
            String str2 = c282700Avp4.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VirtualContainer---CreateContainer, roomId = ");
            sb.append(enterParams.LIZLLL);
            sb.append(", uniqueKey = ");
            String str3 = c282700Avp4.LJI;
            if (str3 == null) {
                str3 = "";
            }
            sb.append(str3);
            sb.append(", hashcode = ");
            sb.append(c282700Avp4.hashCode());
            ALogger.i(str2, StringBuilderCache.release(sb));
            c282700Avp4.LJFF.LIZJ(new C282910AwA(enterParams));
        }
        C282700Avp c282700Avp5 = this.a.LIZLLL;
        if (c282700Avp5 != null) {
            C281670AuA enterParams2 = this.c;
            Intrinsics.checkNotNullParameter(enterParams2, "enterParams");
            String str4 = c282700Avp5.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("VirtualContainer---BindContainer, roomId = ");
            sb2.append(enterParams2.LIZLLL);
            sb2.append(", uniqueKey = ");
            String str5 = c282700Avp5.LJI;
            if (str5 == null) {
                str5 = "";
            }
            sb2.append(str5);
            sb2.append(", hashcode = ");
            sb2.append(c282700Avp5.hashCode());
            ALogger.i(str4, StringBuilderCache.release(sb2));
            c282700Avp5.LJFF.LIZJ(new C282900Aw9(enterParams2));
        }
        if (this.b.LJ && (c282700Avp2 = this.a.LIZLLL) != null) {
            C281670AuA enterParams3 = this.c;
            Intrinsics.checkNotNullParameter(enterParams3, "enterParams");
            String str6 = c282700Avp2.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("VirtualContainer---preConnect, roomId = ");
            String str7 = c282700Avp2.LIZIZ;
            if (str7 == null) {
                str7 = "";
            }
            sb3.append(str7);
            sb3.append(", uniqueKey = ");
            String str8 = c282700Avp2.LJI;
            if (str8 == null) {
                str8 = "";
            }
            sb3.append(str8);
            sb3.append(",hashcode = ");
            sb3.append(c282700Avp2.hashCode());
            ALogger.i(str6, StringBuilderCache.release(sb3));
            Bundle bundle = enterParams3.LJFF;
            IRoom iRoom = enterParams3.LJII;
            if (bundle != null && iRoom != null && (stringBinderData = LiveBundleOptUtils.getStringBinderData(bundle, "live.intent.extra.PULL_STREAM_DATA")) != null) {
                PreConnectConfig value = C275690AkW.LIZ.getValue();
                PlayerPreloadRequest.Builder builder = new PlayerPreloadRequest.Builder();
                long jLIZ = value.LIZ();
                if (jLIZ > 0) {
                    builder.LIZ = jLIZ;
                }
                builder.LIZIZ = 0;
                builder.LIZJ = stringBinderData;
                String strLIZ = null;
                IRoom iRoom2 = null;
                if (value.getResolutionEnabled()) {
                    if (iRoom instanceof Room) {
                        iRoom2 = iRoom;
                    }
                    strLIZ = C282760Avv.LIZ(iRoom2);
                }
                builder.resolution(strLIZ);
                LivePlayer.playerService().getPreloadService().LIZ(builder.LIZ());
            }
        }
        if (this.b.LJFF && (c282700Avp = this.a.LIZLLL) != null) {
            C281670AuA enterParams4 = this.c;
            Intrinsics.checkNotNullParameter(enterParams4, "enterParams");
            String str9 = c282700Avp.LIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("VirtualContainer---prePreare, roomId = ");
            String str10 = c282700Avp.LIZIZ;
            if (str10 == null) {
                str10 = "";
            }
            sb4.append(str10);
            sb4.append(", uniqueKey = ");
            String str11 = c282700Avp.LJI;
            if (str11 != null) {
                str = str11;
            }
            sb4.append(str);
            sb4.append(",hashcode = ");
            sb4.append(c282700Avp.hashCode());
            ALogger.i(str9, StringBuilderCache.release(sb4));
            String strLIZ2 = C282760Avv.LIZ(enterParams4.LJII);
            if (strLIZ2 != null && (c04jtLIZJ = c282700Avp.LIZLLL.LIZJ()) != null) {
                c04jtLIZJ.prePrepare(strLIZ2);
            }
        }
    }
}
