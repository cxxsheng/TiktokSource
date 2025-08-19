package X;

import android.content.Context;
import android.net.Uri;
import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.diversion.api.IDiversionAppService;
import com.ss.android.ugc.aweme.feed.experiment.AppMarketDownloadXiguaSettings;
import com.ss.android.ugc.aweme.feed.experiment.XiguaDialogCancelableSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19NP, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19NP implements InterfaceC23483091y {
    public final AnonymousClass0921 LIZ;
    public Aweme LIZIZ;
    public final IDiversionAppService LIZJ;

    public static String LIZLLL(boolean z) {
        if (!Process.is64Bit() && z) {
            return "https://ugapk.com/JuLcC";
        }
        return "https://ugapk.com/3sGm";
    }

    public C19NP(AnonymousClass0921 builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder;
        IDiversionAppService.LIZ.getClass();
        this.LIZJ = C8298035x.LIZ();
    }

    public final EventMapBuilder LIZIZ(String str) {
        String aid;
        long j;
        String str2;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        String str3;
        LVideoBriefStruct lVideoBriefStruct2;
        EpisodeInfoStructNew episodeInfoStructNew;
        LVideoBriefStruct lVideoBriefStruct3;
        EpisodeInfoStructNew episodeInfoStructNew2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ.LIZIZ);
        Aweme aweme = this.LIZIZ;
        String str4 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.LIZIZ;
        if (aweme2 != null && (lVideoBriefStruct3 = aweme2.lvideoBrief) != null && (episodeInfoStructNew2 = lVideoBriefStruct3.episodeInfo) != null) {
            j = episodeInfoStructNew2.episodeType;
        } else {
            j = -1;
        }
        eventMapBuilderNewBuilder.appendParam("episode_type", j);
        Aweme aweme3 = this.LIZIZ;
        if (aweme3 == null || (lVideoBriefStruct2 = aweme3.lvideoBrief) == null || (episodeInfoStructNew = lVideoBriefStruct2.episodeInfo) == null || (str2 = episodeInfoStructNew.episodeId) == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("episode_id", str2);
        Aweme aweme4 = this.LIZIZ;
        if (aweme4 != null && (lVideoBriefStruct = aweme4.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (str3 = albumInfoStruct.albumId) != null) {
            str4 = str3;
        }
        eventMapBuilderNewBuilder.appendParam("album_id", str4);
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, this.LIZ.LIZJ);
        eventMapBuilderNewBuilder.appendParam("type", str);
        eventMapBuilderNewBuilder.appendParam("enter_source", "native");
        return eventMapBuilderNewBuilder;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap<java.lang.String, java.lang.String> LIZJ(X.C18DW r6) {
        /*
            r5 = this;
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            X.0921 r0 = r5.LIZ
            java.lang.String r1 = r0.LIZIZ
            java.lang.String r0 = "event_type"
            r3.put(r0, r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LIZIZ
            java.lang.String r2 = ""
            if (r0 == 0) goto L1a
            java.lang.String r1 = r0.getXiguaAuthorUid()
            if (r1 != 0) goto L1b
        L1a:
            r1 = r2
        L1b:
            java.lang.String r0 = "author_id"
            r3.put(r0, r1)
            X.0921 r0 = r5.LIZ
            java.lang.String r1 = r0.LJ
            java.lang.String r0 = "source"
            r3.put(r0, r1)
            java.lang.String r1 = "is_landscape_status"
            java.lang.String r0 = "1"
            r3.put(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LIZIZ
            if (r0 == 0) goto L93
            boolean r1 = r0.isCopyRightLongVideo()
            r0 = 1
            if (r1 != r0) goto L93
        L3b:
            java.lang.String r1 = "eid"
            java.lang.String r4 = "aid"
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LIZIZ
            if (r0 == 0) goto L51
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r0.lvideoBrief
            if (r0 == 0) goto L51
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
            if (r0 == 0) goto L51
            java.lang.String r0 = r0.albumId
            if (r0 != 0) goto L52
        L51:
            r0 = r2
        L52:
            r3.put(r4, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LIZIZ
            if (r0 == 0) goto L66
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r0.lvideoBrief
            if (r0 == 0) goto L66
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r0.episodeInfo
            if (r0 == 0) goto L66
            java.lang.String r0 = r0.episodeId
            if (r0 == 0) goto L66
            r2 = r0
        L66:
            r3.put(r1, r2)
        L69:
            return r3
        L6a:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.LIZLLL
            if (r0 == 0) goto L69
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r0.lvideoBrief
            if (r0 == 0) goto L7a
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
            if (r0 == 0) goto L7a
            java.lang.String r0 = r0.albumId
            if (r0 != 0) goto L7b
        L7a:
            r0 = r2
        L7b:
            r3.put(r4, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.LIZLLL
            if (r0 == 0) goto L8f
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r0.lvideoBrief
            if (r0 == 0) goto L8f
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r0.episodeInfo
            if (r0 == 0) goto L8f
            java.lang.String r0 = r0.episodeId
            if (r0 == 0) goto L8f
            r2 = r0
        L8f:
            r3.put(r1, r2)
            return r3
        L93:
            r0 = 0
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19NP.LIZJ(X.18DW):java.util.HashMap");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJ(com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19NP.LJ(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }

    @Override // X.InterfaceC23483091y
    public final void LIZ(final C18DW params) {
        final String str;
        String str2;
        String aid;
        String str3;
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.LIZJ.LIZ()) {
            DuxToast.showText(this.LIZ.LIZ, "正在下载西瓜视频中");
            Function1<Boolean, Unit> function1 = params.LIZJ;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        this.LIZIZ = params.LIZ;
        Context context = this.LIZ.LIZ;
        boolean zLIZ = AppMarketDownloadXiguaSettings.LIZ();
        HashMap<String, String> mapLIZJ = C19NR.LIZJ(this.LIZIZ, "related_video_page", "lvideo");
        if (C19NR.LIZLLL()) {
            str = "open";
        } else {
            str = "download";
        }
        if (!C19NR.LIZLLL() && zLIZ) {
            str2 = "bpea-related_video_download_xigua_jump_app_store";
        } else {
            str2 = "bpea-related_video_download_xigua_app";
        }
        C19NX c19nx = new C19NX(str2);
        String strLJ = LJ(this.LIZIZ);
        Intrinsics.checkNotNullParameter(strLJ, "<set-?>");
        c19nx.LIZJ = strLJ;
        String strLIZLLL = LIZLLL(false);
        Intrinsics.checkNotNullParameter(strLIZLLL, "<set-?>");
        c19nx.LIZLLL = strLIZLLL;
        c19nx.LJFF = this.LIZJ.LJI(this.LIZ.LIZ, new C1502605nh("即将打开「西瓜视频」", "确定", params.LIZIZ, "去西瓜视频，观看完整内容"), false, ((Boolean) XiguaDialogCancelableSettings.LIZ.getValue()).booleanValue());
        String strLIZLLL2 = LIZLLL(true);
        Intrinsics.checkNotNullParameter(strLIZLLL2, "<set-?>");
        c19nx.LJI = strLIZLLL2;
        c19nx.LJII = zLIZ;
        c19nx.LJIIIIZZ = C19NR.LIZ(context);
        Intrinsics.checkNotNullParameter(context, "context");
        IDiversionAppService.LIZ.getClass();
        c19nx.LJIIIZ = C8298035x.LIZ().LJFF(context);
        C19NJ c19nj = new C19NJ();
        String str4 = this.LIZ.LIZIZ;
        Intrinsics.checkNotNullParameter(str4, "<set-?>");
        c19nj.LIZ = str4;
        Aweme aweme = this.LIZIZ;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c19nj.LIZIZ = aid;
        c19nj.LIZJ = "xigua";
        HashMap<String, String> mapLIZJ2 = LIZJ(params);
        Intrinsics.checkNotNullParameter(mapLIZJ2, "<set-?>");
        c19nj.LJFF = mapLIZJ2;
        HashMap<String, String> mapLIZJ3 = LIZJ(params);
        String strLJ2 = LJ(this.LIZIZ);
        String strLIZLLL3 = LIZLLL(true);
        Aweme aweme2 = this.LIZIZ;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        if (Process.is64Bit()) {
            str3 = "xg_native_lv_android";
        } else {
            str3 = "xigua_doudi_32_bar_android";
        }
        mapLIZJ3.put("scheme", C19NR.LIZIZ(strLIZLLL3, strLJ2, aid2, str3));
        c19nj.LJ = mapLIZJ3;
        Intrinsics.checkNotNullParameter(mapLIZJ, "<set-?>");
        c19nj.LIZLLL = mapLIZJ;
        c19nx.LJIIJ = c19nj;
        c19nx.LJIIJJI = new C19NM() { // from class: X.19NN
            @Override // X.C05DI
            public final void LIZ() {
                this.LJFF(str, "confirm");
            }

            @Override // X.C19NM, X.C05DI
            public final void onDismiss() {
                Function1<Boolean, Unit> function12 = params.LIZJ;
                if (function12 != null) {
                    function12.invoke(Boolean.FALSE);
                }
            }

            @Override // X.C19NM, X.C05DI
            public final void LIZIZ() {
                if (Intrinsics.areEqual(params.LIZIZ, "继续观看")) {
                    this.LJFF(str, "continue");
                } else {
                    this.LJFF(str, "cancel");
                }
            }

            @Override // X.C19NM, X.C05DI
            public final void onShow() {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("micro_app_go_xigua_popup_show", this.LIZIZ(str).builder(), "com.ss.android.ugc.aweme.longervideo.landscape.download.LVideoDiversionXiguaHelper", "com.ss.android.ugc.aweme.longervideo.landscape.download.LVideoDiversionXiguaHelper", "mobShow", "(Ljava/lang/String;)V", "0");
            }
        };
        c19nx.LJIILIIL = new InterfaceC21571319Nk() { // from class: X.19NW
            @Override // X.InterfaceC21571319Nk
            public final void LIZ(String url) {
                String str5;
                Intrinsics.checkNotNullParameter(url, "url");
                if (Intrinsics.areEqual(this.LIZ.LIZ.LIZJ, "select_click")) {
                    str5 = "https://ugapk.com/JAUfR";
                } else {
                    str5 = "https://ugapk.com/JMhC7";
                }
                Uri.Builder builderEncodedQuery = Uri.parse(str5).buildUpon().encodedQuery(Uri.parse(url).getQuery());
                builderEncodedQuery.appendQueryParameter("zlink_as_api", ProfileManager.VERSION);
                IDiversionAppService.LIZ.getClass();
                IDiversionAppService iDiversionAppServiceLIZ = C8298035x.LIZ();
                String string = builderEncodedQuery.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                iDiversionAppServiceLIZ.LIZLLL(string, null);
            }
        };
        this.LIZJ.LJ(this.LIZ.LIZ, c19nx);
    }

    public final void LJFF(String str, String str2) {
        EventMapBuilder eventMapBuilderLIZIZ = LIZIZ(str);
        eventMapBuilderLIZIZ.appendParam("click_position", str2);
        eventMapBuilderLIZIZ.appendParam("is_unshow", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("micro_app_go_xigua_popup_click", eventMapBuilderLIZIZ.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.download.LVideoDiversionXiguaHelper", "com.ss.android.ugc.aweme.longervideo.landscape.download.LVideoDiversionXiguaHelper", "mobClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
