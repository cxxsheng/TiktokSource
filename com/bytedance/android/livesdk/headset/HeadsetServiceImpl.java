package com.bytedance.android.livesdk.headset;

import X.C936310aMc;
import X.C936320aMd;
import X.InterfaceC912590ZkM;
import X.InterfaceC921090Zy4;
import X.InterfaceC936330aMe;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.HeadsetType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class HeadsetServiceImpl implements InterfaceC921090Zy4 {
    public static final C936320aMd Companion = new Object() { // from class: X.0aMd
    };
    public Context context;
    public boolean startedListenChange;
    public HeadsetType currentType = HeadsetType.Null;
    public final Lazy listenerList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(496));
    public final Lazy headsetBroadcastReceiver$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 393));

    private final HeadsetServiceImpl$headsetBroadcastReceiver$2$1 getHeadsetBroadcastReceiver() {
        return (HeadsetServiceImpl$headsetBroadcastReceiver$2$1) this.headsetBroadcastReceiver$delegate.getValue();
    }

    public final CopyOnWriteArrayList<InterfaceC936330aMe> getListenerList() {
        return (CopyOnWriteArrayList) this.listenerList$delegate.getValue();
    }

    public HeadsetServiceImpl() {
        ServiceManager.registerService(InterfaceC921090Zy4.class, this);
        ALogger.i("HeadsetServiceImpl", "register headsetService succeed");
    }

    @Override // X.InterfaceC921090Zy4
    public void startListenHeadSetChange() {
        if (!this.startedListenChange) {
            try {
                Context context = this.context;
                if (context != null) {
                    ALogger.i("HeadsetServiceImpl", "started listen headset change");
                    this.startedListenChange = true;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, getHeadsetBroadcastReceiver(), getHeadsetBroadcastReceiver().LIZ);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.hea23.hea24", "stlis2hea1secha", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public final void updateFeatureValue() {
        InterfaceC912590ZkM featureManager;
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            int i = C936310aMc.LIZ[this.currentType.ordinal()];
            int i2 = 2;
            if (i != 1 && i != 2) {
                i2 = (i == 3 || i == 4) ? 1 : 0;
            }
            featureManager.LJIILL("live_audio_play_type", Integer.valueOf(i2), FeatureType.DYNAMIC);
        }
    }

    private final HeadsetType getHeadsetType() {
        AudioManager audioManager;
        Context context = this.context;
        Object systemService = null;
        if (context != null) {
            systemService = context.getSystemService("audio");
        }
        if ((systemService instanceof AudioManager) && (audioManager = (AudioManager) systemService) != null) {
            ALogger.i("HeadsetServiceImpl", "get headset type use audio manager");
            Iterator it = ArrayIteratorKt.iterator(audioManager.getDevices(2));
            if (it.hasNext()) {
                int type = ((AudioDeviceInfo) it.next()).getType();
                if (type != 3) {
                    if (type != 4) {
                        if (type != 7) {
                            if (type != 8) {
                                return HeadsetType.UnKnow;
                            }
                            return HeadsetType.BluetoothA2DP;
                        }
                        return HeadsetType.BluetoothSco;
                    }
                    return HeadsetType.WiredHeadPhones;
                }
                return HeadsetType.WiredHeadSet;
            }
        }
        return HeadsetType.Null;
    }

    public void addHeadsetChangeListener(InterfaceC936330aMe listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getListenerList().add(listener);
    }

    @Override // X.InterfaceC921090Zy4
    public void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        getHeadSetType(false);
    }

    public void removeHeadsetChangeListener(InterfaceC936330aMe listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getListenerList().remove(listener);
    }

    @Override // X.InterfaceC921090Zy4
    public HeadsetType getHeadSetType(boolean z) {
        HeadsetType headsetType;
        if (z || (headsetType = this.currentType) == HeadsetType.Null) {
            headsetType = getHeadsetType();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get Headset type result: ");
            sb.append(headsetType.getTypeValue());
            sb.append(' ');
            ALogger.i("HeadsetServiceImpl", StringBuilderCache.release(sb));
            if (headsetType != HeadsetType.Null) {
                this.currentType = headsetType;
                updateFeatureValue();
            } else {
                return this.currentType;
            }
        }
        return headsetType;
    }
}
