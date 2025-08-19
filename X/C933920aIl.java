package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.ad.AdExtra;
import com.bytedance.android.live.base.model.ad.LiveAdRawData;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0aIl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C933920aIl {
    public static final C933920aIl LIZ = new C933920aIl();
    public static final Gson LIZIZ = GsonProvider.CC.get().getGson();

    public static C933930aIm LIZLLL() {
        C933930aIm c933930aIm = new C933930aIm();
        c933930aIm.LIZ = C1006140cBF.LJI();
        String strLJIILJJIL = C1006140cBF.LJIILJJIL();
        if (TextUtils.isEmpty(strLJIILJJIL)) {
            strLJIILJJIL = C1006140cBF.LJFF();
        }
        c933930aIm.LIZIZ = strLJIILJJIL;
        return c933930aIm;
    }

    public static String LIZIZ(String str) {
        List listSplit$default;
        if (str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null)) != null && listSplit$default.size() >= 2) {
            Object obj = listSplit$default.get(1);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            return (String) obj;
        }
        return "";
    }

    public static String LIZ(String str) {
        String str2;
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null);
        if (listSplit$default != null && listSplit$default.size() == 3) {
            Object obj = listSplit$default.get(2);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            str2 = (String) obj;
        } else {
            str2 = "";
        }
        if (str2.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("homepage_tablive_live_cell_");
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        return "homepage_tablive_live_cell";
    }

    public static String LJ(C0APH c0aph) {
        Integer numValueOf;
        String str;
        boolean z = false;
        if (c0aph != null && (str = c0aph.LJFF) != null && str.length() > 0) {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c0aph.LIZ);
            sb.append('_');
            sb.append(c0aph.LIZJ);
            sb.append('_');
            sb.append(c0aph.LJFF);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        String str2 = null;
        if (c0aph != null) {
            numValueOf = Integer.valueOf(c0aph.LIZ);
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append('_');
        if (c0aph != null) {
            str2 = c0aph.LIZJ;
        }
        sb2.append(str2);
        return StringBuilderCache.release(sb2);
    }

    public static Aweme LIZJ(FeedItem feedItem, FeedExtra feedExtra) {
        long id;
        Long lValueOf;
        LiveAdRawData rawAdData;
        String str;
        String strLJIIIZ;
        JsonObject jsonObjectLIZ;
        String str2 = ProfileManager.VERSION;
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        Aweme aweme = new Aweme();
        Room room = feedItem.getRoom();
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        aweme.setAid(String.valueOf(id));
        aweme.setAwemeType(101);
        aweme.setLiveRoom(feedItem.getRoom());
        Room room2 = feedItem.getRoom();
        Object objCreateFailure = null;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        } else {
            lValueOf = null;
        }
        aweme.setGroupId(String.valueOf(lValueOf));
        try {
            LogPbBean logPbBean = new LogPbBean();
            if (feedExtra == null || (jsonObjectLIZ = feedExtra.LIZ()) == null) {
                strLJIIIZ = null;
            } else {
                strLJIIIZ = JsonObjectExtensionKt.LJIIIZ(jsonObjectLIZ, "impr_id");
            }
            logPbBean.setImprId(strLJIIIZ);
            aweme.logPb = logPbBean;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xt.new10.liv279", "feittaw", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        try {
            aweme.setAd(feedItem.isAd);
            AdExtra adExtra = feedItem.adExtra;
            if (adExtra != null && (rawAdData = adExtra.getRawAdData()) != null && (str = rawAdData.rawAdDataStr) != null) {
                if (str.length() > 0) {
                    AwemeRawAdExtensions.LJIJI(aweme, (AwemeRawAd) LIZIZ.fromJson(str, AwemeRawAd.class));
                }
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.xt.new10.liv279", "feittaw", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALog.e("LiveTabExtensionsFactory", O.C("feedItemToAweme cause an exception, msg: ", thM1869exceptionOrNullimpl.getMessage()));
        }
        C0B2E c0b2e = feedItem.item;
        if (c0b2e instanceof Room) {
            Room room3 = (Room) c0b2e;
            if (room3 != null) {
                room3.setLog_pb(feedItem.logPb);
                User owner = room3.getOwner();
                if (owner != null) {
                    owner.setLogPb(feedItem.logPb);
                }
                room3.setRequestId(feedItem.resId);
                room3.isFromRecommendCard = feedItem.isRecommendCard;
                room3.liveReason = feedItem.liveReason;
                if (feedItem.contentCategory != 2) {
                    str2 = "0";
                }
                room3.setContentCategory(str2);
            }
            if (feedExtra != null && feedExtra.f5561t == 1 && room3 != null) {
                room3.isLiveTabPreviewBackup = true;
            }
        }
        return aweme;
    }
}
