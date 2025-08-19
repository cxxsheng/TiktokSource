package X;

import Y.ACListenerS19S0200000_6;
import Y.ACListenerS43S0100000_6;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.widget.LinkNoScrollViewPager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0BRm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C292430BRm extends C0BSW {
    public static final /* synthetic */ int p = 0;
    public View f;
    public ViewGroup g;
    public LinkNoScrollViewPager h;
    public C292440BRn j;
    public C292580BSb k;

    /* renamed from: m, reason: collision with root package name */
    public DataCenter f1392m;
    public C1627510sLS n;
    public String l = "";
    public int o = -1;

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/linkpanel/fragment/LinkGuestInviteFragment";
    }

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LinkGuestInviteFragment";
    }

    @Override // X.C0BW2
    public final String getTitle() {
        return "";
    }

    @Override // X.C0BW2
    public final float vV() {
        return 432.0f;
    }

    @Override // X.C0BW2
    public final ViewGroup zV() {
        return EV();
    }

    public final ViewGroup EV() {
        ViewGroup viewGroup = this.g;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("topBarView");
        return null;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() throws Resources.NotFoundException {
        super.onDestroy();
        C0BZ7 c0bz7LIZ = C671040QDr.LIZ();
        if (c0bz7LIZ != null && c0bz7LIZ.LJI()) {
            LinkNoScrollViewPager linkNoScrollViewPager = this.h;
            if (linkNoScrollViewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                linkNoScrollViewPager = null;
            }
            linkNoScrollViewPager.setAdapter(null);
            this.k = null;
            this.c = null;
            this.j = null;
        }
    }

    public final int CV(int i) {
        int iLIZJ = LinkPanelUtilKt.LIZJ();
        int curUILayout = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurUILayout();
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if ((((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService() != null && C668690Q4q.LJIIIIZZ(curUILayout)) || (iLIZJ != 8 && (iLIZJ != 5 || LinkMicPlayMode.isEqualOnVoice(currentRoom) || !LinkPanelUtilKt.LJJIIZI(curUILayout)))) {
            return i;
        }
        return i + 1;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0BRn] */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int i;
        boolean z;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        List<Integer> list;
        boolean z2;
        boolean z3;
        IRoom value2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39a4, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zyd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LinkNoScrollViewPager linkNoScrollViewPager = (LinkNoScrollViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(linkNoScrollViewPager, "<set-?>");
        this.h = linkNoScrollViewPager;
        C0BUS c0bus = this.c;
        DataCenter dataCenter = this.f1392m;
        int i2 = this.o;
        String str = this.l;
        C292580BSb c292580BSb = new C292580BSb();
        c292580BSb.h = dataCenter;
        c292580BSb.c = c0bus;
        c292580BSb.k = i2;
        c292580BSb.l = str;
        this.k = c292580BSb;
        final FragmentManager childFragmentManager = getChildFragmentManager();
        this.j = new FragmentPagerAdapter(childFragmentManager) { // from class: X.0BRn
            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return 1;
            }

            @Override // androidx.fragment.app.FragmentPagerAdapter
            public final Fragment getItem(int i3) {
                C292580BSb c292580BSb2 = this.a.k;
                Intrinsics.checkNotNull(c292580BSb2);
                return c292580BSb2;
            }
        };
        LinkNoScrollViewPager linkNoScrollViewPager2 = this.h;
        if (linkNoScrollViewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            linkNoScrollViewPager2 = null;
        }
        linkNoScrollViewPager2.setAdapter(this.j);
        LinkNoScrollViewPager linkNoScrollViewPager3 = this.h;
        if (linkNoScrollViewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            linkNoScrollViewPager3 = null;
        }
        linkNoScrollViewPager3.setCurrentItem(0);
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value2 = room.getValue()) != null) {
            LinkMicPlayMode.isEqualOnVoice(value2);
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = CV(this.o);
        if (LinkPanelUtilKt.LJJIIJZLJL() && LinkPanelUtilKt.LIZJ() != 12) {
            i = intRef.element;
        } else {
            i = intRef.element + 1;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d398e, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewInflate;
        Intrinsics.checkNotNullParameter(viewGroup2, "<set-?>");
        this.g = viewGroup2;
        if (LinkPanelUtilKt.LJIIJJI()) {
            if (C0C07.LJLLILLLL.LIZ().booleanValue() && C0Q6W.LJZI()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (LinkPanelUtilKt.LIZLLL() == 29) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (this.o != -1 && !z2 && !z3) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id._3h9_res_0x7f0abfa2).setVisibility(0);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id._3h9_res_0x7f0abfa2)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119ce2, String.valueOf(i)));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id._3h9_res_0x7f0abfa2), new ACListenerS19S0200000_6(intRef, this, 23));
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id._3h9_res_0x7f0abfa2).setVisibility(8);
            }
        } else {
            InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJII(this.n).LLIIZ();
            if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && (list = c0c5mLJJIII.LIZIZ) != null && list.contains(4)) {
                z = true;
            } else {
                z = false;
            }
            if (this.o != -1 && !z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id._3h9_res_0x7f0abfa2).setVisibility(0);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id._3h9_res_0x7f0abfa2)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119ce2, String.valueOf(i)));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id._3h9_res_0x7f0abfa2), new ACListenerS43S0100000_6(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id._3h9_res_0x7f0abfa2).setVisibility(8);
            }
        }
        View view = this.f;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }
}
