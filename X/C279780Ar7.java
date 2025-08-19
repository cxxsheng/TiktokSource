package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.utils.landscape.LiveLandscapeSlideConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ar7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279780Ar7 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZJ(String msg, String tag) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(tag, "tag");
        ALogger.i(tag, msg);
    }

    @JvmStatic
    public static final void LJFF(int i, DataCenter dataCenter) {
        String str;
        if (LiveLandscapeSlideConfig.isSettingExtEnable()) {
            MiddlewareRoomContext.y8.getClass();
            MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, dataCenter);
            if (middlewareRoomContextLIZ == null) {
                return;
            }
            InterfaceC1162204Zt<String> interfaceC1162204ZtGn1 = middlewareRoomContextLIZ.Gn1();
            if (i == 1) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            interfaceC1162204ZtGn1.setValue(str);
        }
    }

    @JvmStatic
    public static final boolean LIZIZ(Room room, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (room == null) {
            return false;
        }
        if (room.isMediaRoom()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(from);
            sb.append(" is media room roomid ");
            sb.append(room.getId());
            LIZJ(StringBuilderCache.release(sb), "LiveLandScapeSlideExtUtil");
            return false;
        }
        if (room.isMergeVSRoom()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(from);
            sb2.append(" is VS stream room roomid ");
            sb2.append(room.getId());
            LIZJ(StringBuilderCache.release(sb2), "LiveLandScapeSlideExtUtil");
            return false;
        }
        if (room.isVrRoom()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(from);
            sb3.append(" is vr room roomid ");
            sb3.append(room.getId());
            LIZJ(StringBuilderCache.release(sb3), "LiveLandScapeSlideExtUtil");
            return false;
        }
        LiveLandscapeSlideConfig.LIZ.getClass();
        List<String> listLIZJ = LiveLandscapeSlideConfig.LIZIZ.LIZJ();
        if (listLIZJ != null) {
            Iterator<T> it = listLIZJ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Map<String, Long> map = room.linkMap;
                if (map != null && map.containsKey(next)) {
                    if (next != null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(from);
                        sb4.append(" is linker room roomid ");
                        sb4.append(room.getId());
                        LIZJ(StringBuilderCache.release(sb4), "LiveLandScapeSlideExtUtil");
                        return false;
                    }
                }
            }
        }
        StreamUrl streamUrl = room.getStreamUrl();
        if (streamUrl != null && streamUrl.streamOrientation == 2) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(from);
            sb5.append(" is horizontal by old roomid ");
            sb5.append(room.getId());
            LIZJ(StringBuilderCache.release(sb5), "LiveLandScapeSlideExtUtil");
            return true;
        }
        StreamUrlExtra streamUrlExtraSafely = room.getStreamUrlExtraSafely();
        if (streamUrlExtraSafely.getWidth() > streamUrlExtraSafely.getHeight()) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(from);
            sb6.append(" is horizontal by new roomid ");
            sb6.append(room.getId());
            LIZJ(StringBuilderCache.release(sb6), "LiveLandScapeSlideExtUtil");
            return true;
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(from);
        sb7.append(" not support roomid ");
        sb7.append(room.getId());
        LIZJ(StringBuilderCache.release(sb7), "LiveLandScapeSlideExtUtil");
        return false;
    }

    @JvmStatic
    public static final void LIZ(Room room, boolean z, boolean z2) {
        String str;
        IRoomAuthStatus roomAuthStatus;
        IBaseStreamUrl streamUrl;
        if (LiveLandscapeSlideConfig.isSettingExtEnable()) {
            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(IRoom.class);
            if ((filter instanceof IMiddlewareRoomFilter) && filter != null) {
                String str2 = ProfileManager.VERSION;
                if (z) {
                    filter.remove("is_landscape_button_show");
                } else {
                    if (room == null || (roomAuthStatus = room.getRoomAuthStatus()) == null || !roomAuthStatus.isEnableSwitchLandscape() || (streamUrl = room.getStreamUrl()) == null || streamUrl.getStreamOrientation() != 2) {
                        str = "0";
                    } else {
                        str = ProfileManager.VERSION;
                    }
                    filter.put("is_landscape_button_show", str);
                }
                if (OrientationUtils.LJIIL() && !z2) {
                    C279790Ar8.h.getClass();
                    C279790Ar8 c279790Ar8LIZ = C1138404Qp.LIZ();
                    if (c279790Ar8LIZ == null || c279790Ar8LIZ.cl1() == 0) {
                        str2 = "0";
                    }
                    filter.put("is_landscape_stream", str2);
                    return;
                }
                filter.put("is_landscape_stream", "0");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0065  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<java.lang.String> LJ(java.util.List<? extends com.bytedance.android.livesdkapi.depend.model.live.IRoom> r7, int r8, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> r9) {
        /*
            java.lang.String r0 = "roomList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "isFollowRecommend"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r7, r0)
            r3.<init>(r0)
            java.util.Iterator r7 = r7.iterator()
            r2 = 0
        L1a:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L91
            java.lang.Object r5 = r7.next()
            int r6 = r2 + 1
            if (r2 >= 0) goto L2b
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L2b:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r5 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r5
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r1 = ""
            if (r2 != r8) goto L8f
            java.lang.String r0 = "*"
        L38:
            r4.append(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.lang.Object r0 = r9.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L4d
            java.lang.String r1 = "(f)"
        L4d:
            r4.append(r1)
            long r0 = r5.getRoomId()
            r4.append(r0)
            com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl r0 = r5.getStreamUrl()
            r2 = 1
            if (r0 == 0) goto L73
            int r1 = r0.getStreamOrientation()
            r0 = 2
            if (r1 != r0) goto L73
        L65:
            java.lang.String r0 = "(l)"
        L67:
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r3.add(r0)
            r2 = r6
            goto L1a
        L73:
            com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra r0 = r5.getStreamUrlExtraSafely()
            int r1 = r0.getWidth()
            int r0 = r0.getHeight()
            if (r1 > r0) goto L82
            r2 = 0
        L82:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L65
            java.lang.String r0 = "(p)"
            goto L67
        L8f:
            r0 = r1
            goto L38
        L91:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C279780Ar7.LJ(java.util.List, int, kotlin.jvm.functions.Function1):java.util.List");
    }
}
