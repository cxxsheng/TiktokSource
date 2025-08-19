package Y;

import X.AnonymousClass0843;
import X.AnonymousClass0845;
import X.C1231980i3V;
import X.C1295400jhn;
import X.C1295790jiQ;
import X.C1295830jiU;
import X.C1295840jiV;
import X.C1776250wDM;
import X.C19512111Fk;
import X.C1A6Y;
import X.C1G59;
import X.C2376851HuK;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.pitaya.api.PitayaProxy;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.ss.android.http.legacy.client.HttpResponseException;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commercialize.log.RawURLGetter;
import com.ss.android.ugc.aweme.commercialize.track.RawURLGetter;
import com.ss.android.ugc.aweme.experiment.CommentPreloadOptAB;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import com.ss.android.ugc.aweme.main.manager.EnterHomeTrigger;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.MiniAppShareDouyinBgmSplitInfo;
import com.ss.android.ugc.aweme.shortvideo.cut.VEMediaParserFrameProviderImpl;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.MiniAppShareBgmViewModel;
import com.ss.android.ugc.aweme.store.TaskRecord;
import com.xiaomi.mipush.sdk.Constants;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ACallableS17S1100000_27 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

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
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS17S1100000_27 aCallableS17S1100000_27) {
        PitayaProxy.onAppLogEvent(aCallableS17S1100000_27.s0, (JSONObject) aCallableS17S1100000_27.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS17S1100000_27 aCallableS17S1100000_27) {
        C1295830jiU c1295830jiULIZIZ = ((C1295790jiQ) ((VEMediaParserFrameProviderImpl) aCallableS17S1100000_27.l1).f.getValue()).LIZIZ(aCallableS17S1100000_27.s0);
        if (c1295830jiULIZIZ != null) {
            return c1295830jiULIZIZ.LIZJ;
        }
        return null;
    }

    public static final Object call$5(ACallableS17S1100000_27 aCallableS17S1100000_27) {
        C1295830jiU c1295830jiULIZIZ = ((C1295790jiQ) ((C1295840jiV) aCallableS17S1100000_27.l1).g.getValue()).LIZIZ(aCallableS17S1100000_27.s0);
        if (c1295830jiULIZIZ != null) {
            return c1295830jiULIZIZ.LIZJ;
        }
        return null;
    }

    public static final Object call$4(ACallableS17S1100000_27 aCallableS17S1100000_27) throws ProtocolException {
        try {
            URLConnection uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(aCallableS17S1100000_27.s0));
            Intrinsics.checkNotNull(uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection;
            httpURLConnection.setRequestMethod("GET");
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "accept", "*/*");
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "connection", "Keep-Alive");
            httpURLConnection.setInstanceFollowRedirects(false);
            String path = new URL(httpURLConnection.getHeaderField("location")).getPath();
            httpURLConnection.disconnect();
            Intrinsics.checkNotNull(path);
            MiniAppShareDouyinBgmSplitInfo miniAppShareDouyinBgmSplitInfo = MiniAppShareDouyinBgmSplitInfo.INSTANCE;
            return ((String[]) StringsKt__StringsKt.split$default((CharSequence) path, new String[]{miniAppShareDouyinBgmSplitInfo.getRegex()}, false, 0, 6, (Object) null).toArray(new String[0]))[miniAppShareDouyinBgmSplitInfo.getIndex()];
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.sce.MiniAppShareBgmViewModel$fetchMusicByShortUrl$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            ((MiniAppShareBgmViewModel) aCallableS17S1100000_27.l1).cl1(500004);
            C1G59.LJIIIZ(C1776250wDM.LIZIZ, e);
            return null;
        }
    }

    public static final Object call$7(ACallableS17S1100000_27 aCallableS17S1100000_27) {
        if (!CommentPreloadOptAB.LIZLLL) {
            Aweme aweme = (Aweme) aCallableS17S1100000_27.l1;
            String str = aCallableS17S1100000_27.s0;
            if (aweme.getPreload().commentPreload >= 0) {
                C1231980i3V c1231980i3VLIZ = C1231980i3V.LIZ();
                int i = aweme.getPreload().commentPreload * 1000;
                CommentService.LIZ.getClass();
                c1231980i3VLIZ.LIZIZ(new TaskRecord(aweme, i, str, CommentServiceImpl.LLLL().LLJLIL()));
            }
        }
        Aweme aweme2 = (Aweme) aCallableS17S1100000_27.l1;
        if (aweme2.getPreload().profilePreload >= 0) {
            C1231980i3V c1231980i3VLIZ2 = C1231980i3V.LIZ();
            int i2 = aweme2.getPreload().profilePreload;
            C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
            c1231980i3VLIZ2.LIZIZ(new TaskRecord(aweme2, i2, "", c19512111Fk.getProfileLocalStoreType()));
            C1231980i3V.LIZ().LIZIZ(new TaskRecord(aweme2, aweme2.getPreload().profilePreload, "", c19512111Fk.getPostLocalStoreType()));
            return null;
        }
        return null;
    }

    public static final Object call$1(ACallableS17S1100000_27 aCallableS17S1100000_27) throws ExecutionException, InterruptedException {
        boolean z;
        List<C1A6Y> listMutableListOf;
        String strLIZ = RawURLGetter.LIZ();
        if (strLIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            listMutableListOf = null;
        } else {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C2376851HuK("User-Agent", strLIZ));
        }
        ArrayList arrayList = new ArrayList();
        if (listMutableListOf != null) {
            for (C1A6Y c1a6y : listMutableListOf) {
                arrayList.add(new Header(c1a6y.getName(), c1a6y.getValue()));
            }
        }
        try {
            ((RawURLGetter.RawUrlApi) RawURLGetter.LIZ.getValue()).doGet(aCallableS17S1100000_27.s0, arrayList).get();
            RawURLGetter.LIZIZ((AnonymousClass0843) aCallableS17S1100000_27.l1, CameraPositionSearchWaitTime.DEFAULT, true, null);
        } catch (CronetIOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.RawURLGetter$submit$2", "cal", "com/bytedance/frameworks/baselib/network/http/cronet/impl/CronetIOException", ProfileManager.VERSION);
            Lazy lazy = RawURLGetter.LIZ;
            RawURLGetter.LIZIZ((AnonymousClass0843) aCallableS17S1100000_27.l1, e.getStatusCode(), false, e);
        } catch (HttpResponseException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.log.RawURLGetter$submit$2", "cal", "com/ss/android/http/legacy/client/HttpResponseException", ProfileManager.VERSION);
            Lazy lazy2 = RawURLGetter.LIZ;
            RawURLGetter.LIZIZ((AnonymousClass0843) aCallableS17S1100000_27.l1, e2.getStatusCode(), false, e2);
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com1.log.RawURLGetter$submit$2", "cal", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy3 = RawURLGetter.LIZ;
            RawURLGetter.LIZIZ((AnonymousClass0843) aCallableS17S1100000_27.l1, 0, false, e3);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS17S1100000_27 aCallableS17S1100000_27) throws ExecutionException, InterruptedException {
        boolean z;
        List<C1A6Y> listMutableListOf;
        String strLIZ = com.ss.android.ugc.aweme.commercialize.track.RawURLGetter.LIZ();
        if (strLIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            listMutableListOf = null;
        } else {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C2376851HuK("User-Agent", strLIZ));
        }
        ArrayList arrayList = new ArrayList();
        if (listMutableListOf != null) {
            for (C1A6Y c1a6y : listMutableListOf) {
                arrayList.add(new Header(c1a6y.getName(), c1a6y.getValue()));
            }
        }
        try {
            ((RawURLGetter.RawUrlApi) com.ss.android.ugc.aweme.commercialize.track.RawURLGetter.LIZ.getValue()).doGet(aCallableS17S1100000_27.s0, arrayList).get();
            com.ss.android.ugc.aweme.commercialize.track.RawURLGetter.LIZIZ((AnonymousClass0845) aCallableS17S1100000_27.l1, CameraPositionSearchWaitTime.DEFAULT, true, null);
        } catch (HttpResponseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.tr.RawURLGetter$submit$2", "cal", "com/ss/android/http/legacy/client/HttpResponseException", ProfileManager.VERSION);
            Lazy lazy = com.ss.android.ugc.aweme.commercialize.track.RawURLGetter.LIZ;
            com.ss.android.ugc.aweme.commercialize.track.RawURLGetter.LIZIZ((AnonymousClass0845) aCallableS17S1100000_27.l1, e.getStatusCode(), false, e);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.tr.RawURLGetter$submit$2", "cal", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy2 = com.ss.android.ugc.aweme.commercialize.track.RawURLGetter.LIZ;
            com.ss.android.ugc.aweme.commercialize.track.RawURLGetter.LIZIZ((AnonymousClass0845) aCallableS17S1100000_27.l1, C1295400jhn.LIZIZ.LIZIZ(e2), false, e2);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS17S1100000_27 aCallableS17S1100000_27) {
        String str = aCallableS17S1100000_27.s0;
        Aweme aweme = (Aweme) aCallableS17S1100000_27.l1;
        try {
            if (TextUtils.equals(str, "homepage_hot") && (!((MainTabPreferences) HomeSpManager.getSP(AppContextManager.INSTANCE.getApplicationContext(), MainTabPreferences.class)).getShouldShowPrivacyPolicyDialog(true)) && AccountProxyService.userService() != null) {
                if (!AccountProxyService.userService().isLogin() || !TextUtils.equals(aweme.getAuthorUid(), AccountProxyService.userService().getCurUserId())) {
                    IExternalService.Companion companion = IExternalService.Companion;
                    if (companion.getOrDefault().specialPlusServiceV2().enableSpecialPlusV2() <= 0) {
                        ISpecialPlusService iSpecialPlusServiceSpecialPlusService = companion.getOrDefault().specialPlusService();
                        if (iSpecialPlusServiceSpecialPlusService != null && iSpecialPlusServiceSpecialPlusService.shouldShowSpecialPlus()) {
                            List<String> specialPlusEffectList = iSpecialPlusServiceSpecialPlusService.getSpecialPlusEffectList();
                            String stickerIDs = aweme.getStickerIDs();
                            if (!CollectionUtils.isEmpty(specialPlusEffectList) && !TextUtils.isEmpty(stickerIDs)) {
                                String[] strArrSplit = stickerIDs.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                for (String str2 : strArrSplit) {
                                    if (specialPlusEffectList.contains(str2)) {
                                        List<String> listLJI = PopViewManager.LJI(EnterHomeTrigger.LIZ);
                                        if (!listLJI.contains("KtvUserGuideRegistry")) {
                                            if (!listLJI.contains("PublishImagesUserGuideRegistry")) {
                                                return "show";
                                            }
                                            return LiveAudienceAvatarConfig.DEFAULT;
                                        }
                                        return LiveAudienceAvatarConfig.DEFAULT;
                                    }
                                }
                                return LiveAudienceAvatarConfig.DEFAULT;
                            }
                            return LiveAudienceAvatarConfig.DEFAULT;
                        }
                        return "hide";
                    }
                    return LiveAudienceAvatarConfig.DEFAULT;
                }
                return LiveAudienceAvatarConfig.DEFAULT;
            }
            return LiveAudienceAvatarConfig.DEFAULT;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.uti.vid9", "lam7sspeplu2", "java/lang/Throwable", ProfileManager.VERSION);
            return LiveAudienceAvatarConfig.DEFAULT;
        }
    }

    public ACallableS17S1100000_27(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
