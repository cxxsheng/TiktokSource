package X;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdEggPreloadData;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.12Kf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19779412Kf {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Context context) {
        String absolutePath;
        String strC = "";
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null) {
                absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath();
            } else {
                absolutePath = null;
            }
            if (TextUtils.isEmpty(absolutePath)) {
                return "";
            }
            new StringBuilder();
            strC = O.C(absolutePath, "/adSearchAlphaCache/");
            return strC;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.sea71", "gdefcadir", "java/lang/Exception", ProfileManager.VERSION);
            return strC;
        }
    }

    public static File LIZIZ(Context context, String creativeId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        return new File(LIZ(context), creativeId);
    }

    public static boolean LIZJ(Context context, String str, String str2) {
        InterfaceC1572150quA interfaceC1572150quALIZ;
        Gson gson;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str2 == null || str2.length() == 0 || str == null || str.length() == 0) {
            return false;
        }
        Keva repo = Keva.getRepo("search_ad_egg_kave");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        String string = repo.getString("SEARCH_AD_EGG_PRELOAD_DATA", "");
        if (string != null && string.length() != 0 && 0 == 0 && (interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ()) != null && (gson = interfaceC1572150quALIZ.getGson()) != null) {
            try {
                List<SearchAdEggPreloadData> list = (List) gson.fromJson(string, new TypeToken<List<? extends SearchAdEggPreloadData>>() { // from class: X.08AB
                }.getType());
                if (list != null) {
                    for (SearchAdEggPreloadData searchAdEggPreloadData : list) {
                        if (Intrinsics.areEqual(searchAdEggPreloadData.getCreativeId(), str2) && searchAdEggPreloadData.isDownloadFinish() && searchAdEggPreloadData.getMaterialUri() != null) {
                            String materialUri = searchAdEggPreloadData.getMaterialUri();
                            Intrinsics.checkNotNull(materialUri);
                            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) materialUri, false, 2, (Object) null)) {
                                return LIZIZ(context, str2).exists();
                            }
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.sea71", "gd", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
