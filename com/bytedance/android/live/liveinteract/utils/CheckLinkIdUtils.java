package com.bytedance.android.live.liveinteract.utils;

import X.C0C58;
import X.C0CIW;
import X.C0CJU;
import X.C0Q6W;
import X.C12M5;
import X.C1637570sbg;
import X.C309360Bxj;
import X.C945080aal;
import Y.AConsumerS94S0100000_6;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.linksecurity.LinkSecurityApi;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.link.model.ICheckLinkersResult;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S1100100_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes52.dex */
public final class CheckLinkIdUtils {
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public final List<String> LIZIZ = new CopyOnWriteArrayList();
    public long LIZJ = ((Number) C0Q6W.o4.getValue(null, C0Q6W.LIZ[505])).intValue();

    public static LinkSecurityApi.MixStreamType LIZJ() {
        Config.MixStreamType mixStreamType;
        C0CIW c0ciw = LinkSecurityManager.LIZLLL;
        if (c0ciw != null && (mixStreamType = c0ciw.getMixStreamType()) != null) {
            int i = C0CJU.LIZ[mixStreamType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return LinkSecurityApi.MixStreamType.CLIENT_LIVE_CORE;
                    }
                } else {
                    return LinkSecurityApi.MixStreamType.CLIENT_RTC;
                }
            } else {
                return LinkSecurityApi.MixStreamType.SERVER;
            }
        }
        return LinkSecurityApi.MixStreamType.UNKNOWN;
    }

    public static String LIZIZ(List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (StringsKt__StringsJVMKt.endsWith$default(string, Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, null)) {
            String strSubstring = string.substring(0, string.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.List<? extends X.C641740OzZ> r14) {
        /*
            r13 = this;
            java.lang.String r0 = "regions"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            kotlin.properties.ReadOnlyProperty r2 = X.C0Q6W.n4
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C0Q6W.LIZ
            r0 = 504(0x1f8, float:7.06E-43)
            r1 = r1[r0]
            r0 = 0
            java.lang.Object r0 = r2.getValue(r0, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L1b
            return
        L1b:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r14 = (java.util.ArrayList) r14
            java.util.Iterator r1 = r14.iterator()
        L26:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L3a
            java.lang.Object r0 = r1.next()
            X.0OzZ r0 = (X.C641740OzZ) r0
            java.lang.String r0 = r0.LIZIZ
            if (r0 == 0) goto L26
            r2.add(r0)
            goto L26
        L3a:
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            com.bytedance.android.livesdkapi.depend.model.live.Room r6 = r0.getCurrentRoom()
            java.util.List<java.lang.String> r3 = r13.LIZIZ
            java.util.concurrent.CopyOnWriteArrayList r3 = (java.util.concurrent.CopyOnWriteArrayList) r3
            int r1 = r3.size()
            int r0 = r2.size()
            if (r1 != r0) goto L64
            java.util.Iterator r1 = r3.iterator()
        L54:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lda
            java.lang.Object r0 = r1.next()
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L54
        L64:
            if (r6 == 0) goto Lda
            long r0 = java.lang.System.currentTimeMillis()
            java.util.Set<java.lang.Long> r3 = com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor.LIZ
            io.reactivex.disposables.CompositeDisposable r3 = r13.LIZ
            com.bytedance.android.live.network.LiveClient r5 = com.bytedance.android.live.network.LiveClient.get()
            java.lang.Class<com.bytedance.android.live.liveinteract.linksecurity.LinkSecurityApi> r4 = com.bytedance.android.live.liveinteract.linksecurity.LinkSecurityApi.class
            java.lang.Object r5 = r5.getService(r4)
            com.bytedance.android.live.liveinteract.linksecurity.LinkSecurityApi r5 = (com.bytedance.android.live.liveinteract.linksecurity.LinkSecurityApi) r5
            long r6 = r6.getId()
            java.lang.String r8 = LIZIZ(r2)
            java.lang.String r9 = "rtc_callback"
            com.bytedance.android.live.liveinteract.linksecurity.LinkSecurityApi$MixStreamType r4 = LIZJ()
            int r10 = r4.ordinal()
            X.0CIW r4 = com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager.LIZLLL
            if (r4 == 0) goto L96
            java.lang.String r11 = r4.getRtcExtInfo()
            if (r11 != 0) goto L98
        L96:
            java.lang.String r11 = ""
        L98:
            X.0CIW r4 = com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager.LIZLLL
            if (r4 == 0) goto Le9
            boolean r4 = r4.LIZ()
            if (r4 == 0) goto Le9
            com.bytedance.android.live.liveinteract.linksecurity.LinkSecurityApi$VideoCaptureType r4 = com.bytedance.android.live.liveinteract.linksecurity.LinkSecurityApi.VideoCaptureType.VIDEO_CAPTURE_RTC_BLACK_FRAME_MODE
        La4:
            int r12 = r4.ordinal()
            io.reactivex.Single r5 = r5.checkAnchorLinkers(r6, r8, r9, r10, r11, r12)
            X.0sbg r4 = com.bytedance.android.live.core.utils.rxutils.RxUtil.LIZ
            X.0aal r4 = new X.0aal
            r4.<init>()
            io.reactivex.Single r7 = r5.compose(r4)
            kotlin.jvm.internal.ALambdaS14S0000100_6 r5 = new kotlin.jvm.internal.ALambdaS14S0000100_6
            r4 = 10
            r5.<init>(r0, r4)
            Y.AConsumerS94S0100000_6 r6 = new Y.AConsumerS94S0100000_6
            r4 = 172(0xac, float:2.41E-43)
            r6.<init>(r5, r4)
            kotlin.jvm.internal.ALambdaS14S0000100_6 r5 = new kotlin.jvm.internal.ALambdaS14S0000100_6
            r4 = 11
            r5.<init>(r0, r4)
            Y.AConsumerS94S0100000_6 r1 = new Y.AConsumerS94S0100000_6
            r0 = 172(0xac, float:2.41E-43)
            r1.<init>(r5, r0)
            io.reactivex.disposables.Disposable r0 = r7.subscribe(r6, r1)
            r3.add(r0)
        Lda:
            java.util.List<java.lang.String> r0 = r13.LIZIZ
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            r0.clear()
            java.util.List<java.lang.String> r0 = r13.LIZIZ
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            r0.addAll(r2)
            return
        Le9:
            com.bytedance.android.live.liveinteract.linksecurity.LinkSecurityApi$VideoCaptureType r4 = com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager.LIZ()
            goto La4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.utils.CheckLinkIdUtils.LIZ(java.util.List):void");
    }

    public final void LIZLLL(String str) {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String rtcExtInfo;
        LinkSecurityApi.VideoCaptureType videoCaptureTypeLIZ;
        ReadOnlyProperty readOnlyProperty = C0Q6W.n4;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        if (!((Boolean) readOnlyProperty.getValue(null, kPropertyArr[504])).booleanValue()) {
            InteractLinkFullLinkMonitor.LJI(0L, str, new Throwable("live_check_linker_enable is false"));
            return;
        }
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if (currentRoom == null) {
            InteractLinkFullLinkMonitor.LJI(0L, str, new Throwable("room is null"));
            return;
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            if (!Intrinsics.areEqual(currentRoom.getOwnerUserIdString(), iMiddlewareUserCenterUser.getCurrentUserIdStr())) {
                InteractLinkFullLinkMonitor.LJI(0L, str, new Throwable("current user is not anchor"));
                return;
            }
            if (TextUtils.equals(str, "rtc_init") && ((Boolean) C0Q6W.p4.getValue(null, kPropertyArr[506])).booleanValue() && ((CopyOnWriteArrayList) this.LIZIZ).isEmpty()) {
                List<String> list = this.LIZIZ;
                String linkMicId = C0C58.LJIIL().LJFF;
                Intrinsics.checkNotNullExpressionValue(linkMicId, "linkMicId");
                ((CopyOnWriteArrayList) list).add(linkMicId);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Set<Long> set = InteractLinkFullLinkMonitor.LIZ;
            LinkSecurityApi linkSecurityApi = (LinkSecurityApi) LiveClient.get().getService(LinkSecurityApi.class);
            long id = currentRoom.getId();
            String strLIZIZ = LIZIZ(this.LIZIZ);
            int iOrdinal = LIZJ().ordinal();
            C0CIW c0ciw = LinkSecurityManager.LIZLLL;
            if (c0ciw == null || (rtcExtInfo = c0ciw.getRtcExtInfo()) == null) {
                rtcExtInfo = "";
            }
            C0CIW c0ciw2 = LinkSecurityManager.LIZLLL;
            if (c0ciw2 != null && c0ciw2.LIZ()) {
                videoCaptureTypeLIZ = LinkSecurityApi.VideoCaptureType.VIDEO_CAPTURE_RTC_BLACK_FRAME_MODE;
            } else {
                videoCaptureTypeLIZ = LinkSecurityManager.LIZ();
            }
            Single<C12M5<ICheckLinkersResult>> singleCheckAnchorLinkers = linkSecurityApi.checkAnchorLinkers(id, strLIZIZ, str, iOrdinal, rtcExtInfo, videoCaptureTypeLIZ.ordinal());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = singleCheckAnchorLinkers.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(this, str, jCurrentTimeMillis, 14), 172), new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(str, jCurrentTimeMillis, this, 15), 172));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.LIZ.add(disposableSubscribe);
            return;
        }
        InteractLinkFullLinkMonitor.LJI(0L, str, new Throwable("user is null"));
    }
}
