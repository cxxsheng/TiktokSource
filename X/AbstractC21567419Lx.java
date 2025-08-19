package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.alog.middleware.ALogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.bottombar.helper.ReadingBarDataHelperKt;
import com.ss.android.ugc.aweme.feed.bottombar.toutiao.service.IFeedBottomToutiaoBarService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.fragment.FeedBottomRadicalAskDialogV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Lx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21567419Lx implements IFeedBottomToutiaoBarService, C19M8 {
    public static boolean LJIIIIZZ(BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        return C19M3.LIZ(ReadingBarDataHelperKt.LIZJ(barInfo));
    }

    public static boolean LJI(BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        C19M4 c19m4LIZJ = ReadingBarDataHelperKt.LIZJ(barInfo);
        if (c19m4LIZJ != null && c19m4LIZJ.getReadingBarPopupAb()) {
            return true;
        }
        return false;
    }

    public final boolean LJ(BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        if (!LJIIIIZZ(barInfo) || LJII(barInfo)) {
            return false;
        }
        ALogService.LIZLLL("BaseFeedBottomToutiaoBar", "[canOpenApp] return true");
        return true;
    }

    public final boolean LJII(BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        if (!LJIIIIZZ(barInfo)) {
            ALogService.LJI("BaseFeedBottomToutiaoBar", "[isOpenAppLimit] return false by isRadicalDaoliu = false");
            return false;
        }
        if (!LJI(barInfo)) {
            ALogService.LJI("BaseFeedBottomToutiaoBar", "[isOpenAppLimit] return false isReadingBarPopupAb = false");
            return false;
        }
        Keva keva = C20590915ay.LIZ;
        return C20590915ay.LIZ(LIZLLL());
    }

    public final boolean LJFF(BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        if (!LJIIIIZZ(barInfo)) {
            ALogService.LJI("BaseFeedBottomToutiaoBar", "[canShowAskDialog] return false by isRadicalDaoliu = false");
            return false;
        }
        if (!LJI(barInfo)) {
            ALogService.LJI("BaseFeedBottomToutiaoBar", "[canShowAskDialog] return false by isBarPopupAb = false");
            return false;
        }
        if (!LJI(barInfo)) {
            ALogService.LJI("BaseFeedBottomToutiaoBar", "[isAskDialogShowLimit] isReadingBarPopupAb = false");
        } else {
            C19M4 c19m4LIZJ = ReadingBarDataHelperKt.LIZJ(barInfo);
            if (c19m4LIZJ != null) {
                if (c19m4LIZJ.getPopupShowLimit() <= 0) {
                    ALogService.LJI("BaseFeedBottomToutiaoBar", "[isAskDialogShowLimit] popupShowLimit <= 0");
                } else {
                    Keva keva = C20590915ay.LIZ;
                    String key = LIZJ();
                    Intrinsics.checkNotNullParameter(key, "key");
                    int i = C20590915ay.LIZ.getInt(key, 0);
                    if (i >= c19m4LIZJ.getPopupShowLimit()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[isAskDialogShowLimit] showTimes = ");
                        sb.append(i);
                        sb.append(", limit = ");
                        sb.append(c19m4LIZJ.getPopupShowLimit());
                        ALogService.LJI("BaseFeedBottomToutiaoBar", StringBuilderCache.release(sb));
                        ALogService.LJI("BaseFeedBottomToutiaoBar", "[canShowAskDialog] return false by isAskDialogShowLimit = true");
                        return false;
                    }
                }
            }
        }
        C19M4 c19m4LIZJ2 = ReadingBarDataHelperKt.LIZJ(barInfo);
        if (c19m4LIZJ2 == null) {
            return false;
        }
        Keva keva2 = C20590915ay.LIZ;
        String key2 = LIZIZ();
        Intrinsics.checkNotNullParameter(key2, "key");
        String string = C20590915ay.LIZ.getString(key2, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (Intrinsics.areEqual(string, "select_toutiao")) {
            ALogService.LJI("BaseFeedBottomToutiaoBar", "[canShowAskDialog] return false by last selection is toutiao");
            return false;
        }
        if (!c19m4LIZJ2.getPopupCanShow()) {
            ALogService.LJI("BaseFeedBottomToutiaoBar", "[canShowAskDialog] return false by popupCanShow = false");
            return false;
        }
        ALogService.LIZLLL("BaseFeedBottomToutiaoBar", "[canShowAskDialog] show ask dialog");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.toutiao.service.IFeedBottomToutiaoBarService
    public final void onBarShow(VideoItemParams videoItemParams, View view, BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        C21567119Lu.LIZIZ(false, videoItemParams, barInfo, getBarType(), LJFF(barInfo), LJ(barInfo), null);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.toutiao.service.IFeedBottomToutiaoBarService
    public final void onBarClick(final VideoItemParams videoItemParams, View view, final BottomBarInfo barInfo) {
        String str;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        if (LJII(barInfo)) {
            ALogService.LIZLLL("BaseFeedBottomToutiaoBar", "[onBarClick] isOpenAppLimit");
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            LJIIJ(context, videoItemParams, barInfo, false);
            C21567119Lu.LIZIZ(true, videoItemParams, barInfo, getBarType(), false, false, "radical_daoliu");
            return;
        }
        if (LJFF(barInfo)) {
            Context context2 = view.getContext();
            if ((context2 instanceof FragmentActivity) && context2 != null) {
                FeedBottomRadicalAskDialogV2 feedBottomRadicalAskDialogV2 = new FeedBottomRadicalAskDialogV2(context2);
                feedBottomRadicalAskDialogV2.setBarType(getBarType());
                Aweme aweme = videoItemParams.getAweme();
                Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
                feedBottomRadicalAskDialogV2.setAweme(aweme);
                feedBottomRadicalAskDialogV2.setVideoItemParams(videoItemParams);
                feedBottomRadicalAskDialogV2.setCallback(new InterfaceC826840WOx() { // from class: X.19M2
                    @Override // X.InterfaceC826840WOx
                    public final C826850WOy LIZIZ() {
                        return this.LIZ.LIZ(barInfo);
                    }

                    @Override // X.InterfaceC826840WOx
                    public final void LIZ() {
                        this.LIZ.LJIIIZ(videoItemParams, barInfo, true);
                        Keva keva = C20590915ay.LIZ;
                        String key = this.LIZ.LIZIZ();
                        Intrinsics.checkNotNullParameter(key, "key");
                        C20590915ay.LIZ.storeString(key, "select_toutiao");
                    }

                    @Override // X.InterfaceC826840WOx
                    public final void LIZJ() {
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity != null) {
                            AbstractC21567419Lx abstractC21567419Lx = this.LIZ;
                            VideoItemParams videoItemParams2 = videoItemParams;
                            BottomBarInfo bottomBarInfo = barInfo;
                            abstractC21567419Lx.getClass();
                            AbstractC21567419Lx.LJIIJ(currentActivity, videoItemParams2, bottomBarInfo, true);
                        }
                        Keva keva = C20590915ay.LIZ;
                        String key = this.LIZ.LIZIZ();
                        Intrinsics.checkNotNullParameter(key, "key");
                        C20590915ay.LIZ.storeString(key, "select_aweme");
                    }

                    @Override // X.InterfaceC826840WOx
                    public final void onCancel() {
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity != null) {
                            AbstractC21567419Lx abstractC21567419Lx = this.LIZ;
                            VideoItemParams videoItemParams2 = videoItemParams;
                            BottomBarInfo bottomBarInfo = barInfo;
                            abstractC21567419Lx.getClass();
                            AbstractC21567419Lx.LJIIJ(currentActivity, videoItemParams2, bottomBarInfo, true);
                        }
                        Keva keva = C20590915ay.LIZ;
                        String key = this.LIZ.LIZIZ();
                        Intrinsics.checkNotNullParameter(key, "key");
                        C20590915ay.LIZ.storeString(key, "select_aweme");
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(feedBottomRadicalAskDialogV2);
                Keva keva = C20590915ay.LIZ;
                String key = LIZJ();
                Intrinsics.checkNotNullParameter(key, "key");
                Keva keva2 = C20590915ay.LIZ;
                keva2.storeInt(key, keva2.getInt(key, 0) + 1);
                ALogService.LIZLLL("BaseFeedBottomToutiaoBar", "[onBarClick] showAskDialog");
                C21567119Lu.LIZIZ(true, videoItemParams, barInfo, getBarType(), true, LJ(barInfo), "radical_daoliu");
                return;
            }
            ALogService.LJI("BaseFeedBottomToutiaoBar", "[tryShowAskDialog] activity is null");
        }
        Context context3 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        if (!LJIIIIZZ(barInfo)) {
            LJIIJ(context3, videoItemParams, barInfo, false);
            str = "general_daoliu";
        } else {
            LJIIIZ(videoItemParams, barInfo, false);
            str = "radical_daoliu";
        }
        C21567119Lu.LIZIZ(true, videoItemParams, barInfo, getBarType(), false, LJ(barInfo), str);
        if (CommonAdDataBaseUtils.LJJJJL(videoItemParams.getAweme())) {
            C1349370l6q.LIZIZ().LJIILL(view.getContext(), videoItemParams.getAweme());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams r9, com.ss.android.ugc.aweme.feed.model.BottomBarInfo r10, boolean r11) {
        /*
            r8 = this;
            java.lang.String r0 = "videoItemParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "barInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            X.19Lw r0 = X.C21567019Lt.LIZ
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r5 = r0.getApplicationContext()
            X.19M4 r0 = com.ss.android.ugc.aweme.feed.bottombar.helper.ReadingBarDataHelperKt.LIZJ(r10)
            if (r0 == 0) goto Lcf
            java.util.List r2 = r0.getSchemaList()
        L1c:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[openAppDirectly] schemaList = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r6 = "BaseFeedBottomToutiaoBar"
            com.ss.alog.middleware.ALogService.LIZLLL(r6, r0)
            if (r2 == 0) goto Ld2
            java.util.Iterator r7 = r2.iterator()
        L37:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Ld2
            java.lang.Object r2 = r7.next()
            com.ss.android.ugc.aweme.feed.bottombar.toutiao.bean.SpareOpenAppSchemaItem r2 = (com.ss.android.ugc.aweme.feed.bottombar.toutiao.bean.SpareOpenAppSchemaItem) r2
            java.lang.String r0 = r2.getPackageName()
            if (r0 == 0) goto Laa
            int r0 = r0.length()
            if (r0 == 0) goto Laa
            java.lang.String r0 = r2.getSchema()
            if (r0 == 0) goto Laa
            int r0 = r0.length()
            if (r0 == 0) goto Laa
            java.lang.String r0 = r2.getPackageName()
            boolean r0 = com.ss.android.common.util.ToolUtils.isInstalledApp(r5, r0)
            if (r0 == 0) goto L37
            X.19Lw r0 = X.C21567019Lt.LIZ     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = r2.getSchema()     // Catch: java.lang.Exception -> L86
            X.C21567019Lt.LJI(r5, r9, r0)     // Catch: java.lang.Exception -> L86
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = "[openAppDirectly] schemaList open package: "
            r1.append(r0)     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = r2.getPackageName()     // Catch: java.lang.Exception -> L86
            r1.append(r0)     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L86
            com.ss.alog.middleware.ALogService.LIZLLL(r6, r0)     // Catch: java.lang.Exception -> L86
            goto Ldf
        L86:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.bo.tou1.fee33"
            java.lang.String r0 = "opappdir3"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[openAppDirectly] schemaList exception = "
            r1.append(r0)
            java.lang.String r0 = r4.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.alog.middleware.ALogService.LIZ(r6, r0)
            goto L37
        Laa:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[openAppDirectly] data wrong, packageName = "
            r1.append(r0)
            java.lang.String r0 = r2.getPackageName()
            r1.append(r0)
            java.lang.String r0 = ", schema = "
            r1.append(r0)
            java.lang.String r0 = r2.getSchema()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.alog.middleware.ALogService.LJI(r6, r0)
            goto L37
        Lcf:
            r2 = 0
            goto L1c
        Ld2:
            X.19M4 r0 = com.ss.android.ugc.aweme.feed.bottombar.helper.ReadingBarDataHelperKt.LIZJ(r10)
            boolean r0 = X.C19M3.LIZ(r0)
            if (r0 != 0) goto Ldf
            X.C21567019Lt.LJII(r5, r9, r10)
        Ldf:
            com.bytedance.keva.Keva r0 = X.C20590915ay.LIZ
            java.lang.String r5 = r8.LIZLLL()
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.bytedance.keva.Keva r4 = X.C20590915ay.LIZIZ
            long r2 = java.lang.System.currentTimeMillis()
            java.text.SimpleDateFormat r1 = X.C20591015az.LIZ
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            java.lang.String r1 = r1.format(r0)
            java.lang.String r0 = "format(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r4.storeString(r5, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC21567419Lx.LJIIIZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.android.ugc.aweme.feed.model.BottomBarInfo, boolean):void");
    }

    public static void LJIIJ(Context context, VideoItemParams videoItemParams, BottomBarInfo barInfo, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        C21567019Lt.LJII(context, videoItemParams, barInfo);
    }
}
