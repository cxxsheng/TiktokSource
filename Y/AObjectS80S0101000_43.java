package Y;

import X.AbstractC210102173p;
import X.AnonymousClass1765;
import X.C173E;
import X.C175H;
import X.C175R;
import X.C175S;
import X.C175T;
import X.C178V;
import X.C179U;
import X.C17Q7;
import X.C20867316eS;
import X.C20878916gK;
import X.C20884716hG;
import X.C210081172u;
import X.C210197177g;
import X.C210198177h;
import X.C21062817Nv;
import X.C21156517k0;
import X.C21156617k1;
import X.C21198317qk;
import X.C21223317um;
import X.InterfaceC21156717k2;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.recharge.exchange.model.AutoExchangeStatus;
import com.bytedance.android.live.recharge.exchange.model.GetAutoExchangeStatusResult;
import com.bytedance.android.live.recharge.exchange.model.ReqFrom;
import com.bytedance.android.live.recharge.platform.business.model.diamond.DiamondCouponInfo;
import com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo;
import com.bytedance.android.live.recharge.platform.business.model.diamond.PreCalcPromotionResult;
import com.bytedance.android.live.revlink.impl.intercomment.InteractCommentDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAudienceDataContext;
import com.bytedance.android.livesdk.link.model.IBaseUserInfo;
import com.bytedance.android.livesdk.link.model.IBattleRecord;
import com.bytedance.android.livesdk.link.model.IBattleRecordsResponse;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.IInterComData;
import com.bytedance.android.livesdk.link.model.ILinkRecord;
import com.bytedance.android.livesdk.link.model.ILinkRecordsResponse;
import com.bytedance.android.livesdk.link.model.IListRivalsSearchData;
import com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AObjectS80S0101000_43 implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$7(AObjectS80S0101000_43 aObjectS80S0101000_43, Object obj) {
        PkDoubleAudienceDataContext pkDoubleAudienceDataContext = (PkDoubleAudienceDataContext) aObjectS80S0101000_43.l0;
        int i = aObjectS80S0101000_43.i1;
        long jLongValue = ((Long) obj).longValue();
        C20884716hG c20884716hGS2 = pkDoubleAudienceDataContext.S2();
        if (c20884716hGS2 != null) {
            c20884716hGS2.LIZIZ(i, C20867316eS.LIZ(jLongValue));
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS80S0101000_43 aObjectS80S0101000_43, Object obj) {
        InterfaceC21156717k2 original = (InterfaceC21156717k2) aObjectS80S0101000_43.l0;
        int i = aObjectS80S0101000_43.i1;
        ExtraResponse extraResp = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(extraResp, "extraResp");
        Map<Long, IPanelExtraInfo> panelExtraInfo = ((PreCalcPromotionResult) extraResp.LIZJ).getPanelExtraInfo();
        if (panelExtraInfo != null) {
            Long lValueOf = Long.valueOf(i);
            Intrinsics.checkNotNullParameter(original, "original");
            C21156617k1 c21156617k1LIZ = C21156517k0.LIZ(original, null, lValueOf, null, null, panelExtraInfo, 54);
            List<DiamondCouponInfo> coupons = ((PreCalcPromotionResult) extraResp.LIZJ).getCoupons();
            if (coupons == null) {
                coupons = CollectionsKt__CollectionsKt.emptyList();
            }
            return new Pair(c21156617k1LIZ, coupons);
        }
        return null;
    }

    public static final Object invoke$1(AObjectS80S0101000_43 aObjectS80S0101000_43, Object obj) {
        String toast;
        int i = aObjectS80S0101000_43.i1;
        InteractCommentDataContext interactCommentDataContext = (InteractCommentDataContext) aObjectS80S0101000_43.l0;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        if (i == 1) {
            interactCommentDataContext.cl1(new C175T());
        } else {
            interactCommentDataContext.cl1(new C175S());
        }
        IInterComData iInterComData = (IInterComData) extraResponse.LIZJ;
        if (iInterComData != null && (toast = iInterComData.getToast()) != null) {
            C21198317qk.LIZIZ(toast, 0);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS80S0101000_43 aObjectS80S0101000_43, Object obj) {
        int i = aObjectS80S0101000_43.i1;
        C173E c173e = (C173E) aObjectS80S0101000_43.l0;
        C210081172u c210081172u = (C210081172u) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchRecommendList from preload completed event ");
        sb.append(c210081172u.LIZIZ);
        sb.append(' ');
        sb.append(i);
        C21223317um.LIZJ(4, "ttlive_anchor_link_panel", StringBuilderCache.release(sb), null);
        if (c210081172u.LIZIZ == i) {
            c173e.LJ(c210081172u.LIZ);
        } else {
            c173e.LIZ(false);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS80S0101000_43 aObjectS80S0101000_43, Object obj) {
        AnonymousClass1765 anonymousClass1765 = (AnonymousClass1765) aObjectS80S0101000_43.l0;
        int i = aObjectS80S0101000_43.i1;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        anonymousClass1765.LJIILL = false;
        anonymousClass1765.LJIILJJIL = ((IListRivalsSearchData) extraResponse.LIZJ).getHasMore();
        anonymousClass1765.LJIJ = ((IListRivalsSearchData) extraResponse.LIZJ).getSearchId();
        anonymousClass1765.LJIJI += i;
        List<IRivalsSearchAnchorInfo> list = anonymousClass1765.LJIIJJI;
        List<IRivalsSearchAnchorInfo> anchorInfo = ((IListRivalsSearchData) extraResponse.LIZJ).getAnchorInfo();
        if (anchorInfo == null) {
            anchorInfo = CollectionsKt__CollectionsKt.emptyList();
        }
        ((ArrayList) list).addAll(anchorInfo);
        ((C175H) anonymousClass1765.LIZJ).JV((IListRivalsSearchData) extraResponse.LIZJ);
        anonymousClass1765.LJFF.postValue(anonymousClass1765.LJIIJJI);
        anonymousClass1765.LJI.postValue(extraResponse.LIZJ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$6(AObjectS80S0101000_43 aObjectS80S0101000_43, Object obj) {
        C21062817Nv c21062817Nv = (C21062817Nv) aObjectS80S0101000_43.l0;
        int i = aObjectS80S0101000_43.i1;
        c21062817Nv.b.LIZJ(Integer.valueOf(((GetAutoExchangeStatusResult) ((ExtraResponse) obj).LIZJ).getSwitchStatus()));
        if (c21062817Nv.b.c.intValue() == AutoExchangeStatus.UnSync.getValue()) {
            ReqFrom reqFrom = ReqFrom.GiftPanel;
            if (i == reqFrom.getValue()) {
                c21062817Nv.syncExchangeStatus(reqFrom.getValue(), C17Q7.LIZ());
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchExchangeStatus success,status: ");
        sb.append(c21062817Nv.b.c.intValue());
        sb.append(' ');
        C20878916gK.LJ("ttlive_exchange", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS80S0101000_43 aObjectS80S0101000_43, Object obj) {
        boolean zBooleanValue;
        int size;
        String nextQueryIndex;
        boolean z;
        ILinkRecordsResponse iLinkRecordsResponse;
        List<ILinkRecord> records;
        String idString;
        int followStatus;
        IFollowInfo followInfo;
        ILinkRecordsResponse iLinkRecordsResponse2;
        ILinkRecordsResponse iLinkRecordsResponse3;
        List<ILinkRecord> records2;
        ILinkRecordsResponse iLinkRecordsResponse4;
        Boolean hasMoreQueryResult;
        C210197177g c210197177g = (C210197177g) aObjectS80S0101000_43.l0;
        int i = aObjectS80S0101000_43.i1;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        if (extraResponse != null && (iLinkRecordsResponse4 = (ILinkRecordsResponse) extraResponse.LIZJ) != null && (hasMoreQueryResult = iLinkRecordsResponse4.getHasMoreQueryResult()) != null) {
            zBooleanValue = hasMoreQueryResult.booleanValue();
        } else {
            zBooleanValue = false;
        }
        c210197177g.LJII = zBooleanValue;
        if (extraResponse != null && (iLinkRecordsResponse3 = (ILinkRecordsResponse) extraResponse.LIZJ) != null && (records2 = iLinkRecordsResponse3.getRecords()) != null) {
            size = records2.size();
        } else {
            size = 0;
        }
        c210197177g.LJ = i + size;
        String str = null;
        if (extraResponse != null && (iLinkRecordsResponse2 = (ILinkRecordsResponse) extraResponse.LIZJ) != null) {
            nextQueryIndex = iLinkRecordsResponse2.getNextQueryIndex();
        } else {
            nextQueryIndex = null;
        }
        c210197177g.LIZLLL = nextQueryIndex;
        if (extraResponse != null && (iLinkRecordsResponse = (ILinkRecordsResponse) extraResponse.LIZJ) != null && (records = iLinkRecordsResponse.getRecords()) != null) {
            for (ILinkRecord iLinkRecord : records) {
                IBaseUser user = iLinkRecord.getUser();
                if (user != null && (idString = user.getIdString()) != null) {
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c210197177g.LJFF.getValue();
                    IBaseUser user2 = iLinkRecord.getUser();
                    if (user2 != null && (followInfo = user2.getFollowInfo()) != null) {
                        followStatus = (int) followInfo.getFollowStatus();
                    } else {
                        followStatus = 0;
                    }
                    concurrentHashMap.put(idString, new C178V(followStatus));
                }
            }
        }
        if (c210197177g.LJ >= 100) {
            z = true;
            c210197177g.LJII = false;
        } else {
            z = false;
        }
        if (!c210197177g.LJII) {
            if (z) {
                str = "最多展示100条";
            } else {
                str = "近3个月无更多连线记录";
            }
        }
        C175R c175r = (C175R) c210197177g.LIZJ;
        if (c175r != null) {
            c175r.HV((ILinkRecordsResponse) extraResponse.LIZJ, str);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS80S0101000_43 aObjectS80S0101000_43, Object obj) {
        String noRecordTip;
        boolean z;
        long jLongValue;
        IBattleRecordsResponse iBattleRecordsResponse;
        List<IBattleRecord> battleRecordList;
        IBattleUserInfo battleUserInfo;
        IBaseUserInfo userInfo;
        String userId;
        IBattleRecordsResponse iBattleRecordsResponse2;
        Long offset;
        IBattleRecordsResponse iBattleRecordsResponse3;
        C210198177h c210198177h = (C210198177h) aObjectS80S0101000_43.l0;
        int i = aObjectS80S0101000_43.i1;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        if (extraResponse != null && (iBattleRecordsResponse3 = (IBattleRecordsResponse) extraResponse.LIZJ) != null) {
            noRecordTip = iBattleRecordsResponse3.getNoRecordTip();
        } else {
            noRecordTip = null;
        }
        if (noRecordTip != null && noRecordTip.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        c210198177h.LJIIIIZZ = z;
        if (extraResponse != null && (iBattleRecordsResponse2 = (IBattleRecordsResponse) extraResponse.LIZJ) != null && (offset = iBattleRecordsResponse2.getOffset()) != null) {
            jLongValue = offset.longValue();
        } else {
            jLongValue = -1;
        }
        c210198177h.LJI = i;
        if (c210198177h.LJII != 0 && jLongValue >= 0) {
            c210198177h.LJ = (int) jLongValue;
        } else {
            c210198177h.LJ += 20;
        }
        if (extraResponse != null && (iBattleRecordsResponse = (IBattleRecordsResponse) extraResponse.LIZJ) != null && (battleRecordList = iBattleRecordsResponse.getBattleRecordList()) != null) {
            for (IBattleRecord iBattleRecord : battleRecordList) {
                if (iBattleRecord != null && (battleUserInfo = iBattleRecord.getBattleUserInfo()) != null && (userInfo = battleUserInfo.getUserInfo()) != null && (userId = userInfo.getUserId()) != null) {
                    ((ConcurrentHashMap) c210198177h.LJFF.getValue()).put(userId, new C179U(iBattleRecord.getFollowType(), iBattleRecord.getIncreaseOrDecreaseInvite(), iBattleRecord.getInviteRejectPermanent()));
                }
            }
        }
        AbstractC210102173p abstractC210102173p = (AbstractC210102173p) c210198177h.LIZJ;
        if (abstractC210102173p != null) {
            abstractC210102173p.HV((IBattleRecordsResponse) extraResponse.LIZJ, c210198177h.LJII);
        }
        return Unit.INSTANCE;
    }

    public AObjectS80S0101000_43(int i, Object obj, int i2) {
        this.$t = i2;
        this.i1 = i;
        this.l0 = obj;
    }
}
