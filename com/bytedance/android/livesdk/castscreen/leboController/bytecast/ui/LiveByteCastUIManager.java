package com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui;

import X.C06HH;
import X.C1163004a1;
import X.C1641006Nx;
import X.C1648306Qs;
import X.C1768106pQ;
import X.C1784706s6;
import X.C1785306sC;
import X.C1785406sD;
import X.C651402Zh;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1785006s9;
import X.InterfaceC1785106sA;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveByteCast;
import com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager;
import com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastLiveInfo;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastOptionResolutionStrategyInfo;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastPlayInfo;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastPlayState;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastResolutionInfo;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener;
import com.bytedance.android.livesdk.castscreen.bytecast.LiveByteCastManager;
import com.bytedance.android.livesdk.castscreen.bytecast.LiveByteCastService;
import com.bytedance.android.livesdkapi.bytecast.ILiveByteCastService;
import com.bytedance.android.livesdkapi.depend.model.live.CastScreenData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS416S0000000_3;
import kotlin.jvm.internal.ALambdaS180S1100000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class LiveByteCastUIManager {
    public static LiveCastSourceUIDepend LIZLLL;
    public static WeakReference<InterfaceC1785106sA> LJ;
    public static boolean LJFF;
    public static LiveCastOptionResolutionStrategyInfo LJII;
    public static String LJIIIZ;
    public static String LIZ = "not_in_casting";
    public static final Set<InterfaceC1785006s9> LIZIZ = new LinkedHashSet();
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final C1768106pQ LJI = new C1768106pQ();
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(76));

    public static final class GlobalPlayListener implements ILiveCastSourceUIPlayerListener {
        public long LIZ;

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final /* synthetic */ void onPlayerDeviceChanged(ILiveCastSourceUIDevice iLiveCastSourceUIDevice) {
            Intrinsics.checkNotNullParameter(iLiveCastSourceUIDevice, "changedDevice");
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final /* synthetic */ void onSwitchDecodeTypeResult(int i) {
            ILiveCastSourceUIPlayerListener.CC.$default$onSwitchDecodeTypeResult(this, i);
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final /* synthetic */ void onVideoSwitched(String str, String str2, boolean z, int i) {
            ILiveCastSourceUIPlayerListener.CC.$default$onVideoSwitched(this, str, str2, z, i);
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onComplete() {
            String str = LiveByteCastUIManager.LIZ;
            LiveByteCastUIManager.LJFF(AFLambdaS299S0000000_3.get$arr$(71));
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onLoading() {
            String str = LiveByteCastUIManager.LIZ;
            LiveByteCastUIManager.LJFF(AFLambdaS299S0000000_3.get$arr$(72));
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onPaused() {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
            C1768106pQ c1768106pQ = LiveByteCastUIManager.LJI;
            if (c1768106pQ != null && (interfaceC1162204ZtCl1 = c1768106pQ.cl1()) != null) {
                interfaceC1162204ZtCl1.setValue(Boolean.FALSE);
            }
            LiveByteCastUIManager.LJFF(AFLambdaS299S0000000_3.get$arr$(73));
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onPlay() {
            LiveByteCastUIManager.LJI.cl1().setValue(Boolean.TRUE);
            LiveByteCastUIManager.LJFF(new ALambdaS834S0100000_3(this, 61));
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onStopPlay() {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
            C1768106pQ c1768106pQ = LiveByteCastUIManager.LJI;
            if (c1768106pQ != null && (interfaceC1162204ZtCl1 = c1768106pQ.cl1()) != null) {
                interfaceC1162204ZtCl1.setValue(Boolean.FALSE);
            }
            LiveByteCastUIManager.LJFF(AFLambdaS299S0000000_3.get$arr$(75));
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onResolutionChanged(LiveCastResolutionInfo liveCastResolutionInfo) {
            LiveByteCastUIManager.LJFF = false;
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onPositionUpdate(long j, long j2) {
            LiveCastPlayState playState;
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl1;
            C1768106pQ c1768106pQ = LiveByteCastUIManager.LJI;
            if (c1768106pQ != null && (interfaceC1162204ZtDl1 = c1768106pQ.dl1()) != null && !interfaceC1162204ZtDl1.getValue().booleanValue()) {
                return;
            }
            IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LiveByteCastUIManager.LJIIIIZZ();
            if (iHostLiveByteCastLJIIIIZZ != null) {
                playState = iHostLiveByteCastLJIIIIZZ.getPlayState();
            } else {
                playState = null;
            }
            if (playState != LiveCastPlayState.PLAYING) {
                return;
            }
            ((InterfaceC1162304Zu) c1768106pQ.h.LIZ(c1768106pQ, C1768106pQ.f1224m[1])).setValue(Long.valueOf(j));
            c1768106pQ.al1().setValue(Long.valueOf(j2));
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onPlayError(int i, int i2, String errorMsg) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            C1768106pQ c1768106pQ = LiveByteCastUIManager.LJI;
            if (c1768106pQ != null && (interfaceC1162204ZtCl1 = c1768106pQ.cl1()) != null) {
                interfaceC1162204ZtCl1.setValue(Boolean.FALSE);
            }
            LiveByteCastUIManager.LJFF(AFLambdaS299S0000000_3.get$arr$(74));
        }
    }

    public static void LIZJ() {
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LJIIIIZZ();
        if (iHostLiveByteCastLJIIIIZZ != null) {
            iHostLiveByteCastLJIIIIZZ.closeAllCastActivity();
        }
    }

    public static void LIZLLL() {
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LJIIIIZZ();
        if (iHostLiveByteCastLJIIIIZZ != null) {
            iHostLiveByteCastLJIIIIZZ.closeAllCastActivity();
        }
    }

    public static void LJII() {
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ;
        LiveCastSourceUIDepend liveCastSourceUIDepend = LIZLLL;
        if (liveCastSourceUIDepend != null && (iHostLiveByteCastLJIIIIZZ = LJIIIIZZ()) != null) {
            iHostLiveByteCastLJIIIIZZ.forceReplay(liveCastSourceUIDepend);
        }
    }

    public static IHostLiveByteCast LJIIIIZZ() {
        return (IHostLiveByteCast) LJIIIIZZ.getValue();
    }

    public static boolean LJIIJ() {
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LJIIIIZZ();
        if (iHostLiveByteCastLJIIIIZZ != null) {
            return iHostLiveByteCastLJIIIIZZ.liveCastUseStreamData();
        }
        return false;
    }

    public static boolean LJIILJJIL() {
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LJIIIIZZ();
        if (iHostLiveByteCastLJIIIIZZ != null && iHostLiveByteCastLJIIIIZZ.isValid()) {
            return true;
        }
        return false;
    }

    public static boolean LJIILLIIL() {
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LJIIIIZZ();
        if (iHostLiveByteCastLJIIIIZZ != null) {
            return iHostLiveByteCastLJIIIIZZ.useNewPortraitUi();
        }
        return false;
    }

    public static boolean LJIIZILJ() {
        JSONObject castUISettings;
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LJIIIIZZ();
        if (iHostLiveByteCastLJIIIIZZ == null || (castUISettings = iHostLiveByteCastLJIIIIZZ.getCastUISettings()) == null || castUISettings.optInt("should_weaken", 0) != 0) {
            return true;
        }
        return false;
    }

    public static LiveCastOptionResolutionStrategyInfo LJIIJJI() {
        String strLiveClarityStrategy;
        LiveCastOptionResolutionStrategyInfo liveCastOptionResolutionStrategyInfo = LJII;
        if (liveCastOptionResolutionStrategyInfo != null) {
            return liveCastOptionResolutionStrategyInfo;
        }
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LJIIIIZZ();
        String str = "";
        if (iHostLiveByteCastLJIIIIZZ == null || (strLiveClarityStrategy = iHostLiveByteCastLJIIIIZZ.liveClarityStrategy()) == null) {
            strLiveClarityStrategy = "";
        }
        if (TextUtils.isEmpty(strLiveClarityStrategy)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strLiveClarityStrategy);
            boolean z = JSONObjectProtectorUtils.getBoolean(jSONObject, "enable");
            String string = JSONObjectProtectorUtils.getString(jSONObject, "recommend_solution_title");
            String string2 = JSONObjectProtectorUtils.getString(jSONObject, "other_solution_title");
            String string3 = JSONObjectProtectorUtils.getString(jSONObject, "recommend_tag_text");
            String string4 = JSONObjectProtectorUtils.getString(jSONObject, "clarity_tag_text");
            int i = JSONObjectProtectorUtils.getInt(jSONObject, "resolution_limit");
            if (string4 == null) {
                string4 = "";
            }
            if (string3 == null) {
                string3 = "";
            }
            if (string == null) {
                string = "";
            }
            if (string2 != null) {
                str = string2;
            }
            LiveCastOptionResolutionStrategyInfo liveCastOptionResolutionStrategyInfo2 = new LiveCastOptionResolutionStrategyInfo(z, i, string4, string3, string, str);
            LJII = liveCastOptionResolutionStrategyInfo2;
            return liveCastOptionResolutionStrategyInfo2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.cas1.leb.byt1.ui.liv518", "livcla5str3", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean LIZIZ(Room room) {
        CastScreenData castScreenData;
        List<Long> allowDeviceList;
        if (room != null && (castScreenData = room.castScreen) != null && (allowDeviceList = castScreenData.getAllowDeviceList()) != null && allowDeviceList.contains(1L)) {
            return true;
        }
        return false;
    }

    public static boolean LJI(Room room) {
        CastScreenData castScreenData;
        Integer forceCastOnly;
        if (room != null && (castScreenData = room.castScreen) != null && (forceCastOnly = castScreenData.getForceCastOnly()) != null && forceCastOnly.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static void LJ(DataCenter dataCenter) {
        Room room;
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ;
        Room room2 = null;
        if (dataCenter != null) {
            room = DataCenterExtensionsKt.room(dataCenter);
        } else {
            room = null;
        }
        if (LIZIZ(room)) {
            if (dataCenter != null) {
                room2 = DataCenterExtensionsKt.room(dataCenter);
            }
            if (!LJI(room2) && (iHostLiveByteCastLJIIIIZZ = LJIIIIZZ()) != null) {
                iHostLiveByteCastLJIIIIZZ.liveOnlySupportXsg();
            }
        }
    }

    public static void LJFF(Function0 block) {
        String videoId;
        LiveCastPlayInfo castingPlayInfo;
        Intrinsics.checkNotNullParameter(block, "block");
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LJIIIIZZ();
        String videoId2 = null;
        if (iHostLiveByteCastLJIIIIZZ != null && (castingPlayInfo = iHostLiveByteCastLJIIIIZZ.getCastingPlayInfo()) != null) {
            videoId = castingPlayInfo.getVideoId();
        } else {
            videoId = null;
        }
        LiveCastSourceUIDepend liveCastSourceUIDepend = LIZLLL;
        if (liveCastSourceUIDepend != null) {
            videoId2 = liveCastSourceUIDepend.getVideoId();
        }
        if (Intrinsics.areEqual(videoId, videoId2)) {
            block.invoke();
        }
    }

    public static void LJIJI(String content) {
        ILiveCastSourceUIDevice castingDevice;
        Intrinsics.checkNotNullParameter(content, "content");
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LJIIIIZZ();
        if (iHostLiveByteCastLJIIIIZZ != null) {
            castingDevice = iHostLiveByteCastLJIIIIZZ.getCastingDevice();
        } else {
            castingDevice = null;
        }
        Lazy lazy = LiveByteCastUIHelper.LIZ;
        final ALambdaS180S1100000_3 aLambdaS180S1100000_3 = new ALambdaS180S1100000_3(castingDevice, content, 0);
        LiveByteCastUIHelper.LJI.postDelayed(new Runnable() { // from class: X.06sB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                aLambdaS180S1100000_3.invoke();
            }
        }, 1000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.bytedance.ies.sdk.widgets.DataCenter r6) {
        /*
            com.bytedance.android.livehostapi.business.IHostLiveByteCast r0 = LJIIIIZZ()
            r5 = 0
            if (r0 == 0) goto L38
            boolean r0 = r0.isCasting()
            if (r0 == 0) goto L38
            boolean r0 = LJIIZILJ()
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L3b
            com.bytedance.android.livehostapi.business.IHostLiveByteCast r1 = LJIIIIZZ()
            if (r1 == 0) goto L2b
            com.bytedance.android.livehostapi.business.IHostLiveByteCast r0 = LJIIIIZZ()
            if (r0 == 0) goto L39
            com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice r0 = r0.getCastingDevice()
        L25:
            boolean r0 = r1.isOfficalDevice(r0)
            if (r0 != 0) goto L37
        L2b:
            if (r6 == 0) goto L31
            com.bytedance.android.livesdkapi.depend.model.live.Room r3 = com.bytedance.android.live.core.utils.DataCenterExtensionsKt.room(r6)
        L31:
            boolean r0 = LJIILIIL(r3)
            if (r0 != 0) goto L38
        L37:
            r5 = 1
        L38:
            return r5
        L39:
            r0 = r3
            goto L25
        L3b:
            com.bytedance.android.livehostapi.business.IHostLiveByteCast r0 = LJIIIIZZ()
            if (r0 == 0) goto L2b
            com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice r0 = r0.getCastingDevice()
            if (r0 == 0) goto L2b
            java.lang.String r2 = r0.deviceName()
            if (r2 == 0) goto L2b
            java.lang.String r1 = "鲜时光"
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r2, r1, r5, r0, r3)
            if (r0 != r4) goto L2b
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager.LIZ(com.bytedance.ies.sdk.widgets.DataCenter):boolean");
    }

    public static void LJIIIZ(DataCenter dataCenter) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        Long lValueOf;
        Room room;
        LiveCastPlayInfo castingPlayInfo;
        LiveCastLiveInfo liveInfo;
        C1641006Nx.h.getClass();
        C1641006Nx c1641006NxLIZ = C06HH.LIZ();
        if (c1641006NxLIZ != null && (interfaceC1162204ZtZk1 = c1641006NxLIZ.Zk1()) != null && interfaceC1162204ZtZk1.getValue().booleanValue()) {
            IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LJIIIIZZ();
            String idStr = null;
            if (iHostLiveByteCastLJIIIIZZ != null && (castingPlayInfo = iHostLiveByteCastLJIIIIZZ.getCastingPlayInfo()) != null && (liveInfo = castingPlayInfo.getLiveInfo()) != null) {
                lValueOf = Long.valueOf(liveInfo.getRoomId());
            } else {
                lValueOf = null;
            }
            String strValueOf = String.valueOf(lValueOf);
            if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
                idStr = room.getIdStr();
            }
            Intrinsics.areEqual(strValueOf, idStr);
        }
    }

    public static boolean LJIILIIL(Room room) {
        List<Long> allowDeviceList;
        Integer numLIZ;
        IHostLiveByteCast iHostLiveByteCastLIZLLL;
        Integer forceCastOnly;
        if (LJIIZILJ()) {
            return false;
        }
        if (LJI(room)) {
            return true;
        }
        if (!LIZIZ(room)) {
            return false;
        }
        ArrayList<String> arrayList = C1163004a1.LIZ;
        if (room == null) {
            return false;
        }
        CastScreenData castScreenData = room.castScreen;
        if (castScreenData == null || (forceCastOnly = castScreenData.getForceCastOnly()) == null || forceCastOnly.intValue() != 1) {
            CastScreenData castScreenData2 = room.castScreen;
            if (castScreenData2 == null || (allowDeviceList = castScreenData2.getAllowDeviceList()) == null || !allowDeviceList.contains(1L)) {
                return false;
            }
            C1785406sD value = C1785306sC.LIZ.getValue();
            if (value != null && (numLIZ = value.LIZ()) != null && numLIZ.intValue() == 0 && ((iHostLiveByteCastLIZLLL = LiveByteCastManager.LIZLLL()) == null || !iHostLiveByteCastLIZLLL.liveOnlySupportXsg())) {
                return false;
            }
        }
        return true;
    }

    public static void LJIILL(DataCenter dataCenter, InterfaceC1785106sA interfaceC1785106sA) {
        LIZLLL = new LiveCastSourceUIDepend(new WeakReference(dataCenter), new WeakReference(interfaceC1785106sA));
        LJ = new WeakReference<>(interfaceC1785106sA);
        LJFF = false;
    }

    public static void LJIIL(Room room, DataCenter dataCenter) {
        Room roomLJIIIIZZ;
        Long lValueOf;
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ;
        InterfaceC1785106sA interfaceC1785106sA;
        WeakReference<InterfaceC1785106sA> weakReference = LJ;
        Long lValueOf2 = null;
        if (weakReference != null && (interfaceC1785106sA = weakReference.get()) != null) {
            roomLJIIIIZZ = interfaceC1785106sA.LJIIIIZZ();
        } else {
            roomLJIIIIZZ = null;
        }
        if (room != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        } else {
            lValueOf = null;
        }
        if (roomLJIIIIZZ != null) {
            lValueOf2 = Long.valueOf(roomLJIIIIZZ.getRoomId());
        }
        if (!Intrinsics.areEqual(lValueOf, lValueOf2)) {
            return;
        }
        C1648306Qs.LIZIZ(dataCenter, false);
        Iterator<InterfaceC1785006s9> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().A0();
        }
        if (room != null && (iHostLiveByteCastLJIIIIZZ = LJIIIIZZ()) != null) {
            iHostLiveByteCastLJIIIIZZ.sendBusinessEvent(400000, new JSONObject());
        }
        C651402Zh<String, Room> c651402Zh = LiveByteCastUIHelper.LIZJ;
        synchronized (c651402Zh) {
            c651402Zh.LIZJ(-1);
        }
    }

    public static void LJIJ(Context context, DataCenter dataCenter, String from, boolean z) {
        Room room;
        ILiveCastSourceUIManager iLiveCastSourceUIManager;
        InterfaceC1785106sA interfaceC1785106sA;
        InterfaceC1785106sA interfaceC1785106sA2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        InterfaceC1785106sA interfaceC1785106sA3;
        Intrinsics.checkNotNullParameter(from, "from");
        if (LIZJ.compareAndSet(false, true)) {
            IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LJIIIIZZ();
            if (iHostLiveByteCastLJIIIIZZ != null) {
                iHostLiveByteCastLJIIIIZZ.initCastUI();
            }
            IHostLiveByteCast iHostLiveByteCastLJIIIIZZ2 = LJIIIIZZ();
            if (iHostLiveByteCastLJIIIIZZ2 != null) {
                iHostLiveByteCastLJIIIIZZ2.addGlobalPlayListener(new GlobalPlayListener());
            }
            if (ServiceManager.getService(ILiveByteCastService.class) == null) {
                ServiceManager.registerService(ILiveByteCastService.class, new LiveByteCastService());
            }
        }
        if (context == null) {
            return;
        }
        Lazy lazy = LiveByteCastUIHelper.LIZ;
        if (dataCenter != null) {
            room = DataCenterExtensionsKt.room(dataCenter);
        } else {
            room = null;
        }
        AFLambdaS416S0000000_3 aFLambdaS416S0000000_3 = AFLambdaS416S0000000_3.get$arr$(6);
        Boolean bool = Boolean.FALSE;
        LiveByteCastUIHelper.LIZJ(room, "cast_stream_new", "cast_stream_origin", from, false, bool, aFLambdaS416S0000000_3);
        C1768106pQ c1768106pQ = LJI;
        c1768106pQ.bl1(dataCenter);
        if (Intrinsics.areEqual(C1784706s6.LIZ.getValue(), Boolean.TRUE)) {
            c1768106pQ.dl1().setValue(bool);
        }
        LiveCastSourceUIDepend liveCastSourceUIDepend = LIZLLL;
        if (liveCastSourceUIDepend != null) {
            LJIIIZ = from;
            IHostLiveByteCast iHostLiveByteCastLJIIIIZZ3 = LJIIIIZZ();
            if ((iHostLiveByteCastLJIIIIZZ3 == null || !iHostLiveByteCastLJIIIIZZ3.isCasting()) && (iLiveCastSourceUIManager = (ILiveCastSourceUIManager) LiveByteCastUIEventHelper.LIZ.getValue()) != null) {
                iLiveCastSourceUIManager.logScreenCastEnter(new ALambdaS887S0100000_3(dataCenter, 167));
            }
            if (z) {
                if (LIZ(dataCenter)) {
                    C1641006Nx.h.getClass();
                    C1641006Nx c1641006NxLIZ = C06HH.LIZ();
                    if (c1641006NxLIZ != null && (interfaceC1162204ZtZk1 = c1641006NxLIZ.Zk1()) != null && interfaceC1162204ZtZk1.getValue().booleanValue()) {
                        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ4 = LJIIIIZZ();
                        if (iHostLiveByteCastLJIIIIZZ4 != null && iHostLiveByteCastLJIIIIZZ4.useNewPortraitUi()) {
                            WeakReference<InterfaceC1785106sA> weakReference = LJ;
                            if (weakReference != null && (interfaceC1785106sA3 = weakReference.get()) != null) {
                                interfaceC1785106sA3.LIZ();
                                return;
                            }
                            return;
                        }
                        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ5 = LJIIIIZZ();
                        if (iHostLiveByteCastLJIIIIZZ5 == null) {
                            return;
                        }
                        iHostLiveByteCastLJIIIIZZ5.startCastControlActivity(context, LIZLLL);
                        return;
                    }
                    LJII();
                    WeakReference<InterfaceC1785106sA> weakReference2 = LJ;
                    if (weakReference2 == null || (interfaceC1785106sA2 = weakReference2.get()) == null) {
                        return;
                    }
                    interfaceC1785106sA2.LIZ();
                    return;
                }
                IHostLiveByteCast iHostLiveByteCastLJIIIIZZ6 = LJIIIIZZ();
                if (iHostLiveByteCastLJIIIIZZ6 == null) {
                    return;
                }
                iHostLiveByteCastLJIIIIZZ6.startCast(context, LIZLLL, false);
                return;
            }
            if (LIZ(dataCenter)) {
                WeakReference<InterfaceC1785106sA> weakReference3 = LJ;
                if (weakReference3 != null && (interfaceC1785106sA = weakReference3.get()) != null) {
                    interfaceC1785106sA.LIZ();
                }
                IHostLiveByteCast iHostLiveByteCastLJIIIIZZ7 = LJIIIIZZ();
                if (iHostLiveByteCastLJIIIIZZ7 != null) {
                    iHostLiveByteCastLJIIIIZZ7.forceReplay(liveCastSourceUIDepend);
                    return;
                }
                return;
            }
            if (LiveByteCastUIHelper.LJIIJJI(dataCenter)) {
                IHostLiveByteCast iHostLiveByteCastLJIIIIZZ8 = LJIIIIZZ();
                if (iHostLiveByteCastLJIIIIZZ8 == null) {
                    return;
                }
                iHostLiveByteCastLJIIIIZZ8.startCast(context, liveCastSourceUIDepend, false);
                return;
            }
            IHostLiveByteCast iHostLiveByteCastLJIIIIZZ9 = LJIIIIZZ();
            if (iHostLiveByteCastLJIIIIZZ9 == null) {
                return;
            }
            iHostLiveByteCastLJIIIIZZ9.startCast(context, liveCastSourceUIDepend, true);
        }
    }
}
