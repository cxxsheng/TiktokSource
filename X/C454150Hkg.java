package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.awemepushlib.model.PushMsg;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0Hkg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C454150Hkg {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("uid_recorder", 0);

    public static String LIZLLL(String str) {
        if (StringUtils.isEmpty(str)) {
            return str;
        }
        try {
            String scheme = Uri.parse(str).getScheme();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("snssdk");
            sb.append(AppContextManager.INSTANCE.getAppId());
            String strRelease = StringBuilderCache.release(sb);
            if ("sslocal".equals(scheme) || "localsdk".equals(scheme)) {
                str = str.replace(scheme, strRelease);
                return str;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.mo.pus12", "trcon1sch", "java/lang/Exception", ProfileManager.VERSION);
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Intent LIZ(android.content.Context r6, com.ss.android.ugc.awemepushlib.model.PushMsg r7) {
        /*
            java.lang.String r0 = r7.openUrl
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r0)
            if (r0 != 0) goto Ld2
            java.lang.String r0 = r7.openUrl
            android.net.Uri r4 = android.net.Uri.parse(r0)
            java.lang.String r5 = r4.getScheme()
            java.lang.String r1 = "sslocal"
            boolean r0 = r1.equals(r5)
            if (r0 == 0) goto L27
            java.lang.String r0 = r7.openUrl
            java.lang.String r0 = LIZLLL(r0)
            r7.openUrl = r0
            android.net.Uri r4 = android.net.Uri.parse(r0)
        L27:
            android.content.Intent r3 = new android.content.Intent
            r3.<init>()
            java.lang.String r0 = "android.intent.action.VIEW"
            r3.setAction(r0)
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r5)
            r2 = 1
            if (r0 != 0) goto L66
            boolean r0 = r1.equals(r5)
            if (r0 != 0) goto L61
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "snssdk"
            r1.append(r0)
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            int r0 = r0.getAppId()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r1)
            if (r0 != 0) goto L66
            boolean r0 = r1.equals(r5)
            if (r0 == 0) goto L66
        L61:
            java.lang.String r0 = "is_from_self"
            r3.putExtra(r0, r2)
        L66:
            com.ss.android.ugc.awemepushlib.model.PushMsg$Extra r0 = r7.extra
            java.util.ArrayList<java.lang.String> r0 = r0.pre_o_urls
            int r0 = r0.size()
            if (r0 <= 0) goto L97
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.ss.android.ugc.awemepushlib.model.PushMsg$Extra r0 = r7.extra
            java.util.ArrayList<java.lang.String> r0 = r0.pre_o_urls
            java.util.Iterator r1 = r0.iterator()
        L7d:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L91
            java.lang.Object r0 = r1.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = LIZLLL(r0)
            r2.add(r0)
            goto L7d
        L91:
            java.lang.String r0 = "pre_o_urls"
            r3.putExtra(r0, r2)
        L97:
            com.ss.android.ugc.awemepushlib.model.PushMsg$Extra r0 = r7.extra
            java.lang.String r0 = r0.push_user_id
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lc7
            com.ss.android.ugc.awemepushlib.model.PushMsg$Extra r0 = r7.extra
            java.lang.String r1 = r0.push_user_id
            java.lang.String r0 = "push_user_id"
            r3.putExtra(r0, r1)
            java.lang.String r2 = "multi_account_push_uid"
            java.lang.String r0 = r4.getQueryParameter(r2)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto Lc7
            android.net.Uri$Builder r1 = r4.buildUpon()
            com.ss.android.ugc.awemepushlib.model.PushMsg$Extra r0 = r7.extra
            java.lang.String r0 = r0.push_user_id
            android.net.Uri$Builder r0 = r1.appendQueryParameter(r2, r0)
            android.net.Uri r4 = r0.build()
        Lc7:
            r3.setData(r4)
            java.lang.String r0 = r6.getPackageName()
            r3.setPackage(r0)
            return r3
        Ld2:
            java.lang.String r0 = r6.getPackageName()
            android.content.Intent r3 = com.ss.android.common.util.ToolUtils.getLaunchIntentForPackage(r6, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C454150Hkg.LIZ(android.content.Context, com.ss.android.ugc.awemepushlib.model.PushMsg):android.content.Intent");
    }

    public static void LIZJ(String str, Map<String, String> map) {
        Object obj;
        String secUid;
        HashMap map2 = (HashMap) map;
        map2.put("o_url", str);
        Uri uri = Uri.parse(str);
        if (uri != null) {
            if (!TextUtils.isEmpty(uri.getQueryParameter("push_id"))) {
                map2.put("rule_id", uri.getQueryParameter("push_id"));
            }
            if (!TextUtils.isEmpty(uri.getQueryParameter("gd_label"))) {
                map2.put("push_label", uri.getQueryParameter("gd_label"));
            }
            if (!TextUtils.isEmpty(uri.getQueryParameter("filter_type"))) {
                map2.put("filter_type", uri.getQueryParameter("filter_type"));
            }
            String host = uri.getHost();
            if ("detail".equals(host) && !TextUtils.isEmpty(uri.getQueryParameter("id"))) {
                map2.put("group_id", uri.getQueryParameter("id"));
            } else if (!TextUtils.isEmpty(host) && "aweme".equals(host) && !TextUtils.isEmpty(uri.getLastPathSegment())) {
                map2.put("group_id", uri.getLastPathSegment());
            }
            String path = uri.getPath();
            if ("challenge".equals(host) && !TextUtils.isEmpty(path) && path.contains("detail")) {
                map2.put("tag_id", uri.getLastPathSegment());
            }
            try {
                boolean zIsLogin = AccountProxyService.userService().isLogin();
                if (!zIsLogin) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                map2.put("is_login", obj);
                String queryParameter = uri.getQueryParameter("sec_target_uid");
                if (!TextUtils.isEmpty(queryParameter)) {
                    Keva keva = LIZ;
                    String[] stringArray = keva.getStringArray("logged_in_uids", new String[20]);
                    int i = keva.getInt("num_of_logged_in_uids", 0);
                    if (!zIsLogin) {
                        int iMin = Math.min(i, 20);
                        int i2 = 0;
                        while (true) {
                            if (i2 < iMin) {
                                if (TextUtils.equals(stringArray[i2], queryParameter)) {
                                    map2.put("is_self", "3");
                                    break;
                                }
                                i2++;
                            } else {
                                map2.put("is_self", "0");
                                break;
                            }
                        }
                    } else {
                        if (C454160Hkh.LIZ) {
                            secUid = AccountProxyService.userService().getFastLocalUser().LIZIZ();
                        } else {
                            secUid = AccountProxyService.userService().getCurUser().getSecUid();
                        }
                        if (TextUtils.equals(secUid, queryParameter)) {
                            map2.put("is_self", ProfileManager.VERSION);
                        } else {
                            int iMin2 = Math.min(i, 20);
                            int i3 = 0;
                            while (true) {
                                if (i3 < iMin2) {
                                    if (TextUtils.equals(stringArray[i3], queryParameter)) {
                                        map2.put("is_self", "3");
                                        break;
                                    }
                                    i3++;
                                } else {
                                    map2.put("is_self", "0");
                                    break;
                                }
                            }
                        }
                    }
                    map2.put("accounts_number", String.valueOf(Math.min(20, i)));
                    return;
                }
                map2.put("is_self", GeckoXAdapter.INVALID_BUCKET_ID);
            } catch (NullPointerException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.awe.mo.pus12", "paopur", "java/lang/NullPointerException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static Map LIZIZ(int i, PushMsg pushMsg, boolean z) {
        Object obj;
        String str;
        Object obj2;
        Object obj3;
        HashMap map = new HashMap();
        try {
            map.put("rule_id", String.valueOf(pushMsg.id));
            map.put("rule_id64", String.valueOf(pushMsg.rid64));
            if (!TextUtils.isEmpty(pushMsg.openUrl)) {
                LIZJ(pushMsg.openUrl, map);
            }
            map.put("push_channel", C21754719yI.LIZ(i));
            String str2 = "0";
            if (!pushMsg.extra.turn_screen_on) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("push_delay", obj);
            map.put("post_back", pushMsg.postBack);
            if (z) {
                str = "notify";
            } else {
                str = "alert";
            }
            map.put("click_position", str);
            if (pushMsg.extra.style != 5) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            map.put("mediastyle", obj2);
            if (TextUtils.isEmpty(pushMsg.extra.bg_color)) {
                obj3 = "0";
            } else {
                obj3 = ProfileManager.VERSION;
            }
            map.put("colorized", obj3);
            if (pushMsg.extra.isBannerDeteled) {
                str2 = ProfileManager.VERSION;
            }
            map.put("is_banner_deleted", str2);
            PushMsg.Extra extra = pushMsg.extra;
            if (extra != null) {
                if (!TextUtils.isEmpty(extra.authorId)) {
                    map.put("author_id", pushMsg.extra.authorId);
                }
                if (!TextUtils.isEmpty(pushMsg.extra.roomId)) {
                    map.put("room_id", pushMsg.extra.roomId);
                }
                if (!TextUtils.isEmpty(pushMsg.extra.userId)) {
                    map.put("user_id", pushMsg.extra.userId);
                }
                if (!TextUtils.isEmpty(pushMsg.extra.musicId)) {
                    map.put("music_id", pushMsg.extra.musicId);
                }
                if (!TextUtils.isEmpty(pushMsg.extra.challengeId)) {
                    map.put("tag_id", pushMsg.extra.challengeId);
                }
                if (!TextUtils.isEmpty(pushMsg.extra.tagId)) {
                    map.put("tag_id", pushMsg.extra.tagId);
                }
                if (!TextUtils.isEmpty(pushMsg.extra.poiId)) {
                    map.put("poi_id", pushMsg.extra.poiId);
                    return map;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.mo.pus12", "glpma", "java/lang/Exception", ProfileManager.VERSION);
        }
        return map;
    }
}
