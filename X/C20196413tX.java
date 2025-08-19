package X;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeMidEntrance;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeScenesExp;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("aweme_listen_scene_allow_list")
/* renamed from: X.13tX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20196413tX {
    public static final ArrayList<String> LIZ;

    @Group(isDefault = true)
    public static final ArrayList<String> LIZIZ;

    /* JADX WARN: Type inference failed for: r0v17, types: [T, kotlin.Unit] */
    static {
        ArrayList<String> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("homepage_hot", "compilation_play", "others_homepage", "personal_homepage", "collection_video", "homepage_playlet_stream", "playlet_center_page_stream");
        if (((Boolean) ListenAwemeScenesExp.LIZ.getValue()).booleanValue()) {
            arrayListArrayListOf.add("homepage_follow");
            arrayListArrayListOf.add("homepage_hangout");
            arrayListArrayListOf.add("homepage_trending");
            arrayListArrayListOf.add("homepage_fresh");
            arrayListArrayListOf.add("homepage_learn");
            arrayListArrayListOf.add("general_search");
        }
        arrayListArrayListOf.add("media_history");
        arrayListArrayListOf.add("chat");
        arrayListArrayListOf.add("homepage_mediumvideo");
        arrayListArrayListOf.add("search_result");
        if (C792830Uwg.LIZ) {
            arrayListArrayListOf.add("folder_page");
            arrayListArrayListOf.add("follow_folder_page");
            arrayListArrayListOf.add("watch_later_play");
            arrayListArrayListOf.add("recommend_page");
            arrayListArrayListOf.add("search_experience");
            arrayListArrayListOf.add("search_result");
        }
        if (C20196313tW.LIZIZ.isListenAwemeEnableInDiscovery()) {
            arrayListArrayListOf.add("homepage_discovery");
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (((Boolean) ListenAwemeMidEntrance.LIZ.getValue()).booleanValue()) {
                arrayListArrayListOf.add("homepage_mediumvideo");
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        LIZ = arrayListArrayListOf;
        LIZIZ = arrayListArrayListOf;
    }
}
