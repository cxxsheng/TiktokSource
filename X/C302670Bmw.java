package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongWidget;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.message.IMicrophoneItem;
import com.bytedance.android.livesdkapi.depend.message.MicrophoneType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0Bmw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C302670Bmw {
    public static final C289860BHp<String> LIZ = new C289860BHp<>("js_kv_methods_20191113", "ktv_request_song_list_last_select", "false");

    public static final InteractiveSongWidget LIZ() {
        C306480Bt5.h.getClass();
        InterfaceC302680Bmx interfaceC302680BmxLIZIZ = C306470Bt4.LIZIZ();
        if (interfaceC302680BmxLIZIZ != null) {
            return interfaceC302680BmxLIZIZ.LIZ();
        }
        return null;
    }

    public static final boolean LIZJ() {
        C0CCE value;
        C0C5M c0c5mLJJIII;
        C0CCE value2;
        C0C5M c0c5mLJJIII2;
        C0CCE value3;
        C0C5M c0c5mLJJIII3;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value3 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII3 = value3.LJJIII()) != null && c0c5mLJJIII3.LIZ == 8) {
            return true;
        }
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ2 != null && (value2 = interfaceC1702406epLLIIZ2.getValue()) != null && (c0c5mLJJIII2 = value2.LJJIII()) != null && c0c5mLJJIII2.LIZ == 12) {
            return true;
        }
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ3 = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ3 != null && (value = interfaceC1702406epLLIIZ3.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && c0c5mLJJIII.LIZ == 11) {
            return true;
        }
        return false;
    }

    public static final boolean LJ() {
        C0C1Y selfDisciplineService;
        InterfaceC267380ATd adventureService;
        IRoom value;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            selfDisciplineService = iInteractService.getSelfDisciplineService();
        } else {
            selfDisciplineService = null;
        }
        if (selfDisciplineService != null && selfDisciplineService.isSelfDisciplineOn()) {
            ToastUtil.centerToast(R.string.__res_0x7f11a4b3);
            return true;
        }
        C307130Bu8.e.getClass();
        if (C307120Bu7.LJII()) {
            ToastUtil.centerToast(R.string.__res_0x7f11a507);
            return true;
        }
        if (C309430Bxq.LJIJI()) {
            ToastUtil.centerToast(R.string.__res_0x7f11a021);
            return true;
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null && value.isLiveTypeAudio() && C309430Bxq.LJ() == 0) {
            ToastUtil.centerToast(R.string.__res_0x7f11a022);
            return true;
        }
        C297730Bey.h.getClass();
        InterfaceC294910BaQ interfaceC294910BaQLIZIZ = C0BZ6.LIZIZ();
        if (interfaceC294910BaQLIZIZ != null && interfaceC294910BaQLIZIZ.Cf()) {
            InteractiveSongContext.x.getClass();
            if (!C0CID.LJFF()) {
                ToastUtil.centerToast(R.string.__res_0x7f11a333);
                return true;
            }
        }
        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService2 == null || (adventureService = iInteractService2.getAdventureService()) == null || !((C300370BjE) adventureService).LIZJ()) {
            return false;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11adf4);
        return true;
    }

    public static final IMicrophoneItem LIZIZ(List<? extends IMicrophoneItem> list) {
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((IMicrophoneItem) next).getMicrophoneType() == MicrophoneType.Golden.ordinal()) {
                obj = next;
                break;
            }
        }
        return (IMicrophoneItem) obj;
    }

    public static final void LIZLLL(Context context, String source) {
        int i;
        String str;
        String strLIZIZ;
        List<Long> arrayList;
        Iterable arrayList2;
        int size;
        List<Long> arrayList3;
        Iterable arrayList4;
        int size2;
        String str2;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162204Zt<List<Long>> interfaceC1162204ZtAl1;
        List<Long> value;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        InterfaceC1162204Zt<List<Long>> interfaceC1162204ZtAl12;
        InterfaceC1162204Zt<List<Long>> interfaceC1162204ZtZk1;
        List<Long> value2;
        InterfaceC1162304Zu interfaceC1162304Zu3;
        InterfaceC1162204Zt<List<Long>> interfaceC1162204ZtZk12;
        LiveMode value3;
        Intrinsics.checkNotNullParameter(source, "source");
        ReadOnlyProperty readOnlyProperty = C0Q6W.z3;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        Pair pair = TuplesKt.to(readOnlyProperty.getValue(null, kPropertyArr[464]), C0Q6W.A3.getValue(null, kPropertyArr[465]));
        String str3 = (String) pair.getFirst();
        String str4 = (String) pair.getSecond();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("order_sing_v3", "2");
        InterfaceC1702306eo<LiveMode> liveMode = C309360Bxj.LJIIJ().getLiveMode();
        if (liveMode != null && (value3 = liveMode.getValue()) != null) {
            i = C1137304Qe.LIZ[value3.ordinal()];
        } else {
            i = -1;
        }
        if (i != 1) {
            if (i != 2) {
                str = "other";
            } else {
                str = "video_live";
            }
        } else {
            str = "voice_live";
        }
        linkedHashMap.put("live_type", str);
        InteractiveSongContext.x.getClass();
        if (C0CID.LJFF()) {
            InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
            if (interactiveSongContextLIZIZ == null || (interfaceC1162204ZtZk12 = interactiveSongContextLIZIZ.Zk1()) == null || (arrayList = interfaceC1162204ZtZk12.getValue()) == null) {
                arrayList = new ArrayList<>();
            }
            linkedHashMap.put("request_song_gift_id", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList));
            InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
            if (interactiveSongContextLIZIZ2 == null || (interfaceC1162304Zu3 = (InterfaceC1162304Zu) interactiveSongContextLIZIZ2.k.LIZ(interactiveSongContextLIZIZ2, InteractiveSongContext.y[8])) == null || (arrayList2 = (List) interfaceC1162304Zu3.getValue()) == null) {
                arrayList2 = new ArrayList();
            }
            linkedHashMap.put("request_song_gift_money", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList2));
            InteractiveSongContext interactiveSongContextLIZIZ3 = C0CID.LIZIZ();
            if (interactiveSongContextLIZIZ3 != null && (interfaceC1162204ZtZk1 = interactiveSongContextLIZIZ3.Zk1()) != null && (value2 = interfaceC1162204ZtZk1.getValue()) != null) {
                size = value2.size();
            } else {
                size = 0;
            }
            linkedHashMap.put("request_song_gift_cnt", String.valueOf(size));
            if (C302690Bmy.LJI(null)) {
                InteractiveSongContext interactiveSongContextLIZIZ4 = C0CID.LIZIZ();
                if (interactiveSongContextLIZIZ4 == null || (interfaceC1162204ZtAl12 = interactiveSongContextLIZIZ4.al1()) == null || (arrayList3 = interfaceC1162204ZtAl12.getValue()) == null) {
                    arrayList3 = new ArrayList<>();
                }
                linkedHashMap.put("test_song_gift_id", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList3));
                InteractiveSongContext interactiveSongContextLIZIZ5 = C0CID.LIZIZ();
                if (interactiveSongContextLIZIZ5 == null || (interfaceC1162304Zu2 = (InterfaceC1162304Zu) interactiveSongContextLIZIZ5.f5883m.LIZ(interactiveSongContextLIZIZ5, InteractiveSongContext.y[10])) == null || (arrayList4 = (List) interfaceC1162304Zu2.getValue()) == null) {
                    arrayList4 = new ArrayList();
                }
                linkedHashMap.put("test_song_gift_money", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList4));
                InteractiveSongContext interactiveSongContextLIZIZ6 = C0CID.LIZIZ();
                if (interactiveSongContextLIZIZ6 != null && (interfaceC1162204ZtAl1 = interactiveSongContextLIZIZ6.al1()) != null && (value = interfaceC1162204ZtAl1.getValue()) != null) {
                    size2 = value.size();
                } else {
                    size2 = 0;
                }
                linkedHashMap.put("test_song_gift_cnt", String.valueOf(size2));
                InteractiveSongContext interactiveSongContextLIZIZ7 = C0CID.LIZIZ();
                if (interactiveSongContextLIZIZ7 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) interactiveSongContextLIZIZ7.n.LIZ(interactiveSongContextLIZIZ7, InteractiveSongContext.y[11])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                linkedHashMap.put("is_rule_show", str2);
            }
            linkedHashMap.put("source", source);
            linkedHashMap.put("request_page", "order_list");
            String strLJIL = C295180Bar.LJIL(Integer.valueOf(LinkPanelUtilKt.LIZLLL()), C309430Bxq.LIZJ());
            if (strLJIL == null) {
                strLJIL = LiveAudienceAvatarConfig.DEFAULT;
            }
            linkedHashMap.put("layout_type", strLJIL);
            strLIZIZ = C1472005il.LIZIZ(str4, linkedHashMap);
        } else {
            linkedHashMap.put("source", source);
            strLIZIZ = C1472005il.LIZIZ(str3, linkedHashMap);
        }
        Uri uri = Uri.parse(strLIZIZ);
        if (ServiceManager.getService(IBaseBrowserService.class) != null && context != null) {
            IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class);
            Intrinsics.checkNotNull(uri);
            iBaseBrowserService.showHybridDialog(context, uri, null);
        }
    }
}
