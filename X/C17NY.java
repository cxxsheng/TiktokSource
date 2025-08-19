package X;

import Y.AFunctionS475S0100000_43;
import android.net.Uri;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.vote.model.VoteConfig;
import com.bytedance.android.live.profit.vote.transfer.VoteMessageClient;
import com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17NY, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17NY implements C07VH {
    public static final /* synthetic */ int f = 0;
    public final C17QT a;
    public final VoteMessageClient b;
    public final InterfaceC1642330sjM c;
    public final C17NW d;
    public final C21060717Na e;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final void LIZ(Long l) {
        String strLIZ;
        Integer numLJ;
        if (this.c.isAnchor()) {
            C17NX c17nxLIZ = C20470514we.LIZ();
            if (c17nxLIZ != null && (numLJ = c17nxLIZ.LJ()) != null && numLJ.intValue() >= 1) {
                strLIZ = VoteConfig.LIZIZ();
            } else {
                strLIZ = VoteConfig.LIZ();
            }
        } else if (VoteConfig.LIZLLL(false)) {
            strLIZ = VoteConfig.LIZIZ();
        } else {
            strLIZ = VoteConfig.LIZ();
        }
        LIZIZ(strLIZ, l, true);
    }

    public final void LIZIZ(String str, Long l, boolean z) {
        String idString;
        IInteractiveSongUserInfo topUserFlex;
        boolean z2;
        String str2;
        String str3;
        Boolean boolValueOf;
        KtvMusic ktvMusicLIZJ;
        OrderInfo orderInfoLJJI;
        C1641610siC c1641610siC = new C1641610siC(str);
        C1641610siC c1641610siCLIZLLL = c1641610siC.LIZLLL("url");
        c1641610siCLIZLLL.LIZIZ("room_id", String.valueOf(this.c.k6().getId()));
        IBaseUser owner = this.c.k6().getOwner();
        if (owner != null) {
            idString = owner.getIdString();
        } else {
            idString = null;
        }
        c1641610siCLIZLLL.LIZIZ("anchor_id", idString);
        c1641610siCLIZLLL.LIZIZ("user_id", this.c.m51().getIdString());
        C17OO c17oo = (C17OO) C0PBC.LIZIZ(this.a.a);
        if (c17oo != null) {
            c1641610siCLIZLLL.LIZIZ("vote_id", String.valueOf(c17oo.LIZ));
            c1641610siCLIZLLL.LIZIZ("vote_type", String.valueOf(c17oo.LIZIZ));
        }
        if (l != null) {
            c1641610siCLIZLLL.LIZIZ("vote_type", l.toString());
        }
        C0PW7 ktvRoomInfo = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).getKtvRoomInfo();
        if (ktvRoomInfo != null && (ktvMusicLIZJ = ktvRoomInfo.LIZJ()) != null && (orderInfoLJJI = ktvMusicLIZJ.LJJI()) != null) {
            topUserFlex = orderInfoLJJI.getTopUserFlex();
        } else {
            topUserFlex = null;
        }
        if (topUserFlex != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str4 = ProfileManager.VERSION;
        if (!z2) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        c1641610siCLIZLLL.LIZIZ("has_singer", str2);
        if (!this.d.JK0()) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        c1641610siCLIZLLL.LIZIZ("is_ktv_room", str3);
        IUserAttr userAttrExt = this.c.m51().getUserAttrExt();
        if (userAttrExt == null || (boolValueOf = Boolean.valueOf(userAttrExt.isAdmin())) == null || !boolValueOf.booleanValue()) {
            str4 = "0";
        }
        c1641610siCLIZLLL.LIZIZ("is_admin", str4);
        c1641610siCLIZLLL.LIZIZ("live_type", C0C7G.LIZ(this.c.k6().getStreamType()));
        Uri uriLIZJ = c1641610siC.LIZJ();
        C21142817hn c21142817hnW7 = ((InterfaceC210086172z) C1486800ogV.LIZ(C17AI.class)).W7(this.c.getContext(), uriLIZJ, null);
        if (c21142817hnW7 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("failed to create dialog for uri ");
            sb.append(uriLIZJ);
            C20878916gK.LIZIZ("VotePanelHandler", StringBuilderCache.release(sb), null);
            return;
        }
        c21142817hnW7.A20(AFLambdaS390S0000000_32.get$arr$(40));
        if (z) {
            PublishSubject publishSubjectCreate = PublishSubject.create();
            Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
            Observable map = this.b.d.takeUntil(publishSubjectCreate).subscribeOn(Schedulers.computation()).map(new AFunctionS475S0100000_43((Function1) new ALambdaS927S0100000_43(GsonHelper.get(), 262), 37));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            RxUtilKt.LJIIJ(RxUtilKt.LJ(map), "VotePanelHandler", new ALambdaS927S0100000_43((C17MJ) c21142817hnW7, 263));
            c21142817hnW7.CQ(new ALambdaS849S0100000_18(publishSubjectCreate, (PublishSubject<Unit>) 0));
        }
    }

    public C17NY(C17QT voteRepository, VoteMessageClient voteMessageClient, InterfaceC1642330sjM roomDataService, C17NW ktvRoomService, C21060717Na etHelper) {
        Intrinsics.checkNotNullParameter(voteRepository, "voteRepository");
        Intrinsics.checkNotNullParameter(voteMessageClient, "voteMessageClient");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(ktvRoomService, "ktvRoomService");
        Intrinsics.checkNotNullParameter(etHelper, "etHelper");
        this.a = voteRepository;
        this.b = voteMessageClient;
        this.c = roomDataService;
        this.d = ktvRoomService;
        this.e = etHelper;
    }
}
