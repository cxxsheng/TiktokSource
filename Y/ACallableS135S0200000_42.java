package Y;

import X.C0DMN;
import X.C0DMV;
import X.C0FQE;
import X.C1279420jI1;
import X.C15US;
import X.C15UZ;
import X.C162J;
import X.C162P;
import X.C162T;
import X.C1908520zeh;
import X.C20716515vE;
import X.C20745715zw;
import X.C20807216Nn;
import X.C2266301DgP;
import X.C330200CqF;
import X.C505740Jlh;
import X.InterfaceC20690115qy;
import X.InterfaceC330220CqH;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.host.poi.plugin.poi.delivery.PoiDeliveryShelfPrefetchDataPlugin;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.backflow.command.CommandObserver;
import com.ss.android.ugc.aweme.closefriends.blur.GaussianBlurManager;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponInfo;
import com.ss.android.ugc.aweme.feed.api.AwemeStatsApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.ColdLaunchFriendOnlinePushHandler;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.ColdLaunchFriendsOnlinePushContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2;
import com.ss.android.ugc.aweme.poi.live.ui.LivePoiDialogForAnchor;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class ACallableS135S0200000_42 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            default:
                return null;
        }
    }

    public static final Object call$5(ACallableS135S0200000_42 aCallableS135S0200000_42) {
        ((BaseAnchorV2) aCallableS135S0200000_42.l0).LJJIIJZLJL((Integer) aCallableS135S0200000_42.l1);
        return null;
    }

    public static final Object call$6(ACallableS135S0200000_42 aCallableS135S0200000_42) {
        ((LivePoiDialogForAnchor) aCallableS135S0200000_42.l0).mobChoosePoiEventImpl((PoiStruct) aCallableS135S0200000_42.l1);
        return null;
    }

    public static final Object call$8(ACallableS135S0200000_42 aCallableS135S0200000_42) {
        PoiMobUtils.LJJII(((C20745715zw) aCallableS135S0200000_42.l0).i2((CouponInfo) aCallableS135S0200000_42.l1));
        return null;
    }

    public static final Object call$9(ACallableS135S0200000_42 aCallableS135S0200000_42) {
        PoiMobUtils.LJJIIJ(((C20745715zw) aCallableS135S0200000_42.l0).i2((CouponInfo) aCallableS135S0200000_42.l1));
        return null;
    }

    public static final Object call$1(ACallableS135S0200000_42 aCallableS135S0200000_42) {
        CommandObserver commandObserver = (CommandObserver) aCallableS135S0200000_42.l0;
        commandObserver.d = C20716515vE.LIZLLL(commandObserver.f);
        CommandObserver commandObserver2 = (CommandObserver) aCallableS135S0200000_42.l0;
        commandObserver2.e = C20716515vE.LJ(commandObserver2.d);
        ((InterfaceC20690115qy) aCallableS135S0200000_42.l1).onResult(((CommandObserver) aCallableS135S0200000_42.l0).e);
        return null;
    }

    public static final Object call$3(ACallableS135S0200000_42 aCallableS135S0200000_42) {
        List<C162P> list = (List) aCallableS135S0200000_42.l0;
        if (list != null) {
            C162J c162j = (C162J) aCallableS135S0200000_42.l1;
            for (C162P t2 : list) {
                c162j.getClass();
                Intrinsics.checkNotNullParameter(t2, "t");
                C162T<T> c162t = c162j.e;
                if (c162t != 0) {
                    c162t.LIZ(t2);
                }
            }
            return list;
        }
        return null;
    }

    public static final Object call$2(ACallableS135S0200000_42 aCallableS135S0200000_42) throws Exception {
        int followStatus;
        C2266301DgP c2266301DgP = new C2266301DgP();
        c2266301DgP.LIZJ = 122;
        c2266301DgP.LIZIZ = ((IMomentPost) aCallableS135S0200000_42.l0).id();
        int followerStatus = 0;
        c2266301DgP.LIZ = 0;
        c2266301DgP.LJJJIL = 1;
        c2266301DgP.LIZIZ(((Aweme) aCallableS135S0200000_42.l1).isFamiliar());
        User author = ((Aweme) aCallableS135S0200000_42.l1).getAuthor();
        if (author != null) {
            followStatus = author.getFollowStatus();
        } else {
            followStatus = 0;
        }
        c2266301DgP.LJ = followStatus;
        User author2 = ((Aweme) aCallableS135S0200000_42.l1).getAuthor();
        if (author2 != null) {
            followerStatus = author2.getFollowerStatus();
        }
        c2266301DgP.LJFF = followerStatus;
        String str = GaussianBlurManager.LIZ;
        String isShowMask = GaussianBlurManager.LIZIZ((Aweme) aCallableS135S0200000_42.l1);
        Intrinsics.checkNotNullParameter(isShowMask, "isShowMask");
        c2266301DgP.LJIJJ = isShowMask;
        AwemeStatsApi.LIZJ(c2266301DgP.LIZ(), null);
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS135S0200000_42 aCallableS135S0200000_42) {
        String secUid;
        ArrayList arrayList = new ArrayList();
        List<String> secUidList = ((ColdLaunchFriendsOnlinePushContent) aCallableS135S0200000_42.l0).getSecUidList();
        if (secUidList != null) {
            ColdLaunchFriendOnlinePushHandler coldLaunchFriendOnlinePushHandler = (ColdLaunchFriendOnlinePushHandler) aCallableS135S0200000_42.l1;
            Iterator<T> it = secUidList.iterator();
            while (it.hasNext()) {
                IMUser iMUserTryQueryUser = coldLaunchFriendOnlinePushHandler.tryQueryUser((String) it.next());
                if (iMUserTryQueryUser != null) {
                    User userLIZIZ = C0FQE.LIZIZ();
                    if (userLIZIZ != null) {
                        secUid = userLIZIZ.getSecUid();
                    } else {
                        secUid = null;
                    }
                    if (!Intrinsics.areEqual(secUid, iMUserTryQueryUser.getSecUid()) && iMUserTryQueryUser.getFollowStatus() == 2) {
                        arrayList.add(iMUserTryQueryUser);
                    }
                }
            }
        }
        return arrayList;
    }

    public static final Object call$0(ACallableS135S0200000_42 aCallableS135S0200000_42) {
        Map<String, DitoNode> nodes;
        DitoNode ditoNode;
        C1279420jI1 data;
        JsonObject jsonObject;
        String strLIZLLL;
        JsonArray jsonArrayLIZ;
        PoiDeliveryShelfPrefetchDataPlugin poiDeliveryShelfPrefetchDataPlugin = (PoiDeliveryShelfPrefetchDataPlugin) aCallableS135S0200000_42.l0;
        C1908520zeh c1908520zeh = (C1908520zeh) aCallableS135S0200000_42.l1;
        poiDeliveryShelfPrefetchDataPlugin.getClass();
        List<String> listLIZ = C20807216Nn.LIZ.LIZ();
        if (listLIZ != null) {
            for (Object obj : listLIZ) {
                DitoPage ditoPage = c1908520zeh.LIZIZ;
                Unit unit = null;
                if (ditoPage != null && (nodes = ditoPage.getNodes()) != null && (ditoNode = nodes.get(obj)) != null && (data = ditoNode.getData()) != null && (jsonObject = data.LIZ) != null) {
                    try {
                        JsonArray jsonArrayLIZ2 = C505740Jlh.LIZ(jsonObject, "poi_sub_tab_spus");
                        JsonObject jsonObjectLIZJ = C505740Jlh.LIZJ(jsonObject, "poi_info");
                        if (jsonObjectLIZJ == null || (strLIZLLL = C505740Jlh.LIZLLL(jsonObjectLIZJ, "poi_id")) == null) {
                            break;
                        }
                        if (jsonArrayLIZ2 != null) {
                            Iterator<JsonElement> it = jsonArrayLIZ2.iterator();
                            while (it.hasNext()) {
                                JsonObject jsonObjectLIZIZ = C505740Jlh.LIZIZ(it.next());
                                if (jsonObjectLIZIZ != null) {
                                    jsonArrayLIZ = C505740Jlh.LIZ(jsonObjectLIZIZ, "spu_list");
                                } else {
                                    jsonArrayLIZ = null;
                                }
                                PoiDeliveryShelfPrefetchDataPlugin.LJJIIZI(strLIZLLL, jsonArrayLIZ);
                            }
                            unit = Unit.INSTANCE;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lo.hos.p.plu.p.del1.poi28", "hdel6she2d", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS135S0200000_42 aCallableS135S0200000_42) {
        String str;
        C15US c15us = new C15US();
        C15UZ c15uz = (C15UZ) aCallableS135S0200000_42.l1;
        if (c15uz.LIZ == 1) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "picture";
        }
        c15us.a = str;
        String str2 = c15uz.LJFF;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        c15us.b = str2;
        c15us.c = Integer.valueOf(c15uz.LIZIZ);
        c15us.h = Integer.valueOf(((C15UZ) aCallableS135S0200000_42.l1).LJII);
        c15us.e = Integer.valueOf(((C15UZ) aCallableS135S0200000_42.l1).LIZJ);
        c15us.d = Integer.valueOf(((C15UZ) aCallableS135S0200000_42.l1).LIZLLL);
        String str4 = ((C15UZ) aCallableS135S0200000_42.l1).LJ;
        Intrinsics.checkNotNullParameter(str4, "<set-?>");
        c15us.g = str4;
        String str5 = ((C15UZ) aCallableS135S0200000_42.l1).LJI;
        if (str5 != null) {
            str3 = str5;
        }
        c15us.f = str3;
        c15us.i = true;
        C0DMN.LIZ.getClass();
        String str6 = C0DMN.LIZIZ;
        Intrinsics.checkNotNullParameter(str6, "<set-?>");
        c15us.j = str6;
        c15us.k = GeckoXAdapter.INVALID_BUCKET_ID;
        C0DMV.LIZ(c15us, (Context) aCallableS135S0200000_42.l0);
        c15us.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c15us.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c15us;
    }

    public ACallableS135S0200000_42(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
