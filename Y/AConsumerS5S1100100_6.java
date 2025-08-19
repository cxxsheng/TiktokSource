package Y;

import X.C0BYY;
import X.C0C57;
import X.C0CKR;
import X.C1621630sBy;
import X.C312800C7v;
import X.C313420CAf;
import X.C313820CBt;
import X.C313830CBu;
import X.InterfaceC309820ByT;
import X.InterfaceC309910Byc;
import X.InterfaceC309940Byf;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge;
import com.bytedance.android.livesdk.link.model.bridge.IUnSilenceResponseBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes52.dex */
public class AConsumerS5S1100100_6 implements Consumer {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
        }
    }

    public static final void accept$1(AConsumerS5S1100100_6 aConsumerS5S1100100_6, Object obj) throws JSONException {
        C0C57 c0c57 = (C0C57) aConsumerS5S1100100_6.l1;
        String str = aConsumerS5S1100100_6.s0;
        long j = aConsumerS5S1100100_6.j2;
        Throwable th = (Throwable) obj;
        c0c57.u = false;
        InteractLinkFullLinkMonitor.LJJJJJ(System.currentTimeMillis() - j, str, th);
        C0C57.LJJJJZ(th);
    }

    public static final void accept$3(AConsumerS5S1100100_6 aConsumerS5S1100100_6, Object obj) throws JSONException {
        C0C57 c0c57 = (C0C57) aConsumerS5S1100100_6.l1;
        String str = aConsumerS5S1100100_6.s0;
        long j = aConsumerS5S1100100_6.j2;
        Throwable th = (Throwable) obj;
        c0c57.f1433t = false;
        InteractLinkFullLinkMonitor.LJJLIIIJL(System.currentTimeMillis() - j, str, th);
        C0C57.LJJJJZ(th);
    }

    public static final void accept$5(AConsumerS5S1100100_6 aConsumerS5S1100100_6, Object obj) {
        C0C57 c0c57 = (C0C57) aConsumerS5S1100100_6.l1;
        String str = aConsumerS5S1100100_6.s0;
        long j = aConsumerS5S1100100_6.j2;
        Throwable th = (Throwable) obj;
        c0c57.getClass();
        String toUserIdString = String.valueOf(str);
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        Intrinsics.checkNotNullParameter(toUserIdString, "toUserIdString");
        C0CKR.LJIJI(toUserIdString, th, jCurrentTimeMillis);
        c0c57.r = false;
        C0C57.LJJJJZ(th);
    }

    public static final void accept$4(AConsumerS5S1100100_6 aConsumerS5S1100100_6, Object obj) {
        C0C57 c0c57 = (C0C57) aConsumerS5S1100100_6.l1;
        String str = aConsumerS5S1100100_6.s0;
        long j = aConsumerS5S1100100_6.j2;
        c0c57.getClass();
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        map.put("applicant_id", String.valueOf(str));
        map.put("source", "pre_apply");
        map.put("function_type", "new_audience");
        map.put("function_type2", "new_audience");
        RxBus.LIZJ().LIZ(new C0BYY(4));
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_pass", map, IRoom.class);
        String toUserIdString = String.valueOf(str);
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        Intrinsics.checkNotNullParameter(toUserIdString, "toUserIdString");
        C0CKR.LJIJ(jCurrentTimeMillis, toUserIdString);
        c0c57.r = false;
    }

    public static final void accept$0(AConsumerS5S1100100_6 aConsumerS5S1100100_6, Object obj) throws JSONException {
        C0C57 c0c57 = (C0C57) aConsumerS5S1100100_6.l1;
        String str = aConsumerS5S1100100_6.s0;
        long j = aConsumerS5S1100100_6.j2;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        c0c57.u = false;
        InteractLinkFullLinkMonitor.LJJJJJL(System.currentTimeMillis() - j, str, extraResponse.logId);
        ISilenceResponseBridge iSilenceResponseBridge = (ISilenceResponseBridge) extraResponse.LIZJ;
        if (c0c57.g) {
            InterfaceC309910Byc.n2.getClass();
            if (C313420CAf.LIZ() != null) {
                C313420CAf.LIZ().LLLLZ(true, iSilenceResponseBridge.getLinkedUsers(), iSilenceResponseBridge.getClientUiInfo(), iSilenceResponseBridge.getVersion(), iSilenceResponseBridge.getLinkerContentMap());
            } else {
                InterfaceC309820ByT.LJJJJL.getClass();
                if (C313830CBu.LIZ() != null) {
                    C313830CBu.LIZ().switchAudioByClient(true, iSilenceResponseBridge.getLinkedUsers(), iSilenceResponseBridge.getClientUiInfo(), iSilenceResponseBridge.getVersion(), iSilenceResponseBridge.getLinkerContentMap(), "silence message");
                }
            }
            if (ServiceManager.getService(IKtvService.class) != null) {
                ((IKtvService) ServiceManager.getService(IKtvService.class)).switchAudioByClient(true, iSilenceResponseBridge.getLinkedUsers(), iSilenceResponseBridge.getClientUiInfo(), iSilenceResponseBridge.getVersion(), iSilenceResponseBridge.getLinkerContentMap(), "silence message");
            }
        } else {
            InterfaceC309940Byf.o2.getClass();
            if (C312800C7v.LIZ() != null) {
                C312800C7v.LIZ().LLLLZ(true, iSilenceResponseBridge.getLinkedUsers(), iSilenceResponseBridge.getClientUiInfo(), iSilenceResponseBridge.getVersion(), iSilenceResponseBridge.getLinkerContentMap());
            } else {
                IVoiceChatGuestService.Companion.getClass();
                if (C313820CBt.LIZ() != null) {
                    C313820CBt.LIZ().switchAudioByClient(true, iSilenceResponseBridge.getLinkedUsers(), iSilenceResponseBridge.getClientUiInfo(), iSilenceResponseBridge.getVersion(), iSilenceResponseBridge.getLinkerContentMap(), "silence message");
                } else if (ServiceManager.getService(IPkAudienceLinkOutService.class) != null) {
                    ((IPkAudienceLinkOutService) ServiceManager.getService(IPkAudienceLinkOutService.class)).switchAudioByClient(true, iSilenceResponseBridge.getLinkedUsers(), iSilenceResponseBridge.getVersion(), iSilenceResponseBridge.getLinkerContentMap());
                }
            }
            if (ServiceManager.getService(IKtvService.class) != null) {
                ((IKtvService) ServiceManager.getService(IKtvService.class)).switchAudioByClient(true, iSilenceResponseBridge.getLinkedUsers(), iSilenceResponseBridge.getClientUiInfo(), iSilenceResponseBridge.getVersion(), iSilenceResponseBridge.getLinkerContentMap(), "silence message");
            }
        }
        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a20f));
    }

    public static final void accept$2(AConsumerS5S1100100_6 aConsumerS5S1100100_6, Object obj) throws JSONException {
        C0C57 c0c57 = (C0C57) aConsumerS5S1100100_6.l1;
        String str = aConsumerS5S1100100_6.s0;
        long j = aConsumerS5S1100100_6.j2;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        c0c57.f1433t = false;
        InteractLinkFullLinkMonitor.LJJLIIIJLJLI(System.currentTimeMillis() - j, str, extraResponse.logId);
        IUnSilenceResponseBridge iUnSilenceResponseBridge = (IUnSilenceResponseBridge) extraResponse.LIZJ;
        if (c0c57.g) {
            InterfaceC309910Byc.n2.getClass();
            if (C313420CAf.LIZ() != null) {
                C313420CAf.LIZ().LLLLZ(false, iUnSilenceResponseBridge.getLinkedUsers(), iUnSilenceResponseBridge.getClientUiInfo(), iUnSilenceResponseBridge.getVersion(), iUnSilenceResponseBridge.getLinkerContentMap());
            } else {
                InterfaceC309820ByT.LJJJJL.getClass();
                if (C313830CBu.LIZ() != null) {
                    C313830CBu.LIZ().switchAudioByClient(false, iUnSilenceResponseBridge.getLinkedUsers(), iUnSilenceResponseBridge.getClientUiInfo(), iUnSilenceResponseBridge.getVersion(), iUnSilenceResponseBridge.getLinkerContentMap(), "self_panel");
                }
            }
            if (ServiceManager.getService(IKtvService.class) != null) {
                ((IKtvService) ServiceManager.getService(IKtvService.class)).switchAudioByClient(false, iUnSilenceResponseBridge.getLinkedUsers(), iUnSilenceResponseBridge.getClientUiInfo(), iUnSilenceResponseBridge.getVersion(), iUnSilenceResponseBridge.getLinkerContentMap(), "self_panel");
            }
        } else {
            InterfaceC309940Byf.o2.getClass();
            if (C312800C7v.LIZ() != null) {
                C312800C7v.LIZ().LLLLZ(false, iUnSilenceResponseBridge.getLinkedUsers(), iUnSilenceResponseBridge.getClientUiInfo(), iUnSilenceResponseBridge.getVersion(), iUnSilenceResponseBridge.getLinkerContentMap());
            } else {
                IVoiceChatGuestService.Companion.getClass();
                if (C313820CBt.LIZ() != null) {
                    C313820CBt.LIZ().switchAudioByClient(false, iUnSilenceResponseBridge.getLinkedUsers(), iUnSilenceResponseBridge.getClientUiInfo(), iUnSilenceResponseBridge.getVersion(), iUnSilenceResponseBridge.getLinkerContentMap(), "self_panel");
                } else if (ServiceManager.getService(IPkAudienceLinkOutService.class) != null) {
                    ((IPkAudienceLinkOutService) ServiceManager.getService(IPkAudienceLinkOutService.class)).switchAudioByClient(false, iUnSilenceResponseBridge.getLinkedUsers(), iUnSilenceResponseBridge.getVersion(), iUnSilenceResponseBridge.getLinkerContentMap());
                }
            }
            if (ServiceManager.getService(IKtvService.class) != null) {
                ((IKtvService) ServiceManager.getService(IKtvService.class)).switchAudioByClient(false, iUnSilenceResponseBridge.getLinkedUsers(), iUnSilenceResponseBridge.getClientUiInfo(), iUnSilenceResponseBridge.getVersion(), iUnSilenceResponseBridge.getLinkerContentMap(), "self_panel");
            }
        }
        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11b25e));
    }

    public AConsumerS5S1100100_6(C0C57 c0c57, String str, long j, int i) {
        this.$t = i;
        this.l1 = c0c57;
        this.s0 = str;
        this.j2 = j;
    }
}
