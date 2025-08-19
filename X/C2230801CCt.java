package X;

import android.app.Activity;
import android.app.Application;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.minigame.merge.miniapp.ad.model.AdType;
import com.ss.android.excitingvideo.ExcitingVideoAd;
import com.ss.android.excitingvideo.IRewardCompleteListener;
import com.ss.android.excitingvideo.model.DialogInfo;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.LiveAd;
import com.ss.android.excitingvideo.sdk.ExcitingVideoConfig;
import com.ss.android.excitingvideo.sdk.ExcitingVideoFragment;
import com.ss.android.excitingvideo.sdk.IDialogInfoListener;
import com.ss.android.excitingvideo.sdk.IFragmentCloseListener;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1CCt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2230801CCt extends C1CD2 implements C1CDQ, IFragmentCloseListener {
    public volatile ExcitingVideoFragment c;
    public boolean d;
    public volatile boolean e;
    public final AtomicBoolean f;
    public boolean g;
    public ArrayList<String> h;
    public int i;
    public C2230781CCr j;
    public C18PZ k;
    public boolean l;

    @Override // X.C1CDQ
    public final AdType getAdType() {
        return AdType.GAME_EXCITING_VIDEO;
    }

    @Override // com.ss.android.excitingvideo.sdk.IFragmentCloseListener
    public final void closeFragment() {
        LJII();
        this.e = false;
    }

    public final FragmentActivity LJFF() {
        Activity activityLIZIZ = LIZIZ();
        if (activityLIZIZ instanceof FragmentActivity) {
            return (FragmentActivity) activityLIZIZ;
        }
        return null;
    }

    @Override // X.C1CDQ
    public final boolean isShowingVideoAd() {
        if (this.d && this.c != null) {
            return true;
        }
        return false;
    }

    @Override // X.C1CDQ
    public final boolean onBackPressed() {
        if (this.d && this.c != null) {
            this.c.onBackPressed();
            return true;
        }
        return false;
    }

    public final void LJIIIZ() {
        if (LIZIZ() != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(LIZIZ()) != (!LIZLLL().getAppInfo().isLandScape())) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(LIZIZ(), !LIZLLL().getAppInfo().isLandScape() ? 1 : 0);
        }
    }

    public final void LJII() {
        FragmentActivity fragmentActivityLJFF = LJFF();
        if (fragmentActivityLJFF == null) {
            return;
        }
        if (this.c != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentActivityLJFF.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(this.c);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            this.c = null;
            this.d = false;
            this.b.onCloseVideoAd();
            C1CD4 c1cd4 = this.a.c;
            if (c1cd4.LIZ != null) {
                c1cd4.LIZ.c.LJIIIZ();
            }
            BdpLogger.i("G_Ad.Video.Impl", "removeVideoFragmentToRoot");
        }
        LJIIIZ();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1CCr] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.1CDN, com.ss.android.excitingvideo.ExcitingVideoListener] */
    public final void LJIIIIZZ(final GameAdModel gameAdModel) throws JSONException {
        gameAdModel.multiMode = this.g;
        gameAdModel.multiRewardMsgArray = this.h;
        gameAdModel.rewardAgainTimes = this.i;
        ExcitingAdParamsModel excitingAdParamsModelLJI = LJI(gameAdModel.adUnitId);
        final BdpAppContext bdpAppContextLIZLLL = LIZLLL();
        final AtomicBoolean atomicBoolean = this.f;
        final ?? r3 = new C2230831CCw(bdpAppContextLIZLLL, atomicBoolean, gameAdModel) { // from class: X.1CDN
            @Override // X.C2230831CCw, com.ss.android.excitingvideo.ExcitingVideoListener
            public final void onSuccess() {
                this.LJIIIZ.e = true;
                super.onSuccess();
            }

            @Override // X.C2230831CCw, com.ss.android.excitingvideo.ExcitingVideoListener
            public final void onError(int i, String str) {
                this.LJIIIZ.e = false;
                super.onError(i, str);
            }
        };
        this.j = new IRewardCompleteListener() { // from class: X.1CCr
            @Override // com.ss.android.excitingvideo.IRewardCompleteListener
            public final void onClose() {
                super.onClose();
            }

            @Override // com.ss.android.excitingvideo.IRewardCompleteListener
            public final void onDestroy() throws JSONException {
                super.onDestroy();
                BdpAppContext bdpAppContextLIZLLL2 = this.LIZJ.LIZLLL();
                GameAdModel gameAdModel2 = gameAdModel;
                String str = gameAdModel2.adUnitId;
                C2230831CCw c2230831CCw = r3;
                int i = c2230831CCw.LJI;
                int i2 = c2230831CCw.LJII;
                int i3 = c2230831CCw.LJIIIIZZ;
                int i4 = c2230831CCw.LJ;
                int i5 = c2230831CCw.LJFF;
                boolean z = gameAdModel2.multiMode;
                int i6 = gameAdModel2.rewardAgainTimes;
                C1805400wyN c1805400wyN = new C1805400wyN(bdpAppContextLIZLLL2);
                c1805400wyN.LIZIZ = "mp_video_ad_exit";
                if (str == null) {
                    str = "";
                }
                c1805400wyN.LIZIZ(str, "ad_unit_id");
                c1805400wyN.LIZIZ(Integer.valueOf(i), "play_time");
                c1805400wyN.LIZIZ(Integer.valueOf(i2), "effect_time");
                c1805400wyN.LIZIZ(Integer.valueOf(i3), "duration");
                c1805400wyN.LIZIZ(Integer.valueOf(i4), "bonus_ad_play_cnt");
                c1805400wyN.LIZIZ(Integer.valueOf(i5), "bonus_ad_play_finish_cnt");
                c1805400wyN.LIZIZ(Integer.valueOf(z ? 1 : 0), "multi_mode");
                c1805400wyN.LIZIZ(Integer.valueOf(i6), "reward_again_times");
                c1805400wyN.LIZ();
                int i7 = r3.LJFF;
                if (i7 > 0) {
                    this.LIZJ.LIZJ().increaseVideoAdPlayFinishCount(i7);
                }
                GameAdModel gameAdModel3 = gameAdModel;
                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                sandboxJsonObject.put("count", Integer.valueOf(r3.LJFF));
                gameAdModel3.onAdStateChanged("close", sandboxJsonObject.toJson());
            }

            @Override // com.ss.android.excitingvideo.IRewardCompleteListener
            public final void onRewardComplete(int i, IRewardCompleteListener.RewardCompleteParams rewardCompleteParams) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRewardComplete  watchTime: ");
                sb.append(rewardCompleteParams.getWatchTime());
                sb.append(" inspireTime: ");
                sb.append(rewardCompleteParams.getInspireTime());
                BdpLogger.i("G_Ad.Video.Impl", StringBuilderCache.release(sb));
            }
        };
        this.k = new C18PZ(this);
        BdpAppContext bdpAppContextLIZLLL2 = LIZLLL();
        String str = gameAdModel.adUnitId;
        C1805400wyN c1805400wyN = new C1805400wyN(bdpAppContextLIZLLL2);
        c1805400wyN.LIZIZ = "mp_video_ad_request";
        if (str == null) {
            str = "";
        }
        c1805400wyN.LIZIZ(str, "ad_unit_id");
        c1805400wyN.LIZIZ("rewarded_video_ad", "ad_type");
        c1805400wyN.LIZ();
        ExcitingVideoAd.requestExcitingVideo(excitingAdParamsModelLJI, r3);
    }

    public final ExcitingAdParamsModel LJI(String str) {
        String str2;
        String appId = LIZLLL().getAppInfo().getAppId();
        Map<String, Object> mpParamsDataMap = LIZJ().getMpParamsDataMap(str);
        ArrayList<String> arrayList = this.h;
        if (arrayList != null && arrayList.size() > 0) {
            str2 = this.h.get(0);
        } else {
            str2 = "";
        }
        mpParamsDataMap.put("reward_again_times", Integer.valueOf(this.i));
        mpParamsDataMap.put("reward_title", str2);
        String str3 = "game";
        mpParamsDataMap.put("environment", "game");
        mpParamsDataMap.put(Constants.APP_ID, appId);
        C2230881CDb c2230881CDb = new C2230881CDb();
        c2230881CDb.LIZ.setCreatorId(LIZLLL().getAppInfo().getTtId());
        c2230881CDb.LIZ.setGroupId(LIZJ().getGroupId());
        c2230881CDb.LIZ.setMpParamsDataMap(mpParamsDataMap);
        c2230881CDb.LIZ.setEnableRewardOneMore(this.g);
        if (!LIZLLL().getAppInfo().isGame()) {
            str3 = "applet";
        }
        c2230881CDb.LIZ.setAdFrom(str3);
        return c2230881CDb.LIZ.build();
    }

    public C2230801CCt(C1CD6 c1cd6, C1CDR c1cdr) {
        super(c1cd6, c1cdr);
        this.f = new AtomicBoolean(false);
        this.g = false;
        this.h = new ArrayList<>();
        this.i = 0;
        this.l = false;
    }

    @Override // X.C1CDQ
    public final void createVideoAd(final GameAdModel gameAdModel, AdCallback adCallback) throws JSONException {
        if (LJFF() == null) {
            adCallback.onNotSupported();
            return;
        }
        final BdpAppContext bdpAppContextLIZLLL = LIZLLL();
        ExcitingVideoAd.setOpenLiveListener(new C192L() { // from class: X.192M
            @Override // com.ss.android.excitingvideo.IOpenLiveListener
            public final boolean isLivePluginEnable() {
                return C0JH5.LIZ.isLivePluginEnable();
            }

            @Override // com.ss.android.excitingvideo.IOpenLiveListener
            public final void openLive(Activity activity, LiveAd liveAd, JSONObject jSONObject) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                String appId = bdpAppContextLIZLLL.getAppInfo().getAppId();
                String uniqueId = bdpAppContextLIZLLL.getAppInfo().getUniqueId();
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "";
                if (liveAd == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(liveAd.getAdJsonObject());
                }
                if (jSONObject != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                }
                BdpPool.execute(BdpTask.TaskType.IO, new C19IF(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, appId, uniqueId));
            }
        });
        this.f.set(false);
        BdpAppContext bdpAppContextLIZLLL2 = LIZLLL();
        String str = gameAdModel.adUnitId;
        C1805400wyN c1805400wyN = new C1805400wyN(bdpAppContextLIZLLL2);
        c1805400wyN.LIZIZ = "mp_video_ad_create";
        if (str == null) {
            str = "";
        }
        c1805400wyN.LIZIZ(str, "ad_unit_id");
        c1805400wyN.LIZ();
        final C1805660wyn c1805660wyn = (C1805660wyn) adCallback;
        C1808260x2z c1808260x2z = new C1808260x2z() { // from class: X.0x38
            @Override // X.C1808260x2z, com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onFailure(int i, int i2, String str2, String str3, Throwable th) throws JSONException {
                c1805660wyn.onFailure(i, i2, str2, str3);
                if (!this.LIZJ.f.getAndSet(true)) {
                    C1808370x3A.LJI(this.LIZJ.LIZLLL(), i, gameAdModel.adUnitId, str3);
                }
            }
        };
        C1CDW c1cdwCheckAdUnitId = LIZJ().checkAdUnitId(gameAdModel.adUnitId, AdType.GAME_EXCITING_VIDEO);
        if (!c1cdwCheckAdUnitId.LIZ) {
            gameAdModel.onAdError(c1cdwCheckAdUnitId.LIZIZ, c1cdwCheckAdUnitId.LIZJ, c1cdwCheckAdUnitId.LIZLLL, c1cdwCheckAdUnitId.LJ);
            c1808260x2z.onFailure(c1cdwCheckAdUnitId.LIZIZ, c1cdwCheckAdUnitId.LIZJ, c1cdwCheckAdUnitId.LIZLLL, c1cdwCheckAdUnitId.LJ);
            C19IB.LIZ(this.b.getAppContext(), -1, true);
            return;
        }
        this.g = gameAdModel.multiMode;
        this.h = gameAdModel.multiRewardMsgArray;
        this.i = gameAdModel.rewardAgainTimes;
        this.l = gameAdModel.progressTip;
        BdpLogger.d("G_Ad.Video.Impl", "createVideoAd", "adUnitId", gameAdModel.adUnitId);
        LJIIIIZZ(gameAdModel);
        adCallback.onSuccess();
    }

    @Override // X.C1CDQ
    public final void LIZ(GameAdModel gameAdModel, final AdCallback adCallback) throws JSONException {
        if (LJFF() == null) {
            adCallback.onNotSupported();
            return;
        }
        C1808260x2z c1808260x2z = new C1808260x2z() { // from class: X.0x34
            @Override // X.C1808260x2z, com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onFailure(int i, int i2, String str, String str2, Throwable th) {
                adCallback.onFailure(i, i2, str, str2);
            }
        };
        C1CDW c1cdwCheckAdUnitId = LIZJ().checkAdUnitId(gameAdModel.adUnitId, AdType.GAME_EXCITING_VIDEO);
        int id = -1;
        if (!c1cdwCheckAdUnitId.LIZ) {
            gameAdModel.onAdError(c1cdwCheckAdUnitId.LIZIZ, c1cdwCheckAdUnitId.LIZJ, c1cdwCheckAdUnitId.LIZLLL, c1cdwCheckAdUnitId.LJ);
            c1808260x2z.onFailure(c1cdwCheckAdUnitId.LIZIZ, c1cdwCheckAdUnitId.LIZJ, c1cdwCheckAdUnitId.LIZLLL, c1cdwCheckAdUnitId.LJ);
            C19IB.LIZ(this.b.getAppContext(), -1, true);
            return;
        }
        BdpLogger.d("G_Ad.Video.Impl", "operateVideoAd", "adUnitId", gameAdModel.adUnitId, "type", gameAdModel.type);
        if (TextUtils.equals(gameAdModel.type, TrackLoadSettingsAtom.TYPE)) {
            if (!this.d) {
                LJIIIIZZ(gameAdModel);
            } else {
                c1808260x2z.onFailure(1003, 19, "U", "There is an Video playing now");
                return;
            }
        } else {
            if (TextUtils.equals(gameAdModel.type, "show")) {
                String str = gameAdModel.adUnitId;
                FragmentActivity fragmentActivityLJFF = LJFF();
                if (fragmentActivityLJFF != null && !isShowingVideoAd() && !this.a.c.LIZ.c.e && this.e && !((ForeBackgroundService) LIZLLL().getService(ForeBackgroundService.class)).isBackground()) {
                    try {
                        final Application application = BdpBaseApp.getApplication();
                        ExcitingVideoAd.setDialogInfoListener(new IDialogInfoListener() { // from class: X.18tj
                            @Override // com.ss.android.excitingvideo.sdk.IDialogInfoListener
                            public final DialogInfo getCustomDialogInfo(int i, String str2) {
                                DialogInfo.Builder builder = new DialogInfo.Builder();
                                if (!TextUtils.isEmpty(str2)) {
                                    builder.setTitle(str2.replaceAll("%d", String.valueOf(i)));
                                } else {
                                    builder.setTitle(application.getString(R.string.__res_0x7f115b3b, Integer.valueOf(i)));
                                }
                                builder.setBitmap(BitmapFactory.decodeResource(application.getResources(), R.drawable.__res_0x7f0847eb));
                                return builder.build();
                            }
                        });
                        if (LIZIZ() != null && !(!LIZLLL().getAppInfo().isLandScape())) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(LIZIZ(), 1);
                        }
                        FragmentManager supportFragmentManager = fragmentActivityLJFF.getSupportFragmentManager();
                        ExcitingVideoConfig excitingVideoConfig = new ExcitingVideoConfig(LJI(str), LJFF(), this.k);
                        excitingVideoConfig.setCloseVideoFragmentListener(this);
                        this.c = ExcitingVideoAd.createRewardVideoAdFragment(excitingVideoConfig, this.j);
                        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                        ViewGroup viewGroupLJ = LJ();
                        if (viewGroupLJ != null) {
                            if (viewGroupLJ.getId() == -1) {
                                viewGroupLJ.setId(R.id.ns2);
                                SceneContextHookUtil.setViewInvokePoint(viewGroupLJ, "com.minigame.merge.miniapphost.ad.GameVideoAdServiceImpl.getVideoAdContainerId()");
                            }
                            id = viewGroupLJ.getId();
                        }
                        fragmentTransactionBeginTransaction.replace(id, this.c, "Merge_Minigame_ExcitingVideoFragment");
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                        LIZJ().increaseVideoAdPlayCount();
                        ExcitingVideoAd.onClickVideoEvent(fragmentActivityLJFF);
                        this.d = true;
                        this.b.onShowVideoAd();
                        C1CD4 c1cd4 = this.a.c;
                        if (c1cd4.LIZ != null) {
                            c1cd4.LIZ.c.LJIIIZ();
                        }
                        BdpLogger.i("G_Ad.Video.Impl", "addVideoFragmentToRoot");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.min1.ad.GameVideoAdServiceImpl", "avifrtroo", "java/lang/Exception", ProfileManager.VERSION);
                        this.d = false;
                        BdpLogger.e("G_Ad.Video.Impl", "addVideoFragmentToRoot error", e);
                        C19IB.LIZ(this.b.getAppContext(), -3, true);
                        LJIIIZ();
                    }
                }
                c1808260x2z.onFailure(1003, 91, "F", "show fail");
                return;
            }
            if (TextUtils.equals(gameAdModel.type, "destroy")) {
                LJII();
            } else {
                c1808260x2z.onFailure(1001, 93, "F", "operate type is invalid");
                return;
            }
        }
        adCallback.onSuccess();
    }
}
