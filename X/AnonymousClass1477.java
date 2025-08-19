package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareCommandParams;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareRoomParams;
import com.ss.android.ugc.aweme.feedliveshare.setting.VoiceTraitSupportSetting;
import com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer;
import com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.HostMsgSynchronizer;
import com.ss.android.ugc.aweme.feedliveshare.viewmodel.FeedShareCommandViewModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.1477, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1477 implements AnonymousClass1475 {
    public static boolean A;
    public static boolean B;
    public static int E;
    public static int F;
    public static String b;
    public static String c;
    public static int d;
    public static C147S e;
    public static C147C f;
    public static C147O g;
    public static C147D h;
    public static int j;
    public static String k;
    public static InterfaceC202542146v<?> l;

    /* renamed from: m, reason: collision with root package name */
    public static BizMsgSynchronizer f4143m;
    public static FeedShareCommandViewModel n;
    public static FeedShareCommandParams o;
    public static C1656760t6d p;
    public static InterfaceC202538146r q;
    public static volatile AnonymousClass1487 r;
    public static InterfaceC202552147f s;

    /* renamed from: t, reason: collision with root package name */
    public static AnonymousClass1478 f4144t;
    public static FeedShareRoomParams u;
    public static boolean v;
    public static boolean x;
    public static int z;
    public static final AnonymousClass1477 a = new AnonymousClass1477();
    public static final C148U i = new C148U();
    public static final C1682510tmA w = C1682510tmA.a;
    public static final C146Y y = C146Y.a;
    public static float C = 1.0f;
    public static AwemeListPanelParams.ShareFeedStreamType D = AwemeListPanelParams.ShareFeedStreamType.RECOMMEND;
    public static final HashMap<String, Integer> G = new HashMap<>();

    public final String LJ() {
        String str = c;
        if (str == null) {
            AnonymousClass1478 anonymousClass1478 = f4144t;
            if (anonymousClass1478 != null) {
                return anonymousClass1478.getRoomId();
            }
            return null;
        }
        return str;
    }

    public final boolean LJIIIIZZ() {
        return C147H.LIZ.LLLIIIIL(d);
    }

    public static String LIZLLL() {
        int i2 = d;
        if (i2 == 10) {
            return "co_play_preview";
        }
        C147H c147h = C147H.LIZ;
        if (c147h.LLLFFI(i2)) {
            return "co_play";
        }
        if (c147h.LLLFF(i2)) {
            return "voip";
        }
        return "none";
    }

    public final boolean LIZIZ() {
        if (((Number) VoiceTraitSupportSetting.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJII() {
        int i2 = d;
        if (i2 == 10 || C147H.LIZ.LLLF(i2)) {
            return true;
        }
        return false;
    }

    public static void LIZJ(List list) {
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            Intrinsics.checkNotNull(it, "null cannot be cast to non-null type kotlin.collections.MutableIterator<com.ss.android.ugc.aweme.feed.model.Aweme?>");
            Iterator itAsMutableIterator = TypeIntrinsics.asMutableIterator(it);
            while (itAsMutableIterator.hasNext()) {
                Aweme aweme = (Aweme) itAsMutableIterator.next();
                if (aweme != null && aweme.getAwemeType() != 6000 && !LJIIJ(aweme)) {
                    itAsMutableIterator.remove();
                }
            }
        }
    }

    public static AwemeListPanelParams.TargetUserType LJFF(User user) {
        String uid;
        String strLJJII;
        List<String> listLJIILL;
        String uid2 = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        AnonymousClass1478 anonymousClass1478 = f4144t;
        if (anonymousClass1478 != null) {
            strLJJII = anonymousClass1478.LJJII();
        } else {
            strLJJII = null;
        }
        if (TextUtils.equals(uid, strLJJII)) {
            return AwemeListPanelParams.TargetUserType.Anchor;
        }
        AnonymousClass1478 anonymousClass14782 = f4144t;
        if (anonymousClass14782 != null && (listLJIILL = anonymousClass14782.LJIILL()) != null) {
            if (user != null) {
                uid2 = user.getUid();
            }
            if (CollectionsKt___CollectionsKt.contains(listLJIILL, uid2)) {
                return AwemeListPanelParams.TargetUserType.Audience;
            }
        }
        return AwemeListPanelParams.TargetUserType.Author;
    }

    public static boolean LJIIIZ(Aweme aweme) {
        if (aweme != null && !aweme.isAd() && !PrivacyPermissionService.LIZIZ.LIZ(aweme) && !aweme.isPaidSeries() && !aweme.isLimitedFreeSeries() && !C1694520u5X.LIZIZ.LJIIJJI(aweme) && !C1693080u3D.LJIIJ(aweme) && !C1691500u0f.LIZIZ.LJIILIIL(aweme) && !C1692490u2G.LIZIZ.LJIIIZ(aweme)) {
            return true;
        }
        return false;
    }

    public final void LJI(InterfaceC202552147f playStateProvider) {
        Intrinsics.checkNotNullParameter(playStateProvider, "playStateProvider");
        BizMsgSynchronizer bizMsgSynchronizer = f4143m;
        if (bizMsgSynchronizer != null) {
            bizMsgSynchronizer.LJIIJJI();
        }
        if (LJIIIIZZ()) {
            f4143m = new HostMsgSynchronizer(playStateProvider);
        } else if (LJII()) {
            f4143m = new C147A(playStateProvider);
        }
        s = playStateProvider;
        BizMsgSynchronizer bizMsgSynchronizer2 = f4143m;
        if (bizMsgSynchronizer2 != null) {
            bizMsgSynchronizer2.LIZIZ();
        }
    }

    public final void LJIIJJI(C1ISG c1isg) {
        boolean zLJIL;
        String strLJJII;
        f4144t = c1isg;
        c1isg.LJJ(true, 12, w);
        AnonymousClass1478 anonymousClass1478 = f4144t;
        if (anonymousClass1478 != null) {
            anonymousClass1478.LJJ(true, 14, y);
        }
        AnonymousClass1478 anonymousClass14782 = f4144t;
        if (anonymousClass14782 != null) {
            zLJIL = anonymousClass14782.LJIL();
        } else {
            zLJIL = false;
        }
        x = zLJIL;
        FeedShareRoomParams feedShareRoomParams = u;
        if (feedShareRoomParams != null) {
            AnonymousClass1478 anonymousClass14783 = f4144t;
            if (anonymousClass14783 != null) {
                strLJJII = anonymousClass14783.LJJII();
            } else {
                strLJJII = null;
            }
            feedShareRoomParams.setHost(Intrinsics.areEqual(strLJJII, AccountProxyService.get().userService().getCurUser().getUid()));
        }
    }

    public static boolean LJIIJ(Aweme aweme) {
        ArrayList<Integer> arrayListLJIILIIL;
        ArrayList<Integer> arrayListLJIILIIL2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!aweme.isLive() && aweme.getVideo() == null) {
            IMLog.LIZJ("!aweme.isLive && aweme.video == null");
            return false;
        }
        AnonymousClass1478 anonymousClass1478 = f4144t;
        if (anonymousClass1478 != null && (arrayListLJIILIIL = anonymousClass1478.LJIILIIL()) != null && arrayListLJIILIIL.contains(Integer.valueOf(aweme.getAwemeType()))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("一起看不支持的视频类型：");
            AnonymousClass1478 anonymousClass14782 = f4144t;
            if (anonymousClass14782 != null) {
                arrayListLJIILIIL2 = anonymousClass14782.LJIILIIL();
            } else {
                arrayListLJIILIIL2 = null;
            }
            sb.append(arrayListLJIILIIL2);
            sb.append(", current awemeType=");
            sb.append(aweme.getAwemeType());
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return false;
        }
        AnonymousClass1478 anonymousClass14783 = f4144t;
        if (anonymousClass14783 != null && anonymousClass14783.LJIJI()) {
            if (aweme.isAd()) {
                return false;
            }
        } else if (CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{68, 2, 107}).contains(Integer.valueOf(aweme.getAwemeType())) || aweme.isAd()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x010c  */
    /* JADX WARN: Type inference failed for: r0v34, types: [T extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(X.C10LS r6) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1477.LJIIL(X.10LS):void");
    }

    public final void LJIILIIL(Function0 callback, boolean z2) {
        FeedShareCommandViewModel feedShareCommandViewModel;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C147O c147o = g;
        if (c147o != null) {
            c147o.LIZ.clear();
        }
        if (LJ() != null && (feedShareCommandViewModel = n) != null) {
            FeedShareCommandViewModel.kl1(feedShareCommandViewModel, z2, callback, 2);
        }
        n = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.InterfaceC202542146v LIZ(java.lang.Integer r15, java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1477.LIZ(java.lang.Integer, java.lang.String):X.146v");
    }

    public static void LJIILJJIL(int i2, Integer num, String str) {
        if (str == null || !C10LK.LJII(num)) {
            return;
        }
        G.put(str, Integer.valueOf(i2));
    }
}
