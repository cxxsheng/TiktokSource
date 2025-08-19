package X;

import Y.AConsumerS3S0100100_6;
import Y.AConsumerS94S0100000_6;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkMultiInviteResponse;
import com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0BZF, reason: invalid class name */
/* loaded from: classes52.dex */
public class C0BZF extends C0BZM implements InterfaceC1250204o5<ILinkInviteResultBridge>, InterfaceC295530BbQ {
    public static final /* synthetic */ int o = 0;
    public RecyclerView f;
    public C849740XEz g;
    public LinearLayout h;
    public LinearLayout j;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1411m;
    public final int k = 1;
    public final C0BZJ n = new C0BZK() { // from class: X.0BZJ
        @Override // X.C0BZK, X.C0C9I
        public final void D7(String str, IBaseUser iBaseUser, ILinkMultiInviteResponse iLinkMultiInviteResponse) {
            super.D7(str, iBaseUser, iLinkMultiInviteResponse);
            C0BZF c0bzf = this.a;
            ((C0BZO) c0bzf.e).LIZLLL(c0bzf.k, "InteractAudienceInviteResult");
        }
    };

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/interact/audience/fragment/InteractAudienceInviteFragment";
    }

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InteractAudienceInviteFragment";
    }

    @Override // X.C0BW2
    public final String getTitle() {
        return "";
    }

    @Override // X.InterfaceC295530BbQ
    public final void kF(int i, ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
    }

    @Override // X.C0BW2
    public final float vV() {
        return 432.0f;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ((C0BZO) this.e).LIZLLL(this.k, "InteractAudienceInviteResume");
    }

    @Override // X.C0BZM
    public final void CV() {
        this.f.setVisibility(8);
        this.j.setVisibility(8);
        this.h.setVisibility(0);
    }

    public final void logShow() throws JSONException {
        int itemCount;
        if (!this.f1411m) {
            ((InterfaceC918970Zue) Observable.timer(1000L, TimeUnit.MILLISECONDS).as(uV())).LIZ(new AConsumerS94S0100000_6(this, 74));
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C849740XEz c849740XEz = this.g;
        if (c849740XEz == null) {
            itemCount = 0;
        } else {
            itemCount = c849740XEz.getItemCount();
        }
        jSONObject.put("audience", String.valueOf(itemCount));
        C295190Bas.LJIIIIZZ("invite", jSONObject, this.l);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        if (this.l) {
            InterfaceC295540BbR.S3.getClass();
            if (C297010Bdo.LIZ() != null && C297010Bdo.LIZ().LLLLIIIILLL() != null) {
                C297010Bdo.LIZ().LLLLIIIILLL().LJII(this.n);
            }
        } else {
            C0BZN.R3.getClass();
            if (C294390BZa.LIZ() != null && C294390BZa.LIZ().r1() != null) {
                C294390BZa.LIZ().r1().LJII(this.n);
            }
        }
        this.e.LIZ = null;
    }

    @Override // X.InterfaceC295530BbQ
    public final void sc(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        this.g.notifyDataSetChanged();
    }

    @Override // X.InterfaceC1250204o5
    public final void run(ILinkInviteResultBridge iLinkInviteResultBridge) {
        ((C0BZO) this.e).LIZLLL(this.k, "InteractAudienceInviteResult");
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(z);
            this.f.requestLayout();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        final Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        C849740XEz c849740XEz = new C849740XEz();
        this.g = c849740XEz;
        c849740XEz.LLLLJI(ILinkPlayerInfoBridge.class, new C295780Bbp(this, this.k));
        C0BZO c0bzo = new C0BZO(this, currentRoom) { // from class: X.0BZG
            public final IRoom LIZJ;

            {
                this.LIZJ = currentRoom;
            }

            @Override // X.C0BZO
            public final void LIZLLL(int i, String str) {
                if (this.LIZJ != null) {
                    if (C0Q6W.LJIIL()) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ((InterfaceC1419010mvA) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getInviteList(this.LIZJ.getId(), 1).as(LIZJ())).LIZJ(new AConsumerS3S0100100_6(this, jCurrentTimeMillis, 1), new AConsumerS3S0100100_6(this, jCurrentTimeMillis, 2));
                    } else {
                        ((InterfaceC1419010mvA) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getPageList(this.LIZJ.getId(), KtExtFunsKt.parseLong(this.LIZJ.getOwnerUserIdString()), this.LIZJ.getOwnerUserIdString(), 1, i, 0L, false, "", 0L, "", str).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6(this, 84), new AConsumerS94S0100000_6(this, 85));
                    }
                }
            }
        };
        this.e = c0bzo;
        c0bzo.LIZ = this;
    }

    @Override // X.C0BZM
    public final void EV(List<ILinkPlayerInfoBridge> list) {
        String strValueOf;
        if (!Lists.isEmpty(list)) {
            Iterator<ILinkPlayerInfoBridge> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ILinkPlayerInfoBridge next = it.next();
                String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                if (next.getUser() != null && TextUtils.equals(next.getUser().getIdString(), currentUserIdStr)) {
                    it.remove();
                    break;
                }
            }
        }
        HashMap map = new HashMap();
        map.put("panel_show", "invite");
        if (CollectionUtils.isEmpty(list)) {
            strValueOf = "0";
        } else {
            strValueOf = String.valueOf(list.size());
        }
        map.put("audience_cnt", strValueOf);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_double_show", map, C274780Aj3.class, IRoom.class);
        if (CollectionUtils.isEmpty(list)) {
            this.f.setVisibility(8);
            this.j.setVisibility(0);
            this.h.setVisibility(8);
        } else {
            C849740XEz c849740XEz = this.g;
            c849740XEz.a = list;
            c849740XEz.notifyDataSetChanged();
            this.f.setVisibility(0);
            this.j.setVisibility(8);
            this.h.setVisibility(8);
        }
        this.f1411m = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d399d, viewGroup, false);
        this.f = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.weg);
        this.h = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.error);
        this.j = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hsp);
        this.f.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f.setAdapter(this.g);
        if (this.l) {
            InterfaceC295540BbR.S3.getClass();
            if (C297010Bdo.LIZ() != null && C297010Bdo.LIZ().LLLLIIIILLL() != null) {
                C297010Bdo.LIZ().LLLLIIIILLL().LIZ(this.n);
            }
        } else {
            C0BZN.R3.getClass();
            if (C294390BZa.LIZ() != null && C294390BZa.LIZ().r1() != null) {
                C294390BZa.LIZ().r1().LIZ(this.n);
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
