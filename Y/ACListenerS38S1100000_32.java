package Y;

import X.C0XNL;
import X.C1486800ogV;
import X.C15979067i;
import X.C1614890s16;
import X.C1636420sZp;
import X.C658270Pl8;
import X.C914710Znm;
import X.InterfaceC15980067j;
import X.InterfaceC1614920s19;
import X.InterfaceC1636440sZr;
import X.InterfaceC1642330sjM;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.activity.BannerFullMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class ACListenerS38S1100000_32 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS38S1100000_32 aCListenerS38S1100000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS38S1100000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS38S1100000_32.class.getName());
            LIZ$0(aCListenerS38S1100000_32, view);
        }
    }

    public static void LIZ$0(ACListenerS38S1100000_32 aCListenerS38S1100000_32, View view) {
        Long lValueOf;
        UIUtils.setViewVisibility(((C1614890s16) aCListenerS38S1100000_32.l1).k, 8);
        C1614890s16 c1614890s16 = (C1614890s16) aCListenerS38S1100000_32.l1;
        String str = aCListenerS38S1100000_32.s0;
        if (str != null) {
            c1614890s16.b = false;
            InterfaceC1614920s19 interfaceC1614920s19 = c1614890s16.e;
            if (interfaceC1614920s19 != null) {
                interfaceC1614920s19.loadUrl(str);
            }
            c1614890s16.d = str;
        } else {
            c1614890s16.getClass();
        }
        IRoom iRoom = ((C1614890s16) aCListenerS38S1100000_32.l1).h.LJI;
        String simpleName = null;
        if (iRoom != null) {
            lValueOf = Long.valueOf(iRoom.getId());
        } else {
            lValueOf = null;
        }
        BannerFullMonitor.LIZ("ttlive_activity_banner_manual_reload", 0, String.valueOf(lValueOf), aCListenerS38S1100000_32.s0, null, BannerFullMonitor.BannerType.TOP_RIGHT, "");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS38S1100000_32.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.act.ban.ActivityTopBannerWidget$onHybridReceiveError$1", "com_bytedance_android_livesdk_chatroom_viewmodule_activity_banner_ActivityTopBannerWidget$onHybridReceiveError$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$1(ACListenerS38S1100000_32 aCListenerS38S1100000_32, View view) {
        String nickName;
        String str;
        IRoom room;
        IBaseUser owner;
        String idString;
        IRoom room2;
        IBaseUser owner2;
        IImageModel avatarMedium;
        List<String> urls;
        IRoom room3;
        IBaseUser owner3;
        C914710Znm c914710Znm = (C914710Znm) aCListenerS38S1100000_32.l1;
        String str2 = aCListenerS38S1100000_32.s0;
        c914710Znm.getClass();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        String str3 = "";
        if (interfaceC1642330sjM == null || (room3 = interfaceC1642330sjM.k6()) == null || (owner3 = room3.getOwner()) == null || (nickName = owner3.getNickName()) == null) {
            nickName = "";
        }
        InterfaceC1642330sjM interfaceC1642330sjM2 = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM2 == null || (room2 = interfaceC1642330sjM2.k6()) == null || (owner2 = room2.getOwner()) == null || (avatarMedium = owner2.getAvatarMedium()) == null || (urls = avatarMedium.getUrls()) == null || (str = urls.get(0)) == null) {
            str = "";
        }
        HashMap map = new HashMap();
        InterfaceC1642330sjM interfaceC1642330sjM3 = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM3 != null && (room = interfaceC1642330sjM3.k6()) != null && (owner = room.getOwner()) != null && (idString = owner.getIdString()) != null) {
            str3 = idString;
        }
        map.put("anchor_id", str3);
        map.put("anchor_name", URLEncoder.encode(nickName, "UTF-8"));
        map.put("anchor_avatar_url", str);
        String strLIZIZ = C1636420sZp.LIZIZ(str2, map);
        if (strLIZIZ.length() > 0) {
            InterfaceC1636440sZr interfaceC1636440sZr = (InterfaceC1636440sZr) C658270Pl8.LIZ(InterfaceC1636440sZr.class);
            Context context = c914710Znm.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Uri uri = Uri.parse(strLIZIZ);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            interfaceC1636440sZr.vp(context, uri);
        }
    }

    public ACListenerS38S1100000_32(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
