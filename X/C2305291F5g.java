package X;

import android.net.Uri;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor;
import com.bytedance.ies.bullet.settings.data.IBulletSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.news.common.settings.IndividualManager;
import com.bytedance.news.common.settings.SettingsUpdateListener;
import com.bytedance.news.common.settings.api.SettingsData;
import com.bytedance.salamander.anniex.AnnieXRedirectImplProcessor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.1F5g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305291F5g implements IAnnieXRedirectProcessor {
    public final AnnieXRedirectImplProcessor LIZ = new AnnieXRedirectImplProcessor();

    public static C2305311F5i LIZJ() {
        C2305251F5c annieXRedirectConfig = ((IBulletSettings) IndividualManager.obtainManager("Bullet").obtain(IBulletSettings.class)).getAnnieXRedirectConfig();
        if (annieXRedirectConfig == null) {
            return null;
        }
        C2305311F5i c2305311F5i = new C2305311F5i(0);
        c2305311F5i.LIZ = annieXRedirectConfig.LIZ();
        c2305311F5i.LIZIZ = annieXRedirectConfig.LIZIZ();
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSettings: ");
        sb.append(annieXRedirectConfig.LIZIZ());
        hybridLogger.i("AnnieXRedirect", StringBuilderCache.release(sb), null, null);
        ArrayList<String> arrayList = new ArrayList<>();
        JSONArray jSONArrayLIZJ = annieXRedirectConfig.LIZJ();
        if (jSONArrayLIZJ != null) {
            int length = jSONArrayLIZJ.length();
            for (int i = 0; i < length; i++) {
                CollectionsKt___CollectionsKt.plus((Collection<? extends String>) arrayList, JSONArrayProtectorUtils.getString(jSONArrayLIZJ, i));
            }
        }
        c2305311F5i.LIZJ = arrayList;
        return c2305311F5i;
    }

    @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor
    public final void LIZ(C1024030ce6 initInfo) {
        Intrinsics.checkNotNullParameter(initInfo, "initInfo");
        if (Intrinsics.areEqual(initInfo.LIZJ, Boolean.FALSE)) {
            return;
        }
        this.LIZ.LIZ(new C2305361F5n(initInfo.LIZ, initInfo.LIZIZ, Boolean.TRUE));
        if (LIZJ() != null) {
            AnnieXRedirectImplProcessor annieXRedirectImplProcessor = this.LIZ;
            C2305311F5i c2305311F5iLIZJ = LIZJ();
            Intrinsics.checkNotNull(c2305311F5iLIZJ);
            annieXRedirectImplProcessor.LJI(c2305311F5iLIZJ);
        }
        IndividualManager.obtainManager("Bullet").registerListener(new SettingsUpdateListener() { // from class: X.1F5h
            @Override // com.bytedance.news.common.settings.SettingsUpdateListener
            public final void onSettingsUpdate(SettingsData settingsData) {
                this.LIZ.getClass();
                if (C2305291F5g.LIZJ() != null) {
                    AnnieXRedirectImplProcessor annieXRedirectImplProcessor2 = this.LIZ.LIZ;
                    C2305311F5i c2305311F5iLIZJ2 = C2305291F5g.LIZJ();
                    Intrinsics.checkNotNull(c2305311F5iLIZJ2);
                    annieXRedirectImplProcessor2.LJI(c2305311F5iLIZJ2);
                }
            }
        }, false);
    }

    @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor
    public final boolean LIZIZ(Uri uri) throws IOException {
        ArrayList<String> arrayList;
        ArrayList<String> arrayListLJIIJJI;
        Intrinsics.checkNotNullParameter(uri, "uri");
        AnnieXRedirectImplProcessor annieXRedirectImplProcessor = this.LIZ;
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
        C21286518Bw uri2 = C21286618Bx.LIZ(string);
        Intrinsics.checkNotNull(uri2);
        annieXRedirectImplProcessor.getClass();
        Intrinsics.checkNotNullParameter(uri2, "uri");
        C2305311F5i c2305311F5i = annieXRedirectImplProcessor.LIZLLL;
        if (c2305311F5i != null) {
            arrayList = c2305311F5i.LIZJ;
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            Intrinsics.checkNotNull(c2305311F5i);
            arrayListLJIIJJI = c2305311F5i.LIZJ;
            Intrinsics.checkNotNull(arrayListLJIIJJI);
        } else {
            arrayListLJIIJJI = C948920agx.LJIIJJI(new String[0]);
            C948920agx.LJIIJ("lynxview", arrayListLJIIJJI);
            Intrinsics.checkNotNullParameter(arrayListLJIIJJI, "<this>");
            arrayListLJIIJJI.add("lynxview_popup");
            arrayListLJIIJJI.add("webview");
            arrayListLJIIJJI.add("webview_popup");
            arrayListLJIIJJI.add("polaris/lynx");
            arrayListLJIIJJI.add("hunter_lynxview");
            arrayListLJIIJJI.add("hunter_popup");
            arrayListLJIIJJI.add("webcast_redirect");
            arrayListLJIIJJI.add("webcast_lynxview");
            arrayListLJIIJJI.add("webcast_webview");
        }
        String strLIZ = uri2.LIZ();
        int i = 0;
        while (true) {
            Intrinsics.checkNotNull(arrayListLJIIJJI);
            if (i >= C948920agx.LJ(arrayListLJIIJJI)) {
                return false;
            }
            if (Intrinsics.areEqual(arrayListLJIIJJI.get(i), strLIZ)) {
                return true;
            }
            i++;
        }
    }

    @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor
    public final boolean redirect(String schema, IAnnieXRedirectProcessor.RedirectCallback redirectCallback) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return this.LIZ.LJ(schema, new C2305281F5f(redirectCallback));
    }
}
