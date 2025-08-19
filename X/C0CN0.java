package X;

import Y.ACListenerS40S0100000_2;
import Y.AObjectS146S0100000_6;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.core.gl.layer.AnimationLayers;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.chatroom.interact.LiveInRoomVideoChangeEvent;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.utils.EPointF;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter;
import com.bytedance.android.live.livepkaudience.seat.PkSeatAnimationView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.DynamicEmojiView;
import com.bytedance.android.livesdk.config.LIVE_PK_GUEST_MESSAGE_LATE_FIX;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CN0, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CN0 extends C316770CNc implements InterfaceC317040COd, C0COO, InterfaceC1891990zE2, Observer<KVData> {
    public static final /* synthetic */ int G = 0;
    public final C0CN6 A;
    public final InterfaceC316780CNd B;
    public final C0CMU C;
    public final AObjectS146S0100000_6 D;
    public final AObjectS146S0100000_6 E;
    public final AObjectS146S0100000_6 F;
    public final FrameLayout a;
    public final LifecycleOwner b;
    public final View c;
    public final C316640CMp d;
    public final FragmentActivity e;
    public final FrameLayout f;
    public List<C0CN2> g;
    public final List<C0CN2> h;
    public final LinkPkUserInfoCenter i;
    public View.OnClickListener j;
    public String k;
    public final C0CN4 l;

    /* renamed from: m, reason: collision with root package name */
    public final Room f1445m;
    public boolean n;
    public boolean o;
    public DataCenter p;
    public C0CNQ q;
    public LiveCore r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f1446t;
    public int u;
    public InterfaceC21048517Ii v;
    public String w;
    public String x;
    public int y;
    public int z;

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ boolean D6(int i) {
        return true;
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ boolean E1(EPointF ePointF, EPointF ePointF2, EPointF ePointF3) {
        C316880CNn.LIZIZ(ePointF, ePointF2, ePointF3);
        return false;
    }

    @Override // X.InterfaceC1891990zE2
    public final AnimationLayers Eg() {
        return null;
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ ArrayList K5(int i) {
        return null;
    }

    @Override // X.C0COO
    public final void LIZIZ() {
    }

    @Override // X.C316770CNc, X.C0AZ8
    public final void LIZLLL(String userId, long j, String str) {
        Intrinsics.checkNotNullParameter(userId, "userId");
    }

    @Override // X.C316770CNc, X.C0AZ8
    public final void LJIIJJI(String userId, String str, boolean z) {
        Intrinsics.checkNotNullParameter(userId, "userId");
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ boolean M2(int i) {
        return true;
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ void Oc(int i, String str, String str2) {
        C316880CNn.LIZJ(str, str2);
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ boolean Qb(int i) {
        return true;
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ boolean j5(EPointF ePointF, EPointF ePointF2, EPointF ePointF3) {
        C316880CNn.LIZ(ePointF, ePointF2, ePointF3);
        return true;
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ boolean md() {
        return false;
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ ArrayList z9(int i, float f) {
        return null;
    }

    @Override // X.InterfaceC1891990zE2
    public final FrameLayout I4() {
        View view = this.c;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        return (FrameLayout) view;
    }

    public final void LJII() {
        this.f1446t = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkService().Bc().LIZ;
        this.s = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkService().Bc().LIZJ;
        this.u = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkService().Bc().LIZIZ;
    }

    public final void LJFF() {
        int iIntValue;
        FrameLayout.LayoutParams layoutParams;
        String strLIZJ;
        int i;
        C20951116ry c20951116ryLJJIFFI;
        C20951216rz c20951216rzLJ;
        Pair<Integer, Integer> pair;
        Integer num;
        int size = ((ArrayList) this.g).size();
        if (this.o) {
            C1621630sBy.LIZJ(52.0f);
            C1621630sBy.LIZJ(12.0f);
            LJII();
            DataCenter dataCenter = this.p;
            if (dataCenter != null && (num = (Integer) dataCenter.get("data_pk_ui_change", (String) 0)) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            for (int i2 = 0; i2 < size; i2++) {
                C0CN2 c0cn2 = (C0CN2) ((ArrayList) this.g).get(i2);
                ViewGroup.LayoutParams layoutParams2 = c0cn2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
                layoutParams3.gravity = 48;
                layoutParams3.topMargin = (this.f1446t + this.s) - (this.u / 2);
                C0CNR presenter = c0cn2.getPresenter();
                if (presenter == null || (strLIZJ = presenter.LIZJ()) == null) {
                    strLIZJ = "";
                }
                LinkPkUserInfoCenter linkPkUserInfoCenter = this.i;
                if (linkPkUserInfoCenter != null) {
                    Intrinsics.checkNotNull(linkPkUserInfoCenter, "null cannot be cast to non-null type com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter");
                    LinkPlayerInfo linkPlayerInfoLJIILL = linkPkUserInfoCenter.LJIILL("0", strLIZJ);
                    LinkPkUserInfoCenter linkPkUserInfoCenter2 = this.i;
                    Intrinsics.checkNotNull(linkPkUserInfoCenter2, "null cannot be cast to non-null type com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter");
                    boolean zLJIL = linkPkUserInfoCenter2.LJIL(strLIZJ);
                    LinkPkUserInfoCenter linkPkUserInfoCenter3 = this.i;
                    Intrinsics.checkNotNull(linkPkUserInfoCenter3, "null cannot be cast to non-null type com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter");
                    String strLJIJ = linkPkUserInfoCenter3.LJIJ(strLIZJ);
                    LinkPkUserInfoCenter linkPkUserInfoCenter4 = this.i;
                    Intrinsics.checkNotNull(linkPkUserInfoCenter4, "null cannot be cast to non-null type com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter");
                    int iLIZLLL = linkPkUserInfoCenter4.LIZLLL(strLJIJ);
                    i = zLJIL ? iLIZLLL + 1 : iLIZLLL - 1;
                    if (linkPlayerInfoLJIILL != null) {
                        boolean mIsBackGround = c0cn2.getMIsBackGround();
                        boolean z = linkPlayerInfoLJIILL.isBackground;
                        if (mIsBackGround != z) {
                            c0cn2.LLLILZLLLI(!z);
                            c0cn2.setMIsBackGround(linkPlayerInfoLJIILL.isBackground);
                        }
                    }
                    c0cn2.setIsSelfRoomWindow(!zLJIL);
                } else {
                    i = 0;
                }
                layoutParams3.leftMargin = ((this.u / 2) * i) + Math.max(0, iIntValue);
                if (this.q != null) {
                    C0CNQ.LIZLLL(i);
                }
                int i3 = this.u / 2;
                layoutParams3.width = i3;
                layoutParams3.height = i3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0cn2, layoutParams3);
                InterfaceC21048517Ii interfaceC21048517Ii = this.v;
                if (interfaceC21048517Ii != null && (c20951116ryLJJIFFI = interfaceC21048517Ii.LJJIFFI()) != null && (c20951216rzLJ = c20951116ryLJJIFFI.LJ(strLIZJ)) != null && (pair = c20951216rzLJ.LIZ.LJII) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(pair.getFirst().intValue());
                    sb.append(" x ");
                    sb.append(pair.getSecond().intValue());
                    c0cn2.setDebugText(StringBuilderCache.release(sb));
                }
            }
            int size2 = ((ArrayList) this.h).size();
            for (int i4 = 0; i4 < size2; i4++) {
                View view = (View) ((ArrayList) this.h).get(i4);
                ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams4) != null) {
                    layoutParams.topMargin = (this.f1446t + this.s) - (this.u / 2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                }
            }
        }
        DataCenter dataCenter2 = this.p;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("cmd_interact_player_view_change", new LiveInRoomVideoChangeEvent(false, 0));
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            kVData.getData();
        }
    }

    @Override // X.InterfaceC1891990zE2
    public final int p7(int i) {
        return C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070ded);
    }

    @Override // X.InterfaceC1891990zE2
    public final EPointF Ud(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        int iFe = Fe(userId);
        if (iFe < 0) {
            return null;
        }
        return LJIIL(iFe);
    }

    @Override // X.InterfaceC1891990zE2
    public final int Fe(String uid) {
        String ownerUserIdString;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Room room = this.f1445m;
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        if (Intrinsics.areEqual(uid, ownerUserIdString)) {
            return 0;
        }
        this.k = uid;
        LinkPkUserInfoCenter linkPkUserInfoCenter = this.i;
        if (linkPkUserInfoCenter == null) {
            return 0;
        }
        return linkPkUserInfoCenter.LIZLLL(uid);
    }

    public final EPointF LJIIL(int i) {
        LJII();
        int i2 = this.f1446t + ((this.s - (this.u / 2)) / 2);
        if (i == 0) {
            return LJIIIZ(new Point(C1621630sBy.LJJI() / 4, i2), null);
        }
        return LJIIIZ(null, LJI(this.k, ""));
    }

    public final void LJIILLIIL(boolean z) {
        for (C0CN2 c0cn2 : this.g) {
            if (c0cn2.getPresenter() != null) {
                LinkPkUserInfoCenter linkPkUserInfoCenter = this.i;
                if ((linkPkUserInfoCenter instanceof LinkPkUserInfoCenter) && linkPkUserInfoCenter != null && linkPkUserInfoCenter.LJIL(c0cn2.getPresenter().LIZJ())) {
                    c0cn2.LJ(z);
                }
            }
        }
    }

    @Override // X.InterfaceC1891990zE2
    public final boolean ua(String uid) {
        PkSeatAnimationView pkSeatAnimationView;
        DynamicEmojiView dynamicEmojiView;
        Intrinsics.checkNotNullParameter(uid, "uid");
        C0CN6 c0cn6 = this.A;
        if (c0cn6 == null || (pkSeatAnimationView = (PkSeatAnimationView) ((LinkedHashMap) c0cn6.LIZ).get(uid)) == null || (dynamicEmojiView = pkSeatAnimationView.c) == null) {
            return false;
        }
        return !(dynamicEmojiView.b.LIZ instanceof C0Q18);
    }

    @Override // X.InterfaceC1891990zE2
    public final void yf(String uid) {
        PkSeatAnimationView pkSeatAnimationView;
        DynamicEmojiView dynamicEmojiView;
        DynamicEmojiCoreInfo dynamicEmojiCoreInfoLIZ;
        Intrinsics.checkNotNullParameter(uid, "uid");
        C0CN6 c0cn6 = this.A;
        if (c0cn6 != null && (pkSeatAnimationView = (PkSeatAnimationView) ((LinkedHashMap) c0cn6.LIZ).get(uid)) != null && (dynamicEmojiView = pkSeatAnimationView.c) != null && (dynamicEmojiCoreInfoLIZ = dynamicEmojiView.b.LIZ()) != null) {
            dynamicEmojiView.b.LIZIZ(new C667720Q0x(dynamicEmojiCoreInfoLIZ));
        }
    }

    @Override // X.C316770CNc, X.C0AZ8
    public final void LJIIJ(List<? extends LinkPlayerInfo> list) {
        boolean zBooleanValue;
        Boolean bool;
        Boolean bool2;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        int i;
        int i2;
        boolean zLJIILIIL;
        C20933116p4 c20933116p4LJLJLJ;
        boolean zLJIILIIL2;
        C20933116p4 c20933116p4LJLJLJ2;
        C20951116ry c20951116ryLJJIFFI;
        C316640CMp c316640CMp;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk1;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk12;
        boolean z;
        Boolean bool3;
        Boolean bool4;
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (LinkPlayerInfo linkPlayerInfo : list) {
            Iterator it = ((ArrayList) this.g).iterator();
            while (true) {
                if (it.hasNext()) {
                    C0CN2 c0cn2 = (C0CN2) it.next();
                    if (c0cn2.getPresenter() != null && TextUtils.equals(linkPlayerInfo.getInteractId(), c0cn2.getPresenter().LIZJ())) {
                        c0cn2.getPresenter().LJI(linkPlayerInfo);
                        arrayList.add(c0cn2);
                        ((ArrayList) this.g).remove(c0cn2);
                        break;
                    }
                }
            }
        }
        arrayList.addAll(this.g);
        this.g = arrayList;
        LJFF();
        boolean zBooleanValue4 = false;
        if (LIVE_PK_GUEST_MESSAGE_LATE_FIX.INSTANCE.getValue().booleanValue()) {
            DataCenter dataCenter = this.p;
            if (dataCenter != null && (bool4 = (Boolean) dataCenter.get("cmd_what_audience_join_self_link", (String) Boolean.FALSE)) != null) {
                zBooleanValue2 = bool4.booleanValue();
            } else {
                zBooleanValue2 = false;
            }
            DataCenter dataCenter2 = this.p;
            if (dataCenter2 != null && (bool3 = (Boolean) dataCenter2.get("cmd_what_audience_join_guest_link", (String) Boolean.FALSE)) != null) {
                zBooleanValue3 = bool3.booleanValue();
            } else {
                zBooleanValue3 = false;
            }
            C0CPA.LIZ.getClass();
            C0CPA c0cpaLIZ = C0CPB.LIZ();
            InterfaceC21048517Ii interfaceC21048517Ii = this.v;
            if (interfaceC21048517Ii != null && (c20951116ryLJJIFFI = interfaceC21048517Ii.LJJIFFI()) != null) {
                i = 0;
                i2 = 0;
                for (String str : ((HashMap) c20951116ryLJJIFFI.LIZJ()).keySet()) {
                    LinkPkUserInfoCenter linkPkUserInfoCenter = this.i;
                    if (linkPkUserInfoCenter != null && linkPkUserInfoCenter.LJIL(str)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i2++;
                        if (i2 != 1) {
                            str = "";
                        }
                        this.x = str;
                    } else {
                        LinkPkUserInfoCenter linkPkUserInfoCenter2 = this.i;
                        if (linkPkUserInfoCenter2 != null && linkPkUserInfoCenter2.LJJII(str)) {
                            i++;
                            if (i != 1) {
                                str = "";
                            }
                            this.w = str;
                        }
                    }
                }
                if (i > 0 && (c316640CMp = this.d) != null && (interfaceC1162204ZtZk1 = c316640CMp.Zk1()) != null && interfaceC1162204ZtZk1.getValue().longValue() == 0) {
                    C316640CMp c316640CMp2 = this.d;
                    if (c316640CMp2 != null && (interfaceC1162204ZtZk12 = c316640CMp2.Zk1()) != null) {
                        interfaceC1162204ZtZk12.setValue(Long.valueOf(System.currentTimeMillis()));
                    }
                    this.C.LJI(this.E);
                    this.C.LIZLLL(this.F);
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i > 0) {
                if (!zBooleanValue2) {
                    DataCenter dataCenter3 = this.p;
                    if (dataCenter3 != null) {
                        if (c0cpaLIZ != null && (c20933116p4LJLJLJ2 = c0cpaLIZ.LJLJLJ()) != null) {
                            zLJIILIIL2 = c20933116p4LJLJLJ2.LJIILIIL();
                        } else {
                            zLJIILIIL2 = false;
                        }
                        dataCenter3.lambda$put$1("cmd_what_is_single_view_mode", Boolean.valueOf(zLJIILIIL2));
                    }
                    DataCenter dataCenter4 = this.p;
                    if (dataCenter4 != null) {
                        dataCenter4.lambda$put$1("cmd_what_audience_join_self_link", Boolean.TRUE);
                    }
                    ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                    if (iLinkServiceExternal != null) {
                        iLinkServiceExternal.onAudienceJoinSelfLink(true);
                    }
                }
            } else if (i == 0 && zBooleanValue2) {
                DataCenter dataCenter5 = this.p;
                if (dataCenter5 != null) {
                    if (c0cpaLIZ != null && (c20933116p4LJLJLJ = c0cpaLIZ.LJLJLJ()) != null) {
                        zLJIILIIL = c20933116p4LJLJLJ.LJIILIIL();
                    } else {
                        zLJIILIIL = false;
                    }
                    dataCenter5.lambda$put$1("cmd_what_is_single_view_mode", Boolean.valueOf(zLJIILIIL));
                }
                DataCenter dataCenter6 = this.p;
                if (dataCenter6 != null) {
                    dataCenter6.lambda$put$1("cmd_what_audience_join_self_link", Boolean.FALSE);
                }
                ILinkServiceExternal iLinkServiceExternal2 = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                if (iLinkServiceExternal2 != null) {
                    iLinkServiceExternal2.onAudienceJoinSelfLink(false);
                }
            }
            if (i2 > 0) {
                if (!zBooleanValue3) {
                    DataCenter dataCenter7 = this.p;
                    if (dataCenter7 != null) {
                        dataCenter7.lambda$put$1("cmd_what_audience_join_guest_link", Boolean.TRUE);
                    }
                    ILinkServiceExternal iLinkServiceExternal3 = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                    if (iLinkServiceExternal3 != null) {
                        iLinkServiceExternal3.onAudienceJoinGuestLink(true);
                    }
                }
            } else if (i2 == 0 && zBooleanValue3) {
                DataCenter dataCenter8 = this.p;
                if (dataCenter8 != null) {
                    dataCenter8.lambda$put$1("cmd_what_audience_join_guest_link", Boolean.FALSE);
                }
                ILinkServiceExternal iLinkServiceExternal4 = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                if (iLinkServiceExternal4 != null) {
                    iLinkServiceExternal4.onAudienceJoinGuestLink(false);
                }
            }
            LJIILIIL(i, i2, zBooleanValue2, zBooleanValue3);
        }
        ILinkServiceExternal iLinkServiceExternal5 = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal5 != null && iLinkServiceExternal5.isSpatialAudioEnable(4)) {
            LinkPkUserInfoCenter linkPkUserInfoCenter3 = this.i;
            List<LinkPlayerInfo> listLJIIIIZZ = null;
            if ((linkPkUserInfoCenter3 instanceof LinkPkUserInfoCenter) && linkPkUserInfoCenter3 != null) {
                listLJIIIIZZ = linkPkUserInfoCenter3.LJIIIIZZ();
            }
            DataCenter dataCenter9 = this.p;
            if (dataCenter9 != null && (bool2 = (Boolean) dataCenter9.get("cmd_what_audience_join_self_link", (String) Boolean.FALSE)) != null) {
                zBooleanValue = bool2.booleanValue();
            } else {
                zBooleanValue = false;
            }
            DataCenter dataCenter10 = this.p;
            if (dataCenter10 != null && (bool = (Boolean) dataCenter10.get("cmd_what_audience_join_guest_link", (String) Boolean.FALSE)) != null) {
                zBooleanValue4 = bool.booleanValue();
            }
            if (zBooleanValue || zBooleanValue4) {
                ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal().Cc(true, Boolean.FALSE, listLJIIIIZZ, "LinkPkInteractAnchorWindowManagerV2");
            }
        }
    }

    @Override // X.InterfaceC1891990zE2
    public final EPointF Oe(int i, int i2) {
        return LJIIL(i2);
    }

    @Override // X.InterfaceC1891990zE2
    public final EPointF k8(int i, int i2) {
        return LJIIL(i);
    }

    @Override // X.InterfaceC1891990zE2
    public final int m9(int i, int i2) {
        return C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070dec);
    }

    @Override // X.InterfaceC1891990zE2
    public final boolean x7(String fromUserId, String toUSerId) {
        String ownerUserIdString;
        Intrinsics.checkNotNullParameter(fromUserId, "fromUserId");
        Intrinsics.checkNotNullParameter(toUSerId, "toUSerId");
        Room room = this.f1445m;
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        if (!Intrinsics.areEqual(fromUserId, ownerUserIdString)) {
            return false;
        }
        return true;
    }

    public final EPointF LJIIIZ(Point point, C0CN2 c0cn2) {
        Rect rect = new Rect();
        if (c0cn2 != null) {
            c0cn2.getGlobalVisibleRect(rect);
        }
        EPointF ePointF = new EPointF();
        ((PointF) ePointF).x = rect.centerX();
        float fCenterY = rect.centerY();
        ((PointF) ePointF).y = fCenterY;
        if (point != null) {
            ((PointF) ePointF).x += point.x;
            ((PointF) ePointF).y = fCenterY + point.y;
        }
        return ePointF;
    }

    public final void LJIILL(boolean z, boolean z2) {
        if (((ArrayList) this.h).size() <= 1) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.f, (View) ((ArrayList) this.h).get(!z ? 1 : 0));
        if (this.q != null && z2) {
            if (z) {
                C0CNQ.LIZLLL(0);
                if (this.q != null) {
                    C0CNQ.LIZLLL(1);
                    return;
                }
                return;
            }
            C0CNQ.LIZLLL(2);
            if (this.q == null) {
                return;
            }
            C0CNQ.LIZLLL(3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    @Override // X.C316770CNc, X.C0AZ8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.util.List r6, com.bytedance.android.live.liveinteract.plantform.model.WaitingListUser r7) {
        /*
            r5 = this;
            boolean r0 = com.bytedance.common.utility.Lists.isEmpty(r6)
            java.lang.String r4 = ""
            java.lang.String r3 = "data_interact_number_dot_show"
            if (r0 == 0) goto L12
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.p
            if (r0 == 0) goto L11
            r0.lambda$put$1(r3, r4)
        L11:
            return
        L12:
            X.0CMk r0 = X.InterfaceC316670CMs.r2
            r0.getClass()
            X.0CMs r0 = X.C316590CMk.LIZ()
            if (r0 == 0) goto L43
            com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter r0 = r0.getLinkUserCenter()
            if (r0 == 0) goto L43
            java.util.List r0 = r0.LJIILLIIL()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r2 = r0.size()
        L2d:
            java.lang.String r1 = java.lang.String.valueOf(r2)
            r0 = 99
            if (r2 <= r0) goto L40
            java.lang.String r1 = "99+"
        L37:
            r4 = r1
        L38:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.p
            if (r0 == 0) goto L11
            r0.lambda$put$1(r3, r4)
            return
        L40:
            if (r2 > 0) goto L37
            goto L38
        L43:
            r2 = 0
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CN0.LIZJ(java.util.List, com.bytedance.android.live.liveinteract.plantform.model.WaitingListUser):void");
    }

    public final C0CN2 LJI(String str, String str2) {
        for (C0CN2 c0cn2 : this.g) {
            if (KtExtFunsKt.isValidUserId(str) && c0cn2.getPresenter() != null && Intrinsics.areEqual(c0cn2.getPresenter().LJFF(), str)) {
                return c0cn2;
            }
            if (!TextUtils.isEmpty(str2) && c0cn2.getPresenter() != null && TextUtils.equals(c0cn2.getPresenter().LIZJ(), str2)) {
                return c0cn2;
            }
        }
        return null;
    }

    public final void LJ(int i, boolean z) {
        int iIntValue;
        Bitmap bitmap;
        Integer num;
        if (((ArrayList) this.h).size() <= 1) {
            return;
        }
        C0CN2 c0cn2 = (C0CN2) ((ArrayList) this.h).get(!z ? 1 : 0);
        this.f.addView(c0cn2);
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0cn2, new ACListenerS40S0100000_2(this, 4595));
        }
        LJII();
        c0cn2.LIZLLL(false, z);
        ViewGroup.LayoutParams layoutParams = c0cn2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        DataCenter dataCenter = this.p;
        if (dataCenter != null && (num = (Integer) dataCenter.get("data_pk_ui_change", (String) 0)) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        layoutParams2.gravity = 48;
        int i2 = this.f1446t + this.s;
        int i3 = this.u / 2;
        layoutParams2.topMargin = i2 - i3;
        layoutParams2.leftMargin = (i3 * i) + Math.max(0, iIntValue);
        int i4 = this.u / 2;
        layoutParams2.width = i4;
        layoutParams2.height = i4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0cn2, layoutParams2);
        if (this.r != null && this.q == null) {
            this.q = new C0CNQ();
        }
        C0CNQ c0cnq = this.q;
        if (c0cnq != null) {
            Bitmap bitmap2 = c0cnq.LIZJ.get(C0CNQ.LIZ(i));
            if (bitmap2 != null) {
                C0CNQ.LIZIZ(i, bitmap2);
                return;
            }
            if (i < 2) {
                bitmap = c0cnq.LIZIZ;
            } else {
                bitmap = c0cnq.LIZ;
            }
            C0CO8 c0co8 = c0cnq.LJ;
            int i5 = c0co8.LIZ;
            int i6 = c0co8.LIZIZ;
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, i5 - (i5 % 16), i6 - (i6 % 16), false);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
            c0cnq.LIZJ.put(C0CNQ.LIZ(i), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
            C0CNQ.LIZIZ(i, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b1 A[PHI: r2 r3
      0x00b1: PHI (r2v8 int) = (r2v9 int), (r2v11 int) binds: [B:49:0x00af, B:43:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x00b1: PHI (r3v5 int) = (r3v6 int), (r3v8 int) binds: [B:49:0x00af, B:43:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00fc  */
    @Override // X.C316770CNc, X.C0AZ8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(java.lang.String r15, java.lang.String r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 627
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CN0.LJIIIIZZ(java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0291  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(android.view.View r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 786
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CN0.LJIILJJIL(android.view.View, java.lang.String):void");
    }

    public final void LJIILIIL(int i, int i2, boolean z, boolean z2) {
        int iLJIJI;
        int i3;
        int iLJIJI2 = -2;
        int i4 = 2;
        if (i != 0 ? i == 2 : z) {
            LJIILL(true, true);
            this.y = -2;
        }
        if (i2 != 0 ? i2 == 2 : z2) {
            LJIILL(false, true);
            this.z = -2;
        }
        if (i == 1) {
            LinkPkUserInfoCenter linkPkUserInfoCenter = this.i;
            if ((linkPkUserInfoCenter instanceof LinkPkUserInfoCenter) && linkPkUserInfoCenter != null) {
                iLJIJI = linkPkUserInfoCenter.LJIJI(this.w);
            } else {
                iLJIJI = -2;
            }
            if (this.y != iLJIJI) {
                LJIILL(true, false);
                this.y = iLJIJI;
                if (iLJIJI != 1) {
                    if (iLJIJI != 2) {
                        i3 = -1;
                    } else {
                        i3 = 0;
                    }
                } else {
                    i3 = 1;
                }
                LJ(i3, true);
            }
        }
        if (i2 == 1) {
            LinkPkUserInfoCenter linkPkUserInfoCenter2 = this.i;
            if ((linkPkUserInfoCenter2 instanceof LinkPkUserInfoCenter) && linkPkUserInfoCenter2 != null) {
                iLJIJI2 = linkPkUserInfoCenter2.LJIJI(this.x);
            }
            if (this.z != iLJIJI2) {
                this.z = iLJIJI2;
                LJIILL(false, false);
                if (iLJIJI2 != 1) {
                    if (iLJIJI2 != 2) {
                        i4 = -1;
                    }
                } else {
                    i4 = 3;
                }
                LJ(i4, false);
            }
        }
    }

    @Override // X.InterfaceC1891990zE2
    public final EPointF j3(int i, int i2, EPointF startPoint, EPointF endPoint) {
        Intrinsics.checkNotNullParameter(startPoint, "startPoint");
        Intrinsics.checkNotNullParameter(endPoint, "endPoint");
        if (i == 0) {
            EPointF ePointF = new EPointF();
            ((PointF) ePointF).x = ((PointF) endPoint).x - C1621630sBy.LIZIZ(30.0f);
            ((PointF) ePointF).y = ((PointF) endPoint).y - C1621630sBy.LIZIZ(30.0f);
            return ePointF;
        }
        if (i2 == 0) {
            EPointF ePointF2 = new EPointF();
            ((PointF) ePointF2).x = ((PointF) endPoint).x - C1621630sBy.LIZIZ(30.0f);
            ((PointF) ePointF2).y = ((PointF) endPoint).y - C1621630sBy.LIZIZ(30.0f);
            return ePointF2;
        }
        EPointF ePointF3 = new EPointF();
        float f = 2;
        ((PointF) ePointF3).x = (((PointF) endPoint).x + ((PointF) startPoint).x) / f;
        ((PointF) ePointF3).y = (((PointF) endPoint).y + ((PointF) startPoint).y) / f;
        return ePointF3;
    }

    public C0CN0(Room room, FrameLayout container, LinkPkUserInfoCenter linkPkUserInfoCenter, FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, View interactEmojiLayout, C316640CMp linkPkInteractDataContext) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(interactEmojiLayout, "interactEmojiLayout");
        Intrinsics.checkNotNullParameter(linkPkInteractDataContext, "linkPkInteractDataContext");
        this.a = container;
        this.b = lifecycleOwner;
        this.c = interactEmojiLayout;
        this.d = linkPkInteractDataContext;
        this.e = fragmentActivity;
        this.f = container;
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = linkPkUserInfoCenter;
        this.k = "0";
        this.f1445m = room;
        this.w = "";
        this.x = "";
        this.y = -2;
        this.z = -2;
        this.B = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolder();
        this.C = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal();
        this.D = new AObjectS146S0100000_6(this, 143);
        this.E = new AObjectS146S0100000_6(this, 144);
        this.F = new AObjectS146S0100000_6(this, 145);
        if ((linkPkUserInfoCenter instanceof LinkPkUserInfoCenter) && linkPkUserInfoCenter != null) {
            linkPkUserInfoCenter.LIZ(this);
        }
        this.l = new C0CN4(room, linkPkUserInfoCenter, this);
        C1621630sBy.LIZJ(4.0f);
        this.A = new C0CN6();
    }
}
