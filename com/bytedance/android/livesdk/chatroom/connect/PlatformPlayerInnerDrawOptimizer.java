package com.bytedance.android.livesdk.chatroom.connect;

import X.C04YG;
import X.C1462805hH;
import X.C275690AkW;
import X.C277150Ams;
import X.C280310Ary;
import X.C283000AwJ;
import X.InterfaceC1162204Zt;
import X.InterfaceC277180Amv;
import X.InterfaceC283010AwK;
import android.os.Handler;
import android.os.Message;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayerInnerDrawOptimizer;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.connect.PlatformPlayerInnerDrawOptimizer;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.PlayerPrePrepareConfig;
import com.bytedance.android.livesdkapi.resolution.IResolutionService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PlatformPlayerInnerDrawOptimizer implements ILivePlatformPlayerInnerDrawOptimizer {
    public static WeakReference<C277150Ams> LIZIZ;
    public static C283000AwJ LJII;
    public static final PlatformPlayerInnerDrawOptimizer LIZ = new PlatformPlayerInnerDrawOptimizer();
    public static final boolean LIZJ = C275690AkW.LIZ.getValue().LIZIZ();
    public static int LIZLLL = -1;
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(217));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(52));
    public static final C280310Ary LJI = new InterfaceC277180Amv() { // from class: X.0Ary
        @Override // X.InterfaceC277180Amv
        public final void LIZ(int i, ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (i == PlatformPlayerInnerDrawOptimizer.LIZLLL) {
                PlatformPlayerInnerDrawOptimizer platformPlayerInnerDrawOptimizer = PlatformPlayerInnerDrawOptimizer.LIZ;
                PlatformPlayerInnerDrawOptimizer.LIZIZ(i);
            }
        }
    };
    public static final C1462805hH LJIIIIZZ = new InterfaceC283010AwK() { // from class: X.05hH
        @Override // X.InterfaceC283010AwK
        public final String LIZ(int i) {
            C277150Ams c277150Ams;
            WeakReference<C277150Ams> weakReference = PlatformPlayerInnerDrawOptimizer.LIZIZ;
            if (weakReference != null && (c277150Ams = weakReference.get()) != null) {
                return c277150Ams.getItemStreamData(i);
            }
            return null;
        }

        @Override // X.InterfaceC283010AwK
        public final InterfaceC275220Ajl getFragment(int i) {
            C277150Ams c277150Ams;
            WeakReference<C277150Ams> weakReference = PlatformPlayerInnerDrawOptimizer.LIZIZ;
            if (weakReference != null && (c277150Ams = weakReference.get()) != null) {
                return c277150Ams.LJJII(i);
            }
            return null;
        }

        @Override // X.InterfaceC283010AwK
        public final boolean LIZIZ(int i) {
            C277150Ams c277150Ams;
            WeakReference<C277150Ams> weakReference = PlatformPlayerInnerDrawOptimizer.LIZIZ;
            if (weakReference != null && (c277150Ams = weakReference.get()) != null) {
                if (i >= 0 && i < c277150Ams.getCount()) {
                    return true;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invalid given pos: ");
                sb.append(i);
                sb.append(", adapter.count: ");
                sb.append(c277150Ams.getCount());
                ALogger.i("PlatformPlayerInnerDrawOptimizer", StringBuilderCache.release(sb));
                return false;
            }
            return false;
        }
    };

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayerInnerDrawOptimizer
    public final void detachInnerDraw() {
        C277150Ams c277150Ams;
        WeakReference<C277150Ams> weakReference = LIZIZ;
        if (weakReference != null && (c277150Ams = weakReference.get()) != null) {
            c277150Ams.d.remove(LJI);
        }
        QmiHandler.removeMessages2((Handler) LJFF.getValue(), 1);
        LIZLLL = -1;
        LIZIZ = null;
        C283000AwJ c283000AwJ = LJII;
        if (c283000AwJ != null) {
            QmiHandler.removeCallbacksAndMessages2(c283000AwJ.LIZLLL, null);
            c283000AwJ.LIZIZ = -1;
        }
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayerInnerDrawOptimizer
    public final void attachInnerDraw(PagerAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (!(adapter instanceof C277150Ams)) {
            return;
        }
        LIZIZ = new WeakReference<>(adapter);
        if (((PlayerPrePrepareConfig) LJ.getValue()).getEnableInnerDrawPrePrepare()) {
            ((C277150Ams) adapter).d.add(LJI);
        }
    }

    public static String LIZ(IRoom iRoom) {
        Room value;
        InterfaceC1162204Zt<Room> room;
        String multiStreamDefaultQualitySdkKey = null;
        if (iRoom == null) {
            return null;
        }
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null) {
            WeakReference<IRoom> weakRoom = iFeatureService.getWeakRoom();
            if (weakRoom == null || (value = weakRoom.get()) == null) {
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
                    value = room.getValue();
                } else {
                    value = null;
                }
            }
            iFeatureService.handleRoom(iRoom);
            IResolutionService iResolutionService = (IResolutionService) ServiceManager.getService(IResolutionService.class);
            if (iResolutionService != null) {
                multiStreamDefaultQualitySdkKey = iResolutionService.getMultiStreamDefaultQualitySdkKey(iRoom);
            }
            iFeatureService.handleRoom(value);
        }
        return multiStreamDefaultQualitySdkKey;
    }

    public static void LIZIZ(int i) {
        Lazy lazy = LJFF;
        QmiHandler.removeMessages2((Handler) lazy.getValue(), 1);
        Message messageObtainMessage = ((Handler) lazy.getValue()).obtainMessage(1);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        messageObtainMessage.obj = Integer.valueOf(i);
        ((Handler) lazy.getValue()).sendMessageDelayed(messageObtainMessage, ((PlayerPrePrepareConfig) LJ.getValue()).getInnerDrawDelayTime());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("post ");
        sb.append(i);
        sb.append(" room pre prepare operation!");
        ALogger.i("PlatformPlayerInnerDrawOptimizer", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0098 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0045  */
    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayerInnerDrawOptimizer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void optimizePlayer(int r17, boolean r18, com.bytedance.android.livesdkapi.depend.model.live.Room r19) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.connect.PlatformPlayerInnerDrawOptimizer.optimizePlayer(int, boolean, com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }
}
