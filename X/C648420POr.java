package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0POr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648420POr {
    public C1486630ogE LIZ;

    public final void LIZIZ() {
        C1486630ogE c1486630ogE = this.LIZ;
        if (c1486630ogE != null) {
            c1486630ogE.FN();
        }
        C1486630ogE c1486630ogE2 = this.LIZ;
        if (c1486630ogE2 != null) {
            c1486630ogE2.release();
        }
    }

    public final void LIZ(C648310POg params) {
        String str;
        AnnieXLynxView annieXLynxView;
        Intrinsics.checkNotNullParameter(params, "params");
        String value = new SSettingKey<String>() { // from class: X.0POt
        }.getValue();
        Intrinsics.checkNotNull(value);
        String strLIZIZ = C0Q47.LIZIZ(Long.valueOf(KtExtFunsKt.parseLong(params.LIZIZ)), params.LIZLLL, value, params.LJFF);
        C07Y1 c07y1 = new C07Y1("sslocal://webcast_lynxview?hybrid_type=lynx&url=");
        c07y1.LIZIZ("url", strLIZIZ);
        C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
        boolean z = params.LJ;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c07y1LIZLLL.LIZIZ("is_video_chorus", str);
        c07y1LIZLLL.LIZIZ("anchor_id", params.LIZJ);
        c07y1LIZLLL.LIZIZ("room_id", params.LIZIZ);
        if (!params.LIZLLL) {
            str2 = "0";
        }
        c07y1LIZLLL.LIZIZ("is_feed", str2);
        String str3 = params.LJFF;
        if (str3 == null) {
            str3 = "";
        }
        c07y1LIZLLL.LIZIZ("enter_from", str3);
        C1486630ogE c1486630ogELIZ = C1486600ogB.LIZ(params.LIZ, c07y1.LIZJ(), new CommonLifecycle() { // from class: X.0POs
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) {
                ALogger.i("ConcertHybridManager", "loadLynxView success");
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadFail(View view, String str4, String str5) {
                ALogger.e("ConcertHybridManager", "loadLynxView onLoadFail");
            }
        }, System.currentTimeMillis(), null);
        this.LIZ = c1486630ogELIZ;
        c1486630ogELIZ.yp0(null, null);
        C1486630ogE c1486630ogE = this.LIZ;
        if (c1486630ogE != null && (annieXLynxView = c1486630ogE.a) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(annieXLynxView, new FrameLayout.LayoutParams(-1, -1));
            ViewGroup viewGroup = params.LJIIIIZZ;
            if (viewGroup != null) {
                viewGroup.addView(annieXLynxView);
            }
        }
    }

    public final void LIZJ(String str, String str2, String enterFrom, boolean z) {
        String str3;
        String str4;
        String str5;
        IRoom value;
        IRoom value2;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            InterfaceC1162204Zt<IRoom> room = C313670CBe.LJ().getRoom();
            if (room != null && (value2 = room.getValue()) != null) {
                str = value2.getIdStr();
            } else {
                str = null;
            }
        }
        if (str2 == null) {
            InterfaceC1162204Zt<IRoom> room2 = C313670CBe.LJ().getRoom();
            if (room2 != null && (value = room2.getValue()) != null) {
                str2 = value.getOwnerUserIdString();
            } else {
                str2 = null;
            }
        }
        String strLIZJ = C307660Buz.LIZJ();
        String str6 = "";
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        linkedHashMap.put("room_id", str3);
        if (str2 == null) {
            str4 = "";
        } else {
            str4 = str2;
        }
        linkedHashMap.put("anchor_id", str4);
        if (strLIZJ != null) {
            str6 = strLIZJ;
        }
        linkedHashMap.put("user_id", str6);
        if (z) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "0";
        }
        linkedHashMap.put("is_feed", str5);
        linkedHashMap.put("enter_from", enterFrom);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("更新GlobalProps, mHybridCard=");
        sb.append(this.LIZ);
        sb.append(", roomId=");
        sb.append(str);
        sb.append(", anchorId=");
        sb.append(str2);
        sb.append(", userId=");
        sb.append(strLIZJ);
        sb.append(", is_feed=");
        sb.append(z);
        sb.append(", enterFrom=");
        sb.append(enterFrom);
        ALogger.i("ConcertHybridManager", StringBuilderCache.release(sb));
        C1486630ogE c1486630ogE = this.LIZ;
        if (c1486630ogE != null) {
            c1486630ogE.updateGlobalProps(linkedHashMap);
        }
    }
}
