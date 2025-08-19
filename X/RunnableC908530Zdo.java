package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.livesdk.preview.widgets.AbsPlayerWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.wormhole.WormholePreview;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zdo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class RunnableC908530Zdo implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ WormholePreview a;

    public RunnableC908530Zdo(WormholePreview wormholePreview) {
        this.a = wormholePreview;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbsPlayerWidget absPlayerWidget;
        Boolean boolValueOf;
        Boolean value;
        InterfaceC904790ZUs interfaceC904790ZUsUi;
        ILivePlayerClient iLivePlayerClient;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        ArrayList<Integer> arrayListLJII;
        Long lValueOf;
        C920120ZwV c920120ZwV;
        Long lValueOf2;
        C920120ZwV c920120ZwV2;
        IRoomEventHub eventHub2;
        MutableLiveData<Boolean> firstFrame2;
        Map<String, Object> map = C908570Zds.LIZ;
        WormholePreview wormholePreview = this.a;
        if (wormholePreview.LIZIZ == 2 && (absPlayerWidget = wormholePreview.LIZ) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enableWormholeCheck:");
            sb.append(C908570Zds.LIZJ(absPlayerWidget.Eh().j));
            sb.append(",isVHSelected:");
            sb.append(absPlayerWidget.B);
            sb.append(",isPreviewing:");
            sb.append(absPlayerWidget.C);
            sb.append(",isInWormhole:");
            InterfaceC904790ZUs interfaceC904790ZUsUi2 = absPlayerWidget.Ui();
            Aweme aweme = null;
            if (interfaceC904790ZUsUi2 != null) {
                boolValueOf = Boolean.valueOf(interfaceC904790ZUsUi2.isInWormhole());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            sb.append(",firstFrame:");
            ILivePlayerClient iLivePlayerClient2 = absPlayerWidget.u;
            if (iLivePlayerClient2 != null && (eventHub2 = iLivePlayerClient2.getEventHub()) != null && (firstFrame2 = eventHub2.getFirstFrame()) != null) {
                value = firstFrame2.getValue();
            } else {
                value = null;
            }
            sb.append(value);
            StringBuilderCache.release(sb);
            if (C908570Zds.LIZJ(absPlayerWidget.Eh().j) && !absPlayerWidget.B && !absPlayerWidget.C && (interfaceC904790ZUsUi = absPlayerWidget.Ui()) != null && interfaceC904790ZUsUi.isInWormhole() && (iLivePlayerClient = absPlayerWidget.u) != null && (eventHub = iLivePlayerClient.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null && Intrinsics.areEqual(firstFrame.getValue(), Boolean.FALSE)) {
                String strLIZ = C919380ZvJ.LIZ(absPlayerWidget.u);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("currentSegment:");
                sb2.append(strLIZ);
                C908570Zds.LIZ(StringBuilderCache.release(sb2));
                if (strLIZ == null) {
                    return;
                }
                switch (strLIZ.hashCode()) {
                    case -1824756084:
                        if (!strLIZ.equals("tcp_connect")) {
                            return;
                        }
                        break;
                    case -1555008205:
                        if (!strLIZ.equals("first_video_package")) {
                            return;
                        }
                        break;
                    case -1341410855:
                        if (!strLIZ.equals("tcp_first_package")) {
                            return;
                        }
                        break;
                    case 576053712:
                        if (!strLIZ.equals("player_dns_analysis")) {
                            return;
                        }
                        break;
                    default:
                        return;
                }
                Map<String, Object> map2 = C908570Zds.LIZ;
                if (map2 != null && !map2.isEmpty()) {
                    arrayListLJII = C908570Zds.LIZJ;
                } else {
                    arrayListLJII = C908570Zds.LIZLLL.LJII();
                }
                if (!arrayListLJII.contains(Integer.valueOf(TTNetInit.getEffectiveConnectionType()))) {
                    return;
                }
                C908570Zds.LIZ("wormhole pull timeOut :deleteCurrentItem");
                if (C908570Zds.LIZLLL.LIZLLL() && Intrinsics.areEqual(absPlayerWidget.Eh().j, "homepage_hot")) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("满足条件热更新下一个无流直播间:");
                    Room room = absPlayerWidget.o;
                    if (room != null) {
                        lValueOf2 = Long.valueOf(room.getRoomId());
                    } else {
                        lValueOf2 = null;
                    }
                    sb3.append(lValueOf2);
                    StringBuilderCache.release(sb3);
                    EventBusWrapper.post(new C03AO("wormhole_preview_check", absPlayerWidget.p));
                    VHPreviewContext vHPreviewContextEh = absPlayerWidget.Eh();
                    if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV2 = (C920120ZwV) vHPreviewContextEh) != null) {
                        aweme = c920120ZwV2.x2;
                    }
                    C908570Zds.LIZLLL(aweme, absPlayerWidget.Eh().j, "preview_wormhole_check_hot_update");
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("满足条件删除下一个无流直播间:");
                Room room2 = absPlayerWidget.o;
                if (room2 != null) {
                    lValueOf = Long.valueOf(room2.getRoomId());
                } else {
                    lValueOf = null;
                }
                sb4.append(lValueOf);
                StringBuilderCache.release(sb4);
                VHPreviewContext vHPreviewContextEh2 = absPlayerWidget.Eh();
                if ((vHPreviewContextEh2 instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh2) != null) {
                    aweme = c920120ZwV.x2;
                }
                C908570Zds.LIZIZ(aweme, absPlayerWidget.Eh().j, "preview_wormhole_check");
            }
        }
    }
}
