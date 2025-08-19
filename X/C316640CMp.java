package X;

import Y.AActionS572S0100000_6;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerInviteContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerReplyContent;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0CMp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C316640CMp extends C1627510sLS implements C0COH {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final DataCenter b;
    public String c;
    public String d;
    public String e;
    public String f;
    public boolean g;
    public Map<Long, ? extends RoomLinkerContent> h;
    public boolean i;
    public boolean j;
    public final C951570alE k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f1444m;
    public final C951570alE n;
    public final C951570alE o;
    public final C20991116yQ p;
    public final MutableLiveData<String> q;
    public final C17J0 r;

    public final InterfaceC1162204Zt<Long> Zk1() {
        return (InterfaceC1162204Zt) this.f1444m.LIZ(this, s[2]);
    }

    public final InterfaceC1162204Zt<Long> al1() {
        return (InterfaceC1162204Zt) this.o.LIZ(this, s[4]);
    }

    public final InterfaceC1162204Zt<Long> bl1() {
        return (InterfaceC1162204Zt) this.l.LIZ(this, s[1]);
    }

    public final void cl1() {
        C951570alE c951570alE = this.k;
        KProperty<?>[] kPropertyArr = s;
        InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) c951570alE.LIZ(this, kPropertyArr[0]);
        Boolean bool = Boolean.FALSE;
        interfaceC1162304Zu.setValue(bool);
        bl1().setValue(0L);
        ((InterfaceC1162304Zu) this.n.LIZ(this, kPropertyArr[3])).setValue(bool);
        al1().setValue(0L);
        Zk1().setValue(0L);
    }

    public final boolean dx() {
        if (!((C307070Bu2) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService()).LJJIJL() && ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LJJIIZ() <= 0) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C316640CMp.class, "hasAudienceJoin4Pk", "getHasAudienceJoin4Pk()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C316640CMp.class, "hasAudienceOnlineTime4Pk", "getHasAudienceOnlineTime4Pk()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C316640CMp.class, "hasAudienceOnlineTime", "getHasAudienceOnlineTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C316640CMp.class, "hasAudienceJoin4Penalty", "getHasAudienceJoin4Penalty()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C316640CMp.class, "hasAudienceOnlineTime4Penalty", "getHasAudienceOnlineTime4Penalty()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public final void dl1(String str) {
        if (str == null) {
            str = "";
        }
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.16yN, X.17J0] */
    public C316640CMp(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        Boolean bool = Boolean.FALSE;
        this.k = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.l = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.f1444m = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.n = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.o = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        C17I8.LIZ.getClass();
        C20991116yQ c20991116yQLIZ = C17I5.LIZ();
        this.p = c20991116yQLIZ;
        this.q = new MutableLiveData<>();
        ?? r3 = new C21050217Iz() { // from class: X.17J0
            @Override // X.C21050217Iz, X.InterfaceC20990816yN
            public final void Ve(int i, LinkerMessage linkerMessage) {
                boolean inviterWithAudience;
                Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
                C316640CMp c316640CMp = this.a;
                c316640CMp.g = c316640CMp.dx();
                C316640CMp c316640CMp2 = this.a;
                LinkerInviteContent linkerInviteContent = linkerMessage.mInvite;
                if (linkerInviteContent != null) {
                    inviterWithAudience = linkerInviteContent.getInviterWithAudience();
                } else {
                    inviterWithAudience = false;
                }
                c316640CMp2.i = inviterWithAudience;
            }

            @Override // X.C21050217Iz, X.InterfaceC20990816yN
            public final void Sd(LinkerMessage linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
                Integer numValueOf;
                String str;
                Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
                LinkerReplyContent linkerReplyContent = linkerMessage.mReply;
                Map<Long, ? extends RoomLinkerContent> map = null;
                if (linkerReplyContent != null && (numValueOf = Integer.valueOf(linkerReplyContent.replyStatus)) != null && numValueOf.intValue() == 1) {
                    C316640CMp c316640CMp = this.a;
                    LinkerReplyContent linkerReplyContent2 = linkerMessage.mReply;
                    if (linkerReplyContent2 == null || (str = linkerReplyContent2.kickedUsersniqueId) == null) {
                        str = "";
                    }
                    c316640CMp.f = str;
                    if (linkerReplyContent2 != null) {
                        map = linkerReplyContent2.linkerContentMap;
                    }
                    c316640CMp.h = map;
                }
            }

            @Override // X.C21050217Iz, X.InterfaceC20990816yN
            public final void n9(C20990516yK params, LinkReplyResult replyResult, long j) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(replyResult, "replyResult");
                super.n9(params, replyResult, j);
                if (params.LIZLLL == 1) {
                    C316640CMp c316640CMp = this.a;
                    String str = replyResult.kickedUsersniqueId;
                    if (str == null) {
                        str = "";
                    }
                    c316640CMp.f = str;
                    c316640CMp.h = replyResult.mLinkerContentMap;
                }
            }

            @Override // X.C21050217Iz, X.InterfaceC20990816yN
            public final void P9(C20990216yH params, long j, LinkInviteResult inviteResult, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(inviteResult, "inviteResult");
                super.P9(params, j, inviteResult, abstractC20957716t2);
                C316640CMp c316640CMp = this.a;
                c316640CMp.g = c316640CMp.dx();
                this.a.j = inviteResult.getInviteeWithAudience();
            }
        };
        this.r = r3;
        RxUtilKt.LIZIZ(Yk1().subscribe(new AActionS572S0100000_6(this, 10)), compositeDisposable);
        if (c20991116yQLIZ != 0) {
            c20991116yQLIZ.LIZJ(dataCenter);
            c20991116yQLIZ.LIZ(1, r3);
            if (C210024170p.LIZ.getValue().booleanValue()) {
                c20991116yQLIZ.LIZ(7, r3);
            }
        }
    }

    public final void el1(String linkId, String src) {
        Intrinsics.checkNotNullParameter(linkId, "linkId");
        Intrinsics.checkNotNullParameter(src, "src");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkPkInteractGuestDataContext setGuestAnchorLinkMicId linkId = ");
        sb.append(linkId);
        sb.append(", src = ");
        sb.append(src);
        ALogger.i("LinkPkInteract", StringBuilderCache.release(sb));
        this.e = linkId;
    }
}
