package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.IAnchorApplyData;
import com.bytedance.android.livesdk.link.model.IAnchorPermitData;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.revenue.platform.api.core.MapKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.16xp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20987416xp implements InterfaceC20987916xu, C07VH {
    public final InterfaceC20901816k1 a;
    public final InterfaceC20961816th b;
    public final BehaviorSubject<C20988816y3> c;
    public final BehaviorSubject<C20988716y2> d;
    public final BehaviorSubject<C20989016y5> e;
    public final BehaviorSubject<C20988716y2> f;
    public final BehaviorSubject<C20989216y7> g;
    public final BehaviorSubject<C20988716y2> h;
    public final BehaviorSubject<C20989116y6> i;
    public final BehaviorSubject<C20988716y2> j;
    public final BehaviorSubject<C20988916y4> k;
    public final BehaviorSubject<C20988716y2> l;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC20987916xu
    public final Observable<C20988716y2> observeApplyLinkMessage() {
        return this.j;
    }

    @Override // X.InterfaceC20987916xu
    public final Observable<C20989116y6> observeApplyResult() {
        return this.i;
    }

    @Override // X.InterfaceC20987916xu
    public final Observable<C20988716y2> observeCancelLinkMessage() {
        return this.h;
    }

    @Override // X.InterfaceC20987916xu
    public final Observable<C20989216y7> observeCancelResult() {
        return this.g;
    }

    @Override // X.InterfaceC20987916xu
    public final Observable<C20988716y2> observeInviteLinkMessage() {
        return this.d;
    }

    @Override // X.InterfaceC20987916xu
    public final Observable<C20988816y3> observeInviteResult() {
        return this.c;
    }

    @Override // X.InterfaceC20987916xu
    public final Observable<C20988716y2> observePermitLinkMessage() {
        return this.l;
    }

    @Override // X.InterfaceC20987916xu
    public final Observable<C20988916y4> observePermitResult() {
        return this.k;
    }

    @Override // X.InterfaceC20987916xu
    public final Observable<C20988716y2> observeReplyLinkMessage() {
        return this.f;
    }

    @Override // X.InterfaceC20987916xu
    public final Observable<C20989016y5> observeReplyResult() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long LIZ() {
        InterfaceC20920216mz interfaceC20920216mzLJZ;
        MutableLiveData mutableLiveDataCg;
        AbstractC20956016sl abstractC20956016sl;
        InterfaceC20901816k1 interfaceC20901816k1 = this.a;
        if (interfaceC20901816k1 != null && (interfaceC20920216mzLJZ = interfaceC20901816k1.LJZ()) != null && (mutableLiveDataCg = interfaceC20920216mzLJZ.Cg()) != null && (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) != null) {
            return abstractC20956016sl.LIZ;
        }
        return 0L;
    }

    public C20987416xp(InterfaceC20901816k1 interfaceC20901816k1) {
        C20961716tg c20961716tgLi1;
        InterfaceC20920216mz interfaceC20920216mzLJZ;
        this.a = interfaceC20901816k1;
        if (interfaceC20901816k1 != null && (interfaceC20920216mzLJZ = interfaceC20901816k1.LJZ()) != null) {
            c20961716tgLi1 = interfaceC20920216mzLJZ.li1();
        } else {
            c20961716tgLi1 = null;
        }
        this.b = c20961716tgLi1;
        C20934316pG c20934316pG = new C20934316pG() { // from class: X.16xq
            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void U2(int i, ILinkerMessage linkerMessage, C20960016tP c20960016tP) {
                Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
                this.a.j.onNext(new C20988716y2(linkerMessage, C20989516yA.LIZ(c20960016tP)));
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void U3(int i, ILinkerMessage linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
                C20989416y9 c20989416y9LIZ;
                Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
                BehaviorSubject<C20988716y2> behaviorSubject = this.a.h;
                if (abstractC20957716t2 != null) {
                    c20989416y9LIZ = C20989516yA.LIZ(abstractC20957716t2);
                } else {
                    c20989416y9LIZ = null;
                }
                behaviorSubject.onNext(new C20988716y2(linkerMessage, c20989416y9LIZ));
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void dd(int i, ILinkerMessage linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
                C20989416y9 c20989416y9LIZ;
                Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
                BehaviorSubject<C20988716y2> behaviorSubject = this.a.d;
                if (abstractC20957716t2 != null) {
                    c20989416y9LIZ = C20989516yA.LIZ(abstractC20957716t2);
                } else {
                    c20989416y9LIZ = null;
                }
                behaviorSubject.onNext(new C20988716y2(linkerMessage, c20989416y9LIZ));
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void Z(C20962016tj params, long j, AbstractC20957716t2 abstractC20957716t2) {
                C20989416y9 c20989416y9LIZ;
                Intrinsics.checkNotNullParameter(params, "params");
                HashMap map = new HashMap();
                BehaviorSubject<C20989216y7> behaviorSubject = this.a.g;
                C20962116tk c20962116tkLIZIZ = params.LIZIZ();
                if (abstractC20957716t2 != null) {
                    c20989416y9LIZ = C20989516yA.LIZ(abstractC20957716t2);
                } else {
                    c20989416y9LIZ = null;
                }
                behaviorSubject.onNext(new C20989216y7(c20962116tkLIZIZ, map, c20989416y9LIZ, j, 0L, ""));
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void xd(int i, ILinkerMessage linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
                C20989416y9 c20989416y9LIZ = null;
                if (((int) linkerMessage.getType()) == 5) {
                    BehaviorSubject<C20988716y2> behaviorSubject = this.a.f;
                    if (abstractC20957716t2 != null) {
                        c20989416y9LIZ = C20989516yA.LIZ(abstractC20957716t2);
                    }
                    behaviorSubject.onNext(new C20988716y2(linkerMessage, c20989416y9LIZ));
                    return;
                }
                if (((int) linkerMessage.getType()) != 8) {
                    return;
                }
                BehaviorSubject<C20988716y2> behaviorSubject2 = this.a.l;
                if (abstractC20957716t2 != null) {
                    c20989416y9LIZ = C20989516yA.LIZ(abstractC20957716t2);
                }
                behaviorSubject2.onNext(new C20988716y2(linkerMessage, c20989416y9LIZ));
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void J1(C20987116xm params, ILinkReplyResult replyResult, long j, AbstractC20957716t2 abstractC20957716t2) {
                C20989416y9 c20989416y9LIZ;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(replyResult, "replyResult");
                BehaviorSubject<C20989016y5> behaviorSubject = this.a.e;
                C20987216xn c20987216xnLIZ = params.LIZ();
                Map mapKmpMapOf = MapKt.kmpMapOf(new Pair[0]);
                if (abstractC20957716t2 != null) {
                    c20989416y9LIZ = C20989516yA.LIZ(abstractC20957716t2);
                } else {
                    c20989416y9LIZ = null;
                }
                behaviorSubject.onNext(new C20989016y5(replyResult, c20987216xnLIZ, mapKmpMapOf, c20989416y9LIZ, j, 0L, ""));
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void S4(C20986916xk params, long j, ILinkInviteResult inviteResult, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(inviteResult, "inviteResult");
                C20987416xp c20987416xp = this.a;
                BehaviorSubject<C20988816y3> behaviorSubject = c20987416xp.c;
                C20987016xl c20987016xlLIZIZ = params.LIZIZ(c20987416xp.LIZ());
                HashMap<String, String> map = params.LJJIII;
                C20989416y9 c20989416y9LIZ = null;
                if (map == null) {
                    map = null;
                }
                if (abstractC20957716t2 != null) {
                    c20989416y9LIZ = C20989516yA.LIZ(abstractC20957716t2);
                }
                behaviorSubject.onNext(new C20988816y3(inviteResult, c20987016xlLIZIZ, map, c20989416y9LIZ, j, 0L, ""));
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void W7(C20987616xr params, Throwable th, long j, C20960016tP c20960016tP) {
                int errorCode;
                String message;
                Intrinsics.checkNotNullParameter(params, "params");
                if (th instanceof ApiServerException) {
                    errorCode = ((ApiException) th).getErrorCode();
                    message = ((ApiServerException) th).getErrorMsg();
                } else {
                    errorCode = -1;
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                }
                this.a.i.onNext(new C20989116y6(null, params.LIZIZ(), MapKt.kmpMapOf(new Pair[0]), C20989516yA.LIZ(c20960016tP), j, errorCode, message));
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void ac(C20987816xt params, Throwable th, long j, C20960016tP c20960016tP) {
                int errorCode;
                String message;
                Intrinsics.checkNotNullParameter(params, "params");
                if (th instanceof ApiServerException) {
                    errorCode = ((ApiException) th).getErrorCode();
                    message = ((ApiServerException) th).getErrorMsg();
                } else {
                    errorCode = -1;
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                }
                this.a.k.onNext(new C20988916y4(null, params.LIZ(), MapKt.kmpMapOf(new Pair[0]), C20989516yA.LIZ(c20960016tP), j, errorCode, message));
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void n0(C20987816xt params, IAnchorPermitData permitResult, long j, AbstractC20957716t2 abstractC20957716t2) {
                C20989416y9 c20989416y9LIZ;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(permitResult, "permitResult");
                HashMap map = new HashMap();
                BehaviorSubject<C20988916y4> behaviorSubject = this.a.k;
                C20988016xv c20988016xvLIZ = params.LIZ();
                if (abstractC20957716t2 != null) {
                    c20989416y9LIZ = C20989516yA.LIZ(abstractC20957716t2);
                } else {
                    c20989416y9LIZ = null;
                }
                behaviorSubject.onNext(new C20988916y4(permitResult, c20988016xvLIZ, map, c20989416y9LIZ, j, 0L, ""));
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void x3(C20987616xr params, IAnchorApplyData applyResult, long j, AbstractC20957716t2 abstractC20957716t2) {
                C20989416y9 c20989416y9LIZ;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(applyResult, "applyResult");
                C20987716xs c20987716xsLIZIZ = params.LIZIZ();
                Map mapKmpMapOf = MapKt.kmpMapOf(new Pair[0]);
                if (abstractC20957716t2 != null) {
                    c20989416y9LIZ = C20989516yA.LIZ(abstractC20957716t2);
                } else {
                    c20989416y9LIZ = null;
                }
                this.a.i.onNext(new C20989116y6(applyResult, c20987716xsLIZIZ, mapKmpMapOf, c20989416y9LIZ, j, 0L, ""));
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void Hg(C20962016tj params, Throwable th, long j, AbstractC20957716t2 abstractC20957716t2) {
                int errorCode;
                String message;
                Intrinsics.checkNotNullParameter(params, "params");
                boolean z = th instanceof ApiServerException;
                if (z) {
                    errorCode = ((ApiException) th).getErrorCode();
                } else {
                    errorCode = -1;
                }
                C20989416y9 c20989416y9LIZ = null;
                if (z) {
                    message = ((ApiServerException) th).getErrorMsg();
                } else if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                C20962116tk c20962116tkLIZIZ = params.LIZIZ();
                Map mapKmpMapOf = MapKt.kmpMapOf(new Pair[0]);
                if (abstractC20957716t2 != null) {
                    c20989416y9LIZ = C20989516yA.LIZ(abstractC20957716t2);
                }
                this.a.g.onNext(new C20989216y7(c20962116tkLIZIZ, mapKmpMapOf, c20989416y9LIZ, j, errorCode, message));
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void Ub(C20986916xk params, Throwable th, long j, C20960016tP c20960016tP) {
                int errorCode;
                String message;
                Intrinsics.checkNotNullParameter(params, "params");
                boolean z = th instanceof ApiServerException;
                if (z) {
                    errorCode = ((ApiException) th).getErrorCode();
                } else {
                    errorCode = -1;
                }
                if (z) {
                    message = ((ApiServerException) th).getErrorMsg();
                } else if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                C20987016xl c20987016xlLIZIZ = params.LIZIZ(this.a.LIZ());
                HashMap<String, String> map = params.LJJIII;
                if (map == null) {
                    map = null;
                }
                this.a.c.onNext(new C20988816y3(null, c20987016xlLIZIZ, map, C20989516yA.LIZ(c20960016tP), j, errorCode, message));
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void x0(C20987116xm params, Throwable th, long j, AbstractC20957716t2 abstractC20957716t2) {
                int errorCode;
                String message;
                Intrinsics.checkNotNullParameter(params, "params");
                boolean z = th instanceof ApiServerException;
                if (z) {
                    errorCode = ((ApiException) th).getErrorCode();
                } else {
                    errorCode = -1;
                }
                C20989416y9 c20989416y9LIZ = null;
                if (z) {
                    message = ((ApiServerException) th).getErrorMsg();
                } else if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                C20987216xn c20987216xnLIZ = params.LIZ();
                Map mapKmpMapOf = MapKt.kmpMapOf(new Pair[0]);
                if (abstractC20957716t2 != null) {
                    c20989416y9LIZ = C20989516yA.LIZ(abstractC20957716t2);
                }
                this.a.e.onNext(new C20989016y5(null, c20987216xnLIZ, mapKmpMapOf, c20989416y9LIZ, j, errorCode, message));
            }
        };
        BehaviorSubject<C20988816y3> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create()");
        this.c = behaviorSubjectCreate;
        BehaviorSubject<C20988716y2> behaviorSubjectCreate2 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create()");
        this.d = behaviorSubjectCreate2;
        BehaviorSubject<C20989016y5> behaviorSubjectCreate3 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate3, "create()");
        this.e = behaviorSubjectCreate3;
        BehaviorSubject<C20988716y2> behaviorSubjectCreate4 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate4, "create()");
        this.f = behaviorSubjectCreate4;
        BehaviorSubject<C20989216y7> behaviorSubjectCreate5 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate5, "create()");
        this.g = behaviorSubjectCreate5;
        BehaviorSubject<C20988716y2> behaviorSubjectCreate6 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate6, "create()");
        this.h = behaviorSubjectCreate6;
        BehaviorSubject<C20989116y6> behaviorSubjectCreate7 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate7, "create()");
        this.i = behaviorSubjectCreate7;
        BehaviorSubject<C20988716y2> behaviorSubjectCreate8 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate8, "create()");
        this.j = behaviorSubjectCreate8;
        BehaviorSubject<C20988916y4> behaviorSubjectCreate9 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate9, "create()");
        this.k = behaviorSubjectCreate9;
        BehaviorSubject<C20988716y2> behaviorSubjectCreate10 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate10, "create()");
        this.l = behaviorSubjectCreate10;
        if (interfaceC20901816k1 != null) {
            InterfaceC20920216mz interfaceC20920216mzLJZ2 = interfaceC20901816k1.LJZ();
            if (interfaceC20920216mzLJZ2 != null) {
                interfaceC20920216mzLJZ2.gx0(1, c20934316pG);
            }
            InterfaceC20920216mz interfaceC20920216mzLJZ3 = interfaceC20901816k1.LJZ();
            if (interfaceC20920216mzLJZ3 != null) {
                interfaceC20920216mzLJZ3.gx0(7, c20934316pG);
            }
        }
    }

    @Override // X.InterfaceC20987916xu
    public final void permit(Map<String, String> map, C20988016xv serverParams, Map<String, String> map2) {
        String str;
        Intrinsics.checkNotNullParameter(serverParams, "serverParams");
        int iLJ = (int) serverParams.LJ();
        long jLIZIZ = serverParams.LIZIZ();
        int iLIZJ = (int) serverParams.LIZJ();
        long jLIZLLL = serverParams.LIZLLL();
        String strLIZ = serverParams.LIZ();
        String strLJFF = serverParams.LJFF();
        Map<String, String> map3 = null;
        if (map2 != null) {
            str = map2.get("apply_from_interact_id");
        } else {
            str = null;
        }
        C20987816xt c20987816xt = new C20987816xt(iLJ, strLIZ, jLIZIZ, strLJFF, jLIZLLL, iLIZJ, str);
        InterfaceC20961816th interfaceC20961816th = this.b;
        if (interfaceC20961816th != null) {
            if (map != null) {
                map3 = MapsKt__MapsKt.toMap(map);
            }
            interfaceC20961816th.LJII(c20987816xt, map3);
        }
    }

    @Override // X.InterfaceC20987916xu
    public final void cancel(Map<String, String> map, C20962116tk serverParams, Map<String, String> map2) {
        String str;
        Intrinsics.checkNotNullParameter(serverParams, "serverParams");
        int iLIZLLL = (int) serverParams.LIZLLL();
        long jLIZIZ = serverParams.LIZIZ();
        long jLJFF = serverParams.LJFF();
        String strLJIILIIL = serverParams.LJIILIIL();
        String strLJ = serverParams.LJ();
        int iLIZ = serverParams.LIZ();
        String strLIZJ = serverParams.LIZJ();
        Map<String, String> map3 = null;
        if (map2 != null) {
            str = map2.get("invitee_user_ids");
        } else {
            str = null;
        }
        C20962016tj c20962016tj = new C20962016tj(jLIZIZ, jLJFF, iLIZLLL, strLJIILIIL, strLJ, strLIZJ, str, iLIZ);
        InterfaceC20961816th interfaceC20961816th = this.b;
        if (interfaceC20961816th != null) {
            if (map != null) {
                map3 = MapsKt__MapsKt.toMap(map);
            }
            interfaceC20961816th.LJFF(c20962016tj, map3);
        }
    }

    @Override // X.InterfaceC20987916xu
    public final void apply(Map<String, String> map, C20987716xs serverParams, Map<String, String> map2) {
        int iIntValue;
        Map<String, String> map3;
        String str;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(serverParams, "serverParams");
        int iLJ = (int) serverParams.LJ();
        long jLIZLLL = serverParams.LIZLLL();
        long jLJI = serverParams.LJI();
        int iLIZ = (int) serverParams.LIZ();
        String strLJFF = serverParams.LJFF();
        long jLIZIZ = serverParams.LIZIZ();
        IRoom iRoom = (IRoom) ((FlexModel) C21248617yr.LIZLLL(IRoom.class));
        iRoom.setIdStr(String.valueOf(serverParams.LJI()));
        IBaseUser iBaseUser = (IBaseUser) ((FlexModel) C21248617yr.LIZLLL(IBaseUser.class));
        iRoom.setIdStr(serverParams.LJIILL());
        iBaseUser.setSecUid(serverParams.LJFF());
        iRoom.setOwner(iBaseUser);
        String strLJIILL = serverParams.LJIILL();
        if (map2 != null && (str = map2.get("index")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        C20987616xr c20987616xr = new C20987616xr(iLJ, jLIZLLL, jLJI, iLIZ, strLJFF, strLJIILL, jLIZIZ, iRoom, iIntValue, serverParams.LIZJ());
        InterfaceC20961816th interfaceC20961816th = this.b;
        if (interfaceC20961816th != null) {
            if (map != null) {
                map3 = MapsKt__MapsKt.toMap(map);
            } else {
                map3 = null;
            }
            interfaceC20961816th.LIZIZ(c20987616xr, map3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00eb A[PHI: r39 r40
      0x00eb: PHI (r39v3 int) = (r39v1 int), (r39v4 int) binds: [B:37:0x0155, B:22:0x00e9] A[DONT_GENERATE, DONT_INLINE]
      0x00eb: PHI (r40v2 long) = (r40v0 long), (r40v3 long) binds: [B:37:0x0155, B:22:0x00e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0153 A[PHI: r39
      0x0153: PHI (r39v1 int) = (r39v0 int), (r39v5 int), (r39v5 int) binds: [B:34:0x014f, B:17:0x00d5, B:19:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC20987916xu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invite(java.util.Map<java.lang.String, java.lang.String> r50, X.C20987016xl r51, java.util.Map<java.lang.String, java.lang.String> r52) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20987416xp.invite(java.util.Map, X.16xl, java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
    @Override // X.InterfaceC20987916xu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void reply(java.util.Map<java.lang.String, java.lang.String> r40, X.C20987216xn r41, java.util.Map<java.lang.String, java.lang.String> r42) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20987416xp.reply(java.util.Map, X.16xn, java.util.Map):void");
    }
}
