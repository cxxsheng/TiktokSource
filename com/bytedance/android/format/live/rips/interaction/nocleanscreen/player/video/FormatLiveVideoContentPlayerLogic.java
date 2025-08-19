package com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video;

import X.C1878740ysf;
import X.C2277931DzA;
import X.C2278071DzO;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC20091213cZ;
import com.bytedance.android.format.live.rips.api.IFormatLiveVideoContentPlayerApi;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.ALambdaS223S1100000_49;
import kotlin.jvm.internal.ALambdaS2S1111000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes46.dex */
public final class FormatLiveVideoContentPlayerLogic extends BasicRipsLogic<C1878740ysf> implements IFormatLiveVideoContentPlayerApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C2278071DzO Companion;
    public InterfaceC20091213cZ innerPlayerHost;
    public final ReadOnlyProperty liveServiceLogic$delegate;

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveVideoContentPlayerApi
    public InterfaceC20091213cZ getPlayerHost() {
        return this.innerPlayerHost;
    }

    private final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1DzO] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveVideoContentPlayerLogic.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Object() { // from class: X.1DzO
        };
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        String str;
        super.onCreate();
        C2277931DzA c2277931DzA = getLiveServiceLogic().c;
        if (c2277931DzA != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c2277931DzA.C1.LIZ(c2277931DzA, C2277931DzA.L1[62])) != null && (str = (String) interfaceC1162304Zu.getValue()) != null && LoaderUtil.INSTANCE.isNotNullOrEmpty(str)) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS223S1100000_49(this, str, 5));
        }
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveVideoContentPlayerApi
    public void bindHost(InterfaceC20091213cZ host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.innerPlayerHost = host;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveVideoContentPlayerLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.liveServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatLiveServiceLogic.class, null);
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveVideoContentPlayerApi
    public void updateBackground(String str, int i) {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtKl1;
        C2277931DzA c2277931DzA = getLiveServiceLogic().c;
        boolean z = false;
        if (c2277931DzA != null && (interfaceC1162204ZtKl1 = c2277931DzA.Kl1()) != null && interfaceC1162204ZtKl1.getValue().intValue() == FormatLivePlayInfo.TaskType.ScriptInteract.getType()) {
            z = true;
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS2S1111000_49(this, str, i, z, 1));
    }
}
