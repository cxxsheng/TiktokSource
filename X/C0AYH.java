package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AYH, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AYH implements OnMessageListener {
    public final DataCenter a;
    public final IMessageManager b;
    public final NextLiveData<Integer> c;
    public final NextLiveData<Boolean> d;
    public final NextLiveData<Boolean> e;
    public final NextLiveData<String> f;
    public final NextLiveData g;
    public final NextLiveData h;
    public final boolean i;

    public C0AYH(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
        IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        this.b = iMessageManager;
        this.c = new NextLiveData<>();
        this.d = new NextLiveData<>();
        NextLiveData<Boolean> nextLiveData = new NextLiveData<>();
        this.e = nextLiveData;
        NextLiveData<String> nextLiveData2 = new NextLiveData<>();
        this.f = nextLiveData2;
        this.g = nextLiveData;
        this.h = nextLiveData2;
        this.i = ((Boolean) C668970Q5s.LLF.getValue(null, C668970Q5s.LIZ[100])).booleanValue();
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC_BIG_EVENT.getIntType(), this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        LinkMicBigEventMessage linkMicBigEventMessage;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtCl1;
        LinkMicBigEventMessage.SwitchTuningEffectContent switchTuningEffectContent;
        String str;
        LinkMicBigEventMessage linkMicBigEventMessage2;
        if (!this.i) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on LinkMicBigEventMessage, type:");
        boolean z = iMessage instanceof LinkMicBigEventMessage;
        Object objValueOf = null;
        if (z && (linkMicBigEventMessage2 = (LinkMicBigEventMessage) iMessage) != null) {
            objValueOf = Integer.valueOf(linkMicBigEventMessage2.msg_type);
        }
        sb.append(objValueOf);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(C0AYH.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        if (z && (linkMicBigEventMessage = (LinkMicBigEventMessage) iMessage) != null) {
            int i = linkMicBigEventMessage.msg_type;
            int i2 = 0;
            boolean z2 = false;
            boolean z3 = false;
            i2 = 0;
            i2 = 0;
            i2 = 0;
            if (i != 5) {
                if (i != 6) {
                    if (i != 7) {
                        if (i == 8 && (switchTuningEffectContent = linkMicBigEventMessage.switch_tuning_effect_content) != null && (str = switchTuningEffectContent.to_effect_name) != null && str.length() > 0) {
                            this.f.setValue(str);
                            return;
                        }
                        return;
                    }
                    LinkMicBigEventMessage.SwitchFullSongStatusContent switchFullSongStatusContent = linkMicBigEventMessage.switch_full_song_status_content;
                    if (switchFullSongStatusContent == null) {
                        return;
                    }
                    Integer numValueOf = Integer.valueOf(switchFullSongStatusContent.to_status);
                    if (numValueOf.intValue() == 0) {
                        return;
                    }
                    int iIntValue = numValueOf.intValue();
                    NextLiveData<Boolean> nextLiveData = this.e;
                    if (iIntValue == 1) {
                        z2 = true;
                    }
                    nextLiveData.setValue(Boolean.valueOf(z2));
                    return;
                }
                LinkMicBigEventMessage.SwitchLyricStatusContent switchLyricStatusContent = linkMicBigEventMessage.switch_lyric_status_content;
                if (switchLyricStatusContent == null) {
                    return;
                }
                Integer numValueOf2 = Integer.valueOf(switchLyricStatusContent.to_status);
                if (numValueOf2.intValue() == 0) {
                    return;
                }
                int iIntValue2 = numValueOf2.intValue();
                NextLiveData<Boolean> nextLiveData2 = this.d;
                if (iIntValue2 == 1) {
                    z3 = true;
                }
                nextLiveData2.setValue(Boolean.valueOf(z3));
                return;
            }
            LinkMicBigEventMessage.SwitchKtvModeContent switchKtvModeContent = linkMicBigEventMessage.switch_ktv_mode_content;
            if (switchKtvModeContent == null) {
                return;
            }
            int i3 = switchKtvModeContent.ktv_mode;
            this.c.setValue(Integer.valueOf(i3));
            if (i3 == LinkMicBigEventMessage.KtvMode.KTVMODE_NONE.value) {
                KtvContext.L1.getClass();
                if (C0PWP.LIZJ(1)) {
                    C0PWP.LJIIJJI(1);
                    String strLIZIZ2 = C269880Ab9.LIZIZ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("remove ksong");
                    sb3.append(", invoke class :");
                    sb3.append(C0AYH.class.getSimpleName());
                    ALogger.i(strLIZIZ2, StringBuilderCache.release(sb3));
                    return;
                }
            }
            KtvContext.L1.getClass();
            KtvContext ktvContextLJI = C0PWP.LJI();
            if (ktvContextLJI != null && (interfaceC1162204ZtCl1 = ktvContextLJI.cl1()) != null && interfaceC1162204ZtCl1.getValue().intValue() == i3) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("same ktv mode:");
                sb4.append(i3);
                String strRelease2 = StringBuilderCache.release(sb4);
                String strLIZIZ3 = C269880Ab9.LIZIZ();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strRelease2);
                sb5.append(", invoke class :");
                sb5.append(C0AYH.class.getSimpleName());
                ALogger.i(strLIZIZ3, StringBuilderCache.release(sb5));
                return;
            }
            if (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isKtvComponentV2Enable()) {
                Boolean bool = Boolean.TRUE;
                ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).sendKtvComponentV2Command(new C269780Aaz(1, bool, "ktv_big_event", null, bool, "ktv_big_event", null, null, CameraPositionSearchWaitTime.DEFAULT));
                return;
            }
            C0C62 c0c62LJFF = C309360Bxj.LJFF();
            if (c0c62LJFF != null && (interfaceC1702406epLLIIZ = c0c62LJFF.LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
                i2 = c0c5mLJJIII.LIZ;
            }
            C0CCE.LIZ.getClass();
            if (!C0AYI.LIZIZ.contains(Integer.valueOf(i2)) && i3 == LinkMicBigEventMessage.KtvMode.KTVMODE_VIDEOKTV.value) {
                this.a.lambda$put$1("cmd_open_ktv_component_with_link_check", new Pair(Boolean.TRUE, "ktv_big_event"));
            } else {
                this.a.lambda$put$1("cmd_open_play_mode_direct", "ktv_big_event");
            }
        }
    }
}
