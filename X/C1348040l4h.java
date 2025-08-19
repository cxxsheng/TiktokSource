package X;

import Y.AConsumerS115S0100000_28;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.DspApiHelper;
import com.ss.android.ugc.aweme.dsp.IDspHelper;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.entrance.DspHelper;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.external.RequestParam;
import com.ss.android.ugc.aweme.external.RequestType;
import com.ss.android.ugc.aweme.miniluna.idl.media.MediaResourceType;
import com.ss.android.ugc.aweme.music.model.MatchedSongStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicDiversion;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS129S0101000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0l4h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1348040l4h {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(FragmentActivity context, MatchedSongStruct matchedSongStruct, MusicDetailFragmentData pageData) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        if (matchedSongStruct != null && matchedSongStruct.getFullClipId() != null) {
            String string = context.getString(R.string.__res_0x7f115fdf);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            PageParam pageParam = new PageParam();
            String string2 = context.getString(R.string.__res_0x7f115fe1);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            pageParam.buildPageTitle(string2);
            int i3 = 0;
            pageParam.buildEnableShoot(false);
            int i4 = 1;
            pageParam.buildEnablePreload(true);
            pageParam.buildEnableDialogSplit(true);
            pageParam.buildReleaseWhenExit(true);
            pageParam.buildCollectionSucceedToastString(string);
            String fullClipId = matchedSongStruct.getFullClipId();
            RequestParam requestParam = new RequestParam();
            requestParam.buildMusicId(fullClipId);
            requestParam.buildScene(1);
            requestParam.buildRequestType(RequestType.MusicDetail);
            requestParam.buildDspScene(DspScene.MUSIC_DETAIL_FULL_SONG);
            MobParam mobParam = new MobParam();
            mobParam.buildEnterFrom("w_song_detail");
            mobParam.buildEnterMethod("single_song");
            mobParam.buildPageName("w_song_detail");
            mobParam.buildQueueName("recommend");
            mobParam.buildPreviousPage("single_song");
            mobParam.buildActionSheetName("w_song_detail");
            InterfaceC2195991AqI interfaceC2195991AqI = new InterfaceC2195991AqI() { // from class: X.0l4i
                public final /* synthetic */ CompositeDisposable a = null;

                @Override // X.InterfaceC2195991AqI
                public final boolean rq0(int i5, String str, WeakReference weakReference) {
                    Disposable disposableSubscribe = DspApiHelper.createIDspApiHelperbyMonsterPlugin(false).LJIIJ(i5, 0, str, "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(weakReference, (WeakReference<InterfaceC1348060l4j>) 265), 71), new AConsumerS115S0100000_28((Function1) new ALambdaS129S0101000_28(weakReference, (WeakReference<InterfaceC1348060l4j>) i5, 8), 71));
                    CompositeDisposable compositeDisposable = this.a;
                    if (compositeDisposable != null) {
                        compositeDisposable.add(disposableSubscribe);
                        return true;
                    }
                    return true;
                }
            };
            DspParam.CREATOR.getClass();
            C2193291Alw c2193291Alw = new C2193291Alw();
            c2193291Alw.LIZ(mobParam);
            c2193291Alw.LIZIZ(pageParam);
            c2193291Alw.LIZJ(requestParam);
            IDspHelper.DefaultImpls.openDspPlayPage$default(DspHelper.LJIIJ(), context, null, interfaceC2195991AqI, null, new DspParam(c2193291Alw), false, 32, null);
            if (TextUtils.equals(matchedSongStruct.getDspName(), "douyin")) {
                i = 1;
            } else if (TextUtils.equals(matchedSongStruct.getDspName(), "migu")) {
                i = 2;
            } else {
                i = -1;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("meta_song_id", matchedSongStruct.getSourceId());
            eventMapBuilderNewBuilder.appendParam("enter_from", "single_song");
            eventMapBuilderNewBuilder.appendParam("enter_method", "single_song");
            eventMapBuilderNewBuilder.appendParam("copyright_app_flag", i);
            C781850Uey.LIZIZ("search_params", pageData.getSearchParams(), eventMapBuilderNewBuilder);
            C781850Uey.LIZIZ("music_id", pageData.getMusicId(), eventMapBuilderNewBuilder);
            C781850Uey.LIZIZ("group_id", pageData.getGroupId(), eventMapBuilderNewBuilder);
            C781850Uey.LIZIZ("ticker_icon_type", pageData.getTickerIconType(), eventMapBuilderNewBuilder);
            if (pageData.getCandidateMusic() == null) {
                i4 = 0;
            }
            eventMapBuilderNewBuilder.appendParam("is_similar_music", i4);
            Boolean boolIsPromote = pageData.isPromote();
            if (boolIsPromote != null) {
                i2 = ObjectExtKt.toInt(boolIsPromote.booleanValue());
            } else {
                i2 = 0;
            }
            eventMapBuilderNewBuilder.appendParam("is_promote", i2);
            Boolean boolIsHighFollow = pageData.isHighFollow();
            if (boolIsHighFollow != null) {
                i3 = ObjectExtKt.toInt(boolIsHighFollow.booleanValue());
            }
            eventMapBuilderNewBuilder.appendParam("is_high_follow", i3);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_full_song_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.utils.MusicExportUtils", "com.ss.android.ugc.aweme.music.utils.MusicExportUtils", "startNativeDspActivity", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/music/model/MatchedSongStruct;Lcom/ss/android/ugc/aweme/music/pagedata/MusicDetailFragmentData;Lio/reactivex/disposables/CompositeDisposable;)V", "0");
        }
    }

    public static void LIZIZ(FragmentActivity context, MusicDetailFragmentData pageData, String str, String str2, Integer num) {
        String tickerIconType;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        if (!TextUtils.isEmpty(str)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_name");
            eventMapBuilderNewBuilder.appendParam("to_user_id", str);
            eventMapBuilderNewBuilder.appendParam("relation_tag", num);
            eventMapBuilderNewBuilder.appendParam("enter_from", "single_song");
            eventMapBuilderNewBuilder.appendParam("from_group_id", pageData.getAwemeId());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.utils.MusicExportUtils", "com.ss.android.ugc.aweme.music.utils.MusicExportUtils", "openAuthorPage", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/music/pagedata/MusicDetailFragmentData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "0");
            if (pageData.getTickerIconType() != null) {
                tickerIconType = pageData.getTickerIconType();
            } else {
                tickerIconType = "";
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://user/profile/");
            smartRouteBuildRoute.withParam("id", str);
            smartRouteBuildRoute.withParam("sec_user_id", str2);
            smartRouteBuildRoute.withParam("enter_from", "single_song");
            smartRouteBuildRoute.withParam("enter_method", "click_name");
            if (pageData.isMixUser()) {
                i = 1;
            } else {
                i = 2;
            }
            smartRouteBuildRoute.withParam("is_mix_user", i);
            smartRouteBuildRoute.withParam("ticker_icon_type", tickerIconType);
            smartRouteBuildRoute.open(10086);
        }
    }

    public static void LIZLLL(Context context, Music music, MusicDetailFragmentData pageData, EnterMiniMethod enterMiniMethod, Integer num) {
        String lunaSongId;
        Object objCreateFailure;
        String lunaSongId2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(enterMiniMethod, "enterMiniMethod");
        String string = context.getString(R.string.__res_0x7f115fdf);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        PageParam pageParam = new PageParam();
        String string2 = context.getString(R.string.__res_0x7f115fe1);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        pageParam.buildPageTitle(string2);
        pageParam.buildEnableShoot(false);
        pageParam.buildEnablePreload(true);
        pageParam.buildEnableDialogSplit(true);
        pageParam.buildReleaseWhenExit(true);
        pageParam.buildCollectionSucceedToastString(string);
        RequestParam requestParam = new RequestParam();
        requestParam.buildMusicId(music.getMid());
        requestParam.buildScene(1);
        requestParam.buildRequestType(RequestType.MusicDetail);
        requestParam.buildDspScene(DspScene.MUSIC_DETAIL_FULL_SONG);
        MobParam mobParam = new MobParam();
        mobParam.buildEnterFrom("w_song_detail");
        mobParam.buildEnterMethod("single_song");
        mobParam.buildPageName("w_song_detail");
        mobParam.buildQueueName("recommend");
        mobParam.buildPreviousPage("single_song");
        MusicDiversion musicDiversion = music.musicDiversion;
        String lunaSongId3 = null;
        if (musicDiversion != null) {
            lunaSongId = musicDiversion.getLunaSongId();
        } else {
            lunaSongId = null;
        }
        mobParam.buildMiniLunaEnterData(new MiniLunaEnterData("music_detail", enterMiniMethod, lunaSongId, pageData.getAwemeId()));
        mobParam.buildActionSheetName("w_song_detail");
        try {
            String extra = music.getExtra();
            if (extra != null) {
                objCreateFailure = JSONObjectProtectorUtils.getString(new JSONObject(extra), "rec_extra");
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.ut.mus76", "stnatmilunac", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        MusicDiversion musicDiversion2 = music.musicDiversion;
        if (musicDiversion2 != null) {
            lunaSongId2 = musicDiversion2.getLunaSongId();
        } else {
            lunaSongId2 = null;
        }
        DiversionEntranceParam diversionEntranceParam = new DiversionEntranceParam(lunaSongId2, null, null, null, false, AnonymousClass0206.LIZ(enterMiniMethod), str, null, null, 3454);
        diversionEntranceParam.LIZIZ("from_music_id", music.getMid());
        diversionEntranceParam.LIZIZ("from_scene_name", "music_detail");
        diversionEntranceParam.l.putAll(C633002Sf.LIZLLL(music));
        Long lValueOf = Long.valueOf(music.clipMaterialId);
        if (lValueOf.longValue() > 0) {
            diversionEntranceParam.LIZIZ("material_id", String.valueOf(lValueOf.longValue()));
        }
        if (num != null) {
            diversionEntranceParam.LIZIZ("show_rank", String.valueOf(num.intValue()));
        }
        DspParam.CREATOR.getClass();
        C2193291Alw c2193291Alw = new C2193291Alw();
        c2193291Alw.LIZ(mobParam);
        c2193291Alw.LIZIZ(pageParam);
        c2193291Alw.LIZJ(requestParam);
        c2193291Alw.LIZJ = diversionEntranceParam;
        DspParam dspParam = new DspParam(c2193291Alw);
        IDspHelper iDspHelperLJIIJ = DspHelper.LJIIJ();
        TabInfo tabInfo = TabInfo.DSP_GUESS_LIKE;
        MusicDiversion musicDiversion3 = music.musicDiversion;
        if (musicDiversion3 != null) {
            lunaSongId3 = musicDiversion3.getLunaSongId();
        }
        iDspHelperLJIIJ.LIZLLL(context, null, null, null, tabInfo, null, dspParam, true, lunaSongId3, MediaResourceType.TRACK, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x0290 A[PHI: r29
      0x0290: PHI (r29v4 java.lang.String) = (r29v1 java.lang.String), (r29v5 java.lang.String) binds: [B:145:0x028e, B:143:0x028a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0296 A[PHI: r29
      0x0296: PHI (r29v3 java.lang.String) = (r29v1 java.lang.String), (r29v4 java.lang.String) binds: [B:145:0x028e, B:147:0x0294] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0176 A[PHI: r46
      0x0176: PHI (r46v7 java.lang.String) = (r46v0 java.lang.String), (r46v8 java.lang.String) binds: [B:90:0x0174, B:88:0x0170] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x017c A[PHI: r46
      0x017c: PHI (r46v6 java.lang.String) = (r46v0 java.lang.String), (r46v7 java.lang.String) binds: [B:90:0x0174, B:92:0x017a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(androidx.fragment.app.FragmentActivity r47, com.ss.android.ugc.aweme.music.model.Music r48, com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene r49, com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene r50, com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData r51, java.lang.String r52, X.C1345790l14 r53, java.lang.Integer r54, int r55) {
        /*
            Method dump skipped, instructions count: 913
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1348040l4h.LIZ(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.music.model.Music, com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene, com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene, com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData, java.lang.String, X.0l14, java.lang.Integer, int):void");
    }
}
