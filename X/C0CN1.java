package X;

import Y.ACListenerS40S0100000_2;
import Y.AObjectS146S0100000_6;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.gl.layer.AnimationLayers;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.utils.EPointF;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter;
import com.bytedance.android.live.livepkaudience.base.PkGuestLinkManager;
import com.bytedance.android.live.livepkaudience.rtc.GuestRtcManager;
import com.bytedance.android.live.livepkaudience.seat.PkSeatAnimationView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.DynamicEmojiView;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.link.PkLinkABUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;

/* renamed from: X.0CN1, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CN1 extends C316770CNc implements C0COJ, InterfaceC317040COd, C0COO, InterfaceC1891990zE2, Observer<KVData> {
    public static final /* synthetic */ int T = 0;
    public SeiAppData A;
    public DataCenter B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public GuestRtcManager H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f1447J;
    public int K;
    public int L;
    public final C0CN6 M;
    public final C0CMU N;

    /* renamed from: O, reason: collision with root package name */
    public final InterfaceC316780CNd f1448O;
    public final ViewOnLayoutChangeListenerC316940CNt P;
    public final AObjectS146S0100000_6 Q;
    public final AObjectS146S0100000_6 R;
    public final AObjectS146S0100000_6 S;
    public final FrameLayout a;
    public final LinkPkUserInfoCenter b;
    public final LifecycleOwner c;
    public final View d;
    public final C0COS e;
    public final PkGuestLinkManager f;
    public final C316640CMp g;
    public final FragmentActivity h;
    public final FrameLayout i;
    public List<C0CN2> j;
    public final List<C0CN2> k;
    public final List<View> l;

    /* renamed from: m, reason: collision with root package name */
    public final List<ILayerControl.ILayer> f1449m;
    public C0CN2 n;
    public final LinkPkUserInfoCenter o;
    public Room p;
    public boolean q;
    public View.OnClickListener r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public final Map<String, ILayerControl.ILayer> f1450t;
    public C0CN4 u;
    public final C21042817Gd v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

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
    public final boolean x7(String fromUserId, String toUSerId) {
        Intrinsics.checkNotNullParameter(fromUserId, "fromUserId");
        Intrinsics.checkNotNullParameter(toUSerId, "toUSerId");
        return true;
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ ArrayList z9(int i, float f) {
        return null;
    }

    @Override // X.InterfaceC1891990zE2
    public final FrameLayout I4() {
        View view = this.d;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        return (FrameLayout) view;
    }

    public final void LJJIIZI() {
        FrameLayout frameLayout;
        SurfaceView surfaceViewLLLLLL = this.e.LLLLLL();
        if (surfaceViewLLLLLL == null) {
            return;
        }
        FrameLayout frameLayout2 = this.i;
        if ((frameLayout2 != null && frameLayout2.indexOfChild(surfaceViewLLLLLL) == -1) || (frameLayout = this.i) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, surfaceViewLLLLLL);
    }

    public final String LJIIZILJ() {
        User userV2;
        String strLJJJJZ = this.f1448O.LJJJJZ();
        if (!C280530AsK.LIZIZ(strLJJJJZ)) {
            C0CMU pkService = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkService();
            String idStr = null;
            if (pkService != null) {
                userV2 = pkService.V2();
            } else {
                userV2 = null;
            }
            UserIdCompat.Companion companion = UserIdCompat.Companion;
            if (userV2 != null) {
                idStr = userV2.getIdStr();
            }
            return companion.validUidOrVal(idStr, "0");
        }
        return strLJJJJZ;
    }

    public final void LJJIIZ() {
        if (!C267220ASn.LIZIZ()) {
            return;
        }
        SurfaceView surfaceViewLLLLLL = this.e.LLLLLL();
        if (surfaceViewLLLLLL != null) {
            surfaceViewLLLLLL.setVisibility(8);
        }
        FrameLayout frameLayout = this.i;
        if (frameLayout != null && frameLayout.indexOfChild(surfaceViewLLLLLL) == -1) {
            frameLayout.addView(surfaceViewLLLLLL, 0);
        }
    }

    public final void LJIILIIL() {
        ViewGroup viewGroup;
        Iterator<C0CN2> it = this.j.iterator();
        while (it.hasNext()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.i, it.next());
        }
        Iterator it2 = ((ArrayList) this.l).iterator();
        while (it2.hasNext()) {
            View view = (View) it2.next();
            ViewParent parent = this.i.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
        }
        ((ArrayList) this.l).clear();
        ((ArrayList) this.f1449m).clear();
        this.j.clear();
        ((LinkedHashMap) this.f1450t).clear();
    }

    public final int LJJ() {
        boolean zIsNavBarVisible;
        int iLIZIZ;
        int height = this.i.getHeight();
        if (height <= 0) {
            int navBarHeight = ScreenUtils.getNavBarHeight();
            FragmentActivity fragmentActivity = this.h;
            int iLIZ = 0;
            if (fragmentActivity != null) {
                zIsNavBarVisible = ScreenUtils.isNavBarVisible(fragmentActivity);
            } else {
                zIsNavBarVisible = false;
            }
            if (new SettingKey<Boolean>() { // from class: X.080H
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                if (C1503405np.LIZIZ && C1503405np.LIZJ() && this.a.getContext() != null) {
                    iLIZIZ = ScreenUtils.LIZIZ(this.a.getContext());
                } else {
                    iLIZIZ = ScreenUtils.LIZIZ(this.a.getContext()) - C1503405np.LIZ(this.a.getContext());
                }
                if (zIsNavBarVisible) {
                    return iLIZIZ - navBarHeight;
                }
                return iLIZIZ;
            }
            int screenHeight = ScreenUtils.getScreenHeight();
            if (C1503405np.LIZIZ && C1503405np.LIZJ() && this.a.getContext() != null) {
                iLIZ = C1503405np.LIZ(this.a.getContext());
            }
            return screenHeight - iLIZ;
        }
        return height;
    }

    public final void LJIJ() throws JSONException {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        Integer numValueOf;
        Integer numValueOf2;
        C1479660oUz c1479660oUzBc = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkService().Bc();
        this.E = c1479660oUzBc.LIZ;
        this.C = c1479660oUzBc.LIZJ;
        this.F = c1479660oUzBc.LIZIZ;
        if (C1503405np.LIZIZ && C1503405np.LIZJ && C1503405np.LIZJ() && !LiveInitSettingKeys.get_LIVE_PLAYER_LAYOUT_V1_ENABLE()) {
            this.E -= C1503405np.LIZ(this.a.getContext());
        }
        if (!this.z && C267220ASn.LIZIZ()) {
            SurfaceView surfaceViewLLLLLL = this.e.LLLLLL();
            Integer numValueOf3 = null;
            if (surfaceViewLLLLLL != null) {
                layoutParams = surfaceViewLLLLLL.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            } else {
                layoutParams2 = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WindowManagerV2 getPkVideoParams videoWidth = ");
            sb.append(this.F);
            sb.append(", videoHeight = ");
            sb.append(this.C);
            sb.append(", videoTop = ");
            sb.append(this.E);
            sb.append(", params.width = ");
            if (layoutParams2 != null) {
                numValueOf = Integer.valueOf(layoutParams2.width);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", params.height = ");
            if (layoutParams2 != null) {
                numValueOf2 = Integer.valueOf(layoutParams2.height);
            } else {
                numValueOf2 = null;
            }
            sb.append(numValueOf2);
            sb.append(", topMargin = ");
            if (layoutParams2 != null) {
                numValueOf3 = Integer.valueOf(layoutParams2.topMargin);
            }
            sb.append(numValueOf3);
            String strRelease = StringBuilderCache.release(sb);
            ALogger.w("LinkPkInteractAudienceWindowManagerV2", strRelease);
            C316620CMn.LJJIJIIJIL("LinkPkInteractAudienceWindowManagerV2_getPkVideoParams", strRelease);
        }
    }

    public final void LJIIL() throws JSONException {
        int iIntValue;
        boolean zLJIL;
        FrameLayout.LayoutParams layoutParams;
        int i;
        int i2;
        String strLIZJ;
        int i3;
        Integer num;
        int size = ((ArrayList) this.j).size();
        if (this.x) {
            LJIJ();
            DataCenter dataCenter = this.B;
            if (dataCenter != null && (num = (Integer) dataCenter.get("data_pk_ui_change", (String) 0)) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            int i4 = 0;
            int i5 = 0;
            while (true) {
                zLJIL = true;
                String strLJIJ = null;
                if (i4 >= size) {
                    break;
                }
                C0CN2 c0cn2 = (C0CN2) ((ArrayList) this.j).get(i4);
                ViewGroup.LayoutParams layoutParams2 = c0cn2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
                layoutParams3.gravity = 48;
                int i6 = this.E + this.C;
                if (this.z) {
                    i2 = this.D;
                } else {
                    i2 = this.F / 2;
                }
                layoutParams3.topMargin = i6 - i2;
                C0CNR presenter = c0cn2.getPresenter();
                if (presenter == null || (strLIZJ = presenter.LIZJ()) == null) {
                    strLIZJ = "";
                }
                LinkPkUserInfoCenter linkPkUserInfoCenter = this.o;
                if (linkPkUserInfoCenter != null) {
                    String str = "0";
                    LinkPlayerInfo linkPlayerInfoLJIILL = linkPkUserInfoCenter.LJIILL("0", strLIZJ);
                    LinkPkUserInfoCenter linkPkUserInfoCenter2 = this.o;
                    if (linkPkUserInfoCenter2 != null) {
                        zLJIL = linkPkUserInfoCenter2.LJIL(strLIZJ);
                    }
                    LinkPkUserInfoCenter linkPkUserInfoCenter3 = this.o;
                    if (linkPkUserInfoCenter3 != null) {
                        strLJIJ = linkPkUserInfoCenter3.LJIJ(strLIZJ);
                    }
                    LinkPkUserInfoCenter linkPkUserInfoCenter4 = this.o;
                    Intrinsics.checkNotNull(linkPkUserInfoCenter4, "null cannot be cast to non-null type com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter");
                    if (strLJIJ != null) {
                        str = strLJIJ;
                    }
                    int iLIZLLL = linkPkUserInfoCenter4.LIZLLL(str);
                    if (zLJIL) {
                        i3 = iLIZLLL + 1;
                        i5++;
                    } else {
                        i3 = iLIZLLL - 1;
                    }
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
                    i3 = 0;
                }
                layoutParams3.leftMargin = ((this.F / 2) * i3) + Math.max(0, iIntValue);
                int i7 = this.F / 2;
                layoutParams3.width = i7;
                if (this.z) {
                    i7 = this.D;
                }
                layoutParams3.height = i7;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0cn2, layoutParams3);
                i4++;
            }
            if (!this.z) {
                if (C267220ASn.LIZIZ()) {
                    if (i5 != 0) {
                        zLJIL = false;
                    }
                    LJI("adjustGuestWindow", zLJIL);
                } else {
                    if (i5 != 0) {
                        zLJIL = false;
                    }
                    LJII(zLJIL);
                }
            }
            int size2 = ((ArrayList) this.k).size();
            for (int i8 = 0; i8 < size2; i8++) {
                View view = (View) ((ArrayList) this.k).get(i8);
                ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams4) != null) {
                    int i9 = this.E + this.C;
                    if (this.z) {
                        i = this.D;
                    } else {
                        i = this.F / 2;
                    }
                    layoutParams.topMargin = i9 - i;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                }
            }
        }
    }

    @Override // X.InterfaceC1891990zE2
    public final int p7(int i) {
        return C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070ded);
    }

    @Override // X.C0COJ
    public final boolean LIZ(int i) {
        if (this.z && i == 2) {
            return true;
        }
        return false;
    }

    public final void LJJII(C0CN2 c0cn2) throws JSONException {
        if (Intrinsics.areEqual(c0cn2, this.n)) {
            this.n = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.i, c0cn2);
        TypeIntrinsics.asMutableCollection(this.j).remove(c0cn2);
        LJIIL();
    }

    @Override // X.InterfaceC1891990zE2
    public final EPointF Ud(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        int iFe = Fe(userId);
        if (iFe < 0) {
            return null;
        }
        return LJIJJ(iFe);
    }

    @Override // X.InterfaceC1891990zE2
    public final int Fe(String uid) {
        String ownerUserIdString;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Room room = this.p;
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        if (Intrinsics.areEqual(uid, ownerUserIdString)) {
            return 0;
        }
        this.s = uid;
        LinkPkUserInfoCenter linkPkUserInfoCenter = this.o;
        if (linkPkUserInfoCenter == null) {
            return 0;
        }
        return linkPkUserInfoCenter.LIZLLL(uid);
    }

    public final C0CN2 LJIILJJIL(String str) {
        C0CNR c0cnrLJ;
        boolean zLJIL;
        if (!C280530AsK.LIZIZ("0") && TextUtils.isEmpty(str)) {
            return null;
        }
        C0CN4 c0cn4 = this.u;
        if (c0cn4 != null) {
            c0cnrLJ = c0cn4.LJ(str);
        } else {
            c0cnrLJ = null;
        }
        FragmentActivity fragmentActivity = this.h;
        if (fragmentActivity == null) {
            return null;
        }
        C0CN2 c0cn2 = new C0CN2(fragmentActivity, c0cnrLJ, this, this.B, this.M);
        LinkPkUserInfoCenter linkPkUserInfoCenter = this.o;
        if ((linkPkUserInfoCenter instanceof LinkPkUserInfoCenter) && linkPkUserInfoCenter != null) {
            zLJIL = linkPkUserInfoCenter.LJIL(str);
        } else {
            zLJIL = false;
        }
        c0cn2.setIsSelfRoomWindow(!zLJIL);
        return c0cn2;
    }

    public final EPointF LJIJJ(int i) throws JSONException {
        int i2;
        LJIJ();
        int i3 = this.E;
        int i4 = this.C;
        if (this.z) {
            i2 = this.D;
        } else {
            i2 = this.F / 2;
        }
        int i5 = i3 + ((i4 - i2) / 2);
        if (i == 0) {
            return LJIJI(new Point(C1621630sBy.LJJI() / 4, i5), null);
        }
        return LJIJI(null, LJIILLIIL(this.s, ""));
    }

    public final void LJJIII(DataCenter dataCenter) {
        boolean zBooleanValue;
        Boolean bool;
        this.B = dataCenter;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.x = zBooleanValue;
        DataCenter dataCenter2 = this.B;
        if (dataCenter2 != null) {
            dataCenter2.observe("data_intimate_chat_support_send_gift_to_linker", this.Q);
        }
        DataCenter dataCenter3 = this.B;
        if (dataCenter3 != null) {
            dataCenter3.observe("data_big_party_support_send_gift_to_linker", this.Q);
        }
        this.y = !OrientationUtils.LJIIL();
    }

    public final void LJJIIJZLJL(boolean z) {
        if (z == this.z) {
            return;
        }
        if (z) {
            LJJIIZI();
        }
        this.z = z;
        LJIILIIL();
        Iterator it = ((ArrayList) this.k).iterator();
        while (it.hasNext()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.i, (View) it.next());
        }
        this.K = -2;
        this.L = -2;
    }

    @Override // X.InterfaceC1891990zE2
    public final boolean ua(String uid) {
        PkSeatAnimationView pkSeatAnimationView;
        DynamicEmojiView dynamicEmojiView;
        Intrinsics.checkNotNullParameter(uid, "uid");
        C0CN6 c0cn6 = this.M;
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
        C0CN6 c0cn6 = this.M;
        if (c0cn6 != null && (pkSeatAnimationView = (PkSeatAnimationView) ((LinkedHashMap) c0cn6.LIZ).get(uid)) != null && (dynamicEmojiView = pkSeatAnimationView.c) != null && (dynamicEmojiCoreInfoLIZ = dynamicEmojiView.b.LIZ()) != null) {
            dynamicEmojiView.b.LIZIZ(new C667720Q0x(dynamicEmojiCoreInfoLIZ));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(X.C0CN2 r4) {
        /*
            r3 = this;
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r3.B
            if (r0 == 0) goto L2e
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            int r1 = r0.getLinkMode()
            r0 = 2
            boolean r0 = X.C270180Abd.LIZ(r1, r0)
            if (r0 == 0) goto L3b
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r3.B
            if (r2 == 0) goto L52
            java.lang.String r1 = "data_intimate_chat_support_send_gift_to_linker"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r2.get(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
        L25:
            if (r0 == 0) goto L52
            boolean r0 = r0.booleanValue()
        L2b:
            r4.setIsOpenSendGift(r0)
        L2e:
            android.widget.FrameLayout r0 = r3.i
            r0.addView(r4)
            java.util.List<X.0CN2> r0 = r3.j
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r4)
            return
        L3b:
            r0 = 32
            boolean r0 = X.C270180Abd.LIZ(r1, r0)
            if (r0 == 0) goto L54
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r3.B
            if (r2 == 0) goto L52
            java.lang.String r1 = "data_big_party_support_send_gift_to_linker"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r2.get(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            goto L25
        L52:
            r0 = 0
            goto L2b
        L54:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CN1.LJFF(X.0CN2):void");
    }

    public final void LJII(boolean z) throws JSONException {
        boolean zBooleanValue;
        int i;
        int i2;
        Boolean bool;
        DataCenter dataCenter = this.B;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("cmd_what_audience_join_self_link", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (((ArrayList) this.l).size() > 1) {
            LJIJ();
            View view = (View) ((ArrayList) this.l).get(0);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (zBooleanValue) {
                i = this.C - (this.F / 2);
            } else {
                i = this.C;
            }
            layoutParams2.height = i;
            layoutParams2.topMargin = this.E;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
            View view2 = (View) ((ArrayList) this.l).get(1);
            ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
            if (!z) {
                i2 = this.C - (this.F / 2);
            } else {
                i2 = this.C;
            }
            layoutParams4.height = i2;
            layoutParams4.topMargin = this.E;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams4);
        }
    }

    public final void LJJIIJ(boolean z) {
        Room room;
        DataCenter dataCenter = this.B;
        if (dataCenter != null) {
            room = (Room) dataCenter.get("data_room");
        } else {
            room = null;
        }
        this.p = room;
        if (room != null && this.u == null) {
            this.u = new C0CN4(room, this.b, this);
        }
        LinkPkUserInfoCenter linkPkUserInfoCenter = this.o;
        if (linkPkUserInfoCenter != null) {
            linkPkUserInfoCenter.LIZ(this);
        }
        this.z = true;
        this.w = true;
        C0CN4 c0cn4 = this.u;
        if (c0cn4 != null) {
            c0cn4.a.LIZ(c0cn4);
        }
        this.i.addOnLayoutChangeListener(this.P);
        DataCenter dataCenter2 = this.B;
        if (dataCenter2 != null) {
            dataCenter2.observeForever("cmd_what_adjust_guest_window_by_sei", this);
        }
        FragmentActivity fragmentActivity = this.h;
        if (fragmentActivity != null) {
            ((ArrayList) this.k).add(new C0CN2(fragmentActivity, null, this, this.B, null));
            ((ArrayList) this.k).add(new C0CN2(fragmentActivity, null, this, this.B, null));
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        KVData kVData = (KVData) obj;
        if (kVData != null && kVData.getData() != null && TextUtils.equals(kVData.getKey(), "cmd_what_adjust_guest_window_by_sei")) {
            LJIIL();
            Map<String, ILayerControl.ILayer> map = this.f1450t;
            if (map != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                    LJIIIZ((String) entry.getKey(), (ILayerControl.ILayer) entry.getValue(), "bysei");
                    linkedHashMap.put(Unit.INSTANCE, entry.getValue());
                }
            }
        }
    }

    public final void LJIILL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.w = false;
        this.q = false;
        this.i.removeOnLayoutChangeListener(this.P);
        LinkPkUserInfoCenter linkPkUserInfoCenter = this.o;
        if (linkPkUserInfoCenter != null) {
            linkPkUserInfoCenter.LJJIJL(this);
        }
        C0CN4 c0cn4 = this.u;
        if (c0cn4 != null) {
            c0cn4.a.LJJIJL(c0cn4);
        }
        Iterator it = ((ArrayList) this.k).iterator();
        while (it.hasNext()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.i, (View) it.next());
        }
        LJIILIIL();
        if (Intrinsics.areEqual(reason, "default")) {
            DataCenter dataCenter = this.B;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_what_audience_join_self_link", Boolean.FALSE);
            }
            ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
            if (iLinkServiceExternal != null) {
                iLinkServiceExternal.onAudienceJoinSelfLink(false);
            }
            DataCenter dataCenter2 = this.B;
            if (dataCenter2 != null) {
                dataCenter2.lambda$put$1("cmd_what_audience_join_guest_link", Boolean.FALSE);
            }
            ILinkServiceExternal iLinkServiceExternal2 = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
            if (iLinkServiceExternal2 != null) {
                iLinkServiceExternal2.onAudienceJoinGuestLink(false);
            }
        }
        DataCenter dataCenter3 = this.B;
        if (dataCenter3 != null) {
            dataCenter3.removeObserver(this);
        }
        DataCenter dataCenter4 = this.B;
        if (dataCenter4 != null) {
            dataCenter4.removeObserver("data_audio_chat_support_send_gift_to_linker", this.Q);
        }
        C0CN6 c0cn6 = this.M;
        if (c0cn6 != null) {
            ((LinkedHashMap) c0cn6.LIZ).clear();
        }
        LJJIIZI();
        this.N.LJIIIIZZ(this.R);
        this.N.LIZJ(this.S);
        ((ArrayList) this.k).clear();
        ((LinkedHashMap) this.f1450t).clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0134  */
    @Override // X.C316770CNc, X.C0AZ8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(java.util.List<? extends com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo> r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CN1.LJIIJ(java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0186  */
    @Override // X.C0COJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSeiUpdated(com.bytedance.android.livesdkapi.model.SeiAppData r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 969
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CN1.onSeiUpdated(com.bytedance.android.livesdkapi.model.SeiAppData):void");
    }

    @Override // X.InterfaceC1891990zE2
    public final EPointF Oe(int i, int i2) {
        return LJIJJ(i2);
    }

    @Override // X.InterfaceC1891990zE2
    public final EPointF k8(int i, int i2) {
        return LJIJJ(i);
    }

    @Override // X.InterfaceC1891990zE2
    public final int m9(int i, int i2) {
        return C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070dec);
    }

    public final void LJJIFFI(boolean z, boolean z2) {
        if (((ArrayList) this.k).size() <= 1) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.i, (View) ((ArrayList) this.k).get(!z ? 1 : 0));
    }

    public final EPointF LJIJI(Point point, C0CN2 c0cn2) {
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

    public final RectF LJIL(int i, boolean z) {
        int i2;
        int i3;
        int iLJJ = LJJ();
        if (z) {
            int i4 = this.C + this.E;
            if (this.z) {
                i3 = this.D;
            } else {
                i3 = this.F / 2;
            }
            i2 = i4 - i3;
        } else {
            i2 = this.C + this.E;
        }
        float f = i2;
        float f2 = iLJJ;
        return new RectF(i * 0.5f, this.E / f2, (i + 1) * 0.5f, f / f2);
    }

    public final boolean LJJIJIIJI(String key, RectF rect) {
        InterfaceC1641120shP regionService;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(rect, "rect");
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null && (regionService = iLinkServiceExternal.getRegionService()) != null) {
            return regionService.LH(key, rect);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // X.C316770CNc, X.C0AZ8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.util.List r6, com.bytedance.android.live.liveinteract.plantform.model.WaitingListUser r7) {
        /*
            r5 = this;
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            X.0oe3 r0 = r0.user()
            boolean r0 = r0.isTalkRoomAdmin()
            if (r0 == 0) goto L23
            boolean r0 = com.bytedance.common.utility.Lists.isEmpty(r6)
            java.lang.String r4 = ""
            java.lang.String r3 = "data_interact_number_dot_show"
            if (r0 == 0) goto L24
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.B
            if (r0 == 0) goto L23
            r0.lambda$put$1(r3, r4)
        L23:
            return
        L24:
            X.0BZr r0 = X.InterfaceC294550BZq.q2
            r0.getClass()
            X.0BZq r0 = X.C294560BZr.LIZ()
            if (r0 == 0) goto L55
            com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter r0 = r0.getLinkUserCenter()
            if (r0 == 0) goto L55
            java.util.List r0 = r0.LJIILLIIL()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r2 = r0.size()
        L3f:
            java.lang.String r1 = java.lang.String.valueOf(r2)
            r0 = 99
            if (r2 <= r0) goto L52
            java.lang.String r1 = "99+"
        L49:
            r4 = r1
        L4a:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.B
            if (r0 == 0) goto L23
            r0.lambda$put$1(r3, r4)
            return
        L52:
            if (r2 > 0) goto L49
            goto L4a
        L55:
            r2 = 0
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CN1.LIZJ(java.util.List, com.bytedance.android.live.liveinteract.plantform.model.WaitingListUser):void");
    }

    public final C0CN2 LJIILLIIL(String userId, String str) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        for (C0CN2 c0cn2 : this.j) {
            if (C280530AsK.LIZIZ(userId) && c0cn2.getPresenter() != null && Intrinsics.areEqual(c0cn2.getPresenter().LJFF(), userId)) {
                return c0cn2;
            }
            if (!TextUtils.isEmpty(str) && c0cn2.getPresenter() != null && TextUtils.equals(c0cn2.getPresenter().LIZJ(), str)) {
                return c0cn2;
            }
        }
        return null;
    }

    public final void LJ(int i, boolean z) throws JSONException {
        int iIntValue;
        int i2;
        Integer num;
        if (((ArrayList) this.k).size() <= 1) {
            return;
        }
        C0CN2 c0cn2 = (C0CN2) ((ArrayList) this.k).get(!z ? 1 : 0);
        this.i.addView(c0cn2);
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0cn2, new ACListenerS40S0100000_2(this, 4596));
        }
        LJIJ();
        c0cn2.LIZLLL(this.z, z);
        ViewGroup.LayoutParams layoutParams = c0cn2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        DataCenter dataCenter = this.B;
        if (dataCenter != null && (num = (Integer) dataCenter.get("data_pk_ui_change", (String) 0)) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        layoutParams2.gravity = 48;
        int i3 = this.E + this.C;
        if (this.z) {
            i2 = this.D;
        } else {
            i2 = this.F / 2;
        }
        layoutParams2.topMargin = i3 - i2;
        layoutParams2.leftMargin = ((this.F / 2) * i) + Math.max(0, iIntValue);
        int i4 = this.F / 2;
        layoutParams2.width = i4;
        if (this.z) {
            i4 = this.D;
        }
        layoutParams2.height = i4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0cn2, layoutParams2);
    }

    public final void LJI(String str, boolean z) throws JSONException {
        boolean zBooleanValue;
        boolean z2;
        ILinkServiceExternal iLinkServiceExternal;
        InterfaceC1641120shP regionService;
        InterfaceC1641120shP regionService2;
        Boolean bool;
        DataCenter dataCenter = this.B;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("cmd_what_audience_join_self_link", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adjustAnchorLayer src = ");
        sb.append(str);
        sb.append(", selfHasAudienceOnline = ");
        sb.append(zBooleanValue);
        sb.append(", size = ");
        sb.append(((ArrayList) this.f1449m).size());
        sb.append(", isAllLeave = ");
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        ALogger.i("LinkPkInteractAudienceWindowManagerV2", strRelease);
        C316620CMn.LJJIJIIJIL("LinkPkInteractAudienceWindowManagerV2_adjustAnchorLayer", strRelease);
        if (((ArrayList) this.f1449m).size() > 1) {
            ILayerControl.ILayer iLayer = (ILayerControl.ILayer) ((ArrayList) this.f1449m).get(0);
            RectF rectFLJIL = LJIL(0, zBooleanValue);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("adjustAnchorLayer selfAnchorLayer = ");
            sb2.append(iLayer);
            sb2.append(", rect = ");
            sb2.append(rectFLJIL);
            ALogger.i("LinkPkInteractAudienceWindowManagerV2", StringBuilderCache.release(sb2));
            VideoMixer.VideoMixerDescription videoMixerDescription = new VideoMixer.VideoMixerDescription();
            videoMixerDescription.left = rectFLJIL.left;
            videoMixerDescription.top = rectFLJIL.top;
            videoMixerDescription.right = rectFLJIL.right;
            videoMixerDescription.bottom = rectFLJIL.bottom;
            videoMixerDescription.zOrder = 0;
            videoMixerDescription.setVisibility(true);
            videoMixerDescription.setMode(2);
            LJJIJ(iLayer, videoMixerDescription, "");
            ILayerControl.ILayer iLayer2 = (ILayerControl.ILayer) ((ArrayList) this.f1449m).get(1);
            if (!z) {
                z2 = true;
            } else {
                z2 = false;
            }
            RectF rectFLJIL2 = LJIL(1, z2);
            VideoMixer.VideoMixerDescription videoMixerDescription2 = new VideoMixer.VideoMixerDescription();
            videoMixerDescription2.left = rectFLJIL2.left;
            videoMixerDescription2.top = rectFLJIL2.top;
            videoMixerDescription2.right = rectFLJIL2.right;
            videoMixerDescription2.bottom = rectFLJIL2.bottom;
            videoMixerDescription2.zOrder = 0;
            videoMixerDescription2.setVisibility(true);
            videoMixerDescription2.setMode(2);
            LJJIJ(iLayer2, videoMixerDescription2, "");
            ILinkServiceExternal iLinkServiceExternal2 = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
            if (iLinkServiceExternal2 != null && (regionService2 = iLinkServiceExternal2.getRegionService()) != null) {
                regionService2.Gj0();
            }
            String strName = iLayer.name();
            Intrinsics.checkNotNullExpressionValue(strName, "name(...)");
            boolean zLJJIJIIJI = LJJIJIIJI(strName, rectFLJIL);
            String strName2 = iLayer2.name();
            Intrinsics.checkNotNullExpressionValue(strName2, "name(...)");
            boolean zLJJIJIIJI2 = LJJIJIIJI(strName2, rectFLJIL2);
            if ((zLJJIJIIJI || zLJJIJIIJI2) && (iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)) != null && (regionService = iLinkServiceExternal.getRegionService()) != null) {
                regionService.mD();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0131  */
    @Override // X.C316770CNc, X.C0AZ8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(java.lang.String r14, java.lang.String r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CN1.LJIIIIZZ(java.lang.String, java.lang.String):void");
    }

    public final void LJIIIZ(String linkId, ILayerControl.ILayer iLayer, String source) throws JSONException {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(linkId, "linkId");
        Intrinsics.checkNotNullParameter(source, "source");
        LinkPkUserInfoCenter linkPkUserInfoCenter = this.o;
        Intrinsics.checkNotNull(linkPkUserInfoCenter, "null cannot be cast to non-null type com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter");
        boolean zLJIL = linkPkUserInfoCenter.LJIL(linkId);
        LinkPkUserInfoCenter linkPkUserInfoCenter2 = this.o;
        Intrinsics.checkNotNull(linkPkUserInfoCenter2, "null cannot be cast to non-null type com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter");
        String strLJIJ = linkPkUserInfoCenter2.LJIJ(linkId);
        LinkPkUserInfoCenter linkPkUserInfoCenter3 = this.o;
        Intrinsics.checkNotNull(linkPkUserInfoCenter3, "null cannot be cast to non-null type com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter");
        int iLIZLLL = linkPkUserInfoCenter3.LIZLLL(strLJIJ);
        if (zLJIL) {
            i = iLIZLLL + 1;
        } else {
            i = iLIZLLL - 1;
        }
        LJIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adjustGuestLayer source = ");
        sb.append(source);
        sb.append(", linkId = ");
        sb.append(linkId);
        sb.append(", videoHeight = ");
        sb.append(this.C);
        sb.append(", isNotSelfGuest = ");
        sb.append(zLJIL);
        sb.append(", guestPos = ");
        sb.append(iLIZLLL);
        sb.append(", realPos = ");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        ALogger.i("LinkPkInteractAudienceWindowManagerV2", strRelease);
        C316620CMn.LJJIJIIJIL("LinkPkInteractAudienceWindowManagerV2_adjustGuestLayer", strRelease);
        float fLJJ = LJJ();
        float f = (this.C + this.E) / fLJJ;
        if (this.z) {
            i2 = this.D;
        } else {
            i2 = this.F / 2;
        }
        RectF rectF = new RectF(i * 0.25f, f - (i2 / fLJJ), (i + 1) * 0.25f, f);
        VideoMixer.VideoMixerDescription videoMixerDescription = new VideoMixer.VideoMixerDescription();
        videoMixerDescription.left = rectF.left;
        videoMixerDescription.top = rectF.top;
        videoMixerDescription.right = rectF.right;
        videoMixerDescription.bottom = rectF.bottom;
        videoMixerDescription.zOrder = 1;
        videoMixerDescription.setVisibility(true);
        videoMixerDescription.setMode(2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("adjustGuestLayer layerDescription = ");
        sb2.append(videoMixerDescription);
        sb2.append(' ');
        ALogger.i("LinkPkInteractAudienceWindowManagerV2", StringBuilderCache.release(sb2));
        if (iLayer != null) {
            LJJIJ(iLayer, videoMixerDescription, linkId);
        }
    }

    public final void LJJIJ(ILayerControl.ILayer targetLayer, VideoMixer.VideoMixerDescription description, String linkId) throws JSONException {
        Float fValueOf;
        String str;
        GuestRtcManager guestRtcManager;
        int width;
        ILayerControl layerControl;
        ILayerControl.ILayer localOriginLayer;
        ILayerControl layerControl2;
        ILayerControl.ILayer localOriginLayer2;
        Intrinsics.checkNotNullParameter(targetLayer, "targetLayer");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(linkId, "linkId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryUpdateLayerDescription linkId = ");
        sb.append(linkId);
        sb.append(", top = ");
        sb.append(description.top);
        sb.append(", botoom = ");
        sb.append(description.bottom);
        sb.append(", left = ");
        sb.append(description.left);
        sb.append(", surfaceHeight: ");
        sb.append(LJJ());
        sb.append(", ");
        String strRelease = StringBuilderCache.release(sb);
        ALogger.e("LinkPkInteractAudienceWindowManagerV2", strRelease);
        C316620CMn.LJJIJIIJIL("LinkPkInteractAudienceWindowManagerV2_tryUpdateLayerDescription", strRelease);
        VideoMixer.VideoMixerDescription layerDescription = targetLayer.getLayerDescription();
        String str2 = null;
        if (layerDescription != null) {
            fValueOf = Float.valueOf(layerDescription.left);
        } else {
            fValueOf = null;
        }
        int height = 0;
        if (!Intrinsics.areEqual(fValueOf, description.left) || layerDescription.top != description.top || layerDescription.right != description.right || layerDescription.bottom != description.bottom || layerDescription.isVisible() != description.isVisible() || layerDescription.getMode() != description.getMode() || layerDescription.zOrder != description.zOrder) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("real update mIsNormalAudience = ");
            sb2.append(this.z);
            C316620CMn.LJJIJIIJIL("LinkPkInteractAudienceWindowManagerV2_tryUpdateLayerDescription", StringBuilderCache.release(sb2));
            targetLayer.updateDescription(description);
            C0COH.s2.getClass();
            C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
            if (c316640CMpLIZ != null) {
                str = c316640CMpLIZ.c;
            } else {
                str = null;
            }
            if (TextUtils.equals(linkId, str) && (guestRtcManager = this.H) != null) {
                PkGuestLinkManager pkGuestLinkManager = this.f;
                if (pkGuestLinkManager != null) {
                    str2 = pkGuestLinkManager.e;
                }
                if (new SSettingKey<Boolean>() { // from class: X.0CO2
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    if (!C267220ASn.LIZIZ()) {
                        C0CN3 c0cn3 = guestRtcManager.s;
                        if (c0cn3 != null) {
                            C0CN3.LIZJ(c0cn3, str2, "guestAdjustSelfLayer", 0, 0);
                            return;
                        }
                        return;
                    }
                    C0CN3 c0cn32 = guestRtcManager.s;
                    if (c0cn32 == null) {
                        return;
                    }
                    LiveCore liveCore = guestRtcManager.c;
                    if (liveCore != null && (layerControl2 = liveCore.getLayerControl()) != null && (localOriginLayer2 = layerControl2.getLocalOriginLayer()) != null) {
                        width = localOriginLayer2.getWidth();
                    } else {
                        width = 0;
                    }
                    LiveCore liveCore2 = guestRtcManager.c;
                    if (liveCore2 != null && (layerControl = liveCore2.getLayerControl()) != null && (localOriginLayer = layerControl.getLocalOriginLayer()) != null) {
                        height = localOriginLayer.getHeight();
                    }
                    C0CN3.LIZJ(c0cn32, str2, "guestAdjustSelfLayer", width, height);
                }
            }
        }
    }

    public final void LJIJJLI(int i, int i2, boolean z, boolean z2) throws JSONException {
        int iLJIJI;
        int i3;
        int iLJIJI2 = -2;
        int i4 = 2;
        if (i != 0 ? i == 2 : z) {
            LJJIFFI(true, true);
            this.K = -2;
        }
        if (i2 != 0 ? i2 == 2 : z2) {
            LJJIFFI(false, true);
            this.L = -2;
        }
        if (i == 1) {
            LinkPkUserInfoCenter linkPkUserInfoCenter = this.o;
            if ((linkPkUserInfoCenter instanceof LinkPkUserInfoCenter) && linkPkUserInfoCenter != null) {
                iLJIJI = linkPkUserInfoCenter.LJIJI(this.I);
            } else {
                iLJIJI = -2;
            }
            if (this.K != iLJIJI) {
                LJJIFFI(true, false);
                this.K = iLJIJI;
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
            LinkPkUserInfoCenter linkPkUserInfoCenter2 = this.o;
            if ((linkPkUserInfoCenter2 instanceof LinkPkUserInfoCenter) && linkPkUserInfoCenter2 != null) {
                iLJIJI2 = linkPkUserInfoCenter2.LJIJI(this.f1447J);
            }
            if (this.L != iLJIJI2) {
                this.L = iLJIJI2;
                LJJIFFI(false, false);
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

    /* JADX WARN: Removed duplicated region for block: B:104:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJI(X.C0CN1 r17, java.lang.String r18, android.view.View r19, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer r20, int r21) {
        /*
            Method dump skipped, instructions count: 1198
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CN1.LJJI(X.0CN1, java.lang.String, android.view.View, com.ss.avframework.livestreamv2.core.ILayerControl$ILayer, int):void");
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.0CNt] */
    public C0CN1(FrameLayout container, LinkPkUserInfoCenter linkPkUserInfoCenter, FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, View interactEmojiLayout, C0COS callBack, PkGuestLinkManager pkGuestLinkManager, C316640CMp linkPkInteractDataContext) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(interactEmojiLayout, "interactEmojiLayout");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Intrinsics.checkNotNullParameter(linkPkInteractDataContext, "linkPkInteractDataContext");
        this.a = container;
        this.b = linkPkUserInfoCenter;
        this.c = lifecycleOwner;
        this.d = interactEmojiLayout;
        this.e = callBack;
        this.f = pkGuestLinkManager;
        this.g = linkPkInteractDataContext;
        this.h = fragmentActivity;
        this.i = container;
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.f1449m = new ArrayList();
        this.o = linkPkUserInfoCenter;
        this.s = "0";
        this.f1450t = new LinkedHashMap();
        this.z = true;
        this.I = "";
        this.f1447J = "";
        this.K = -2;
        this.L = -2;
        RevPkState revPkState = RevPkState.DISABLE;
        this.N = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal();
        this.f1448O = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolderExternal();
        this.P = new View.OnLayoutChangeListener() { // from class: X.0CNt
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws JSONException {
                C0CN1 c0cn1;
                SeiAppData seiAppData;
                if (i4 != i8 && (seiAppData = (c0cn1 = this.a).A) != null) {
                    c0cn1.onSeiUpdated(seiAppData);
                }
            }
        };
        this.Q = new AObjectS146S0100000_6(this, 146);
        this.R = new AObjectS146S0100000_6(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO);
        this.S = new AObjectS146S0100000_6(this, 148);
        if (linkPkUserInfoCenter != null) {
            linkPkUserInfoCenter.LIZ(this);
        }
        this.v = new C21042817Gd(this);
        C1621630sBy.LIZJ(4.0f);
        this.M = new C0CN6();
        if (new SSettingKey<Boolean>() { // from class: X.0CO3
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && PkLinkABUtils.INSTANCE.guestLinkLimitedByDevice()) {
            container.setVisibility(8);
        }
    }
}
