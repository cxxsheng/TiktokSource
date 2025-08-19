package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiment.FirstVideoUseJpegOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.ui.musiccover.MusicCoverView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailActivityDataProxy;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.TTSAndVCRefIDsModel;
import com.ss.ugc.aweme.AudioStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0l3n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1347480l3n {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJ(Aweme aweme) {
        if (aweme != null && C427410Gie.LIZ() && aweme.getMusicEditStatus() == 2) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(Aweme aweme) {
        if (aweme != null && C427410Gie.LIZ()) {
            C1347650l44.LIZ.getClass();
            if (C1347650l44.LIZIZ(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZIZ(C1338700kpd builder, Aweme aweme) {
        Video video;
        AudioStruct audioStruct;
        Intrinsics.checkNotNullParameter(builder, "builder");
        C1348200l4x.LIZ.getClass();
        MusicModel musicModelLIZIZ = C1348200l4x.LIZIZ(aweme);
        if (aweme != null && (video = aweme.getVideo()) != null && (audioStruct = video.audio) != null && musicModelLIZIZ != null) {
            builder.LJIIIZ(musicModelLIZIZ);
            builder.LJIJI(audioStruct.defaultEnableOriginSound);
        }
    }

    public static boolean LJI(Aweme aweme, Music music) {
        if (aweme == null) {
            return false;
        }
        C1347650l44.LIZ.getClass();
        if (C1347650l44.LIZ(aweme) || ABManager.getInstance().getIntValue(true, "ban_music_enter_similar_music_detail", 31744, 0) != 1 || music == null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C1338700kpd r5, com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r4 = 0
            if (r6 == 0) goto L4f
            int r1 = r6.getAwemeType()
            r0 = 51
            if (r1 != r0) goto L4f
        L10:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r6.duetOriginItem
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.duetOriginItem
            if (r0 == 0) goto L1e
            java.lang.Boolean r0 = r0.duetAggregateInMusicTab
            if (r0 == 0) goto L1e
            boolean r4 = r0.booleanValue()
        L1e:
            r6 = r1
            if (r6 == 0) goto L4e
        L21:
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r0 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            r0.LLIIIZ(r6)
            java.lang.String r3 = r6.getAid()
            if (r3 == 0) goto L3e
            android.os.Bundle r2 = r5.LIZ
            X.0kfW r0 = com.ss.android.ugc.aweme.music.pagedata.MusicDetailActivityDataProxy.Companion
            r0.getClass()
            java.lang.String[] r1 = com.ss.android.ugc.aweme.music.pagedata.MusicDetailActivityDataProxy.intentKeys
            r0 = 28
            r0 = r1[r0]
            r2.putString(r0, r3)
        L3e:
            android.os.Bundle r2 = r5.LIZ
            X.0kfW r0 = com.ss.android.ugc.aweme.music.pagedata.MusicDetailActivityDataProxy.Companion
            r0.getClass()
            java.lang.String[] r1 = com.ss.android.ugc.aweme.music.pagedata.MusicDetailActivityDataProxy.intentKeys
            r0 = 29
            r0 = r1[r0]
            r2.putBoolean(r0, r4)
        L4e:
            return
        L4f:
            boolean r0 = X.C21629519e6.LJJJI(r6)
            if (r0 == 0) goto L58
            if (r6 == 0) goto L4e
            goto L10
        L58:
            if (r6 == 0) goto L4e
            java.lang.Boolean r0 = r6.duetAggregateInMusicTab
            if (r0 == 0) goto L21
            boolean r4 = r0.booleanValue()
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1347480l3n.LIZ(X.0kpd, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public static void LIZJ(C1338700kpd c1338700kpd, Aweme aweme) {
        if (aweme != null) {
            TTSAndVCRefIDsModel tTSAndVCRefIDsModel = new TTSAndVCRefIDsModel(null, null, null, null);
            List<String> ttsVoiceIDs = aweme.getTtsVoiceIDs();
            if (ttsVoiceIDs != null && (!ttsVoiceIDs.isEmpty())) {
                tTSAndVCRefIDsModel.setTtsVoiceIDs(new ArrayList<>(ttsVoiceIDs));
            }
            List<String> ttsVoiceRefIDs = aweme.getTtsVoiceRefIDs();
            if (ttsVoiceRefIDs != null && (!ttsVoiceRefIDs.isEmpty())) {
                tTSAndVCRefIDsModel.setTtsVoiceRefIDs(new ArrayList<>(ttsVoiceRefIDs));
            }
            List<String> vcVoiceIDs = aweme.getVcVoiceIDs();
            if (vcVoiceIDs != null && (!vcVoiceIDs.isEmpty())) {
                tTSAndVCRefIDsModel.setVcVoiceIDs(new ArrayList<>(vcVoiceIDs));
            }
            List<String> vcVoiceRefIDs = aweme.getVcVoiceRefIDs();
            if (vcVoiceRefIDs != null && (!vcVoiceRefIDs.isEmpty())) {
                tTSAndVCRefIDsModel.setVcVoiceRefIDs(new ArrayList<>(vcVoiceRefIDs));
            }
            Bundle bundle = c1338700kpd.LIZ;
            MusicDetailActivityDataProxy.Companion.getClass();
            bundle.putSerializable(MusicDetailActivityDataProxy.intentKeys[40], tTSAndVCRefIDsModel);
        }
    }

    public static void LJIIIIZZ(String clickType, String awemeId, String enterFrom) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("click_type", clickType);
        eventMapBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilder.appendParam("group_id", awemeId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("music_copyright_popup_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.helper.MusicCoverUtils", "com.ss.android.ugc.aweme.feed.quick.helper.MusicCoverUtils", "mobMusicCopyrightPopupClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIIZ(Aweme aweme, String eventType, String str) {
        String aid;
        String authorUid;
        Object objValueOf;
        Music music;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        Integer numValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilder.appendParam("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilder.appendParam("author_id", authorUid);
        if (aweme != null && (music = aweme.getMusic()) != null) {
            objValueOf = Long.valueOf(music.getId());
        } else {
            objValueOf = "";
        }
        eventMapBuilder.appendParam("music_id", objValueOf);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        }
        eventMapBuilder.appendParam("aweme_type", numValueOf);
        eventMapBuilder.appendParam("from_prop_id", C16EO.LJJIJIIJIL(aweme));
        eventMapBuilder.appendParam("enter_from", eventType);
        if (str != null) {
            eventMapBuilder.appendParam("not_available_reason", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_music_detail_failed", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.helper.MusicCoverUtils", "com.ss.android.ugc.aweme.feed.quick.helper.MusicCoverUtils", "sendEnterMusicDetailFailedMob", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIJ(String eventType, Aweme aweme, int i) throws JSONException {
        String mid;
        String aid;
        boolean z;
        Music music;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (aweme == null || (music = aweme.getMusic()) == null || (mid = music.getMid()) == null) {
            mid = "";
        }
        JSONObject jSONObject = new JSONObject();
        String aid2 = null;
        try {
            jSONObject.put("music_id", mid);
            jSONObject.put("enter_method", "click_cover");
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            jSONObject.put("group_id", aid);
            if (aweme != null && aweme.isImage()) {
                z = true;
            } else {
                z = false;
            }
            jSONObject.put("is_photo", C427220GiL.LIZ(z));
            jSONObject.put("request_id", C16EO.LJJIIZ(i, aweme));
            String strLJJIFFI = C16EO.LJJIFFI(aweme);
            Intrinsics.checkNotNullExpressionValue(strLJJIFFI, "getPoiId(...)");
            if (strLJJIFFI.length() > 0) {
                jSONObject.put("poi_id", C16EO.LJJIFFI(aweme));
            }
            if (C16EO.LJJJJJ(eventType)) {
                jSONObject.put("poi_type", C16EO.LJJII(aweme));
                jSONObject.put("poi_channel", "");
                jSONObject.put("city_info", C16EO.LJI());
                jSONObject.put("distance_info", C16EO.LJIIIZ(aweme));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.h.mus44", "sensoncovm", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName("song_cover");
        mobClickObtain.setLabelName(eventType);
        if (aweme != null) {
            aid2 = aweme.getAid();
        }
        mobClickObtain.setValue(aid2);
        mobClickObtain.setExtValueString(mid);
        mobClickObtain.setJsonObject(jSONObject);
        MobClickHelper.onEvent(mobClickObtain);
    }

    public static void LIZLLL(MusicCoverView musicCoverView, UrlModel urlModel, int i, int i2) {
        if (musicCoverView != null) {
            if (FirstVideoUseJpegOpt.LIZ()) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZIZ(urlModel, true));
                lightenImageRequestBuilderLoad.resize(i, i2);
                lightenImageRequestBuilderLoad.LJJIZ = true;
                lightenImageRequestBuilderLoad.callerId("VideoMusicCoverView");
                lightenImageRequestBuilderLoad.into(musicCoverView);
                lightenImageRequestBuilderLoad.display(null);
                return;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(urlModel));
            lightenImageRequestBuilderLoad2.resize(i, i2);
            lightenImageRequestBuilderLoad2.LJJIZ = true;
            lightenImageRequestBuilderLoad2.callerId("VideoMusicCoverView");
            lightenImageRequestBuilderLoad2.into(musicCoverView);
            lightenImageRequestBuilderLoad2.display(null);
        }
    }

    public static void LJII(MusicCoverView musicCoverView, UrlModel urlModel, int i, int i2, DummyImageLoadListener dummyImageLoadListener) {
        if (musicCoverView == null) {
            return;
        }
        if (FirstVideoUseJpegOpt.LIZ()) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZIZ(urlModel, true));
            lightenImageRequestBuilderLoad.resize(i, i2);
            lightenImageRequestBuilderLoad.LJJIZ = true;
            lightenImageRequestBuilderLoad.callerId("VideoMusicCoverView");
            lightenImageRequestBuilderLoad.loadBitmap(dummyImageLoadListener);
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(urlModel));
        lightenImageRequestBuilderLoad2.resize(i, i2);
        lightenImageRequestBuilderLoad2.LJJIZ = true;
        lightenImageRequestBuilderLoad2.callerId("VideoMusicCoverView");
        lightenImageRequestBuilderLoad2.loadBitmap(dummyImageLoadListener);
    }
}
