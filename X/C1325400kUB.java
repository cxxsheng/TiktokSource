package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.dsp.DspBaseHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.material.IXTService;
import com.ss.android.ugc.aweme.material.service.FamiliarVideoCutServiceImpl;
import com.ss.android.ugc.aweme.material.service.XTServiceImpl;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.opensdk.model.OpenPlatformAnchorExtra;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0kUB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325400kUB {
    public static final JSONObject LIZLLL() {
        JSONObject jSONObject = new JSONObject();
        try {
            C1027510cji.LIZIZ(jSONObject, C3188015j.LIZ());
            Result.m1866constructorimpl(Unit.INSTANCE);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ui.an.ope7", "gclitra5p", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jSONObject;
        }
    }

    public static final String LJII() {
        IXTService iXTServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXTService.class, false);
        if (serviceFromMap != null) {
            iXTServiceLIZIZ = (IXTService) serviceFromMap;
        } else {
            iXTServiceLIZIZ = XTServiceImpl.LIZIZ();
        }
        if (iXTServiceLIZIZ.LIZ(AppContextManager.INSTANCE.getApplicationContext())) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static final boolean LJIIJJI(OpenPlatformAnchorExtra openPlatformAnchorExtra) {
        String clientKey;
        Intrinsics.checkNotNullParameter(openPlatformAnchorExtra, "<this>");
        OpenPlatformAnchorExtra.BaseInfo baseInfo = openPlatformAnchorExtra.getBaseInfo();
        if (baseInfo != null) {
            clientKey = baseInfo.getClientKey();
        } else {
            clientKey = null;
        }
        return Intrinsics.areEqual(clientKey, "aw7c4z4ej0o3efzd");
    }

    public static final String LJ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        try {
            return RouterServiceKt.getQueryParameterSafely(uri, "lv_log_extra");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ui.an.ope7", "getServerLvLogExtra", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static final JSONObject LJFF(Uri uri) {
        Unit unit;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        JSONObject jSONObject = new JSONObject();
        try {
            String queryParameter = uri.getQueryParameter("server_jump_lv_params");
            if (queryParameter != null) {
                C1027510cji.LIZJ(jSONObject, new JSONObject(queryParameter));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ui.an.ope7", "gser1tra5p", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jSONObject;
        }
    }

    public static final String LJI(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        try {
            return RouterServiceKt.getQueryParameterSafely(uri, "server_jump_lv_schema");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ui.an.ope7", "gser1tra5sc", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static final boolean LJIIIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        if (!Intrinsics.areEqual(uri.getQueryParameter("jump_videocut_direct"), ProfileManager.VERSION) && !Intrinsics.areEqual(LJFF(uri).optString("jump_videocut_direct"), ProfileManager.VERSION)) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIJ(OpenPlatformAnchorExtra openPlatformAnchorExtra) {
        String clientKey;
        Intrinsics.checkNotNullParameter(openPlatformAnchorExtra, "<this>");
        if (!LJIIJJI(openPlatformAnchorExtra)) {
            OpenPlatformAnchorExtra.BaseInfo baseInfo = openPlatformAnchorExtra.getBaseInfo();
            String clientKey2 = null;
            if (baseInfo != null) {
                clientKey = baseInfo.getClientKey();
            } else {
                clientKey = null;
            }
            if (!Intrinsics.areEqual(clientKey, "awtevpmmurz2w6kh")) {
                OpenPlatformAnchorExtra.BaseInfo baseInfo2 = openPlatformAnchorExtra.getBaseInfo();
                if (baseInfo2 != null) {
                    clientKey2 = baseInfo2.getClientKey();
                }
                if (!Intrinsics.areEqual(clientKey2, "awbojmysanphc8b0")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public static final String LJIIL(Uri uri) {
        Object objCreateFailure;
        Object obj = "other";
        Intrinsics.checkNotNullParameter(uri, "<this>");
        try {
            if (LJIIIZ(uri)) {
                objCreateFailure = "template_detail_page_direct";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(uri.getHost());
                sb.append(uri.getPath());
                if (Intrinsics.areEqual(StringBuilderCache.release(sb), "lv/detail")) {
                    objCreateFailure = "template_collection_page";
                } else if (!Intrinsics.areEqual(uri.getHost(), "lynxview")) {
                    objCreateFailure = "other";
                } else {
                    objCreateFailure = "template_detail_page";
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ui.an.ope7", "lansty", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final void LJIILL(EventMapBuilder eventMapBuilder, OpenPlatformAnchorExtra openPlatformAnchorExtra) {
        String clientKey;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (openPlatformAnchorExtra != null) {
            OpenPlatformAnchorExtra.BaseInfo baseInfo = openPlatformAnchorExtra.getBaseInfo();
            if (baseInfo != null) {
                clientKey = baseInfo.getClientKey();
            } else {
                clientKey = null;
            }
            if (Intrinsics.areEqual(clientKey, "awbojmysanphc8b0")) {
                try {
                    eventMapBuilder.appendParam("is_install_retouch", LJII());
                    Result.m1866constructorimpl(eventMapBuilder);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ui.an.ope7", "trapxtp", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    public static final void LIZ(EventMapBuilder eventMapBuilder, OpenPlatformAnchorExtra openPlatformAnchorExtra) {
        OpenPlatformAnchorExtra.AnchorInfo anchorInfo;
        String url;
        boolean z;
        String queryParameter;
        String path;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (openPlatformAnchorExtra != null && (anchorInfo = openPlatformAnchorExtra.getAnchorInfo()) != null && (url = anchorInfo.getUrl()) != null) {
            Uri uri = Uri.parse(url);
            String clientKey = null;
            if (uri != null && (path = uri.getPath()) != null && StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "lv-feed", false, 2, (Object) null)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                String queryParameter2 = uri.getQueryParameter("template_id");
                if (queryParameter2 != null && queryParameter2.length() != 0) {
                    eventMapBuilder.appendParam("jianying_mv_id", queryParameter2);
                    return;
                }
                return;
            }
            OpenPlatformAnchorExtra.BaseInfo baseInfo = openPlatformAnchorExtra.getBaseInfo();
            if (baseInfo != null) {
                clientKey = baseInfo.getClientKey();
            }
            if (!Intrinsics.areEqual(clientKey, "awbojmysanphc8b0") || (queryParameter = uri.getQueryParameter("template_id")) == null || queryParameter.length() == 0) {
                return;
            }
            eventMapBuilder.appendParam("jianying_mv_id", queryParameter);
        }
    }

    public static final void LJIILIIL(EventMapBuilder eventMapBuilder, OpenPlatformAnchorExtra openPlatformAnchorExtra) {
        String clientKey;
        String str;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (openPlatformAnchorExtra != null) {
            OpenPlatformAnchorExtra.BaseInfo baseInfo = openPlatformAnchorExtra.getBaseInfo();
            if (baseInfo != null) {
                clientKey = baseInfo.getClientKey();
            } else {
                clientKey = null;
            }
            if (Intrinsics.areEqual(clientKey, "awtevpmmurz2w6kh")) {
                try {
                    if (ToolUtils.isInstalledApp(AppContextManager.INSTANCE.getApplicationContext(), "com.bytedance.dreamina")) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    eventMapBuilder.appendParam("is_install_dreamina", str);
                    Result.m1866constructorimpl(eventMapBuilder);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ui.an.ope7", "trapdre1p", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    public static final Uri LIZJ(Uri uri, String key, String value) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return uri.buildUpon().appendQueryParameter(key, value).build();
    }

    public static final void LJIILJJIL(EventMapBuilder eventMapBuilder, OpenPlatformAnchorExtra openPlatformAnchorExtra, String str) {
        String str2;
        String strOptString;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (openPlatformAnchorExtra != null && LJIIJJI(openPlatformAnchorExtra)) {
            try {
                if (FamiliarVideoCutServiceImpl.LJIJJ().LJIILJJIL(AppContextManager.INSTANCE.getApplicationContext())) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                eventMapBuilder.appendParam("is_install_lv", str2);
                String schema = null;
                if (str == null || str.length() <= 0) {
                    strOptString = null;
                } else {
                    strOptString = new JSONObject(str).optString("anchor_type");
                }
                if (Intrinsics.areEqual(strOptString, "template")) {
                    OpenPlatformAnchorExtra.AnchorInfo anchorInfo = openPlatformAnchorExtra.getAnchorInfo();
                    if (anchorInfo != null) {
                        schema = anchorInfo.getSchema();
                    }
                    Uri uri = Uri.parse(schema);
                    Intrinsics.checkNotNull(uri);
                    eventMapBuilder.appendParam("landing_style", LJIIL(uri));
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ui.an.ope7", "trapvicutsamp", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static final void LIZIZ(EventMapBuilder eventMapBuilder, OpenPlatformAnchorExtra openPlatformAnchorExtra, Aweme aweme) {
        OpenPlatformAnchorExtra.AnchorInfo anchorInfo;
        String url;
        Object objCreateFailure;
        String str;
        String mid;
        Music music;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (openPlatformAnchorExtra != null && (anchorInfo = openPlatformAnchorExtra.getAnchorInfo()) != null && (url = anchorInfo.getUrl()) != null) {
            try {
                if (DspBaseHelper.LJIIJ().LJFF(false)) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                eventMapBuilder.appendParam("is_install_luna", str);
                if (aweme == null || (music = aweme.getMusic()) == null || (mid = music.getMid()) == null) {
                    mid = "";
                }
                eventMapBuilder.appendParam("music_id", mid);
                Uri uri = Uri.parse(url);
                if (Intrinsics.areEqual(uri.getQueryParameter("is_luna_anchor"), ProfileManager.VERSION)) {
                    Object objFromJson = GsonUtil.fromJson(uri.getQueryParameter("log_extra"), (Class<Object>) new LinkedHashMap().getClass());
                    Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
                    eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) objFromJson);
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ui.an.ope7", "apmuexp", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIIIZZ(com.ss.android.ugc.aweme.opensdk.model.OpenPlatformAnchorExtra r10, android.content.Context r11, java.lang.String r12, com.ss.android.ugc.aweme.feed.model.Aweme r13, java.lang.String r14, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1325400kUB.LJIIIIZZ(com.ss.android.ugc.aweme.opensdk.model.OpenPlatformAnchorExtra, android.content.Context, java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, kotlin.jvm.functions.Function1):void");
    }
}
