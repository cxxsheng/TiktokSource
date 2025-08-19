package com.bytedance.android.live.liveinteract.voicechat.util;

import X.C0BTH;
import X.C0C62;
import X.C270180Abd;
import X.C274780Aj3;
import X.C292570BSa;
import X.C292900BTh;
import X.C292960BTn;
import X.C292970BTo;
import X.C295180Bar;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C312290C5w;
import X.C313820CBt;
import X.C313830CBu;
import X.InterfaceC1702406ep;
import X.InterfaceC309820ByT;
import X.InterfaceC312270C5u;
import android.content.Context;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VoiceInteractSceneUtil {
    public static final VoiceInteractSceneUtil LIZ = new VoiceInteractSceneUtil();

    public static boolean LIZ() {
        if (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isKtvChallengeOpened()) {
            ToastUtil.centerToast(R.string.__res_0x7f11a07e);
            return true;
        }
        return false;
    }

    public static Pair LIZJ() {
        int i;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ2;
        InterfaceC312270C5u value2;
        C312290C5w c312290C5wLJJIII2;
        C0C62 c0c62LJFF = C309360Bxj.LJFF();
        int i2 = 0;
        if (c0c62LJFF != null && (interfaceC1702406epLJJ2 = c0c62LJFF.LJJ()) != null && (value2 = interfaceC1702406epLJJ2.getValue()) != null && (c312290C5wLJJIII2 = value2.LJJIII()) != null) {
            i = c312290C5wLJJIII2.LIZ;
        } else {
            i = 0;
        }
        C0C62 c0c62LJFF2 = C309360Bxj.LJFF();
        if (c0c62LJFF2 != null && (interfaceC1702406epLJJ = c0c62LJFF2.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null) {
            i2 = c312290C5wLJJIII.LIZIZ;
        }
        return new Pair(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public static void LIZLLL(String str) {
        HashMap map = new HashMap();
        LIZIZ(map);
        map.put("act_type", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_end_click", map, IRoom.class);
    }

    public static void LIZIZ(HashMap map) {
        String str;
        Intrinsics.checkNotNullParameter(map, "map");
        map.put("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2());
        map.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2());
        if (C309430Bxq.LJIIL()) {
            str = "anchor";
        } else {
            str = "user";
        }
        map.put("user_type", str);
    }

    public static void LJ(String button) {
        Intrinsics.checkNotNullParameter(button, "button");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C295180Bar.LJJIIZI(C0BTH.LIZ(), linkedHashMap);
        linkedHashMap.put("button", button);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_open", linkedHashMap, IRoom.class);
    }

    public static void LJFF(String str) {
        HashMap map = new HashMap();
        map.put("room_type", "radio");
        map.put("live_type", "voice_live");
        map.put("function_type", str);
        map.put("function_type2", str);
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZIZ = "live_detail";
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "click";
        middlewareLiveLoggerInst.sendLog("anchor_audience_connection_open", map, c274780Aj3, IRoom.class);
    }

    public static void LJI(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (C270180Abd.LIZ(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode(), 8)) {
            if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
                InterfaceC309820ByT.LJJJJL.getClass();
                InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
                if (interfaceC309820ByTLIZ != null) {
                    interfaceC309820ByTLIZ.finishAudioTalk("link_icon");
                }
                ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).finishAudioTalk();
                return;
            }
            IVoiceChatGuestService.Companion.getClass();
            IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
            if (iVoiceChatGuestServiceLIZ != null) {
                if (!z) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                iVoiceChatGuestServiceLIZ.disconnect(i, false, z3, true, null);
            }
            IKtvService iKtvService = (IKtvService) ServiceManager.LJIIJ(IKtvService.class);
            if (!z) {
                z2 = true;
            } else {
                z2 = false;
            }
            iKtvService.disconnect(i, false, z2, false, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(int r18, androidx.fragment.app.FragmentManager r19, android.content.Context r20, kotlin.jvm.functions.Function0<kotlin.Unit> r21) {
        /*
            Method dump skipped, instructions count: 771
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.voicechat.util.VoiceInteractSceneUtil.LJIIIIZZ(int, androidx.fragment.app.FragmentManager, android.content.Context, kotlin.jvm.functions.Function0):void");
    }

    public static void LJII(final int i, final int i2, int i3, final int i4, Context context, Function0 function0) {
        TalkRoomLogUtils.LJFF = "link_icon";
        C292960BTn.LIZ(context, new Function0<Unit>() { // from class: com.bytedance.android.live.liveinteract.voicechat.util.VoiceInteractSceneUtil$sceneSwitchWithConfirmDialog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                C292570BSa.LIZ().nh(i, i2, i4, "");
                return Unit.INSTANCE;
            }
        }, new C292970BTo(i, i2, i3, i4, ""), new C292900BTh(i, i2, i4, function0));
    }
}
