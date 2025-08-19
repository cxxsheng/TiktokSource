package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.LinkedHashMap;

/* renamed from: X.04sy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1280504sy extends C0BF6<C290020BIf> {
    public final View c;
    public final InterfaceC2283991ELi d;

    public static void j2() {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from_merge", "drawer_hot");
        linkedHashMap.put("enter_method", "live_history_card");
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "";
        }
        linkedHashMap.put("user_id", currentUserIdStr);
        C2359291HGy.LIZLLL().sendLog("livesdk_history_all_show", linkedHashMap, new Object[0]);
    }

    @Override // X.C0BF6
    public final /* bridge */ /* synthetic */ void bind(C290020BIf c290020BIf, int i) {
        j2();
    }

    public C1280504sy(View view, InterfaceC2283991ELi interfaceC2283991ELi) {
        super(view);
        this.c = view;
        this.d = interfaceC2283991ELi;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 682));
        }
    }
}
