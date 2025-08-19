package X;

import Y.ACListenerS112S0300000_43;
import Y.ACListenerS206S0000000_30;
import Y.ACListenerS26S1300000_43;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS115S0100000_28;
import Y.AConsumerS180S0000000_15;
import Y.AObjectS27S1000000_43;
import Y.AObjectS35S1300000_43;
import Y.ARunnableS379S0100000_43;
import Y.ASListenerS31S0100000_43;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.model.extension.IRoomLinkExt;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerView;
import com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerViewOpt;
import com.bytedance.android.live.revlink.impl.pk.ui.PkTopTipView;
import com.bytedance.android.live.ui.PkInviteUserListRefreshLayout;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.link.model.IAnchorApplyData;
import com.bytedance.android.livesdk.link.model.IAnchorLinkmicUserSettings;
import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.IBattleRivalsWithTab;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.IGroupRivals;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleSetting;
import com.bytedance.android.livesdk.link.model.ILinkedUserInfo;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.link.model.ILinkerInfo;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ILinkerReplyContent;
import com.bytedance.android.livesdk.link.model.IPkCommonBanner;
import com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo;
import com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfoConfig;
import com.bytedance.android.livesdk.link.model.IRecommendSearchBar;
import com.bytedance.android.livesdk.link.model.IRivalExtraInfo;
import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import com.bytedance.android.livesdk.link.model.IRoomLinkInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONArray;

/* renamed from: X.176N, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C176N extends C177O implements AnonymousClass1780, AnonymousClass1785 {
    public static final /* synthetic */ int g1 = 0;
    public int B;
    public boolean C;
    public IRivalRankRecommendResponse D;
    public C849740XEz E;
    public InterfaceC20941316qO G;
    public final IRoom H;
    public boolean H0;
    public InterfaceC20961816th I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f4367J;
    public final TransmitHandler K;
    public boolean L;
    public final ArrayList<Integer> L0;
    public C177S M;
    public InterfaceC210194177d N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f4368O;
    public boolean P;
    public CharSequence P0;
    public final boolean Q;
    public IRivalExtraInfo R;
    public final C20903816kL S;
    public final C178W T;
    public final InterfaceC20920216mz U;
    public boolean V;
    public final C20942916qe V0;
    public C210164175z W;

    /* renamed from: X, reason: collision with root package name */
    public FrameLayout f4369X;

    /* renamed from: Y, reason: collision with root package name */
    public FrameLayout f4370Y;
    public C17MI Z;
    public final C175X b1;
    public PkItemExposeRecyclerViewOpt f;
    public TextView g;
    public PkInviteUserListRefreshLayout h;
    public PkTopTipView j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f4371m;
    public View n;
    public String o;
    public TextView p;
    public FrameLayout q;
    public Map<String, String> r;
    public ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4372t;
    public DataCenter u;
    public String v;
    public String w;
    public String x;
    public Boolean y;
    public int z;
    public int A = UserPublishActiveness.INVALID_VALUE;
    public final ArrayList<C210171176g> F = new ArrayList<>();

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/multianchor/dialog/fragment/AnchorLinkUserListFragment";
    }

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AnchorLinkUserListFragment";
    }

    @Override // X.AnonymousClass1754
    public final String getTitle() {
        if (this.z == 3) {
            String string = getString(R.string.__res_0x7f118f23);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = getString(R.string.__res_0x7f118f22);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        PkItemExposeRecyclerViewOpt pkItemExposeRecyclerViewOpt = this.f;
        if ((pkItemExposeRecyclerViewOpt instanceof PkItemExposeRecyclerViewOpt) && pkItemExposeRecyclerViewOpt != null) {
            pkItemExposeRecyclerViewOpt.setNestedScrollingEnabled(false);
            pkItemExposeRecyclerViewOpt.requestLayout();
        }
        this.W.LIZJ();
    }

    @Override // X.AnonymousClass1754
    public final float wV() {
        return C1752906my.LIZLLL(C1621630sBy.LJI(), C1752906my.LIZJ(C1621630sBy.LJI()) * 1.2f) - 48;
    }

    public final boolean JV() {
        Map<String, String> map = this.r;
        if (map == null) {
            return false;
        }
        Intrinsics.checkNotNull(map);
        if (map.get("linkmic_panel") == null) {
            return false;
        }
        Map<String, String> map2 = this.r;
        Intrinsics.checkNotNull(map2);
        if (!Intrinsics.areEqual(map2.get("linkmic_panel"), ProfileManager.VERSION)) {
            return false;
        }
        return true;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.W.LIZJ();
        this.W.LIZIZ();
        this.V = false;
        QmiHandler.removeCallbacksAndMessages2(this.K, null);
        this.e.LIZ = null;
        C17MI c17mi = this.Z;
        if (c17mi != null) {
            Intrinsics.checkNotNull(c17mi);
            c17mi.dispose();
        }
        InterfaceC20920216mz interfaceC20920216mz = this.U;
        if (interfaceC20920216mz != null) {
            interfaceC20920216mz.tG0(7, this.V0);
        }
        InterfaceC20941316qO interfaceC20941316qO = this.G;
        if (interfaceC20941316qO != null) {
            interfaceC20941316qO.LJII(this.b1);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        AnonymousClass1701 anonymousClass1701 = AnonymousClass1701.LIZ;
        if (anonymousClass1701.LIZIZ()) {
            InterfaceC20941316qO interfaceC20941316qO = this.G;
            if (interfaceC20941316qO != null) {
                interfaceC20941316qO.LIZJ(4, "show_link_list_dialog");
            }
            ((C177Q) this.e).LJ(this.z, false);
        }
        PkItemExposeRecyclerViewOpt pkItemExposeRecyclerViewOpt = this.f;
        if (!(pkItemExposeRecyclerViewOpt instanceof PkItemExposeRecyclerViewOpt)) {
            pkItemExposeRecyclerViewOpt = null;
        }
        if (pkItemExposeRecyclerViewOpt != null) {
            pkItemExposeRecyclerViewOpt.setNestedScrollingEnabled(true);
            pkItemExposeRecyclerViewOpt.requestLayout();
        }
        if (this.f4367J) {
            if (!anonymousClass1701.LIZIZ()) {
                this.K.post(new ARunnableS379S0100000_43(this, 6));
            } else {
                IRivalRankRecommendResponse iRivalRankRecommendResponse = this.D;
                if (iRivalRankRecommendResponse != null) {
                    NV(iRivalRankRecommendResponse, false);
                } else {
                    this.f4368O = true;
                }
            }
            this.f4367J = false;
        }
        C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
        if (c20926216nxLJIIJJI != null) {
            c20926216nxLJIIJJI.LIZIZ = "link_banner";
        }
        this.W.LJ();
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.178W] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.16qe] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.175X] */
    public C176N() {
        IRoom room;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.k6();
        } else {
            room = null;
        }
        this.H = room;
        this.f4367J = true;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "AnchorLinkUserListFragment_<init>_mHandler");
        this.K = transmitHandler;
        this.L = true;
        this.P = true;
        this.Q = C170A.LIZ((InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class));
        this.S = C20901916k2.LJIIIZ();
        this.T = new Object() { // from class: X.178W
        };
        this.U = C20901916k2.LIZ();
        this.W = new C210164175z(C20901916k2.LJIIJ(), "multi_invite");
        this.L0 = new ArrayList<>();
        this.V0 = new C20934316pG() { // from class: X.16qe
            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void Z(C20962016tj params, long j, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(params, "params");
                C849740XEz c849740XEz = this.a.E;
                Intrinsics.checkNotNull(c849740XEz);
                c849740XEz.notifyDataSetChanged();
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void xd(int i, ILinkerMessage _linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
                List<IBaseUser> listEmptyList;
                List<IBaseUser> listEmptyList2;
                String toUid;
                InterfaceC20941316qO interfaceC20941316qO;
                InterfaceC20941316qO interfaceC20941316qO2;
                Intrinsics.checkNotNullParameter(_linkerMessage, "_linkerMessage");
                ILinkerMessage iLinkerMessage = (ILinkerMessage) _linkerMessage.castTo(ILinkerMessage.class);
                InterfaceC20941316qO interfaceC20941316qO3 = this.a.G;
                if (interfaceC20941316qO3 == null || (listEmptyList = interfaceC20941316qO3.LLILII()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Iterator<IBaseUser> it = listEmptyList.iterator();
                while (true) {
                    String toUid2 = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    IBaseUser next = it.next();
                    String strLIZ = C1639270seQ.LIZ(next);
                    ILinkerReplyContent reply = iLinkerMessage.getReply();
                    if (reply != null) {
                        toUid2 = reply.getToUid();
                    }
                    if (TextUtils.equals(strLIZ, toUid2) && (interfaceC20941316qO2 = this.a.G) != null) {
                        interfaceC20941316qO2.LJIILLIIL(next);
                    }
                }
                InterfaceC20941316qO interfaceC20941316qO4 = this.a.G;
                if (interfaceC20941316qO4 == null || (listEmptyList2 = interfaceC20941316qO4.LJFF()) == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                for (IBaseUser iBaseUser : listEmptyList2) {
                    String strLIZ2 = C1639270seQ.LIZ(iBaseUser);
                    ILinkerReplyContent reply2 = iLinkerMessage.getReply();
                    if (reply2 != null) {
                        toUid = reply2.getToUid();
                    } else {
                        toUid = null;
                    }
                    if (TextUtils.equals(strLIZ2, toUid) && (interfaceC20941316qO = this.a.G) != null) {
                        interfaceC20941316qO.LJIJI(iBaseUser);
                    }
                }
                C849740XEz c849740XEz = this.a.E;
                Intrinsics.checkNotNull(c849740XEz);
                c849740XEz.notifyDataSetChanged();
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void Ub(C20986916xk params, Throwable th, long j, C20960016tP c20960016tP) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (C20864816e3.LIZ() && C20891516iM.LIZIZ(params.LJIIIIZZ)) {
                    return;
                }
                C849740XEz c849740XEz = this.a.E;
                Intrinsics.checkNotNull(c849740XEz);
                c849740XEz.notifyDataSetChanged();
                if ((th instanceof ApiServerException) && ((ApiException) th).getErrorCode() == 31012) {
                    this.a.c.dismiss();
                }
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void W7(C20987616xr params, Throwable th, long j, C20960016tP c20960016tP) {
                Intrinsics.checkNotNullParameter(params, "params");
                C176N c176n = this.a;
                c176n.V = false;
                C849740XEz c849740XEz = c176n.E;
                if (c849740XEz != null) {
                    c849740XEz.notifyDataSetChanged();
                }
                if ((th instanceof ApiServerException) && ((ApiException) th).getErrorCode() == 31012) {
                    this.a.c.dismiss();
                }
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void S4(C20986916xk params, long j, ILinkInviteResult inviteResult, AbstractC20957716t2 abstractC20957716t2) {
                String strLIZ;
                int i;
                IBaseUser owner;
                String imprId;
                String eventTrackingInfo;
                Map<String, String> mapLIZ;
                IClientAttachedInfo iClientAttachedInfoLIZJ;
                C20925316no c20925316noDl1;
                IRivalExtraInfo iRivalExtraInfo;
                InterfaceC20941316qO interfaceC20941316qO;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(inviteResult, "inviteResult");
                if (C20864816e3.LIZ() && C20891516iM.LIZIZ(params.LJIIIIZZ)) {
                    return;
                }
                super.S4(params, j, inviteResult, abstractC20957716t2);
                IRoom iRoom = params.LJII;
                if (iRoom != null && iRoom.getOwner() != null && (interfaceC20941316qO = this.a.G) != null) {
                    IBaseUser owner2 = iRoom.getOwner();
                    Intrinsics.checkNotNull(owner2);
                    interfaceC20941316qO.LJJ(owner2);
                }
                C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
                if (c20926216nxLJIIJJI != null) {
                    c20926216nxLJIIJJI.LIZLLL = "link_banner";
                }
                InterfaceC20941316qO interfaceC20941316qO2 = this.a.G;
                if (interfaceC20941316qO2 != null) {
                    interfaceC20941316qO2.LIZJ(4, "invite_success_callback");
                }
                C849740XEz c849740XEz = this.a.E;
                Intrinsics.checkNotNull(c849740XEz);
                c849740XEz.notifyDataSetChanged();
                Long lValueOf = null;
                String strLIZ2 = UserListInviteType.LIZ(params.LIZLLL, null);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (iRoom != null) {
                    linkedHashMap.put("invitee_room_id", String.valueOf(iRoom.getRoomId()));
                }
                C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
                if (c20900016jjLJJJJZI == null || (strLIZ = c20900016jjLJJJJZI.LIZ()) == null) {
                    strLIZ = "";
                }
                linkedHashMap.put("anchor_connect_status", strLIZ);
                if (this.a.z == 3) {
                    i = 14;
                } else {
                    i = 7;
                }
                linkedHashMap.put("connection_type", C20922816nP.LIZ(i));
                if (iRoom != null) {
                    owner = iRoom.getOwner();
                } else {
                    owner = null;
                }
                String strLIZ3 = C1639270seQ.LIZ(owner);
                if (strLIZ3 == null) {
                    strLIZ3 = "";
                }
                C20876516fw c20876516fwLJJIIJ = C20901916k2.LJJIIJ();
                if (c20876516fwLJJIIJ != null && (c20925316noDl1 = c20876516fwLJJIIJ.dl1()) != null && (iRivalExtraInfo = this.a.R) != null) {
                    ((Map) c20925316noDl1.LIZIZ.getValue()).put(strLIZ3, iRivalExtraInfo);
                }
                linkedHashMap.put("invitee_id", strLIZ3);
                linkedHashMap.put("invitee_status", "0");
                linkedHashMap.put("invitee_list", strLIZ2);
                if (C20901916k2.LJII() == null || (iClientAttachedInfoLIZJ = C20939916qA.LIZJ(params.LJJI)) == null || (imprId = iClientAttachedInfoLIZJ.getImprId()) == null) {
                    imprId = "";
                }
                InterfaceC20919816mv interfaceC20919816mvLJFF = C20901916k2.LJFF();
                if (interfaceC20919816mvLJFF != null) {
                    interfaceC20919816mvLJFF.setRequestId(imprId);
                }
                linkedHashMap.put("request_id", imprId);
                C20903816kL c20903816kL = this.a.S;
                if (c20903816kL != null) {
                    lValueOf = Long.valueOf(c20903816kL.LIZJ());
                }
                linkedHashMap.put("channel_id", String.valueOf(lValueOf));
                linkedHashMap.put("is_oncemore", "0");
                linkedHashMap.put("source", "link_banner");
                linkedHashMap.put("anchor_connection_type", "invite");
                linkedHashMap.put("from_room_status", "live");
                linkedHashMap.put("connection_sub_type", "");
                linkedHashMap.put("room_status", "live");
                linkedHashMap.put("invitee_connection_status", "live");
                linkedHashMap.put("invite_mode", "connection");
                this.a.GV(linkedHashMap);
                linkedHashMap.put("npk_link_type", "single");
                linkedHashMap.put("invited_cnt", ProfileManager.VERSION);
                linkedHashMap.put("list_num", String.valueOf(params.LJIJJLI + 1));
                linkedHashMap.put("stay_time", String.valueOf(this.a.W.LIZ() / 1000));
                int i2 = params.LIZLLL;
                if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4 && i2 != 9 && i2 != 105 && !this.a.L0.contains(Integer.valueOf(i2))) {
                    return;
                }
                ILinkInviteResult iLinkInviteResult = (ILinkInviteResult) inviteResult.castTo(ILinkInviteResult.class);
                if (iLinkInviteResult != null && (eventTrackingInfo = iLinkInviteResult.getEventTrackingInfo()) != null && (mapLIZ = C0Q6H.LIZ(eventTrackingInfo)) != null) {
                    linkedHashMap.putAll(mapLIZ);
                }
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
                C20936016pX c20936016pX = new C20936016pX();
                C20903916kM.LIZ(c20936016pX);
                c20936016pX.LIZIZ(LogCommon.ROOM);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_invite", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void x3(C20987616xr applyParams, IAnchorApplyData applyResult, long j, AbstractC20957716t2 abstractC20957716t2) {
                String idString;
                String strLIZ;
                int i;
                String eventTrackingInfo;
                Map<String, String> mapLIZ;
                IClientAttachedInfo iClientAttachedInfoLIZJ;
                String imprId;
                C20925316no c20925316noDl1;
                IRivalExtraInfo iRivalExtraInfo;
                Intrinsics.checkNotNullParameter(applyParams, "applyParams");
                Intrinsics.checkNotNullParameter(applyResult, "applyResult");
                super.x3(applyParams, applyResult, j, abstractC20957716t2);
                C176N c176n = this.a;
                c176n.V = false;
                InterfaceC20941316qO interfaceC20941316qO = c176n.G;
                if (interfaceC20941316qO != null) {
                    IBaseUser owner = applyParams.LJII.getOwner();
                    Intrinsics.checkNotNull(owner);
                    interfaceC20941316qO.LJIILJJIL(owner);
                }
                InterfaceC20941316qO interfaceC20941316qO2 = this.a.G;
                if (interfaceC20941316qO2 != null) {
                    interfaceC20941316qO2.LIZJ(4, "apply_success_callback");
                }
                C849740XEz c849740XEz = this.a.E;
                Intrinsics.checkNotNull(c849740XEz);
                c849740XEz.notifyDataSetChanged();
                Long lValueOf = null;
                String strLIZ2 = UserListInviteType.LIZ(applyParams.LIZLLL, null);
                C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
                if (c20926216nxLJIIJJI != null) {
                    c20926216nxLJIIJJI.LIZLLL = "link_banner";
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                IBaseUser owner2 = applyParams.LJII.getOwner();
                String str = "";
                if (owner2 == null || (idString = owner2.getIdString()) == null) {
                    idString = "";
                }
                C20876516fw c20876516fwLJJIIJ = C20901916k2.LJJIIJ();
                if (c20876516fwLJJIIJ != null && (c20925316noDl1 = c20876516fwLJJIIJ.dl1()) != null && (iRivalExtraInfo = this.a.R) != null) {
                    ((Map) c20925316noDl1.LIZIZ.getValue()).put(idString, iRivalExtraInfo);
                }
                C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
                if (c20900016jjLJJJJZI == null || (strLIZ = c20900016jjLJJJJZI.LIZ()) == null) {
                    strLIZ = "";
                }
                linkedHashMap.put("anchor_connect_status", strLIZ);
                linkedHashMap.put("invitee_id", idString);
                linkedHashMap.put("invitee_status", "0");
                linkedHashMap.put("invitee_list", strLIZ2);
                linkedHashMap.put("anchor_connection_type", "apply");
                linkedHashMap.put("source", "link_banner");
                if (this.a.z == 3) {
                    i = 14;
                } else {
                    i = 7;
                }
                linkedHashMap.put("connection_type", C20922816nP.LIZ(i));
                linkedHashMap.put("connection_sub_type", "manual_nlink");
                linkedHashMap.put("invitee_room_id", String.valueOf(applyParams.LIZIZ));
                if (C20901916k2.LJII() != null && (iClientAttachedInfoLIZJ = C20939916qA.LIZJ(applyParams.LJIIIZ)) != null && (imprId = iClientAttachedInfoLIZJ.getImprId()) != null) {
                    str = imprId;
                }
                InterfaceC20919816mv interfaceC20919816mvLJFF = C20901916k2.LJFF();
                if (interfaceC20919816mvLJFF != null) {
                    interfaceC20919816mvLJFF.setRequestId(str);
                }
                linkedHashMap.put("request_id", str);
                C20903816kL c20903816kL = this.a.S;
                if (c20903816kL != null) {
                    lValueOf = Long.valueOf(c20903816kL.LIZJ());
                }
                linkedHashMap.put("channel_id", String.valueOf(lValueOf));
                linkedHashMap.put("is_oncemore", "0");
                linkedHashMap.put("invitee_connection_status", "live");
                linkedHashMap.put("from_room_status", "live");
                linkedHashMap.put("room_status", "live");
                linkedHashMap.put("invite_mode", "connection");
                linkedHashMap.put("list_num", String.valueOf(applyParams.LJIIIIZZ + 1));
                linkedHashMap.put("stay_time", String.valueOf(this.a.W.LIZ() / 1000));
                this.a.GV(linkedHashMap);
                int i2 = applyParams.LIZLLL;
                if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4 && i2 != 9 && i2 != 105 && !this.a.L0.contains(Integer.valueOf(i2))) {
                    return;
                }
                IAnchorApplyData iAnchorApplyData = (IAnchorApplyData) applyResult.castTo(IAnchorApplyData.class);
                if (iAnchorApplyData != null && (eventTrackingInfo = iAnchorApplyData.getEventTrackingInfo()) != null && (mapLIZ = C0Q6H.LIZ(eventTrackingInfo)) != null) {
                    linkedHashMap.putAll(mapLIZ);
                }
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
                C20936016pX c20936016pX = new C20936016pX();
                C20903916kM.LIZ(c20936016pX);
                c20936016pX.LIZIZ(LogCommon.ROOM);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_invite", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        };
        this.b1 = new C20868316ec() { // from class: X.175X
        };
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        InterfaceC20961816th interfaceC20961816thB9;
        InterfaceC20872216fF interfaceC20872216fFLJJII;
        InterfaceC20941316qO linkUserCenter;
        InterfaceC20907116ks interfaceC20907116ksLJIJI;
        super.onCreate(bundle);
        T t2 = this.e;
        if (t2 != 0) {
            t2.LIZ = this;
        }
        if (C20901916k2.LJJII() != null) {
            InterfaceC20941316qO interfaceC20941316qO = null;
            if (C20901916k2.LJIJI() != null && (interfaceC20907116ksLJIJI = C20901916k2.LJIJI()) != null) {
                interfaceC20961816thB9 = interfaceC20907116ksLJIJI.B9();
            } else {
                interfaceC20961816thB9 = null;
            }
            this.I = interfaceC20961816thB9;
            InterfaceC20920216mz interfaceC20920216mz = this.U;
            if (interfaceC20920216mz != null) {
                interfaceC20920216mz.gx0(7, this.V0);
            }
            if (C20901916k2.LJJII() != null && (interfaceC20872216fFLJJII = C20901916k2.LJJII()) != null && (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) != null) {
                interfaceC20941316qO = linkUserCenter;
            }
            this.G = interfaceC20941316qO;
            if (interfaceC20941316qO != null) {
                interfaceC20941316qO.LJIJ(this.b1);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
    
        if (r5 != false) goto L12;
     */
    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setUserVisibleHint(boolean r5) {
        /*
            r4 = this;
            super.setUserVisibleHint(r5)
            com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerViewOpt r0 = r4.f
            if (r0 == 0) goto L15
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.setNestedScrollingEnabled(r5)
            com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerViewOpt r0 = r4.f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.requestLayout()
        L15:
            boolean r0 = r4.f4367J
            if (r0 == 0) goto L4d
            if (r5 == 0) goto L50
            X.1701 r0 = X.AnonymousClass1701.LIZ
            boolean r0 = r0.LIZIZ()
            r3 = 0
            if (r0 != 0) goto L41
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r2 = r4.K
            Y.ARunnableS379S0100000_43 r1 = new Y.ARunnableS379S0100000_43
            r0 = 5
            r1.<init>(r4, r0)
            r2.post(r1)
        L2f:
            r4.f4367J = r3
        L31:
            X.16nx r1 = X.C20901916k2.LJIIJJI()
            if (r1 == 0) goto L3b
            java.lang.String r0 = "link_banner"
            r1.LIZIZ = r0
        L3b:
            X.175z r0 = r4.W
            r0.LJ()
            return
        L41:
            com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse r0 = r4.D
            if (r0 == 0) goto L49
            r4.NV(r0, r3)
            goto L2f
        L49:
            r0 = 1
            r4.f4368O = r0
            goto L2f
        L4d:
            if (r5 == 0) goto L50
            goto L31
        L50:
            X.175z r0 = r4.W
            r0.LIZJ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C176N.setUserVisibleHint(boolean):void");
    }

    @Override // X.C177O
    public final void EV(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!this.mStatusViewValid) {
            return;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C1442730nXQ.LIZ(contextRequireContext, e);
        AnonymousClass1701 anonymousClass1701 = AnonymousClass1701.LIZ;
        anonymousClass1701.getClass();
        if (((Boolean) AnonymousClass1701.LJJIIZ.getValue(anonymousClass1701, AnonymousClass1701.LIZIZ[28])).booleanValue()) {
            IRecommendAutoMatchInfo iRecommendAutoMatchInfo = (IRecommendAutoMatchInfo) ((FlexModel) C21248617yr.LIZLLL(IRecommendAutoMatchInfo.class));
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aaa4);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            iRecommendAutoMatchInfo.set_matchText((IText) GsonProtectorUtils.fromJson(Json.getGson(), strLJJIII, TypesJVMKt.getJavaType(Reflection.typeOf(Text.class))));
            iRecommendAutoMatchInfo.setAccelerateLimit(15L);
            iRecommendAutoMatchInfo.setDefaultWaitLimit(60L);
            iRecommendAutoMatchInfo.setMainTitle("随机PK");
            iRecommendAutoMatchInfo.setSubTitle("为你寻找PK值相近对手");
            iRecommendAutoMatchInfo.setWaitSec(9L);
            IRecommendAutoMatchInfoConfig iRecommendAutoMatchInfoConfig = (IRecommendAutoMatchInfoConfig) ((FlexModel) C21248617yr.LIZLLL(IRecommendAutoMatchInfoConfig.class));
            iRecommendAutoMatchInfoConfig.setInviteLimitSec(10L);
            iRecommendAutoMatchInfoConfig.setPkAutoMatchIndex(1L);
            iRecommendAutoMatchInfo.setConfig(iRecommendAutoMatchInfoConfig);
            PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout = this.h;
            if (pkInviteUserListRefreshLayout != null && pkInviteUserListRefreshLayout.isRefreshing()) {
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "AnchorLinkUserListFragment_onFetchUserListDataFailedV2");
                transmitHandler.postDelayed(new ARunnableS379S0100000_43(this, 8), 1000L);
            }
            FrameLayout frameLayout = this.f4369X;
            Intrinsics.checkNotNull(frameLayout);
            frameLayout.setVisibility(8);
            FrameLayout frameLayout2 = this.f4369X;
            Intrinsics.checkNotNull(frameLayout2);
            frameLayout2.setVisibility(0);
            MV(iRecommendAutoMatchInfo, null);
            View view = this.l;
            Intrinsics.checkNotNull(view);
            view.setVisibility(8);
            PkItemExposeRecyclerViewOpt pkItemExposeRecyclerViewOpt = this.f;
            Intrinsics.checkNotNull(pkItemExposeRecyclerViewOpt);
            pkItemExposeRecyclerViewOpt.setVisibility(8);
            PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout2 = this.h;
            Intrinsics.checkNotNull(pkInviteUserListRefreshLayout2);
            pkInviteUserListRefreshLayout2.setVisibility(0);
        }
    }

    public final void GV(Map<String, String> map) {
        String strLIZ;
        map.put("invite_type", "anchor");
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI == null || (strLIZ = c20900016jjLJJJJZI.LIZ()) == null) {
            strLIZ = "";
        }
        map.put("anchor_connect_status", strLIZ);
        map.put("invitee_connect_cnt", "0");
        map.put("invitee_room_status", "live");
        IRivalExtraInfo iRivalExtraInfo = this.R;
        if (iRivalExtraInfo != null) {
            Intrinsics.checkNotNull(iRivalExtraInfo);
            ILinkerInfo linkerInfo = iRivalExtraInfo.getLinkerInfo();
            if (linkerInfo != null && linkerInfo.getLinkedUserInfos() != null) {
                IRivalExtraInfo iRivalExtraInfo2 = this.R;
                Intrinsics.checkNotNull(iRivalExtraInfo2);
                ILinkerInfo linkerInfo2 = iRivalExtraInfo2.getLinkerInfo();
                Intrinsics.checkNotNull(linkerInfo2);
                List<ILinkedUserInfo> linkedUserInfos = linkerInfo2.getLinkedUserInfos();
                Intrinsics.checkNotNull(linkedUserInfos);
                if (linkedUserInfos.size() > 0) {
                    map.put("connection_sub_type", "manual_nlink");
                    IRivalExtraInfo iRivalExtraInfo3 = this.R;
                    Intrinsics.checkNotNull(iRivalExtraInfo3);
                    ILinkerInfo linkerInfo3 = iRivalExtraInfo3.getLinkerInfo();
                    Intrinsics.checkNotNull(linkerInfo3);
                    List<ILinkedUserInfo> linkedUserInfos2 = linkerInfo3.getLinkedUserInfos();
                    Intrinsics.checkNotNull(linkedUserInfos2);
                    map.put("invitee_connect_cnt", String.valueOf(linkedUserInfos2.size()));
                    map.put("invitee_room_status", "connection");
                }
            }
        }
        map.put("audience_connect_cnt", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void OV(com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse r14) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C176N.OV(com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse):void");
    }

    @Override // X.AnonymousClass1785
    public final void st(boolean z) {
        IRoom room;
        String strLJIIZILJ;
        String strLIZJ;
        String strLIZIZ;
        HashMap map = new HashMap();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.k6();
        } else {
            room = null;
        }
        if (room != null) {
            map.put("room_id", String.valueOf(room.getRoomId()));
            String strLIZ = C1639270seQ.LIZ(room.getOwner());
            if (strLIZ == null) {
                strLIZ = "";
            }
            map.put("anchor_id", strLIZ);
        }
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI == null) {
            strLJIIZILJ = "";
        } else {
            strLJIIZILJ = c20900016jjLJJJJZI.LJIIZILJ();
        }
        map.put("room_status", strLJIIZILJ);
        map.put("anchor_connect_status", "0");
        if (z) {
            map.put("click_type", "show");
        } else {
            map.put("click_type", "fold");
        }
        C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI2 == null) {
            strLIZJ = "";
        } else {
            strLIZJ = c20900016jjLJJJJZI2.LIZJ();
        }
        map.put("connection_type", strLIZJ);
        C20900016jj c20900016jjLJJJJZI3 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI3 == null) {
            strLIZIZ = "";
        } else {
            strLIZIZ = c20900016jjLJJJJZI3.LIZIZ();
        }
        map.put("connection_sub_type", strLIZIZ);
        map.put("invite_mode", "");
        map.put("source", "link_banner");
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_anchor_list_fold_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            C1148580fsz c1148580fsz2 = new C1148580fsz();
            new C1148680ft9(c1148580fsz2.LIZ).LIZIZ(map);
            Object objLJFF2 = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF2 != null) {
                ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_pk_more_mutual_click", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
                if (z) {
                    IRivalRankRecommendResponse iRivalRankRecommendResponse = this.D;
                    if (iRivalRankRecommendResponse != null) {
                        Intrinsics.checkNotNull(iRivalRankRecommendResponse);
                        if (iRivalRankRecommendResponse.getTabRivals() != null) {
                            IRivalRankRecommendResponse iRivalRankRecommendResponse2 = this.D;
                            Intrinsics.checkNotNull(iRivalRankRecommendResponse2);
                            IBattleRivalsWithTab tabRivals = iRivalRankRecommendResponse2.getTabRivals();
                            Intrinsics.checkNotNull(tabRivals);
                            if (tabRivals.getGroupRivals() != null) {
                                IRivalRankRecommendResponse iRivalRankRecommendResponse3 = this.D;
                                Intrinsics.checkNotNull(iRivalRankRecommendResponse3);
                                IBattleRivalsWithTab tabRivals2 = iRivalRankRecommendResponse3.getTabRivals();
                                Intrinsics.checkNotNull(tabRivals2);
                                Map<Long, IGroupRivals> groupRivals = tabRivals2.getGroupRivals();
                                Intrinsics.checkNotNull(groupRivals);
                                IGroupRivals.GroupType groupType = IGroupRivals.GroupType.GroupFeedFollowed;
                                if (groupRivals.get(Long.valueOf(groupType.ordinal())) != null) {
                                    IRivalRankRecommendResponse iRivalRankRecommendResponse4 = this.D;
                                    Intrinsics.checkNotNull(iRivalRankRecommendResponse4);
                                    IBattleRivalsWithTab tabRivals3 = iRivalRankRecommendResponse4.getTabRivals();
                                    Intrinsics.checkNotNull(tabRivals3);
                                    Map<Long, IGroupRivals> groupRivals2 = tabRivals3.getGroupRivals();
                                    Intrinsics.checkNotNull(groupRivals2);
                                    IGroupRivals iGroupRivals = groupRivals2.get(Long.valueOf(groupType.ordinal()));
                                    Intrinsics.checkNotNull(iGroupRivals);
                                    List<IBattleRival> rivals = iGroupRivals.getRivals();
                                    Intrinsics.checkNotNull(rivals);
                                    this.A = rivals.size();
                                }
                            }
                        }
                    }
                } else {
                    IRivalRankRecommendResponse iRivalRankRecommendResponse5 = this.D;
                    if (iRivalRankRecommendResponse5 != null) {
                        Intrinsics.checkNotNull(iRivalRankRecommendResponse5);
                        OV(iRivalRankRecommendResponse5);
                    }
                }
                if (this.D != null) {
                    C849740XEz c849740XEz = this.E;
                    Intrinsics.checkNotNull(c849740XEz);
                    IRivalRankRecommendResponse iRivalRankRecommendResponse6 = this.D;
                    Intrinsics.checkNotNull(iRivalRankRecommendResponse6);
                    c849740XEz.a = PV(iRivalRankRecommendResponse6, z, false);
                }
                C849740XEz c849740XEz2 = this.E;
                Intrinsics.checkNotNull(c849740XEz2);
                c849740XEz2.notifyDataSetChanged();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C177O
    public final void FV(IRivalRankRecommendResponse data) {
        boolean zIsRefreshing;
        C21142717hm c21142717hmBD;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!this.mStatusViewValid) {
            return;
        }
        this.r = data.getListAbValueMap();
        if (this.P && data.getTabLocate() == 1) {
            InterfaceC210194177d interfaceC210194177d = this.N;
            if (interfaceC210194177d != null) {
                KProperty<Object>[] kPropertyArr = C17AO.LIZ;
                interfaceC210194177d.onUpdate(1);
            }
            this.P = false;
        }
        PkTopTipView pkTopTipView = this.j;
        if (pkTopTipView != null) {
            pkTopTipView.setData(data.getTopTip());
        }
        OV(data);
        this.D = data;
        PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout = this.h;
        if (pkInviteUserListRefreshLayout != null) {
            zIsRefreshing = pkInviteUserListRefreshLayout.isRefreshing();
        } else {
            zIsRefreshing = false;
        }
        PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout2 = this.h;
        if (pkInviteUserListRefreshLayout2 != null && pkInviteUserListRefreshLayout2.isRefreshing()) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "AnchorLinkUserListFragment_onFetchUserListDataSucceedV2");
            transmitHandler.postDelayed(new ARunnableS379S0100000_43(this, 7), 1000L);
        }
        FrameLayout frameLayout = this.f4369X;
        Intrinsics.checkNotNull(frameLayout);
        frameLayout.setVisibility(8);
        if (data.getAutoMatchInfo() != null) {
            IRecommendAutoMatchInfo autoMatchInfo = data.getAutoMatchInfo();
            if (autoMatchInfo == null) {
                FrameLayout frameLayout2 = this.f4369X;
                Intrinsics.checkNotNull(frameLayout2);
                frameLayout2.setVisibility(8);
            } else {
                FrameLayout frameLayout3 = this.f4369X;
                Intrinsics.checkNotNull(frameLayout3);
                frameLayout3.setVisibility(0);
                MV(autoMatchInfo, data);
            }
        }
        this.L0.clear();
        PkItemExposeRecyclerViewOpt pkItemExposeRecyclerViewOpt = this.f;
        Intrinsics.checkNotNull(pkItemExposeRecyclerViewOpt);
        pkItemExposeRecyclerViewOpt.c.clear();
        Iterator<C210171176g> it = this.F.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C210171176g next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            PkItemExposeRecyclerView pkItemExposeRecyclerView = next.d;
            if (pkItemExposeRecyclerView != null) {
                pkItemExposeRecyclerView.LJIJJLI();
            }
        }
        C849740XEz c849740XEz = this.E;
        Intrinsics.checkNotNull(c849740XEz);
        c849740XEz.a = PV(data, false, true);
        C849740XEz c849740XEz2 = this.E;
        Intrinsics.checkNotNull(c849740XEz2);
        c849740XEz2.notifyDataSetChanged();
        View view = this.l;
        Intrinsics.checkNotNull(view);
        view.setVisibility(8);
        if (this.z != 3 && !this.Q) {
            View view2 = this.n;
            Intrinsics.checkNotNull(view2);
            view2.setVisibility(0);
        } else {
            View view3 = this.n;
            Intrinsics.checkNotNull(view3);
            view3.setVisibility(8);
        }
        if (data.getSearchBar() != null) {
            IRecommendSearchBar searchBar = data.getSearchBar();
            Intrinsics.checkNotNull(searchBar);
            if (searchBar.getContent().length() != 0) {
                IRecommendSearchBar searchBar2 = data.getSearchBar();
                Intrinsics.checkNotNull(searchBar2);
                this.o = searchBar2.getContent();
                TextView textView = this.p;
                Intrinsics.checkNotNull(textView);
                IRecommendSearchBar searchBar3 = data.getSearchBar();
                Intrinsics.checkNotNull(searchBar3);
                textView.setText(searchBar3.getContent());
            }
            IRecommendSearchBar searchBar4 = data.getSearchBar();
            Intrinsics.checkNotNull(searchBar4);
            if (searchBar4.getBackgroundImage() != null) {
                IRecommendSearchBar searchBar5 = data.getSearchBar();
                Intrinsics.checkNotNull(searchBar5);
                IImageModel backgroundImage = searchBar5.getBackgroundImage();
                Intrinsics.checkNotNull(backgroundImage);
                if (backgroundImage.isValid()) {
                    this.f4372t = true;
                    View view4 = this.n;
                    IRecommendSearchBar searchBar6 = data.getSearchBar();
                    Intrinsics.checkNotNull(searchBar6);
                    Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(searchBar6.getBackgroundImage());
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    ((InterfaceC918970Zue) observableLJIIJ.compose(new C945080aal()).as(uV())).LIZJ(new AConsumerS115S0100000_28(view4, 142), new AConsumerS180S0000000_15(10));
                    TextView textView2 = this.p;
                    Intrinsics.checkNotNull(textView2);
                    textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#809C4800"));
                    ImageView imageView = this.s;
                    Intrinsics.checkNotNull(imageView);
                    imageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086adf));
                }
            }
        }
        AnonymousClass1701 anonymousClass1701 = AnonymousClass1701.LIZ;
        if (!anonymousClass1701.LIZIZ() || this.f4368O || zIsRefreshing) {
            NV(data, false);
        }
        this.W.LJFF(new C210163175y(this.B, AnonymousClass1760.LIZIZ(data), AnonymousClass1760.LIZ(data), zIsRefreshing));
        if (data.getCommonBanner() != null) {
            IRoom iRoom = this.H;
            if (iRoom != null && iRoom.getStreamType() == LiveMode.SCREEN_RECORD) {
                return;
            }
            IPkCommonBanner commonBanner = data.getCommonBanner();
            Intrinsics.checkNotNull(commonBanner);
            String bannerInfo = commonBanner.getBannerInfo();
            IPkCommonBanner commonBanner2 = data.getCommonBanner();
            Intrinsics.checkNotNull(commonBanner2);
            String bannerArea = commonBanner2.getBannerArea();
            if (!TextUtils.isEmpty(bannerInfo) || !TextUtils.isEmpty(bannerArea)) {
                ReadOnlyProperty readOnlyProperty = AnonymousClass1701.LJII;
                KProperty<?>[] kPropertyArr2 = AnonymousClass1701.LIZIZ;
                if (!TextUtils.isEmpty((String) readOnlyProperty.getValue(anonymousClass1701, kPropertyArr2[5]))) {
                    FrameLayout frameLayout4 = this.q;
                    Intrinsics.checkNotNull(frameLayout4);
                    frameLayout4.setVisibility(0);
                    if (getContext() == null) {
                        return;
                    }
                    String str = (String) readOnlyProperty.getValue(anonymousClass1701, kPropertyArr2[5]);
                    Context context = getContext();
                    C17NE<?> c17neM8 = null;
                    if (context != null) {
                        c21142717hmBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).bD(context, null, new AObjectS27S1000000_43(str, 4));
                    } else {
                        c21142717hmBD = null;
                    }
                    FrameLayout frameLayout5 = this.q;
                    Intrinsics.checkNotNull(frameLayout5);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout5);
                    if (c21142717hmBD != null) {
                        FrameLayout frameLayout6 = this.q;
                        Intrinsics.checkNotNull(frameLayout6);
                        frameLayout6.addView((View) c21142717hmBD.b, new ViewGroup.LayoutParams(-1, -1));
                    }
                    HashMap map = new HashMap();
                    map.put("banner_info", bannerInfo);
                    map.put("banner_area", bannerArea);
                    map.put("from_panel", 1);
                    map.put("source", this.x);
                    if (!TextUtils.isEmpty(this.v)) {
                        map.put("source", "guide");
                        map.put("guide_type", this.v);
                    }
                    map.put("to_user_group", this.w);
                    if (c21142717hmBD != null) {
                        c17neM8 = c21142717hmBD.m8();
                    }
                    Intrinsics.checkNotNull(c17neM8);
                    ((C1546310qEU) c17neM8).load(str, map);
                    return;
                }
            }
            FrameLayout frameLayout7 = this.q;
            Intrinsics.checkNotNull(frameLayout7);
            frameLayout7.setVisibility(8);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(requireView(), bundle);
        C177S c177s = this.M;
        if (c177s != null) {
            Intrinsics.checkNotNull(c177s);
            c177s.LJ(this.Q);
        }
    }

    public static boolean KV(IRivalRankRecommendResponse iRivalRankRecommendResponse, long j) {
        if (iRivalRankRecommendResponse.getTabRivals() != null) {
            IBattleRivalsWithTab tabRivals = iRivalRankRecommendResponse.getTabRivals();
            Intrinsics.checkNotNull(tabRivals);
            if (tabRivals.getGroupRivals() != null) {
                IBattleRivalsWithTab tabRivals2 = iRivalRankRecommendResponse.getTabRivals();
                Intrinsics.checkNotNull(tabRivals2);
                Map<Long, IGroupRivals> groupRivals = tabRivals2.getGroupRivals();
                Intrinsics.checkNotNull(groupRivals);
                if (groupRivals.get(Long.valueOf(j)) != null) {
                    IBattleRivalsWithTab tabRivals3 = iRivalRankRecommendResponse.getTabRivals();
                    Intrinsics.checkNotNull(tabRivals3);
                    Map<Long, IGroupRivals> groupRivals2 = tabRivals3.getGroupRivals();
                    Intrinsics.checkNotNull(groupRivals2);
                    IGroupRivals iGroupRivals = groupRivals2.get(Long.valueOf(j));
                    Intrinsics.checkNotNull(iGroupRivals);
                    List<IBattleRival> rivals = iGroupRivals.getRivals();
                    if (rivals != null && !rivals.isEmpty()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // X.AnonymousClass1780
    public final void pU(int i, IRoom targetRoom) {
        long jLIZJ;
        String secUid;
        String str;
        Integer numValueOf;
        InterfaceC20872216fF interfaceC20872216fFLJJII;
        InterfaceC20941316qO linkUserCenter;
        Intrinsics.checkNotNullParameter(targetRoom, "targetRoom");
        InterfaceC20961816th interfaceC20961816th = this.I;
        Intrinsics.checkNotNull(interfaceC20961816th);
        C20903816kL c20903816kL = this.S;
        if (c20903816kL != null) {
            jLIZJ = c20903816kL.LIZJ();
        } else {
            jLIZJ = 0;
        }
        long id = targetRoom.getId();
        String strLIZ = C1639270seQ.LIZ(targetRoom.getOwner());
        IBaseUser owner = targetRoom.getOwner();
        String strLJIIIIZZ = "";
        if (owner == null || (secUid = owner.getSecUid()) == null) {
            secUid = "";
        }
        Long lValueOf = null;
        interfaceC20961816th.LJFF(new C20962016tj(7, strLIZ, jLIZJ, secUid, id, i, "click_item_cancel"), null);
        HashMap map = new HashMap();
        if (C20901916k2.LJJII() != null) {
            if (C20901916k2.LJJII() != null && (interfaceC20872216fFLJJII = C20901916k2.LJJII()) != null && (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) != null) {
                numValueOf = Integer.valueOf(linkUserCenter.LLILZ());
            } else {
                numValueOf = null;
            }
            map.put("anchor_connect_status", String.valueOf(numValueOf));
        }
        map.put("connection_type", "anchor");
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            lValueOf = Long.valueOf(c20903816kLLJIIIZ.LIZJ());
        }
        map.put("channel_id", String.valueOf(lValueOf));
        if (i == 0) {
            C20903816kL c20903816kLLJIIIZ2 = C20901916k2.LJIIIZ();
            if (c20903816kLLJIIIZ2 != null) {
                strLJIIIIZZ = C20964416u7.LJIIIIZZ(c20903816kLLJIIIZ2.LJIIIIZZ());
            }
            map.put("match_type", strLJIIIIZZ);
            str = "livesdk_match_cancel_click";
        } else {
            str = "livesdk_connectapplycancel_click";
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        C20948816rb.LJFF(c1148680ft9, C20901916k2.LJJIJIIJI());
        c1148680ft9.LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        C20903916kM.LIZ(c20936016pX);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(str, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void MV(com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo r11, com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse r12) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C176N.MV(com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo, com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse):void");
    }

    public final void NV(IRivalRankRecommendResponse iRivalRankRecommendResponse, boolean z) {
        String str;
        Intrinsics.checkNotNull(iRivalRankRecommendResponse);
        if (iRivalRankRecommendResponse.getTabRivals() != null) {
            IBattleRivalsWithTab tabRivals = iRivalRankRecommendResponse.getTabRivals();
            Intrinsics.checkNotNull(tabRivals);
            if (tabRivals.getGroupRivals() != null) {
                IBattleRivalsWithTab tabRivals2 = iRivalRankRecommendResponse.getTabRivals();
                Intrinsics.checkNotNull(tabRivals2);
                Map<Long, IGroupRivals> groupRivals = tabRivals2.getGroupRivals();
                Intrinsics.checkNotNull(groupRivals);
                IGroupRivals.GroupType groupType = IGroupRivals.GroupType.GroupRivalsActivity;
                if (groupRivals.get(Long.valueOf(groupType.ordinal())) != null) {
                    IBattleRivalsWithTab tabRivals3 = iRivalRankRecommendResponse.getTabRivals();
                    Intrinsics.checkNotNull(tabRivals3);
                    Map<Long, IGroupRivals> groupRivals2 = tabRivals3.getGroupRivals();
                    Intrinsics.checkNotNull(groupRivals2);
                    IGroupRivals iGroupRivals = groupRivals2.get(Long.valueOf(groupType.ordinal()));
                    Intrinsics.checkNotNull(iGroupRivals);
                    List<IBattleRival> rivals = iGroupRivals.getRivals();
                    if (rivals != null && rivals.size() > 0 && this.L) {
                        C1148580fsz c1148580fsz = new C1148580fsz();
                        C20936016pX c20936016pX = new C20936016pX();
                        c20936016pX.LIZIZ(LogCommon.ROOM);
                        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                        ScopeManager.LIZ.getClass();
                        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                        if (objLJFF != null) {
                            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_campaign_banner_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                            this.L = false;
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                        }
                    }
                }
            }
        }
        C1148580fsz c1148580fsz2 = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz2.LIZ);
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c1148680ft9.LIZ("is_switch", str);
        c1148680ft9.LIZ("friends_cnt", String.valueOf(this.B));
        c1148680ft9.LIZ("total_friends_num", String.valueOf(AnonymousClass1760.LIZIZ(iRivalRankRecommendResponse)));
        c1148680ft9.LIZ("source", "live_pk_icon");
        if (!this.C) {
            c1148680ft9.LIZ("source", "tab_click");
        }
        this.C = false;
        String str2 = this.v;
        if (!TextUtils.isEmpty(str2)) {
            if (str2 == null) {
                str2 = "";
            }
            c1148680ft9.LIZ("guide_type", str2);
            c1148680ft9.LIZ("source", "guide");
        }
        c1148680ft9.LIZ("room_status", "live");
        c1148680ft9.LIZ("anchor_connect_status", "0");
        c1148680ft9.LIZ("channel_id", "0");
        C20936016pX c20936016pX2 = new C20936016pX();
        c20936016pX2.LIZIZ(LogCommon.ROOM);
        c20936016pX2.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz2.LIZIZ).addAll(c20936016pX2.LIZ);
        RevenueGlobalScope.Companion companion2 = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF2 = ScopeManager.LJFF(companion2, InterfaceC20867216eR.class);
        if (objLJFF2 != null) {
            ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_connection_tab_show", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final List IV(int i, long j, IRivalRankRecommendResponse iRivalRankRecommendResponse) {
        ArrayList arrayList = new ArrayList();
        if (KV(iRivalRankRecommendResponse, IGroupRivals.GroupType.GroupFeedRecommend.ordinal()) && KV(iRivalRankRecommendResponse, j)) {
            IBattleRivalsWithTab tabRivals = iRivalRankRecommendResponse.getTabRivals();
            Intrinsics.checkNotNull(tabRivals);
            Map<Long, IGroupRivals> groupRivals = tabRivals.getGroupRivals();
            Intrinsics.checkNotNull(groupRivals);
            IGroupRivals iGroupRivals = groupRivals.get(Long.valueOf(j));
            Intrinsics.checkNotNull(iGroupRivals);
            List<IBattleRival> rivals = iGroupRivals.getRivals();
            IBattleRivalsWithTab tabRivals2 = iRivalRankRecommendResponse.getTabRivals();
            Intrinsics.checkNotNull(tabRivals2);
            Map<Long, IGroupRivals> groupRivals2 = tabRivals2.getGroupRivals();
            Intrinsics.checkNotNull(groupRivals2);
            IGroupRivals iGroupRivals2 = groupRivals2.get(Long.valueOf(j));
            Intrinsics.checkNotNull(iGroupRivals2);
            String imprId = iGroupRivals2.getImprId();
            if (rivals != null) {
                Iterator<IBattleRival> it = rivals.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    arrayList.add(HV(it.next(), i, imprId, i2));
                    i2++;
                }
                arrayList.add(new Object() { // from class: X.106v
                });
            }
        }
        return arrayList;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int secret;
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bab, viewGroup, false);
        PkItemExposeRecyclerViewOpt pkItemExposeRecyclerViewOpt = (PkItemExposeRecyclerViewOpt) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.recycler_view);
        this.f = pkItemExposeRecyclerViewOpt;
        if (pkItemExposeRecyclerViewOpt != null) {
            pkItemExposeRecyclerViewOpt.setInviteIconPanelType("anchor");
        }
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.upc);
        IBaseUser currentUser = ((C17PT) C1486680ogJ.LIZ(C17PT.class)).getCurrentUser();
        if (currentUser != null) {
            secret = currentUser.getSecret();
        } else {
            secret = 0;
        }
        final int i2 = 1;
        if (secret == 1) {
            TextView textView = this.g;
            Intrinsics.checkNotNull(textView);
            textView.setVisibility(0);
            String strLIZ = C20887816hl.LIZ.LIZ();
            Context context = getContext();
            if (!TextUtils.isEmpty(strLIZ) && context != null) {
                TextView textView2 = this.g;
                Intrinsics.checkNotNull(textView2);
                String str = String.format(strLIZ, Arrays.copyOf(new Object[]{context.getResources().getString(R.string.__res_0x7f119d18)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView2.setText(str);
            }
        } else {
            TextView textView3 = this.g;
            Intrinsics.checkNotNull(textView3);
            textView3.setVisibility(8);
        }
        PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout = (PkInviteUserListRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._33k_res_0x7f0ac305);
        this.h = pkInviteUserListRefreshLayout;
        if (pkInviteUserListRefreshLayout != null) {
            pkInviteUserListRefreshLayout.setRecyclerView(this.f);
        }
        PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout2 = this.h;
        if (pkInviteUserListRefreshLayout2 != null) {
            pkInviteUserListRefreshLayout2.setFirstView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a06));
        }
        this.j = (PkTopTipView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._01g_res_0x7f0aafcc);
        this.q = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0vs_res_0x7f0aaee3);
        if (C1641000shD.LIZ()) {
            this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._33i_res_0x7f0ac303);
            this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uf3);
        } else {
            this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._33j_res_0x7f0ac304);
            this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uf4);
        }
        View view = this.k;
        if (view != null) {
            view.setVisibility(4);
        }
        View view2 = this.l;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        this.f4371m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._18p_res_0x7f0ab734);
        this.f4369X = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.owd);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zv2);
        this.f4370Y = frameLayout;
        PkItemExposeRecyclerViewOpt pkItemExposeRecyclerViewOpt2 = this.f;
        if (pkItemExposeRecyclerViewOpt2 != null) {
            pkItemExposeRecyclerViewOpt2.setTabTitlePlace(frameLayout);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.x2z);
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        View view3 = this.n;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS80S0100000_43(this, 21));
        }
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.x9v);
        this.s = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ka__res_0x7f0a4648);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._31v_res_0x7f0ac2c0);
        if (this.z == 3) {
            i = R.string.__res_0x7f11a2a5;
        } else {
            i = R.string.__res_0x7f11a2a4;
        }
        textView4.setText(getText(i));
        this.y = Boolean.TRUE;
        PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout3 = this.h;
        if (pkInviteUserListRefreshLayout3 != null) {
            pkInviteUserListRefreshLayout3.setOnRefreshListener(new PkInviteUserListRefreshLayout.OnRefreshListener() { // from class: X.176w
                @Override // com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.OnRefreshListener
                public final void onLoose() {
                }

                @Override // com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.OnRefreshListener
                public final void onFinish() {
                    C176N c176n = this.a;
                    c176n.y = Boolean.TRUE;
                    PkItemExposeRecyclerViewOpt pkItemExposeRecyclerViewOpt3 = c176n.f;
                    if (pkItemExposeRecyclerViewOpt3 != null) {
                        pkItemExposeRecyclerViewOpt3.LJIJJLI();
                    }
                }

                @Override // com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.OnRefreshListener
                public final void onRefresh() {
                    C176N c176n = this.a;
                    ((C177Q) c176n.e).LJ(c176n.z, true);
                }

                @Override // com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.OnRefreshListener
                public final void onNormal() {
                    Boolean bool = this.a.y;
                    Intrinsics.checkNotNull(bool);
                    if (bool.booleanValue()) {
                        View view4 = this.a.k;
                        if (view4 != null) {
                            view4.setVisibility(0);
                        }
                        this.a.y = Boolean.FALSE;
                    }
                }
            });
        }
        PkItemExposeRecyclerViewOpt pkItemExposeRecyclerViewOpt3 = this.f;
        if (pkItemExposeRecyclerViewOpt3 != null) {
            pkItemExposeRecyclerViewOpt3.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        C849740XEz c849740XEz = new C849740XEz();
        this.E = c849740XEz;
        Intrinsics.checkNotNull(c849740XEz);
        c849740XEz.LLLLJI(C177U.class, new C0XF0<C177U, C210191177a>() { // from class: X.176p
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater2, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater2, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C210191177a(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater2, R.layout.__res_0x7f0d3c8e, parent, false));
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C177U c177u) {
                C210191177a holder = (C210191177a) viewHolder;
                C177U item = c177u;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                CharSequence charSequence = item.LIZIZ;
                if (charSequence != null) {
                    holder.a.setText(charSequence);
                } else {
                    holder.a.setText(item.LIZ);
                }
            }
        });
        C849740XEz c849740XEz2 = this.E;
        Intrinsics.checkNotNull(c849740XEz2);
        c849740XEz2.LLLLJI(C192350106v.class, new C0XF0<C192350106v, C192349106u>() { // from class: X.106t
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C192350106v item) {
                C192349106u holder = (C192349106u) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                item.getClass();
                holder.a.setText((CharSequence) null);
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater2, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater2, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C192349106u(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater2, R.layout.__res_0x7f0d3c89, parent, false));
            }
        });
        C849740XEz c849740XEz3 = this.E;
        Intrinsics.checkNotNull(c849740XEz3);
        c849740XEz3.LLLLJI(C192353106y.class, new C0XF0<C192353106y, C192352106x>() { // from class: X.106w
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C192353106y item) {
                C192352106x holder = (C192352106x) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                item.getClass();
                holder.a.setText((CharSequence) null);
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater2, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater2, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C192352106x(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater2, R.layout.__res_0x7f0d3c8a, parent, false));
            }
        });
        C849740XEz c849740XEz4 = this.E;
        Intrinsics.checkNotNull(c849740XEz4);
        c849740XEz4.LLLLJI(C177X.class, new C0XF0<C177X, AnonymousClass1772>(this) { // from class: X.176T
            public final AnonymousClass1785 b;
            public final boolean c;

            {
                Intrinsics.checkNotNullParameter(this, "listenr");
                this.b = this;
                this.c = true;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater2, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater2, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater2, R.layout.__res_0x7f0d3c88, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                return new AnonymousClass1772(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.b, this.c);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C177X c177x) {
                AnonymousClass1772 holder = (AnonymousClass1772) viewHolder;
                C177X item = c177x;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                String str2 = item.LIZ;
                boolean z = item.LIZIZ;
                boolean z2 = item.LIZJ;
                holder.b.setText(str2);
                if (z) {
                    holder.c.setRotationX(180.0f);
                } else {
                    holder.c.setRotationX(0.0f);
                }
                if (z2) {
                    HashMap map = new HashMap();
                    map.put("source", "link_banner");
                    map.put("anchor_connect_status", "0");
                    map.put("room_status", "live");
                    if (((C17O1) C1486680ogJ.LIZ(C17O1.class)).getRoom() != null) {
                        IRoom room = ((C17O1) C1486680ogJ.LIZ(C17O1.class)).getRoom();
                        Intrinsics.checkNotNull(room);
                        map.put("anchor_id", room.getAnchorId());
                        map.put("room_id", String.valueOf(room.getRoomId()));
                    }
                    C1148580fsz c1148580fsz = new C1148580fsz();
                    new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
                    RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                    ScopeManager.LIZ.getClass();
                    Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                    if (objLJFF != null) {
                        ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_more_mutual_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                }
            }
        });
        C849740XEz c849740XEz5 = this.E;
        Intrinsics.checkNotNull(c849740XEz5);
        if (this.Q) {
            i2 = 2;
        }
        c849740XEz5.LLLLJI(C210184176t.class, new C0XF0<C210184176t, C210200177j>(i2, this) { // from class: X.177o
            public final int b;
            public final AnonymousClass1780 c;

            @Override // X.C0XF0
            public final void LJI(RecyclerView.ViewHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                holder.getClass();
            }

            {
                Intrinsics.checkNotNullParameter(this, "mListener");
                this.b = i2;
                this.c = this;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater2, ViewGroup parent) {
                InterfaceC210216177z c210206177p;
                Intrinsics.checkNotNullParameter(inflater2, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                if (this.b == 2) {
                    c210206177p = new C210208177r(inflater2, parent);
                } else {
                    c210206177p = new C210206177p(inflater2, parent);
                }
                c210206177p.init();
                return new C210200177j(c210206177p, this.c);
            }

            /* JADX WARN: Type inference failed for: r3v0, types: [T, com.bytedance.android.livesdk.link.model.IRivalExtraInfo] */
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C210184176t c210184176t) {
                IImageModel iImageModel;
                String str2;
                Integer num;
                List<IBattleRivalTag> list;
                Integer num2;
                Integer num3;
                Long l;
                Boolean bool;
                List<ILinkedUserInfo> list2;
                Boolean bool2;
                Boolean bool3;
                Boolean bool4;
                Map<String, Long> map;
                String str3;
                Boolean bool5;
                Boolean bool6;
                Boolean bool7;
                Runnable runnable;
                String str4;
                String str5;
                String strLIZ2;
                IRoom iRoomK6;
                List<ILinkedUserInfo> linkedUserInfos;
                List<ILinkedUserInfo> listEmptyList;
                final C210200177j holder = (C210200177j) viewHolder;
                final C210184176t item = c210184176t;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                final IRoom iRoom = item.LIZ;
                final IBattleRival iBattleRival = item.LJ;
                ?? r3 = item.LIZIZ;
                final int i3 = item.LIZJ;
                final List<? extends IBattleRivalTag> list3 = item.LIZLLL;
                int i4 = item.LJFF;
                holder.getClass();
                if (iRoom != null) {
                    holder.b.setValue(new C210209177s().LIZ());
                    final IBaseUser owner = iRoom.getOwner();
                    if (owner != null) {
                        holder.f = item;
                        holder.g = iRoom;
                        holder.d = i3;
                        holder.i = i4;
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        if (r3 != 0) {
                            objectRef.element = r3;
                        }
                        final ArrayList arrayList = new ArrayList();
                        T t2 = objectRef.element;
                        if (t2 != 0 && ((IRivalExtraInfo) t2).getLinkerInfo() != null) {
                            ILinkerInfo linkerInfo = ((IRivalExtraInfo) objectRef.element).getLinkerInfo();
                            if (linkerInfo != null) {
                                linkedUserInfos = linkerInfo.getLinkedUserInfos();
                            } else {
                                linkedUserInfos = null;
                            }
                            if (!Lists.isEmpty(linkedUserInfos)) {
                                ILinkerInfo linkerInfo2 = ((IRivalExtraInfo) objectRef.element).getLinkerInfo();
                                if (linkerInfo2 == null || (listEmptyList = linkerInfo2.getLinkedUserInfos()) == null) {
                                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                }
                                for (ILinkedUserInfo iLinkedUserInfo : listEmptyList) {
                                    if (!TextUtils.equals(iLinkedUserInfo.getUserId(), C1639270seQ.LIZ(owner))) {
                                        arrayList.add(iLinkedUserInfo);
                                    }
                                }
                            }
                        }
                        final Ref.IntRef intRef = new Ref.IntRef();
                        InterfaceC15980067j.LJJLIL.getClass();
                        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                        if (interfaceC1642330sjM != null && (iRoomK6 = interfaceC1642330sjM.k6()) != null) {
                            iRoomK6.getId();
                            if (r3 != 0) {
                                intRef.element = r3.getAnchorLayer();
                            }
                        }
                        Function1 function1 = new Function1() { // from class: X.177n
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Long lValueOf;
                                boolean z;
                                boolean z2;
                                ILinkerDetail linkerDetail;
                                List<Long> playModes;
                                String linkText;
                                Boolean boolValueOf;
                                Boolean boolValueOf2;
                                Boolean bool8;
                                ILinkMicBattleSetting battleSetting;
                                List<Long> playModes2;
                                List<Long> playModes3;
                                IFollowInfo followInfo;
                                IBaseUser iBaseUser = owner;
                                List<? extends IBattleRivalTag> list4 = list3;
                                int i5 = i3;
                                final IRoom iRoom2 = iRoom;
                                C210184176t c210184176t2 = item;
                                List<? extends ILinkedUserInfo> list5 = arrayList;
                                final C210200177j c210200177j = holder;
                                final IBattleRival iBattleRival2 = iBattleRival;
                                final Ref.ObjectRef objectRef2 = objectRef;
                                final Ref.IntRef intRef2 = intRef;
                                C210209177s updateUiState = (C210209177s) obj;
                                Intrinsics.checkNotNullParameter(updateUiState, "$this$updateUiState");
                                updateUiState.LIZ = iBaseUser.getAvatarThumb();
                                updateUiState.LIZIZ = iBaseUser.getNickName();
                                updateUiState.LIZJ = Integer.valueOf(iBaseUser.getGender());
                                updateUiState.LIZLLL = list4;
                                updateUiState.LJ = Integer.valueOf(i5);
                                updateUiState.LJFF = Integer.valueOf(iRoom2.getUserCount());
                                IBaseUser owner2 = iRoom2.getOwner();
                                String roomStatusDesc = null;
                                if (owner2 != null && (followInfo = owner2.getFollowInfo()) != null) {
                                    lValueOf = Long.valueOf(followInfo.getFollowerCount());
                                } else {
                                    lValueOf = null;
                                }
                                updateUiState.LJI = lValueOf;
                                updateUiState.LJII = Boolean.valueOf(c210184176t2.LJIIIIZZ);
                                updateUiState.LJIIIIZZ = list5;
                                c210200177j.getClass();
                                ILinkerDetail linkerDetail2 = ((IRoom) iRoom2.castTo(IRoomLinkExt.class)).getLinkerDetail();
                                boolean z3 = true;
                                if (linkerDetail2 != null && (playModes3 = linkerDetail2.getPlayModes()) != null && playModes3.contains(27L)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                updateUiState.LJIIIZ = Boolean.valueOf(z);
                                ILinkerDetail linkerDetail3 = ((IRoom) iRoom2.castTo(IRoomLinkExt.class)).getLinkerDetail();
                                if (linkerDetail3 != null && (playModes2 = linkerDetail3.getPlayModes()) != null && playModes2.contains(30L)) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                updateUiState.LJIIJ = Boolean.valueOf(z2);
                                IRoomLinkInfo linkMicInfo = ((IRoomLinkExt) iRoom2.castTo(IRoomLinkExt.class)).getLinkMicInfo();
                                if ((linkMicInfo == null || (battleSetting = linkMicInfo.getBattleSetting()) == null || battleSetting.getDuration() <= 0) && ((iRoom2.getLinkMap() == null || !iRoom2.getLinkMap().containsKey(ProfileManager.VERSION)) && ((linkerDetail = ((IRoom) iRoom2.castTo(IRoomLinkExt.class)).getLinkerDetail()) == null || (playModes = linkerDetail.getPlayModes()) == null || !playModes.contains(3L)))) {
                                    z3 = false;
                                }
                                updateUiState.LJIIJJI = Boolean.valueOf(z3);
                                updateUiState.LJIIL = iRoom2.getLinkMap();
                                if (iBattleRival2 != null) {
                                    linkText = iBattleRival2.getLinkText();
                                } else {
                                    linkText = null;
                                }
                                updateUiState.LJIILIIL = linkText;
                                IBaseUser owner3 = iRoom2.getOwner();
                                if (owner3 != null) {
                                    boolValueOf = Boolean.valueOf(c210200177j.h2(owner3));
                                } else {
                                    boolValueOf = null;
                                }
                                updateUiState.LJIILJJIL = boolValueOf;
                                IBaseUser owner4 = iRoom2.getOwner();
                                if (owner4 != null) {
                                    boolValueOf2 = Boolean.valueOf(c210200177j.i2(owner4));
                                } else {
                                    boolValueOf2 = null;
                                }
                                updateUiState.LJIILL = boolValueOf2;
                                if (c210200177j.f != null) {
                                    bool8 = Boolean.FALSE;
                                } else {
                                    bool8 = null;
                                }
                                updateUiState.LJIILLIIL = bool8;
                                updateUiState.LJIIZILJ = new Runnable() { // from class: X.177k
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        final String str6;
                                        int iLJIILLIIL;
                                        boolean z4;
                                        IAnchorLinkmicUserSettings anchorLinkmicUserSettings;
                                        int i6;
                                        int size;
                                        Long lValueOf2;
                                        Long lValueOf3;
                                        Integer numValueOf;
                                        String strLJI;
                                        ILinkerInfo linkerInfo3;
                                        List<ILinkedUserInfo> listEmptyList2;
                                        String strLJI2;
                                        List<ILinkedUserInfo> linkedUserInfos2;
                                        List<ILinkedUserInfo> linkedUserInfos3;
                                        IAnchorLinkmicUserSettings anchorLinkmicUserSettings2;
                                        List<Long> playModes4;
                                        int size2;
                                        List<ILinkedUserInfo> linkedUserInfos4;
                                        final C210200177j c210200177j2 = c210200177j;
                                        final IRoom iRoom3 = iRoom2;
                                        IBattleRival iBattleRival3 = iBattleRival2;
                                        Ref.ObjectRef objectRef3 = objectRef2;
                                        Ref.IntRef intRef3 = intRef2;
                                        final IRivalExtraInfo iRivalExtraInfo = (IRivalExtraInfo) objectRef3.element;
                                        final int i7 = intRef3.element;
                                        C210184176t c210184176t3 = c210200177j2.f;
                                        String str7 = "";
                                        if (c210184176t3 == null || (str6 = c210184176t3.LJI) == null) {
                                            str6 = "";
                                        }
                                        IBaseUser owner5 = iRoom3.getOwner();
                                        if (owner5 != null && c210200177j2.e != null && iBattleRival3 != null) {
                                            if (!TextUtils.isEmpty(iBattleRival3.getLinkText())) {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("ignore invite btn click: ");
                                                sb.append(iBattleRival3.getLinkText());
                                                C21223317um.LIZIZ("ttlive_anchor_link", StringBuilderCache.release(sb), null);
                                                return;
                                            }
                                            int multiInteractMode = ((InterfaceC20938116ps) C1486680ogJ.LIZ(InterfaceC20938116ps.class)).getMultiInteractMode();
                                            C210137174y c210137174yNj = ((InterfaceC20938116ps) C1486680ogJ.LIZ(InterfaceC20938116ps.class)).nj();
                                            if (c210137174yNj != null) {
                                                iLJIILLIIL = c210137174yNj.LJIILLIIL();
                                            } else {
                                                iLJIILLIIL = 0;
                                            }
                                            if (iLJIILLIIL > 0) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            if (C270180Abd.LIZ(multiInteractMode, 32) && z4) {
                                                if (iRoom3.getLinkMap().containsKey("7")) {
                                                    C21198317qk.LIZ(R.string.__res_0x7f119ac6, 0);
                                                    return;
                                                } else {
                                                    C21198317qk.LIZ(R.string.__res_0x7f119ac7, 0);
                                                    return;
                                                }
                                            }
                                            if (((IRoomLinkExt) iRoom3.castTo(IRoomLinkExt.class)).getLinkMicInfo() != null || iRivalExtraInfo == null || iRivalExtraInfo.getAnchorLinkmicUserSettings() == null || (anchorLinkmicUserSettings = iRivalExtraInfo.getAnchorLinkmicUserSettings()) == null || !anchorLinkmicUserSettings.isTurnOn()) {
                                                return;
                                            }
                                            if (iRoom3.getLinkMap().containsKey("7")) {
                                                ILinkerInfo linkerInfo4 = iRivalExtraInfo.getLinkerInfo();
                                                if (linkerInfo4 != null && (linkedUserInfos4 = linkerInfo4.getLinkedUserInfos()) != null) {
                                                    size2 = linkedUserInfos4.size();
                                                } else {
                                                    size2 = 0;
                                                }
                                                if (size2 >= C170G.LIZIZ) {
                                                    return;
                                                }
                                            }
                                            ILinkerDetail linkerDetail4 = ((IRoom) iRoom3.castTo(IRoomLinkExt.class)).getLinkerDetail();
                                            if (linkerDetail4 != null && (playModes4 = linkerDetail4.getPlayModes()) != null && playModes4.contains(3L)) {
                                                C21223317um.LIZIZ("ttlive_pk", "ignore apply btn click for playmodes container MULTI_PK", null);
                                                return;
                                            }
                                            if (c210200177j2.e.getLinkUserCenter().LLILZIL().size() > 1 && !c210200177j2.i2(owner5) && ((anchorLinkmicUserSettings2 = iRivalExtraInfo.getAnchorLinkmicUserSettings()) == null || !anchorLinkmicUserSettings2.getAcceptMultiAnchorLink())) {
                                                return;
                                            }
                                            if (iRoom3.getLinkMap().containsKey("7")) {
                                                ILinkerInfo linkerInfo5 = iRivalExtraInfo.getLinkerInfo();
                                                if (linkerInfo5 != null && (linkedUserInfos3 = linkerInfo5.getLinkedUserInfos()) != null) {
                                                    size = linkedUserInfos3.size();
                                                } else {
                                                    size = 0;
                                                }
                                                if (size < C170G.LIZIZ) {
                                                    if (c210200177j2.h2(owner5)) {
                                                        c210200177j2.j.pU(1, iRoom3);
                                                        return;
                                                    }
                                                    ILinkerDetail linkerDetail5 = ((IRoom) iRoom3.castTo(IRoomLinkExt.class)).getLinkerDetail();
                                                    if (linkerDetail5 != null && linkerDetail5.getForbidApplyFromOther()) {
                                                        StringBuilder sb2 = StringBuilderCache.get();
                                                        sb2.append("ignore apply btn click for room: ");
                                                        sb2.append(iRoom3);
                                                        sb2.append("forbid apply from other");
                                                        C21223317um.LIZIZ("ttlive_anchor_link", StringBuilderCache.release(sb2), null);
                                                        return;
                                                    }
                                                    Long l2 = iRoom3.getLinkMap().get("7");
                                                    C20903816kL c20903816kL = c210200177j2.c;
                                                    if (c20903816kL != null) {
                                                        lValueOf2 = Long.valueOf(c20903816kL.LIZJ());
                                                    } else {
                                                        lValueOf2 = null;
                                                    }
                                                    if (Intrinsics.areEqual(l2, lValueOf2) && !c210200177j2.e.getLinkUserCenter().LJFF().isEmpty()) {
                                                        C21223317um.LIZIZ("ttlive_anchor_link", "ignore apply btn click for same channel_id", null);
                                                        C1478810oTc.LIZIZ(C1621630sBy.LJI(), C1621630sBy.LJJIII(R.string.__res_0x7f118edb));
                                                        return;
                                                    }
                                                    Long l3 = iRoom3.getLinkMap().get("7");
                                                    C20903816kL c20903816kL2 = c210200177j2.c;
                                                    if (c20903816kL2 != null) {
                                                        lValueOf3 = Long.valueOf(c20903816kL2.LIZJ());
                                                    } else {
                                                        lValueOf3 = null;
                                                    }
                                                    if (Intrinsics.areEqual(l3, lValueOf3)) {
                                                        return;
                                                    }
                                                    if (!c210200177j2.e.getLinkUserCenter().LLILII().isEmpty()) {
                                                        C1944407cl c1944407clLIZ = c210200177j2.a.LIZ();
                                                        c1944407clLIZ.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f118ee2);
                                                        c1944407clLIZ.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f118ee0);
                                                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118ee5);
                                                        c1944407clLIZ.LIZLLL = new ACListenerS206S0000000_30(14);
                                                        c1944407clLIZ.LJ = strLJJIII;
                                                        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11adff);
                                                        c1944407clLIZ.LJFF = new ACListenerS112S0300000_43(c210200177j2, iRoom3, iRivalExtraInfo, i7, 6);
                                                        c1944407clLIZ.LJI = strLJJIII2;
                                                        c1944407clLIZ.LIZ();
                                                    } else if (!c210200177j2.e.getLinkUserCenter().getOnlineUserList().isEmpty() && c210200177j2.e.getLinkUserCenter().LJFF().isEmpty()) {
                                                        C1944407cl c1944407clLIZ2 = c210200177j2.a.LIZ();
                                                        c1944407clLIZ2.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f118ee2);
                                                        c1944407clLIZ2.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f118ee1);
                                                        String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f118ee5);
                                                        c1944407clLIZ2.LIZLLL = new ACListenerS206S0000000_30(15);
                                                        c1944407clLIZ2.LJ = strLJJIII3;
                                                        String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f11adff);
                                                        c1944407clLIZ2.LJFF = new DialogInterface.OnClickListener() { // from class: X.177w
                                                            @Override // android.content.DialogInterface.OnClickListener
                                                            public final void onClick(DialogInterface dialog, int i8) {
                                                                C210200177j c210200177j3 = c210200177j2;
                                                                IRoom iRoom4 = iRoom3;
                                                                IRivalExtraInfo iRivalExtraInfo2 = iRivalExtraInfo;
                                                                int i9 = i7;
                                                                String str8 = str6;
                                                                Intrinsics.checkNotNullParameter(dialog, "dialog");
                                                                c210200177j3.e.Fg(7, new AObjectS35S1300000_43(c210200177j3, iRoom4, iRivalExtraInfo2, i9, str8, 0), false, "leave_for_apply", true);
                                                                dialog.dismiss();
                                                            }
                                                        };
                                                        c1944407clLIZ2.LJI = strLJJIII4;
                                                        c1944407clLIZ2.LIZ();
                                                    } else if (c210200177j2.e.getLinkUserCenter().LJFF().isEmpty()) {
                                                        c210200177j2.j.Ir(iRoom3, c210200177j2.d, iRivalExtraInfo, c210200177j2.i, str6);
                                                    } else {
                                                        C21223317um.LIZIZ("ttlive_anchor_link", "ignore apply btn click for different channel_id", null);
                                                        C1478810oTc.LIZIZ(C1621630sBy.LJI(), C1621630sBy.LJJIII(R.string.__res_0x7f118edb));
                                                    }
                                                    HashMap map2 = new HashMap();
                                                    ILinkerInfo linkerInfo6 = iRivalExtraInfo.getLinkerInfo();
                                                    if (linkerInfo6 != null && (linkedUserInfos2 = linkerInfo6.getLinkedUserInfos()) != null) {
                                                        numValueOf = Integer.valueOf(linkedUserInfos2.size());
                                                    } else {
                                                        numValueOf = null;
                                                    }
                                                    map2.put("anchor_connect_status", String.valueOf(numValueOf));
                                                    JSONArray jSONArray = new JSONArray();
                                                    if (iRivalExtraInfo.getLinkerInfo() != null && (linkerInfo3 = iRivalExtraInfo.getLinkerInfo()) != null && linkerInfo3.getLinkedUserInfos() != null) {
                                                        ILinkerInfo linkerInfo7 = iRivalExtraInfo.getLinkerInfo();
                                                        if (linkerInfo7 == null || (listEmptyList2 = linkerInfo7.getLinkedUserInfos()) == null) {
                                                            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                                                        }
                                                        for (ILinkedUserInfo iLinkedUserInfo2 : listEmptyList2) {
                                                            String userId = iLinkedUserInfo2.getUserId();
                                                            C20903816kL c20903816kL3 = c210200177j2.c;
                                                            if (c20903816kL3 != null) {
                                                                strLJI2 = c20903816kL3.LJI();
                                                            } else {
                                                                strLJI2 = null;
                                                            }
                                                            if (!TextUtils.equals(userId, strLJI2)) {
                                                                jSONArray.put(iLinkedUserInfo2.getUserId());
                                                            }
                                                        }
                                                    }
                                                    map2.put("connecting_list", jSONArray.toString());
                                                    C20903816kL c20903816kL4 = c210200177j2.c;
                                                    if (c20903816kL4 != null && (strLJI = c20903816kL4.LJI()) != null) {
                                                        str7 = strLJI;
                                                    }
                                                    map2.put("right_user_id", str7);
                                                    C1148580fsz c1148580fsz = new C1148580fsz();
                                                    new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map2);
                                                    C20936016pX c20936016pX = new C20936016pX();
                                                    c20936016pX.LIZIZ(LogCommon.ROOM);
                                                    C20903916kM.LIZ(c20936016pX);
                                                    ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                                                    RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                                                    ScopeManager.LIZ.getClass();
                                                    Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                                                    if (objLJFF != null) {
                                                        ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_apply_icon_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                                                        return;
                                                    }
                                                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                                                }
                                            }
                                            if (c210200177j2.i2(owner5)) {
                                                c210200177j2.j.pU(0, iRoom3);
                                                return;
                                            }
                                            if (!c210200177j2.e.getLinkUserCenter().LJFF().isEmpty()) {
                                                C1944407cl c1944407clLIZ3 = c210200177j2.a.LIZ();
                                                c1944407clLIZ3.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f118ee9);
                                                c1944407clLIZ3.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f118ee8);
                                                String strLJJIII5 = C1621630sBy.LJJIII(R.string.__res_0x7f118ee5);
                                                c1944407clLIZ3.LIZLLL = new ACListenerS206S0000000_30(16);
                                                c1944407clLIZ3.LJ = strLJJIII5;
                                                String strLJJIII6 = C1621630sBy.LJJIII(R.string.__res_0x7f11adff);
                                                c1944407clLIZ3.LJFF = new ACListenerS26S1300000_43(c210200177j2, iRoom3, iRivalExtraInfo, i7, str6, 1);
                                                c1944407clLIZ3.LJI = strLJJIII6;
                                                c1944407clLIZ3.LIZ();
                                                return;
                                            }
                                            int size3 = c210200177j2.e.getLinkUserCenter().getOnlineUserList().size();
                                            int i8 = C170G.LIZIZ;
                                            if (size3 == i8) {
                                                C1478810oTc.LIZIZ(C1621630sBy.LJI(), C1621630sBy.LJJIII(R.string.__res_0x7f118ef5));
                                                return;
                                            }
                                            if (c210200177j2.e.getLinkUserCenter().LLILZIL().size() < i8) {
                                                c210200177j2.j.iG(iRoom3, c210200177j2.d, iRivalExtraInfo, c210200177j2.i, str6);
                                                return;
                                            }
                                            Context contextLJI = C1621630sBy.LJI();
                                            if (C170G.LIZ) {
                                                i6 = R.string.__res_0x7f118f1b;
                                            } else {
                                                i6 = R.string.__res_0x7f118f19;
                                            }
                                            C1478810oTc.LIZIZ(contextLJI, C1621630sBy.LJJIII(i6));
                                        }
                                    }
                                };
                                if (iBattleRival2 != null) {
                                    roomStatusDesc = iBattleRival2.getRoomStatusDesc();
                                }
                                updateUiState.LJIJ = roomStatusDesc;
                                return Unit.INSTANCE;
                            }
                        };
                        C210209177s c210209177s = new C210209177s();
                        C210207177q value = holder.b.getValue();
                        if (value != null) {
                            iImageModel = value.LIZ;
                        } else {
                            iImageModel = null;
                        }
                        c210209177s.LIZ = iImageModel;
                        if (value != null) {
                            str2 = value.LIZIZ;
                        } else {
                            str2 = null;
                        }
                        c210209177s.LIZIZ = str2;
                        if (value != null) {
                            num = value.LIZJ;
                        } else {
                            num = null;
                        }
                        c210209177s.LIZJ = num;
                        if (value != null) {
                            list = value.LIZLLL;
                        } else {
                            list = null;
                        }
                        c210209177s.LIZLLL = list;
                        if (value != null) {
                            num2 = value.LJ;
                        } else {
                            num2 = null;
                        }
                        c210209177s.LJ = num2;
                        if (value != null) {
                            num3 = value.LJFF;
                        } else {
                            num3 = null;
                        }
                        c210209177s.LJFF = num3;
                        if (value != null) {
                            l = value.LJI;
                        } else {
                            l = null;
                        }
                        c210209177s.LJI = l;
                        if (value != null) {
                            bool = value.LJII;
                        } else {
                            bool = null;
                        }
                        c210209177s.LJII = bool;
                        if (value != null) {
                            list2 = value.LJIIIIZZ;
                        } else {
                            list2 = null;
                        }
                        c210209177s.LJIIIIZZ = list2;
                        if (value != null) {
                            bool2 = value.LJIIIZ;
                        } else {
                            bool2 = null;
                        }
                        c210209177s.LJIIIZ = bool2;
                        if (value != null) {
                            bool3 = value.LJIIJ;
                        } else {
                            bool3 = null;
                        }
                        c210209177s.LJIIJ = bool3;
                        if (value != null) {
                            bool4 = value.LJIIJJI;
                        } else {
                            bool4 = null;
                        }
                        c210209177s.LJIIJJI = bool4;
                        if (value != null) {
                            map = value.LJIIL;
                        } else {
                            map = null;
                        }
                        c210209177s.LJIIL = map;
                        if (value != null) {
                            str3 = value.LJIILIIL;
                        } else {
                            str3 = null;
                        }
                        c210209177s.LJIILIIL = str3;
                        if (value != null) {
                            bool5 = value.LJIILJJIL;
                        } else {
                            bool5 = null;
                        }
                        c210209177s.LJIILJJIL = bool5;
                        if (value != null) {
                            bool6 = value.LJIILL;
                        } else {
                            bool6 = null;
                        }
                        c210209177s.LJIILL = bool6;
                        if (value != null) {
                            bool7 = value.LJIILLIIL;
                        } else {
                            bool7 = null;
                        }
                        c210209177s.LJIILLIIL = bool7;
                        if (value != null) {
                            runnable = value.LJIIZILJ;
                        } else {
                            runnable = null;
                        }
                        c210209177s.LJIIZILJ = runnable;
                        if (value != null) {
                            str4 = value.LJIJ;
                        } else {
                            str4 = null;
                        }
                        c210209177s.LJIJ = str4;
                        function1.invoke(c210209177s);
                        holder.b.setValue(c210209177s.LIZ());
                        arrayList.size();
                        HashMap map2 = new HashMap();
                        String strLIZ3 = C1639270seQ.LIZ(iRoom.getOwner());
                        String str6 = "";
                        if (strLIZ3 == null) {
                            strLIZ3 = "";
                        }
                        map2.put("right_user_id", strLIZ3);
                        map2.put("right_room_id", iRoom.getIdStr());
                        map2.put("connection_type", "manual_link");
                        map2.put("list_type", UserListInviteType.LIZ(holder.d, null));
                        map2.put("invitee_list", UserListInviteType.LIZ(holder.d, null));
                        map2.put("list_num", String.valueOf(holder.i + 1));
                        if (((IRoomLinkExt) iRoom.castTo(IRoomLinkExt.class)).getLinkMicInfo() == null && !iRoom.getLinkMap().containsKey("8")) {
                            map2.put("right_user_status", "2");
                        } else {
                            map2.put("right_user_status", ProfileManager.VERSION);
                        }
                        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
                        if (c20900016jjLJJJJZI != null && (strLIZ2 = c20900016jjLJJJJZI.LIZ()) != null) {
                            str6 = strLIZ2;
                        }
                        map2.put("anchor_connect_status", str6);
                        C210184176t c210184176t2 = holder.f;
                        if (c210184176t2 != null && (str5 = c210184176t2.LJI) != null) {
                            map2.put("request_id", str5);
                        }
                        holder.h.putAll(map2);
                    }
                }
            }
        });
        C849740XEz c849740XEz6 = this.E;
        Intrinsics.checkNotNull(c849740XEz6);
        c849740XEz6.LLLLJI(C783320UhL.class, new C0XF0<C783320UhL, C0VRK>() { // from class: X.0Uui
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater2, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater2, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater2, R.layout.__res_0x7f0d3c8c, parent, false);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2.setTag("RecyclerOptBar");
                return new C0VRK(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C783320UhL c783320UhL) {
                C0VRK holder = (C0VRK) viewHolder;
                C783320UhL item = c783320UhL;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                C849740XEz c849740XEz7 = holder.b;
                List<CharSequence> list = item.LIZ;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                int i3 = 0;
                for (Object obj : list) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    arrayList.add(new C783310UhK(i3, (CharSequence) obj, item.LIZIZ));
                    i3 = i4;
                }
                c849740XEz7.a = arrayList;
                holder.b.notifyDataSetChanged();
            }
        });
        C849740XEz c849740XEz7 = this.E;
        Intrinsics.checkNotNull(c849740XEz7);
        final FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        final ArrayList<C210171176g> arrayList = this.F;
        C849740XEz c849740XEz8 = this.E;
        Intrinsics.checkNotNull(c849740XEz8);
        final InterfaceC293720BWl interfaceC293720BWl = c849740XEz8.b;
        Intrinsics.checkNotNullExpressionValue(interfaceC293720BWl, "getTypePool(...)");
        c849740XEz7.LLLLJI(C783330UhM.class, new C0XF0<C783330UhM, C17C1>(childFragmentManager, arrayList, interfaceC293720BWl) { // from class: X.17C0
            public final FragmentManager b;
            public final List<C210171176g> c;
            public final InterfaceC293720BWl d;

            @Override // X.C0XF0
            public final void LJI(RecyclerView.ViewHolder viewHolder) {
                C17C1 holder = (C17C1) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                MutableLiveData<Integer> mutableLiveData = holder.d;
                if (mutableLiveData != null) {
                    mutableLiveData.removeObserver(holder.b);
                }
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater2, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater2, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater2, R.layout.__res_0x7f0d3c8b, parent, false);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2.setId(ViewCompat.generateViewId());
                SceneContextHookUtil.setViewInvokePoint(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "com.bytedance.android.live.revlink.impl.multianchor.dialog.viewbinder.AnchorLinkTabExtViewBinder.onCreateViewHolder()");
                return new C17C1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.b, this.c, this.d);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C783330UhM c783330UhM) {
                Object next;
                C17C1 holder = (C17C1) viewHolder;
                C783330UhM item = c783330UhM;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                holder.d = item.LIZIZ;
                C17C2 c17c2 = holder.a;
                if (c17c2 != null) {
                    List<C404900FnR> tabs = item.LIZ;
                    Intrinsics.checkNotNullParameter(tabs, "tabs");
                    ((ArrayList) c17c2.c).clear();
                    for (C404900FnR c404900FnR : tabs) {
                        Iterator<T> it = c17c2.a.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                C404900FnR c404900FnR2 = ((C210171176g) next).f;
                                if (c404900FnR2 != null && c404900FnR2.LIZ == c404900FnR.LIZ) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C210171176g c210171176g = (C210171176g) next;
                        if (c210171176g != null) {
                            c210171176g.uV(c404900FnR);
                        } else {
                            c210171176g = new C210171176g(c17c2.b);
                            c210171176g.uV(c404900FnR);
                            c17c2.a.add(c210171176g);
                        }
                        ((ArrayList) c17c2.c).add(c210171176g);
                    }
                }
                C17C2 c17c22 = holder.a;
                if (c17c22 != null) {
                    c17c22.notifyDataSetChanged();
                }
                MutableLiveData<Integer> mutableLiveData = holder.d;
                Intrinsics.checkNotNull(mutableLiveData);
                C20964416u7.LJII(mutableLiveData, holder.b);
            }

            {
                Intrinsics.checkNotNullParameter(childFragmentManager, "fm");
                Intrinsics.checkNotNullParameter(arrayList, "tabFragmentCache");
                Intrinsics.checkNotNullParameter(interfaceC293720BWl, "typePool");
                this.b = childFragmentManager;
                this.c = arrayList;
                this.d = interfaceC293720BWl;
            }
        });
        PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout4 = this.h;
        if (pkInviteUserListRefreshLayout4 != null) {
            pkInviteUserListRefreshLayout4.setmIsDisable(false);
        }
        PkItemExposeRecyclerViewOpt pkItemExposeRecyclerViewOpt4 = this.f;
        if (pkItemExposeRecyclerViewOpt4 != null) {
            pkItemExposeRecyclerViewOpt4.setAdapter(this.E);
        }
        PkItemExposeRecyclerViewOpt pkItemExposeRecyclerViewOpt5 = this.f;
        if (pkItemExposeRecyclerViewOpt5 != null) {
            pkItemExposeRecyclerViewOpt5.addOnScrollListener(new ASListenerS31S0100000_43(this, 1));
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x03b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.Object> PV(com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse r15, boolean r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 1258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C176N.PV(com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse, boolean, boolean):java.util.List");
    }

    public final C210184176t HV(IBattleRival iBattleRival, int i, String str, int i2) {
        C210184176t c210184176t = new C210184176t();
        c210184176t.LIZ = iBattleRival.getRoom();
        c210184176t.LJ = iBattleRival;
        c210184176t.LIZJ = i;
        c210184176t.LIZIZ = iBattleRival.getRivalExtraInfo();
        c210184176t.LIZLLL = iBattleRival.getBattleRivalTagList();
        c210184176t.LJFF = i2;
        c210184176t.LJI = str;
        c210184176t.LJIIIIZZ = JV();
        return c210184176t;
    }

    @Override // X.AnonymousClass1780
    public final void Ir(IRoom targetRoom, int i, IRivalExtraInfo rivalExtraInfo, int i2, String imprId) {
        String secUid;
        String userId;
        Intrinsics.checkNotNullParameter(targetRoom, "targetRoom");
        Intrinsics.checkNotNullParameter(rivalExtraInfo, "rivalExtraInfo");
        Intrinsics.checkNotNullParameter(imprId, "imprId");
        if (this.V && ((Boolean) AnonymousClass1701.LJIILL.getValue(AnonymousClass1701.LIZ, AnonymousClass1701.LIZIZ[13])).booleanValue()) {
            C21198317qk.LIZ(R.string.__res_0x7f11a046, 0);
            return;
        }
        if (targetRoom.getLinkMap() != null && targetRoom.getLinkMap().get("7") != null) {
            Long l = targetRoom.getLinkMap().get("7");
            Intrinsics.checkNotNull(l);
            long jLongValue = l.longValue();
            if (this.H != null) {
                this.V = true;
                InterfaceC20961816th interfaceC20961816th = this.I;
                Intrinsics.checkNotNull(interfaceC20961816th);
                long id = this.H.getId();
                long id2 = targetRoom.getId();
                IBaseUser owner = targetRoom.getOwner();
                String strLIZ = "";
                if (owner == null || (secUid = owner.getSecUid()) == null) {
                    secUid = "";
                }
                IBaseUser owner2 = targetRoom.getOwner();
                if (owner2 == null || (userId = owner2.getUserId()) == null) {
                    userId = "";
                }
                C20939916qA c20939916qALJII = C20901916k2.LJII();
                if (c20939916qALJII != null) {
                    strLIZ = C20877616g7.LIZ(C20939916qA.LIZIZ(c20939916qALJII, C174Z.LIZJ, "connection", imprId, String.valueOf(i2 + 1), null, null, 112));
                }
                interfaceC20961816th.LIZIZ(new C20987616xr(7, id, id2, i, secUid, userId, jLongValue, targetRoom, i2, strLIZ), null);
            }
            this.R = rivalExtraInfo;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AnonymousClass1780
    public final void iG(IRoom targetRoom, int i, IRivalExtraInfo rivalExtraInfo, int i2, String imprId) {
        IClientAttachedInfo iClientAttachedInfoLIZIZ;
        String idString;
        long j;
        String clientAttachedInfo;
        String idString2;
        String secUid;
        long j2;
        int videoWidth;
        int videoHeight;
        int iLJJJZ;
        C17G4 roomContext;
        InterfaceC1702406ep<InterfaceC20946216rB> liveStream;
        InterfaceC20946216rB value;
        InterfaceC20989816yD liveCore;
        InterfaceC20946016r9 interfaceC20946016r9LJIILLIIL;
        Intrinsics.checkNotNullParameter(targetRoom, "targetRoom");
        Intrinsics.checkNotNullParameter(rivalExtraInfo, "rivalExtraInfo");
        Intrinsics.checkNotNullParameter(imprId, "imprId");
        if (this.H != null) {
            C174Z c174z = C174Z.LIZJ;
            C20939916qA c20939916qALJII = C20901916k2.LJII();
            String secUid2 = null;
            if (c20939916qALJII != null) {
                iClientAttachedInfoLIZIZ = C20939916qA.LIZIZ(c20939916qALJII, c174z, "connection", imprId, String.valueOf(i2 + 1), null, null, 112);
            } else {
                iClientAttachedInfoLIZIZ = null;
            }
            long id = this.H.getId();
            long id2 = targetRoom.getId();
            IBaseUser owner = targetRoom.getOwner();
            if (owner != null) {
                idString = owner.getIdString();
            } else {
                idString = null;
            }
            IBaseUser owner2 = targetRoom.getOwner();
            if (owner2 != null) {
                secUid2 = owner2.getSecUid();
            }
            BizType bizType = BizType.AnchorLink;
            int iOrdinal = bizType.ordinal();
            if (this.z == 3) {
                j = 1;
            } else {
                j = 0;
            }
            long jLIZ = this.W.LIZ();
            String clientAttachedInfo2 = "";
            if (iClientAttachedInfoLIZIZ == null) {
                clientAttachedInfo = "";
            } else {
                clientAttachedInfo = C20877616g7.LIZ(iClientAttachedInfoLIZIZ);
            }
            Intrinsics.checkNotNullParameter(clientAttachedInfo, "clientAttachedInfo");
            C20989316y8 c20989316y8 = null;
            C20986916xk c20986916xk = new C20986916xk(7, id, id2, i, 0, idString, secUid2, targetRoom, iOrdinal, "", 0, "", j, 0, null, 0, null, "", null, null, 0, i2, jLIZ, null, clientAttachedInfo, null, null, null, 513540096);
            if (this.H.getStreamType() == LiveMode.SCREEN_RECORD) {
                long id3 = this.H.getId();
                long id4 = targetRoom.getId();
                IBaseUser owner3 = targetRoom.getOwner();
                if (owner3 != null) {
                    idString2 = owner3.getIdString();
                } else {
                    idString2 = null;
                }
                IBaseUser owner4 = targetRoom.getOwner();
                if (owner4 != null) {
                    secUid = owner4.getSecUid();
                } else {
                    secUid = null;
                }
                int iOrdinal2 = bizType.ordinal();
                if (this.z == 3) {
                    j2 = 1;
                } else {
                    j2 = 0;
                }
                long jLIZ2 = this.W.LIZ();
                if (iClientAttachedInfoLIZIZ != null) {
                    clientAttachedInfo2 = C20877616g7.LIZ(iClientAttachedInfoLIZIZ);
                }
                try {
                    InterfaceC15980067j.LJJLIL.getClass();
                    InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
                    if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (liveStream = roomContext.getLiveStream()) != null && (value = liveStream.getValue()) != null && (liveCore = value.getLiveCore()) != null && (interfaceC20946016r9LJIILLIIL = liveCore.LJIILLIIL()) != null) {
                        videoWidth = interfaceC20946016r9LJIILLIIL.getVideoWidth();
                        videoHeight = interfaceC20946016r9LJIILLIIL.getVideoHeight();
                        iLJJJZ = interfaceC20946016r9LJIILLIIL.LJJJZ();
                    } else {
                        videoWidth = 0;
                        videoHeight = 0;
                        iLJJJZ = 0;
                    }
                    c20989316y8 = new C20989316y8(Integer.valueOf(iLJJJZ), Integer.valueOf(videoWidth), Integer.valueOf(videoHeight));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.mul1.di.fra.anc35", "pac1str1ip", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.d("AnchorLinkUserListFragment", e.toString());
                }
                Intrinsics.checkNotNullParameter(clientAttachedInfo2, "clientAttachedInfo");
                c20986916xk = new C20986916xk(7, id3, id4, i, 0, idString2, secUid, targetRoom, iOrdinal2, "", 0, "", j2, 0, null, 0, null, "", null, null, 0, i2, jLIZ2, null, clientAttachedInfo2, null, null, c20989316y8, 245104640);
            }
            if (C170G.LIZ) {
                Preference preference = AnonymousClass1768.LJJLJLI;
                KProperty<?>[] kPropertyArr = AnonymousClass1768.LIZ;
                if (!((Boolean) preference.getValue(null, kPropertyArr[69])).booleanValue()) {
                    C21198317qk.LIZ(R.string.__res_0x7f118f1a, 0);
                    preference.setValue(null, kPropertyArr[69], Boolean.TRUE);
                }
            }
            InterfaceC20961816th interfaceC20961816th = this.I;
            Intrinsics.checkNotNull(interfaceC20961816th);
            interfaceC20961816th.LJIIIIZZ(c20986916xk, null);
        }
        C20951316s0.LIZIZ("live_link_last_invite_source", "link_banner");
        this.R = rivalExtraInfo;
    }
}
