package X;

import Y.AObjectS181S0100000_44;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.live_ad.model.LiveAdItem;
import com.ss.android.ugc.aweme.live_ad.model.LiveNativeSiteConfig;
import com.ss.android.ugc.aweme.live_ad.store.LiveAdDataViewModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19GK, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19GK extends C19GY {
    public static final /* synthetic */ int e = 0;
    public boolean c;
    public final AObjectS181S0100000_44 d;

    @Override // X.C19GY, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onExitRoom() {
        this.c = false;
    }

    @Override // X.C19GY, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onWidgetLoadFinished() {
        ILiveService liveService;
        LiveAdDataViewModel liveAdDataViewModelLJIIJ;
        MutableLiveData<LiveAdItem> mutableLiveDataZk1;
        if (!this.c) {
            Intrinsics.checkNotNullParameter(LJIIZILJ(), "<this>");
            if (!r0.getExtra().getBoolean("EXTRA_BOOL_SLIDED_IN_VIEW_PAGER")) {
                IRoomState iRoomStateLJIIZILJ = LJIIZILJ();
                Intrinsics.checkNotNullParameter(iRoomStateLJIIZILJ, "<this>");
                if (iRoomStateLJIIZILJ.getExtra().getBoolean("auto_open_live_ad_landing_page") && (liveAdDataViewModelLJIIJ = LJIIJ()) != null && (mutableLiveDataZk1 = liveAdDataViewModelLJIIJ.Zk1()) != null) {
                    mutableLiveDataZk1.observe(LJIILJJIL().bl1().getValue(), this.d);
                }
            }
        }
        try {
            String str = LJIIZILJ().getEnterRoomParams().get("live_ad_business_extra_params");
            if (str == null) {
                str = "";
            }
            String strOptString = new JSONObject(str).optString("live_ad_national_task_schema");
            Intrinsics.checkNotNullParameter(LJIIZILJ(), "<this>");
            if ((!r0.getExtra().getBoolean("EXTRA_BOOL_SLIDED_IN_VIEW_PAGER")) && !TextUtils.isEmpty(strOptString) && (liveService = TTLiveService.getLiveService()) != null) {
                liveService.handleSchema(LJIIIZ(), Uri.parse(strOptString));
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.liv9.r.con2.bu.lan23", "trautopnat2tapan", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19GK(C21554619Gz provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.d = new AObjectS181S0100000_44(this, 208);
    }

    public final C19FT LJIJI(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.a.LIZJ() && LJIILIIL()) {
            Context contextLJIIIZ = LJIIIZ();
            if (contextLJIIIZ == null) {
                return null;
            }
            FragmentManager supportFragmentManager = ((FragmentActivity) contextLJIIIZ).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            return new C19FT(contextLJIIIZ, params, supportFragmentManager);
        }
        AdALogHelper.LIZIZ("LandingPageController", "room context error");
        return null;
    }

    @Override // X.InterfaceC21554519Gy
    public final void LJI(InterfaceC1427060n89 message) throws JSONException {
        Intrinsics.checkNotNullParameter(message, "message");
        long messageType = message.getMessageType();
        String messageContent = message.getMessageContent();
        if (messageContent != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(PushMessageHelper.MESSAGE_TYPE, messageType);
                jSONObject.put(MiPushMessage.KEY_CONTENT, messageContent);
                IRifleContainerViewHandler iRifleContainerViewHandler = C19EY.LIZ;
                if (iRifleContainerViewHandler != null) {
                    iRifleContainerViewHandler.onEvent("liveAdLandingPageMessage", jSONObject);
                }
                Iterator it = ((ArrayList) C19EY.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((C19EZ) it.next()).LIZ(messageType, messageContent);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.liv9.lan5.h.liv432", "senmecon2tjs", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final Bundle LJIJ(LiveAdItem liveAdItem) {
        String lynxScheme;
        boolean zIsPortrait;
        Map<String, String> reportParams;
        String str = null;
        if (liveAdItem == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("room_id", C1233110i5K.LIZ(LJIILLIIL()));
        bundle.putLong("anchor_id", C1233110i5K.LIZ(LJIILL()));
        LiveNativeSiteConfig nativeSiteConfig = liveAdItem.getNativeSiteConfig();
        if (nativeSiteConfig == null || (lynxScheme = nativeSiteConfig.getLynxScheme()) == null) {
            lynxScheme = "";
        }
        bundle.putString("lynx_url", lynxScheme);
        bundle.putString("url", liveAdItem.getWebUrl());
        bundle.putString(MiPushMessage.KEY_TITLE, liveAdItem.getWebTitle());
        if (!LJIILIIL()) {
            zIsPortrait = false;
        } else {
            zIsPortrait = LJIIZILJ().isPortrait();
        }
        bundle.putBoolean("is_portrait", zIsPortrait);
        bundle.putString("enter_from_merge", C21296618Ft.LIZIZ(LJIIZILJ()));
        bundle.putString("action_type", C21296618Ft.LIZ(LJIIZILJ()));
        IRoomState iRoomStateLJIIZILJ = LJIIZILJ();
        if (iRoomStateLJIIZILJ != null && (reportParams = iRoomStateLJIIZILJ.getReportParams()) != null) {
            str = reportParams.get("request_id");
        }
        bundle.putString("request_id", str);
        bundle.putString("is_other_channel", C21296618Ft.LJ(LJIIZILJ()));
        bundle.putString("enter_method", C21296618Ft.LIZJ(LJIIZILJ()));
        C19H1 c19h1LJIILJJIL = LJIILJJIL();
        bundle.putBoolean("is_card_showing", ((Boolean) ((InterfaceC1162304Zu) c19h1LJIILJJIL.f4499m.LIZ(c19h1LJIILJJIL, C19H1.r[11])).getValue()).booleanValue());
        bundle.putString("enter_from", "windmill");
        return bundle;
    }
}
