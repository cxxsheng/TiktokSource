package X;

import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.CoCreatorStruct;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.08sG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public abstract class AbstractC2295308sG implements InterfaceC19359610hr {
    public final Context a;
    public final String b;
    public final String c;
    public final String d;
    public final Integer e;
    public final Function0<Unit> f;
    public final int g;
    public final int h;
    public final String i;
    public final Map<String, String> j;
    public CoCreatorStruct k;
    public Aweme l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1296m;
    public AccountProxyService.OnLoginCallback n;

    public abstract void LIZLLL(int i);

    public abstract void LJ(int i);

    @Override // X.InterfaceC19359610hr
    public final void onFollowFail(Exception exc) {
        this.f1296m = false;
        CoCreatorStruct coCreatorStruct = this.k;
        if (coCreatorStruct != null) {
            LJ(coCreatorStruct.followStatus);
        } else {
            Aweme aweme = this.l;
            if (aweme != null) {
                LJ(aweme.getFollowStatus());
            }
        }
        DuxToast.showText(this.a, R.string.__res_0x7f11552e);
    }

    public final int LIZJ(int i) {
        String str;
        String curUserId = AccountProxyService.userService().getCurUserId();
        CoCreatorStruct coCreatorStruct = this.k;
        String authorUid = null;
        if (coCreatorStruct != null) {
            str = coCreatorStruct.uid;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(curUserId, str)) {
            return 3;
        }
        if (this.k == null) {
            String curUserId2 = AccountProxyService.userService().getCurUserId();
            Aweme aweme = this.l;
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            }
            if (Intrinsics.areEqual(curUserId2, authorUid)) {
                return 3;
            }
        }
        if (i != 0) {
            if (i != 1 && i != 2) {
                return i;
            }
            return 0;
        }
        return 1;
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void listenFollowStatus(FollowStatus event) {
        String uid;
        User author;
        User author2;
        Intrinsics.checkNotNullParameter(event, "event");
        CoCreatorStruct coCreatorStruct = this.k;
        if (coCreatorStruct != null) {
            String userId = event.getUserId();
            if (userId != null && userId.equals(coCreatorStruct.uid)) {
                int followStatus = event.getFollowStatus();
                coCreatorStruct.followStatus = followStatus;
                LJ(followStatus);
                return;
            }
            return;
        }
        String userId2 = event.getUserId();
        if (userId2 == null) {
            return;
        }
        Aweme aweme = this.l;
        if (aweme != null && (author2 = aweme.getAuthor()) != null) {
            uid = author2.getUid();
        } else {
            uid = null;
        }
        if (!userId2.equals(uid)) {
            return;
        }
        int followStatus2 = event.getFollowStatus();
        Aweme aweme2 = this.l;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            author.setFollowStatus(followStatus2);
        }
        LJ(followStatus2);
    }

    @Override // X.InterfaceC19359610hr
    public void onFollowSuccess(FollowStatus followStatus) {
        User author;
        String uid;
        User author2;
        this.f1296m = false;
        CoCreatorStruct coCreatorStruct = this.k;
        if (coCreatorStruct != null) {
            coCreatorStruct.followStatus = followStatus.getFollowStatus();
            if (followStatus.getFollowStatus() == 2) {
                LJ(followStatus.getFollowStatus());
            }
            EventBusWrapper.post(new FollowStatus(coCreatorStruct.uid, followStatus.getFollowStatus()));
            C19512111Fk.LIZIZ.markJustFollowedFromVideo(this.l, this.i);
            return;
        }
        Aweme aweme = this.l;
        if (aweme != null && (author2 = aweme.getAuthor()) != null) {
            author2.setFollowStatus(followStatus.getFollowStatus());
        }
        if (followStatus.getFollowStatus() == 2) {
            LJ(followStatus.getFollowStatus());
            IAwemeService iAwemeService = (IAwemeService) ServiceManager.getService(IAwemeService.class);
            if (iAwemeService != null) {
                this.l = iAwemeService.LLIIIZ(this.l);
            }
        }
        Aweme aweme2 = this.l;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null && (uid = author.getUid()) != null) {
            EventBusWrapper.post(new FollowStatus(uid, followStatus.getFollowStatus()));
        }
        C19512111Fk.LIZIZ.markJustFollowedFromVideo(this.l, this.i);
    }

    public final void LIZIZ(int i) {
        String uid;
        String secUid;
        String authorUid;
        String secUid2;
        User author;
        boolean z;
        String str;
        int i2;
        String str2;
        MixStatisStruct mixStatisStruct;
        String string;
        String aid;
        String aid2;
        User author2;
        User author3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeFollowStatus!!: id({");
        Aweme aweme = this.l;
        if (aweme != null && (author3 = aweme.getAuthor()) != null) {
            uid = author3.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append("})  sid({");
        Aweme aweme2 = this.l;
        if (aweme2 != null && (author2 = aweme2.getAuthor()) != null) {
            secUid = author2.getSecUid();
        } else {
            secUid = null;
        }
        sb.append(secUid);
        sb.append("})");
        StringBuilderCache.release(sb);
        if (!NetworkUtils.isNetworkAvailable(this.a)) {
            DuxToast.showText(this.a, R.string.network_unavailable);
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            Context context = this.a;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            String str3 = this.b;
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("login_title", this.a.getString(R.string.__res_0x7f113151));
            Aweme aweme3 = this.l;
            if (aweme3 != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            c0vss.LIZ.putString("group_id", aid);
            Aweme aweme4 = this.l;
            if (aweme4 != null) {
                aid2 = aweme4.getAid();
            } else {
                aid2 = null;
            }
            c0vss.LIZ.putString("log_pb", C16EO.LJIJ(aid2));
            AccountProxyService.showLogin(context, str3, "click_follow", c0vss.LIZ, this.n);
            this.f1296m = false;
            return;
        }
        if (i == 3) {
            DuxToast.showText(this.a, R.string.__res_0x7f11552f);
            this.f1296m = false;
            return;
        }
        LJ(i);
        InterfaceC19319110bK interfaceC19319110bKLIZJ = C19471010zp.LIZIZ.LIZJ();
        CoCreatorStruct coCreatorStruct = this.k;
        if (coCreatorStruct == null || (authorUid = coCreatorStruct.uid) == null) {
            Aweme aweme5 = this.l;
            if (aweme5 != null) {
                authorUid = aweme5.getAuthorUid();
            } else {
                authorUid = null;
            }
        }
        CoCreatorStruct coCreatorStruct2 = this.k;
        if (coCreatorStruct2 == null || (secUid2 = coCreatorStruct2.secUid) == null) {
            Aweme aweme6 = this.l;
            if (aweme6 != null && (author = aweme6.getAuthor()) != null) {
                secUid2 = author.getSecUid();
            } else {
                secUid2 = null;
            }
        }
        Aweme aweme7 = this.l;
        if (aweme7 != null) {
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            String str4 = "";
            if (authorUid == null) {
                str = "";
            } else {
                str = authorUid;
            }
            String str5 = this.b;
            String str6 = this.c;
            String str7 = this.d;
            Integer num = this.e;
            if (num != null && num.intValue() == 1) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            Map<String, String> map = this.j;
            map.put("is_fitscreen", "0");
            if (z) {
                str2 = "follow";
            } else {
                str2 = "follow_cancel";
            }
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", str5);
            eventMapBuilder.appendParam("group_id", aweme7.getAid());
            eventMapBuilder.appendParam("author_id", aweme7.getAuthorUid());
            eventMapBuilder.appendParam("to_user_id", str);
            eventMapBuilder.appendParam("enter_method", str7);
            eventMapBuilder.appendParam("search_id", str6);
            eventMapBuilder.appendParam("is_landscape_first", i2);
            eventMapBuilder.appendParam("is_landscape_status", 1);
            eventMapBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme7)));
            String mixId = aweme7.getMixId();
            if (mixId == null) {
                mixId = "";
            }
            eventMapBuilder.appendParam("compilation_id", mixId);
            eventMapBuilder.appendParam("g_duration", C16EO.LJ(aweme7));
            MixStruct mixInfo = aweme7.getMixInfo();
            if (mixInfo != null && (mixStatisStruct = mixInfo.statis) != null && (string = Long.valueOf(mixStatisStruct.currentEpisode).toString()) != null) {
                str4 = string;
            }
            eventMapBuilder.appendParam("compilation_order", str4);
            eventMapBuilder.appendParam(C1694610u5g.LIZIZ.LJIILL(aweme7));
            eventMapBuilder.appendParam(map);
            if (C1693080u3D.LJIIJJI(aweme7)) {
                ILongVideoPlusService.LIZ.getClass();
                eventMapBuilder.appendParam((Map<? extends String, ? extends String>) ILongVideoPlusService.Companion.LIZ().LJIJJ(null, aweme7, str5));
            }
            if (Intrinsics.areEqual(str5, "homepage_mediumvideo_landscape_mode")) {
                eventMapBuilder.appendParam(MLVideoCommonMobExtentionsKt.LJFF(aweme7, "homepage_mediumvideo_detail"));
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logFollow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;)V", "0");
            interfaceC19319110bKLIZJ.LJIIIZ(this);
            C19358810hj c19358810hj = new C19358810hj();
            c19358810hj.LIZJ(authorUid);
            c19358810hj.LIZIZ(secUid2);
            C19358710hi c19358710hi = c19358810hj.LIZ;
            c19358710hi.LIZJ = i;
            c19358710hi.LJIIJJI = i;
            c19358710hi.LJI = this.b;
            c19358710hi.LIZLLL = this.g;
            c19358710hi.LJ = this.h;
            interfaceC19319110bKLIZJ.LJIIZILJ(c19358810hj.LIZ());
        }
        this.f.invoke();
    }

    public final void LIZ(Aweme aweme, CoCreatorStruct coCreatorStruct) {
        String authorUid;
        this.l = aweme;
        this.k = coCreatorStruct;
        int followStatus = 3;
        if (coCreatorStruct != null) {
            if (TextUtils.equals(coCreatorStruct.uid, AccountProxyService.userService().getCurUserId())) {
                LIZLLL(3);
                return;
            } else {
                LIZLLL(coCreatorStruct.followStatus);
                return;
            }
        }
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        if (TextUtils.equals(authorUid, AccountProxyService.userService().getCurUserId())) {
            LIZLLL(3);
            return;
        }
        if (aweme != null) {
            followStatus = aweme.getFollowStatus();
        }
        LIZLLL(followStatus);
    }

    public /* synthetic */ AbstractC2295308sG(Context context, String str, String str2, View view, Integer num, Function0 function0, int i, int i2, String str3) {
        this(context, str, str2, view, num, function0, i, i2, str3, new LinkedHashMap());
    }

    public AbstractC2295308sG(Context mContext, String mEventType, String mEnterMethod, View containerView, Integer num, Function0 onFollow, int i, int i2, String fromPage, Map extra) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        Intrinsics.checkNotNullParameter(mEnterMethod, "mEnterMethod");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(onFollow, "onFollow");
        Intrinsics.checkNotNullParameter(fromPage, "fromPage");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.a = mContext;
        this.b = mEventType;
        this.c = "";
        this.d = mEnterMethod;
        this.e = num;
        this.f = onFollow;
        this.g = i;
        this.h = i2;
        this.i = fromPage;
        this.j = extra;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(containerView, new ACListenerS42S0100000_4(this, 395));
        EventBusWrapper.register(this);
    }
}
