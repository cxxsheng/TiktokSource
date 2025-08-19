package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting;

import X.C1606420rnR;
import X.C1627510sLS;
import X.C1740206kv;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config.ReplayBarrageSetting;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config.ReplayBarrageSettingFont;
import com.bytedance.live.datacontext.ConstantKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes34.dex */
public final class ReplayBarrageSettingDataContext extends C1627510sLS {
    public static final C1740206kv f;
    public static final /* synthetic */ KProperty<Object>[] g;
    public final C951570alE b = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE c = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE d = ConstantKt.LIZ(this, new CompositeDisposable(), AFLambdaS355S0000000_3.get$arr$(184));
    public final C951570alE e = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));

    public final InterfaceC1162704Zy<ReplayBarrageSetting> Zk1() {
        return (InterfaceC1162704Zy) this.b.LIZ(this, g[0]);
    }

    public final InterfaceC1162204Zt<Boolean> bl1() {
        return (InterfaceC1162204Zt) this.e.LIZ(this, g[3]);
    }

    public static ReplayBarrageSetting al1() {
        ReplayBarrageSetting replayBarrageSetting = new ReplayBarrageSetting();
        replayBarrageSetting.setBarrageArea(0.45f);
        replayBarrageSetting.setFontSize(ReplayBarrageSettingFont.MID);
        replayBarrageSetting.setAlpha(75.0f);
        return replayBarrageSetting;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ReplayBarrageSettingDataContext.class, "barrageSetting", "getBarrageSetting()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ReplayBarrageSettingDataContext.class, "loggerHelper", "getLoggerHelper()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ReplayBarrageSettingDataContext.class, "compositeDisposable", "getCompositeDisposable()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ReplayBarrageSettingDataContext.class, "dialogShow", "getDialogShow()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        f = new C1740206kv();
    }
}
