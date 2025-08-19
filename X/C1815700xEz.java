package X;

import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.manager.xr.XrCallEntranceManager;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.floating.IXrFloatWindow;
import com.bytedance.android.xr.floating.XrCallingFloatWindowController;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.api.model.SimpleRoomInfo;
import com.bytedance.android.xr.group.room.VoipRoomInfo;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.settings.XrConfigFetchImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.business.IXrRtcServiceUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0xEz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1815700xEz implements IXrRtcServiceUtils {
    public final ConcurrentHashMap<Long, InterfaceC1813980xCD> LIZ = new ConcurrentHashMap<>();

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRtcServiceUtils
    public final boolean LJIIJJI() {
        XrFeedShareSceneManager.a.getClass();
        return XrFeedShareSceneManager.LJJI();
    }

    public final boolean LIZIZ() {
        if (isInAvCall()) {
            XrFeedShareSceneManager.a.getClass();
            if (XrFeedShareSceneManager.LJIILLIIL()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRtcServiceUtils
    public final boolean LJIIIIZZ() {
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LJJIJIIJIL() && xrRoomInfoLIZJ.LJI.getHasClickAccept()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRtcServiceUtils
    public final boolean isInAvCall() {
        AbstractC1814990xDq abstractC1814990xDq;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        if (xrRoomInfoLIZJ != null) {
            if (xrRoomInfoLIZJ.LJJI() || ((abstractC1814990xDq = xrRoomInfoLIZJ.LJJIIZ) != null && abstractC1814990xDq.LJIIIZ())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRtcServiceUtils
    public final boolean isOnTheCall() {
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LJJIIZI()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRtcServiceUtils
    public final boolean LIZ() {
        XrEvnModel xrEvnModel;
        IXrFloatWindow iXrFloatWindow;
        if (!isInAvCall()) {
            return false;
        }
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        if (xrRoomInfoLIZJ == null || (xrEvnModel = xrRoomInfoLIZJ.LJI) == null || !xrEvnModel.isFloatWindow() || (iXrFloatWindow = XrCallingFloatWindowController.b) == null || !iXrFloatWindow.isShowing()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRtcServiceUtils
    public final String LJ() {
        String string;
        XrFeedShareSceneManager.a.getClass();
        if (XrFeedShareSceneManager.LJJ()) {
            string = XQContext.INSTANCE.getContextSecurity().getString(R.string.__res_0x7f11ba55, "");
        } else {
            string = XQContext.INSTANCE.getContextSecurity().getString(R.string.__res_0x7f11bab1, "");
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRtcServiceUtils
    public final long LJIIJ() {
        boolean z;
        ServerRoom serverRoom;
        String roomId;
        AbstractC1814990xDq abstractC1814990xDq;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LJJI()) {
            z = true;
        } else {
            z = false;
        }
        if ((!z && (xrRoomInfoLIZJ == null || (abstractC1814990xDq = xrRoomInfoLIZJ.LJJIIZ) == null || !abstractC1814990xDq.LJIIIZ())) || (serverRoom = xrRoomInfoLIZJ.LIZJ) == null || (roomId = serverRoom.getRoomId()) == null) {
            return 0L;
        }
        return Long.parseLong(roomId);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRtcServiceUtils
    public final boolean LJIILJJIL(long j) {
        return XrConfigFetchImpl.LJJJJI().LJJIFFI().LJFF().contains(String.valueOf(j));
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRtcServiceUtils
    public final boolean LJIJJLI(boolean z) {
        if (z) {
            return XrConfigFetchImpl.LJJJJI().LJJIFFI().LIZJ();
        }
        return ((Boolean) RtcConfig.LIZIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRtcServiceUtils
    public final void LJJIFFI(long j) {
        InterfaceC1813980xCD interfaceC1813980xCD = this.LIZ.get(Long.valueOf(j));
        if (interfaceC1813980xCD != null) {
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
            XrRoomInfo xrRoomInfoLIZIZ = C1817110xHG.LIZIZ(Long.valueOf(j));
            if (xrRoomInfoLIZIZ != null) {
                xrRoomInfoLIZIZ.LJJJJJ(interfaceC1813980xCD);
            }
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRtcServiceUtils
    public final boolean LJIIIZ(long j) {
        ServerRoom serverRoom;
        Long conversationShortId;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LJJI() && (serverRoom = xrRoomInfoLIZJ.LIZJ) != null && (conversationShortId = serverRoom.getConversationShortId()) != null && conversationShortId.longValue() == j) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRtcServiceUtils
    public final String LJIIZILJ(long j) {
        ServerRoom serverRoom;
        VoipRoomInfo voipRoomInfo;
        SimpleRoomInfo simpleRoomInfo;
        String string;
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZIZ = C1817110xHG.LIZIZ(Long.valueOf(j));
        if ((xrRoomInfoLIZIZ instanceof VoipRoomInfo) && (voipRoomInfo = (VoipRoomInfo) xrRoomInfoLIZIZ) != null && (simpleRoomInfo = voipRoomInfo.LJJJJLI) != null && (string = Long.valueOf(simpleRoomInfo.getRoom_id()).toString()) != null) {
            return string;
        }
        XrRoomInfo xrRoomInfoLIZIZ2 = C1817110xHG.LIZIZ(Long.valueOf(j));
        if (xrRoomInfoLIZIZ2 == null || (serverRoom = xrRoomInfoLIZIZ2.LIZJ) == null) {
            return null;
        }
        return serverRoom.getRoomId();
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRtcServiceUtils
    public final boolean LJIJI(int i) {
        ArrayList<Integer> arrayList;
        ArrayList<Integer> arrayList2 = AnonymousClass0102.LIZ;
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            arrayList = AnonymousClass0102.LIZ;
            ArrayList<Integer> arrayList3 = (ArrayList) settingsManager.getValueSafely("rtv_block_im_message_type", ArrayList.class, arrayList);
            if (arrayList3 != null) {
                arrayList = arrayList3;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.x.im.set1.fee194", "gfeshblmstycon", "java/lang/Throwable", ProfileManager.VERSION);
            arrayList = AnonymousClass0102.LIZ;
        }
        return ArraysKt___ArraysKt.contains(CollectionsKt___CollectionsKt.toIntArray(arrayList), i);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRtcServiceUtils
    public final String LJJIII(long j, long j2) {
        return C02RQ.LIZ(j, j2);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRtcServiceUtils
    public final boolean LJIJ(long j, Long l, String str) {
        JSONObject jSONObjectLIZJ = XrCallEntranceManager.LIZJ(XrCallEntranceManager.LIZIZ(j));
        boolean zOptBoolean = jSONObjectLIZJ.optBoolean("canShowVideoCall", true);
        XrCallEntranceManager.LIZ(str, j, jSONObjectLIZJ.optLong("lastCacheTime"), l);
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShowVideo = ");
        sb.append(zOptBoolean);
        C1822560xQ3.LIZLLL(xrRtcLogger, "XrCallEntranceManager", StringBuilderCache.release(sb), null, 4);
        return zOptBoolean;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRtcServiceUtils
    public final boolean LJJII(long j, Long l, String str) {
        boolean z = XrCallEntranceManager.LIZ;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShowAudioCall toUid = ");
        sb.append(j);
        C1822560xQ3.LIZLLL(xrRtcLogger, "XrCallEntranceManager", StringBuilderCache.release(sb), null, 4);
        JSONObject jSONObjectLIZJ = XrCallEntranceManager.LIZJ(XrCallEntranceManager.LIZIZ(j));
        boolean zOptBoolean = jSONObjectLIZJ.optBoolean("canShowAudioCall", true);
        XrCallEntranceManager.LIZ(str, j, jSONObjectLIZJ.optLong("lastCacheTime"), l);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("canShowAudioCall = ");
        sb2.append(zOptBoolean);
        C1822560xQ3.LIZLLL(xrRtcLogger, "XrCallEntranceManager", StringBuilderCache.release(sb2), null, 4);
        return zOptBoolean;
    }
}
