package X;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.interfaces.IPreloadHelper;
import com.ss.android.ugc.aweme.interfaces.IPreloadHelperFactory;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0igw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256430igw implements IPreloadHelperFactory {
    public static final HashMap<String, IPreloadHelper<?>> LIZ = new HashMap<>();
    public static final C1256430igw LIZIZ = new C1256430igw();

    @Override // com.ss.android.ugc.aweme.interfaces.IPreloadHelperFactory
    public final IPreloadHelper<?> getPreloadHelper(String scene) {
        IPreloadHelper<?> iPreloadHelper;
        Intrinsics.checkNotNullParameter(scene, "scene");
        HashMap<String, IPreloadHelper<?>> map = LIZ;
        synchronized (map) {
            iPreloadHelper = map.get(scene);
        }
        return iPreloadHelper;
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IPreloadHelperFactory
    public final IPreloadHelper<?> createOrGetPreloadHelper(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        HashMap<String, IPreloadHelper<?>> map = LIZ;
        IPreloadHelper<?> iPreloadHelper = map.get(scene);
        if (iPreloadHelper == null) {
            synchronized (map) {
                if (map.get(scene) == null) {
                    C1256410igu c1256410iguLIZ = C1256440igx.LIZ(scene);
                    if (c1256410iguLIZ != null) {
                        map.put(scene, c1256410iguLIZ);
                        iPreloadHelper = map.get(scene);
                    } else {
                        iPreloadHelper = null;
                    }
                } else {
                    iPreloadHelper = map.get(scene);
                }
            }
        }
        return iPreloadHelper;
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IPreloadHelperFactory
    public final void markCacheHit(String scene, boolean z) {
        IPreloadHelper<?> iPreloadHelper;
        C1233720i6J c1233720i6J;
        Intrinsics.checkNotNullParameter(scene, "scene");
        HashMap<String, IPreloadHelper<?>> map = LIZ;
        synchronized (map) {
            iPreloadHelper = map.get(scene);
        }
        if ((iPreloadHelper instanceof C1256410igu) && (c1233720i6J = ((C1256410igu) iPreloadHelper).LJ) != null) {
            c1233720i6J.LIZ(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IPreloadHelperFactory
    public final String getScene(String str, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (str != null) {
            if (MainServiceImpl.createIMainServicebyMonsterPlugin(false).isMainPage(str)) {
                return "recommend_feed";
            }
            if (DetailFeedServiceImpl.LIZ().isDetailActivity(str)) {
                String stringExtra = intent.getStringExtra("ids");
                String stringExtra2 = intent.getStringExtra("push_params");
                if (TextUtils.isEmpty(stringExtra) && TextUtils.isEmpty(stringExtra2)) {
                    if (!TextUtils.isEmpty(intent.getStringExtra("id"))) {
                        return "detail";
                    }
                    return null;
                }
                return "detail_batch";
            }
            if (ISearchService.Companion.LIZ(ISearchService.LIZ).W(str)) {
                return "mix_search";
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v7, types: [int] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    @Override // com.ss.android.ugc.aweme.interfaces.IPreloadHelperFactory
    public final void preload(String scene, IPreloadHelper<?> preloadHelper, Intent intent) {
        boolean booleanExtra;
        boolean booleanExtra2;
        ?? booleanExtra3;
        boolean booleanExtra4;
        String queryParameter;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(preloadHelper, "preloadHelper");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if ((preloadHelper instanceof C1256410igu) && ((C1256410igu) preloadHelper).LIZJ.get()) {
            return;
        }
        switch (scene.hashCode()) {
            case -1335224239:
                if (scene.equals("detail")) {
                    String stringExtra = intent.getStringExtra("id");
                    String strLIZIZ = C1256440igx.LIZIZ(intent);
                    boolean zHasExtra = intent.hasExtra("is_story");
                    String str = ProfileManager.VERSION;
                    if (zHasExtra) {
                        try {
                            booleanExtra3 = intent.getBooleanExtra("is_story", false);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pre1.pre78", "exedetpre", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.logException(e);
                            boolean zAreEqual = false;
                            try {
                                zAreEqual = Intrinsics.areEqual(ProfileManager.VERSION, intent.getStringExtra("is_story"));
                                booleanExtra3 = zAreEqual;
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pre1.pre78", "exedetpre", "java/lang/Exception", ProfileManager.VERSION);
                                CrashlyticsWrapper.logException(e2);
                                booleanExtra3 = zAreEqual;
                            }
                        }
                    } else {
                        booleanExtra3 = 0;
                    }
                    boolean booleanExtra5 = intent.getBooleanExtra("key_from_application", false);
                    if (booleanExtra5) {
                        booleanExtra4 = intent.getBooleanExtra("key_from_notification", false);
                    } else {
                        booleanExtra4 = C454070HkY.LIZ().getDislikeBarData().LIZ;
                    }
                    String stringExtra2 = intent.getStringExtra("uri_string");
                    if (!TextUtils.isEmpty(stringExtra2)) {
                        Uri uri = Uri.parse(stringExtra2);
                        String queryParameter2 = uri.getQueryParameter("aweme_type");
                        if (queryParameter2 != null) {
                            str = queryParameter2;
                        }
                        queryParameter = uri.getQueryParameter("scene_from");
                        if (queryParameter == null) {
                            queryParameter = "";
                        }
                    } else {
                        str = null;
                        queryParameter = null;
                    }
                    preloadHelper.preload(stringExtra, strLIZIZ, Integer.valueOf((int) booleanExtra3), Boolean.valueOf(booleanExtra4), str, queryParameter, Boolean.valueOf(booleanExtra5));
                    break;
                }
                break;
            case -1030905023:
                if (scene.equals("recommend_feed")) {
                    int intExtra = intent.getIntExtra("tab", -1);
                    String stringExtra3 = intent.getStringExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB");
                    if (-1 == intExtra && (stringExtra3 == null || Intrinsics.areEqual("HOME", stringExtra3))) {
                        String stringExtra4 = intent.getStringExtra("id");
                        String stringExtra5 = intent.getStringExtra("ids");
                        String stringExtra6 = intent.getStringExtra("push_params");
                        String stringExtra7 = intent.getStringExtra("card_type");
                        String stringExtra8 = intent.getStringExtra("gd_label");
                        String stringExtra9 = intent.getStringExtra("ug_lh");
                        boolean booleanExtra6 = intent.getBooleanExtra("key_from_application", false);
                        if (booleanExtra6) {
                            booleanExtra2 = intent.getBooleanExtra("key_from_notification", false);
                        } else {
                            booleanExtra2 = C454070HkY.LIZ().getDislikeBarData().LIZ;
                        }
                        preloadHelper.preload(stringExtra4, stringExtra5, stringExtra6, stringExtra7, stringExtra8, stringExtra9, Boolean.valueOf(booleanExtra2), Boolean.valueOf(booleanExtra6));
                        break;
                    }
                }
                break;
            case -263316245:
                if (scene.equals("mix_search")) {
                    Serializable serializableExtra = intent.getSerializableExtra("searchParam");
                    if (serializableExtra instanceof SearchResultParam) {
                        Serializable serializableExtra2 = intent.getSerializableExtra("search_enter_param");
                        if ((serializableExtra2 instanceof SearchEnterParam) && TextUtils.equals(((SearchEnterParam) serializableExtra2).getTargetTabName(), "general")) {
                            preloadHelper.preload(serializableExtra);
                            break;
                        }
                    }
                }
                break;
            case 855642572:
                if (scene.equals("detail_batch")) {
                    String stringExtra10 = intent.getStringExtra("ids");
                    String stringExtra11 = intent.getStringExtra("push_params");
                    String strLIZIZ2 = C1256440igx.LIZIZ(intent);
                    boolean booleanExtra7 = intent.getBooleanExtra("key_from_application", false);
                    if (booleanExtra7) {
                        booleanExtra = intent.getBooleanExtra("key_from_notification", false);
                    } else {
                        booleanExtra = C454070HkY.LIZ().getDislikeBarData().LIZ;
                    }
                    preloadHelper.preload(stringExtra10, stringExtra11, strLIZIZ2, Boolean.valueOf(booleanExtra), Boolean.valueOf(booleanExtra7));
                    break;
                }
                break;
        }
        intent.putExtra("key_perf_push_preload", true);
    }
}
