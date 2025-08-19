package X;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.service.BrandService;

@SettingsKey("familiar_extensions_config")
/* renamed from: X.11E0, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11E0 {
    public static final Keva LIZ = Keva.getRepo("keva_familiar_extensions_config");
    public static C19511711Fg LIZIZ;
    public static final String LIZJ;

    static {
        String string = BrandService.INSTANCE.getString("拍{social_brand}");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\n    \"version\": 7,\n    \"tip\": \"\",\n    \"experiment_map\": {\n        \"7\": [\n            {\n                \"url\": \"https://p3.douyinpic.com/aweme-client-static-resource/friends_actionlist_camera.png~tplv-obj.image\",\n                \"text\": \"");
        sb.append(string);
        sb.append("\",\n                \"schema\": \"aweme://studio/create?shoot_way=diary_shoot&enter_from=homepage_familiar&enter_method=diary_shoot\",\n                \"need_show_dot\": false,\n                \"item_type\": \"diary_shoot\"\n            },\n            {\n                \"url\": \"https://p3.douyinpic.com/aweme-client-static-resource/friends_actionlist_text.png~tplv-obj.image\",\n                \"text\": \"写心情\",\n                \"schema\": \"snssdk1128://studio/create?enter_from=homepage_familiar&shoot_way=text_diary&enter_method=text_diary&initial_tab=text&type=normal&edit_page_button_style=1\",\n                \"need_show_dot\": false,\n                \"item_type\": \"text_diary\"\n            },\n            {\n                \"url\": \"https://p3.douyinpic.com/aweme-client-static-resource/friends_actionlist_scan.png~tplv-obj.image\",\n                \"text\": \"扫一扫\",\n                \"schema\": \"snssdk1128://aweme/scan?finishAfterScan=false&extra_previous_page_position=familiar_scan\",\n                \"need_show_dot\": false,\n                \"item_type\": \"familiar_scan\"\n            }\n        ]\n    }\n}");
        LIZJ = StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C19511711Fg LIZ() {
        /*
            X.11Fg r0 = X.C11E0.LIZIZ
            if (r0 != 0) goto L8f
            com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.Class<X.11Fg> r1 = X.C19511711Fg.class
            java.lang.String r0 = "familiar_extensions_config"
            r8 = 0
            java.lang.Object r6 = r2.getValueSafely(r0, r1, r8)
            X.11Fg r6 = (X.C19511711Fg) r6
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "settings_"
            r1.append(r0)
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getCurUserId()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.keva.Keva r0 = X.C11E0.LIZ
            java.lang.String r1 = r0.getString(r1, r8)
            r7 = 0
            if (r1 == 0) goto L46
            int r0 = r1.length()
            if (r0 == 0) goto L46
            r0 = 0
        L3b:
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "golva"
            java.lang.String r2 = "c.s.a.u.aw.fa.inn4.exp1.fam5"
            if (r0 != 0) goto L56
            goto L48
        L46:
            r0 = 1
            goto L3b
        L48:
            java.lang.Class<X.11Fg> r0 = X.C19511711Fg.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Exception -> L51
            X.11Fg r0 = (X.C19511711Fg) r0     // Catch: java.lang.Exception -> L51
            goto L66
        L51:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            goto L67
        L56:
            java.lang.String r1 = X.C11E0.LIZJ     // Catch: java.lang.Exception -> L61
            java.lang.Class<X.11Fg> r0 = X.C19511711Fg.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Exception -> L61
            X.11Fg r0 = (X.C19511711Fg) r0     // Catch: java.lang.Exception -> L61
            goto L66
        L61:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            goto L67
        L66:
            r8 = r0
        L67:
            if (r6 == 0) goto L95
            java.lang.Integer r0 = r6.LIZLLL()
            if (r0 == 0) goto L95
            int r1 = r0.intValue()
        L73:
            if (r8 == 0) goto L7f
            java.lang.Integer r0 = r8.LIZLLL()
            if (r0 == 0) goto L7f
            int r7 = r0.intValue()
        L7f:
            if (r1 <= r7) goto L92
            X.C11E0.LIZIZ = r6
            java.util.concurrent.ExecutorService r1 = com.ss.android.ugc.aweme.thread.ThreadPoolHelper.getIOExecutor()
            X.11E1 r0 = new X.11E1
            r0.<init>()
            r1.submit(r0)
        L8f:
            X.11Fg r0 = X.C11E0.LIZIZ
            return r0
        L92:
            X.C11E0.LIZIZ = r8
            goto L8f
        L95:
            r1 = 0
            goto L73
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11E0.LIZ():X.11Fg");
    }
}
