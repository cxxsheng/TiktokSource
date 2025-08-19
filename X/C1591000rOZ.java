package X;

import Y.AConsumerS119S0100000_32;
import android.view.ViewGroup;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IPSFeaturedSettingMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.selectedmessage.SelectedMsgABHelper;
import com.bytedance.android.livesdk.interactivity.publicscreen.selectedmessage.strategy.SelectedMsgBuffer;
import com.bytedance.android.livesdk.interactivity.publicscreen.selectedmessage.view.PSSelectedMsgView;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.FeaturedAIMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.PSSelectedMessageInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayDeque;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0rOZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591000rOZ implements OnMessageListener, Observer<KVData>, InterfaceC1591290rP2 {
    public final DataCenter a;
    public final ViewGroup b;
    public final InterfaceC1588880rL9 c;
    public final InterfaceC1590850rOK d;
    public final Lazy e;
    public IRoom f;
    public boolean g;
    public final CompositeDisposable h;
    public final boolean i;
    public long j;

    @Override // X.InterfaceC1591290rP2
    public final boolean LIZIZ() {
        return this.i;
    }

    @Override // X.InterfaceC1591290rP2
    public final boolean LIZ() {
        if (this.i && this.j == 1) {
            return true;
        }
        return false;
    }

    public final PSSelectedMsgView LIZJ() {
        return (PSSelectedMsgView) this.e.getValue();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int iIntValue;
        String strLJJIII;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == 872172481 && key.equals("data_link_state") && this.g) {
                Integer num = (Integer) kVData.getData(0);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                if (SelectedMsgABHelper.LJ(this.a, Integer.valueOf(iIntValue))) {
                    PSSelectedMsgView pSSelectedMsgViewLIZJ = LIZJ();
                    int i = PSSelectedMsgView.u;
                    pSSelectedMsgViewLIZJ.h = true;
                    pSSelectedMsgViewLIZJ.LIZ(null, "live_type_change", "new_open");
                    return;
                }
                PSSelectedMsgView pSSelectedMsgViewLIZJ2 = LIZJ();
                if (this.i) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aede);
                } else {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aedd);
                }
                pSSelectedMsgViewLIZJ2.h = false;
                pSSelectedMsgViewLIZJ2.LIZ(strLJJIII, "live_type_change", "new_open");
            }
        }
    }

    public final void LIZLLL(IRoom room) {
        IRoom iRoom;
        PSSelectedMessageInfo pSSelectedMessageInfo;
        long j;
        PSSelectedMessageInfo pSSelectedMessageInfo2;
        Intrinsics.checkNotNullParameter(room, "room");
        this.f = room;
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C1549205vD.class).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 847), 376)), this.h);
        IMessageManager iMessageManager = (IMessageManager) this.a.get("data_message_manager");
        if (iMessageManager != null) {
            iMessageManager.addMessageListener("WebcastFeaturedPublicScreenSettingMessage", this);
            if (this.i) {
                iMessageManager.addMessageListener("WebcastFeaturedAIMessage", this);
            }
        }
        this.a.observe("data_link_state", this);
        IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        if (iInteractivityInjectService != null) {
            iInteractivityInjectService.subscribeVideoTalkRoomSubScene(this.a, this.h, new InterfaceC1585910rGM() { // from class: X.0rOe
                @Override // X.InterfaceC1585910rGM
                public final void LIZ(int i) {
                    String strLJJIII;
                    C1591000rOZ c1591000rOZ = this.LIZ;
                    if (!c1591000rOZ.g) {
                        return;
                    }
                    if (SelectedMsgABHelper.LJFF(c1591000rOZ.a, Integer.valueOf(i))) {
                        PSSelectedMsgView pSSelectedMsgViewLIZJ = this.LIZ.LIZJ();
                        int i2 = PSSelectedMsgView.u;
                        pSSelectedMsgViewLIZJ.i = true;
                        pSSelectedMsgViewLIZJ.LIZ(null, "live_type_change", "new_open");
                        return;
                    }
                    PSSelectedMsgView pSSelectedMsgViewLIZJ2 = this.LIZ.LIZJ();
                    if (this.LIZ.i) {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aede);
                    } else {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aedd);
                    }
                    pSSelectedMsgViewLIZJ2.i = false;
                    pSSelectedMsgViewLIZJ2.LIZ(strLJJIII, "live_type_change", "new_open");
                }
            });
        }
        DataCenter dataCenter = this.a;
        if (SelectedMsgABHelper.LJ(dataCenter, null) && SelectedMsgABHelper.LJFF(dataCenter, null) && (iRoom = this.f) != null && (pSSelectedMessageInfo = iRoom.getPSSelectedMessageInfo()) != null && pSSelectedMessageInfo.status == 1) {
            IRoom iRoom2 = this.f;
            if (iRoom2 != null && (pSSelectedMessageInfo2 = iRoom2.getPSSelectedMessageInfo()) != null) {
                j = pSSelectedMessageInfo2.mode;
            } else {
                j = 0;
            }
            this.j = j;
            PSSelectedMsgView pSSelectedMsgViewLIZJ = LIZJ();
            pSSelectedMsgViewLIZJ.j = true;
            pSSelectedMsgViewLIZJ.LIZ(null, "live_take_show", "new_open");
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        boolean z;
        long j;
        String str;
        if (iMessage instanceof IPSFeaturedSettingMessage) {
            IPSFeaturedSettingMessage iPSFeaturedSettingMessage = (IPSFeaturedSettingMessage) iMessage;
            if (iPSFeaturedSettingMessage == null) {
                return;
            }
            long status = iPSFeaturedSettingMessage.getStatus();
            if (status == 1) {
                this.j = iPSFeaturedSettingMessage.getMode();
                PSSelectedMsgView pSSelectedMsgViewLIZJ = LIZJ();
                String toast = iPSFeaturedSettingMessage.getToast();
                String settingSource = iPSFeaturedSettingMessage.getSettingSource();
                pSSelectedMsgViewLIZJ.j = true;
                pSSelectedMsgViewLIZJ.LIZ(toast, settingSource, "new_open");
            } else if (status == 2) {
                if (!this.g) {
                    return;
                }
                PSSelectedMsgView pSSelectedMsgViewLIZJ2 = LIZJ();
                String toast2 = iPSFeaturedSettingMessage.getToast();
                int i = PSSelectedMsgView.u;
                pSSelectedMsgViewLIZJ2.j = false;
                pSSelectedMsgViewLIZJ2.LIZ(toast2, null, null);
            } else if (status == 3) {
                long j2 = this.j;
                long mode = iPSFeaturedSettingMessage.getMode();
                this.j = mode;
                if (this.i && j2 != mode) {
                    z = true;
                } else {
                    z = false;
                }
                PSSelectedMsgView pSSelectedMsgViewLIZJ3 = LIZJ();
                String toast3 = iPSFeaturedSettingMessage.getToast();
                C1590990rOY c1590990rOY = pSSelectedMsgViewLIZJ3.s;
                int i2 = SelectedMsgABHelper.LIZIZ().LJFF;
                SelectedMsgBuffer selectedMsgBuffer = c1590990rOY.d;
                if (z) {
                    ((ArrayDeque) selectedMsgBuffer.LIZJ).clear();
                    ((ArrayDeque) selectedMsgBuffer.LIZLLL).clear();
                    ALogger.i("PSSelectedMessage", "ai mode change, clear all message");
                } else {
                    int size = ((ArrayDeque) selectedMsgBuffer.LIZJ).size() - RangesKt___RangesKt.coerceAtMost(i2, ((ArrayDeque) selectedMsgBuffer.LIZJ).size());
                    if (size > 0) {
                        int i3 = 0;
                        do {
                            ((ArrayDeque) selectedMsgBuffer.LIZJ).poll();
                            i3++;
                        } while (i3 < size);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("buffer message batch clear. clear num: ");
                    sb.append(size);
                    ALogger.i("PSSelectedMessage", StringBuilderCache.release(sb));
                }
                ToastUtil.centerToast(toast3);
                pSSelectedMsgViewLIZJ3.j = true;
                pSSelectedMsgViewLIZJ3.LIZ(null, null, null);
                if (z && LIZJ().getVisibility() == 0) {
                    PSSelectedMsgView pSSelectedMsgViewLIZJ4 = LIZJ();
                    String settingSource2 = iPSFeaturedSettingMessage.getSettingSource();
                    long j3 = this.j;
                    if (j2 == 2) {
                        j = 1;
                        if (j3 == 1) {
                            str = "mode_change#1";
                        }
                        pSSelectedMsgViewLIZJ4.LIZIZ(settingSource2, str);
                    } else {
                        j = 1;
                    }
                    if (j2 == j && j3 == 2) {
                        str = "mode_change#2";
                    } else {
                        str = "";
                    }
                    pSSelectedMsgViewLIZJ4.LIZIZ(settingSource2, str);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("receive setting message. msg id: ");
            sb2.append(iPSFeaturedSettingMessage.getMessageId());
            sb2.append(", status: ");
            sb2.append(iPSFeaturedSettingMessage.getStatus());
            sb2.append(", source: ");
            sb2.append(iPSFeaturedSettingMessage.getSource());
            ALogger.i("PSSelectedMessage", StringBuilderCache.release(sb2));
            return;
        }
        if ((iMessage instanceof FeaturedAIMessage) && this.g) {
            AbstractC1587520rIx<?> abstractC1587520rIxLJ = this.d.LJ((IBaseLiveMessage) iMessage);
            if (abstractC1587520rIxLJ != null) {
                LIZJ().getMessageHandler().LJJIFFI(abstractC1587520rIxLJ);
            }
            Long l = ((FeaturedAIMessage) iMessage).a;
            if (l != null && l.longValue() == 3) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("event_page", "live_take_detail");
                linkedHashMap.put("module_name", "ai_mode_notice");
                linkedHashMap.put("msg_show_area", "selected_msg");
                MiddlewareLiveLogger.inst().sendLog("livesdk_public_screen_message_module_show", linkedHashMap, Room.class);
            }
        }
    }

    public C1591000rOZ(DataCenter dataCenter, ViewGroup rootView, C1589640rMN textMessageConfig, InterfaceC1590720rO7 msgSource) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(textMessageConfig, "textMessageConfig");
        Intrinsics.checkNotNullParameter(msgSource, "msgSource");
        this.a = dataCenter;
        this.b = rootView;
        this.c = textMessageConfig;
        this.d = msgSource;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 307));
        this.h = new CompositeDisposable();
        this.i = SelectedMsgABHelper.LIZJ(DataCenterExtensionsKt.room(dataCenter));
    }
}
