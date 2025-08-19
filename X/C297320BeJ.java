package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.IVideoTalkLayoutConfig;
import com.bytedance.android.livesdk.config.PaidLinkmicStartPanelUrl;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* renamed from: X.0BeJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C297320BeJ {
    public static final boolean LIZ() {
        InterfaceC307920BvP playModeService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getPlayModeService();
        C307460Buf c307460BufLJIIJ = null;
        if (playModeService != null) {
            c307460BufLJIIJ = playModeService.LJIIJ(11, null);
        }
        if (c307460BufLJIIJ == null || c307460BufLJIIJ.LIZJ || c307460BufLJIIJ.LJ.length() <= 0) {
            return false;
        }
        ToastUtil.centerToast(c307460BufLJIIJ.LJ);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZIZ(Context context, String source) {
        Object[] objArr;
        IRoom value;
        Object[] objArr2;
        String string;
        String str;
        int i;
        String string2;
        IVideoTalkLayoutConfig iVideoTalkLayoutConfigJ;
        IRoom value2;
        InterfaceC294910BaQ interfaceC294910BaQLIZIZ;
        ReadOnlyProperty readOnlyProperty = C0Q6W.n0;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        IRoom value3 = null;
        String lynxUrl = ((PaidLinkmicStartPanelUrl) readOnlyProperty.getValue(null, kPropertyArr[297])).getLynxUrl();
        String lynxScheme = ((PaidLinkmicStartPanelUrl) readOnlyProperty.getValue(null, kPropertyArr[297])).getLynxScheme();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Scene.SCENE_SERVICE, String.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()));
        boolean zLJIIJ = C294890BaO.LJIIJ();
        String str2 = ProfileManager.VERSION;
        String str3 = "0";
        if (!zLJIIJ) {
            objArr = "0";
        } else {
            objArr = ProfileManager.VERSION;
        }
        linkedHashMap.put("isOpen", objArr);
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        if (!C294890BaO.LJI(value)) {
            objArr2 = "0";
        } else {
            objArr2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("optran_paid_linkmic", objArr2);
        linkedHashMap.put("showLinkmicMode", "0");
        if (C297730Bey.h != null && (interfaceC294910BaQLIZIZ = C0BZ6.LIZIZ()) != null && interfaceC294910BaQLIZIZ.Cf()) {
            linkedHashMap.put("linkmicMode", "2");
        }
        InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJ().getRoom();
        if (room2 == null || (value2 = room2.getValue()) == null || (string = Long.valueOf(value2.getId()).toString()) == null) {
            string = "";
        }
        linkedHashMap.put("room_id", string);
        if (C309430Bxq.LJIILL()) {
            str = "voice_live";
        } else {
            str = "video_live";
        }
        linkedHashMap.put("live_type", str);
        linkedHashMap.put("function_type", TalkRoomLogUtils.LJFF());
        String strLJIIIIZZ = C297540Bef.LJIIIIZZ(C309430Bxq.LJI());
        if (strLJIIIIZZ != null) {
            linkedHashMap.put("layout_type", strLJIIIIZZ);
        }
        linkedHashMap.put("function_type2", TalkRoomLogUtils.LJIIIIZZ);
        C0CAV c0cavLJ = C309840ByV.LJ();
        if (c0cavLJ == null || (iVideoTalkLayoutConfigJ = c0cavLJ.J()) == null || !iVideoTalkLayoutConfigJ.isDynamic()) {
            str2 = "0";
        }
        linkedHashMap.put("seat_fit_status", str2);
        linkedHashMap.put("source", source);
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && (string2 = numLJI.toString()) != null) {
            str3 = string2;
        }
        linkedHashMap.put("ui_layout", str3);
        UrlBuilder urlBuilder = new UrlBuilder(lynxUrl);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            urlBuilder.addParam((String) entry.getKey(), (String) entry.getValue());
        }
        String strBuild = urlBuilder.build();
        Intrinsics.checkNotNullExpressionValue(strBuild, "build(...)");
        Uri.Builder builderBuildUpon = Uri.parse(lynxScheme).buildUpon();
        if (!C309430Bxq.LJIILL()) {
            boolean z = C0BST.LIZ;
            i = 380;
        } else {
            i = 290;
        }
        InterfaceC1162204Zt<IRoom> room3 = C309360Bxj.LJIIJ().getRoom();
        if (room3 != null) {
            value3 = room3.getValue();
        }
        if (C294890BaO.LJI(value3)) {
            i += 20;
        }
        String string3 = builderBuildUpon.appendQueryParameter("height", String.valueOf(i)).appendQueryParameter("url", strBuild).build().toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, string3);
        if (!C294890BaO.LJIIJ()) {
            C306950Btq c306950Btq = C306940Btp.LIZIZ;
            c306950Btq.getClass();
            Intrinsics.checkNotNullParameter(source, "<set-?>");
            c306950Btq.LIZ = source;
        }
        C306950Btq c306950Btq2 = C306940Btp.LIZIZ;
        C294890BaO.LJIIJ();
        c306950Btq2.getClass();
        boolean zLJIIJ2 = C294890BaO.LJIIJ();
        Intrinsics.checkNotNullParameter(source, "source");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("source", source);
        jSONObject.put("isOpen", zLJIIJ2 ? 1 : 0);
        C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.OpenPaidLinkMicLynxPanel, jSONObject, C294960BaV.LIZ, 0, null, false, null, 120);
    }
}
