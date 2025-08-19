package com.bytedance.android.livesdk.castscreen.leboController.bytecast.danmaku;

import X.C07GC;
import X.C07GL;
import X.C1602280rgl;
import X.C1603280riN;
import X.C1786206sL;
import X.C1873007Fd;
import X.InterfaceC1584170rDY;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livehostapi.business.IHostLiveByteCast;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastDanmakuSetting;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceImpl;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSetting;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveByteCastDanmakuHelper {
    public static final /* synthetic */ int LIZLLL = 0;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(67));
    public boolean LIZIZ;
    public DataCenter LIZJ;

    public final void LIZIZ() {
        DataCenter dataCenter;
        if (!C1786206sL.LIZIZ(this.LIZJ, null)) {
            return;
        }
        this.LIZIZ = true;
        if (LiveByteCastUIManager.LJIILJJIL() && (dataCenter = this.LIZJ) != null) {
            dataCenter.lambda$put$1("byte_cast_danmaku_mode", Boolean.TRUE);
        }
    }

    public final void LIZJ() {
        DataCenter dataCenter;
        if (!C1786206sL.LIZIZ(this.LIZJ, null)) {
            return;
        }
        this.LIZIZ = false;
        if (LiveByteCastUIManager.LJIILJJIL() && (dataCenter = this.LIZJ) != null) {
            dataCenter.lambda$put$1("byte_cast_danmaku_mode", Boolean.FALSE);
        }
    }

    public final void LIZ(DataCenter dataCenter) {
        if (!C1786206sL.LIZIZ(dataCenter, null)) {
            return;
        }
        this.LIZJ = dataCenter;
        RxBus.LIZJ().LIZIZ(C1603280riN.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 164), 80));
        if (dataCenter != null) {
            C07GC.B2.getClass();
            Property<C1873007Fd> propertyDB = C07GL.LIZ(dataCenter).dB("room_auth_screen_projection_barrage");
            if (propertyDB != null) {
                propertyDB.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 165), 80));
            }
            Property<C1873007Fd> propertyDB2 = C07GL.LIZ(dataCenter).dB("room_auth_projection_btn");
            if (propertyDB2 != null) {
                propertyDB2.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 166), 80));
            }
        }
    }

    public static void LIZLLL(LiveByteCastDanmakuHelper liveByteCastDanmakuHelper, Boolean bool, Boolean bool2, BarrageSetting barrageSetting, int i) {
        boolean zBooleanValue;
        Room room;
        ILiveCastSourceImpl castSourceImpl;
        RoomAuthStatus roomAuthStatus = null;
        if ((i & 1) != 0) {
            bool = null;
        }
        if ((i & 2) != 0) {
            bool2 = null;
        }
        if ((i & 4) != 0) {
            barrageSetting = null;
        }
        if (liveByteCastDanmakuHelper.LIZIZ && C1786206sL.LIZIZ(liveByteCastDanmakuHelper.LIZJ, null)) {
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                DataCenter dataCenter = liveByteCastDanmakuHelper.LIZJ;
                if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
                    roomAuthStatus = room.getRoomAuthStatus();
                }
                zBooleanValue = false;
                if (roomAuthStatus != null && roomAuthStatus.projectScreenBarrage == 1) {
                    zBooleanValue = true;
                }
            }
            boolean zLIZIZ = C1786206sL.LIZIZ(liveByteCastDanmakuHelper.LIZJ, bool2);
            if (barrageSetting == null) {
                barrageSetting = InterfaceC1584170rDY.LIZLLL.LIZ();
            }
            Intrinsics.checkNotNull(barrageSetting);
            LiveCastDanmakuSetting liveCastDanmakuSettingLIZ = C1602280rgl.LIZ(barrageSetting);
            C1786206sL.LIZLLL(liveCastDanmakuSettingLIZ, Boolean.valueOf(zBooleanValue), Boolean.valueOf(zLIZIZ));
            try {
                IHostLiveByteCast iHostLiveByteCast = (IHostLiveByteCast) liveByteCastDanmakuHelper.LIZ.getValue();
                if (iHostLiveByteCast != null && (castSourceImpl = iHostLiveByteCast.getCastSourceImpl()) != null) {
                    castSourceImpl.updateDanmakuSetting(liveCastDanmakuSettingLIZ);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.cas1.leb.byt1.dan.liv741", "udanset", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
