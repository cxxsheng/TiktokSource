package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.ActivityOptionsCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.channel.game.data.MiniGameUtils$routeTo$1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0Ltv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561800Ltv {
    public static boolean LIZ;
    public static final CoroutineScope LIZIZ = CoroutineScopeKt.MainScope();

    public static void LIZ(Context context, String sectionName, String schema) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openSchema isRouting=");
        sb.append(LIZ);
        ALog.i("MiniGameUtils", StringBuilderCache.release(sb));
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new Pair("bdp_log", "{\"launch_from\":\"pad_solid_entrance\",\"location\":\"game\",\"biz_location\":\"pad_setting_page\"}"), new Pair(Scene.SCENE_SERVICE, "021042"));
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Iterator it = arrayListArrayListOf.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Pair pair = (Pair) next;
            if (!queryParameterNames.contains(pair.getFirst())) {
                builderBuildUpon.appendQueryParameter((String) pair.getFirst(), (String) pair.getSecond());
            }
        }
        Uri uriBuild = builderBuildUpon.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        String string = uriBuild.buildUpon().build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Bundle bundle = new Bundle();
        C1EAQ c1eaqLIZIZ = ActivityOptionsCompat.LIZIZ(R.anim.slide_in_right, R.anim.slide_out_left, context);
        Intrinsics.checkNotNullExpressionValue(c1eaqLIZIZ, "makeCustomAnimation(...)");
        if (!LIZ) {
            LIZ = true;
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, string);
            smartRouteBuildRoute.withBundleAnimation(c1eaqLIZIZ.toBundle());
            smartRouteBuildRoute.withParam(bundle);
            C0IIG.LIZIZ("homepage_pad_play_game", sectionName, string, smartRouteBuildRoute, null);
            BuildersKt__Builders_commonKt.launch$default(LIZIZ, null, null, new MiniGameUtils$routeTo$1(null), 3, null);
        }
    }
}
