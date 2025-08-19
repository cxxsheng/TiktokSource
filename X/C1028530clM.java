package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0clM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1028530clM {
    public static final List<InterfaceC1028570clQ> LIZ;

    static {
        final List listListOf = CollectionsKt__CollectionsJVMKt.listOf("enter_from");
        final Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("poi_inner_personal_enter_page", "personal_enter_page"), TuplesKt.to("poi_inner_personal_enter_method", "personal_enter_method"));
        LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1028570clQ[]{new InterfaceC1028570clQ() { // from class: X.0dlM
            @Override // X.InterfaceC1028570clQ
            public final void LIZ(SharePackage sharePackage, JSONObject lifeShareExt) throws JSONException {
                Intrinsics.checkNotNullParameter(lifeShareExt, "lifeShareExt");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                String string = sharePackage.getExtras().getString("poi_inner_poi_enter_page");
                if (C1027510cji.LIZ(string)) {
                    lifeShareExt.put("poi_enter_page", string);
                }
                String string2 = sharePackage.getExtras().getString("poi_inner_poi_enter_method");
                if (C1027510cji.LIZ(string)) {
                    lifeShareExt.put("poi_enter_method", string2);
                }
            }

            @Override // X.InterfaceC1028570clQ
            public final void LIZIZ(JSONObject lifeShareExt, Context context, AwemeSharePackage sharePackage) throws JSONException {
                PoiFeedParam poiFeedParam;
                Activity activity;
                Intent intent;
                Bundle extras;
                Intrinsics.checkNotNullParameter(lifeShareExt, "lifeShareExt");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Serializable serializable = null;
                if ((context instanceof Activity) && (activity = (Activity) context) != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null) {
                    serializable = extras.getSerializable("poi_feed_param");
                }
                if (!(serializable instanceof PoiFeedParam) || (poiFeedParam = (PoiFeedParam) serializable) == null) {
                    if (!(context instanceof Application) || (context = AppMonitor.INSTANCE.getCurrentActivity()) != null) {
                        C1994307ko.b.getClass();
                        poiFeedParam = C562730LvQ.LIZ(context).getPoiFeedParam();
                        if (poiFeedParam == null) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                String previousEnterFrom = poiFeedParam.getPreviousEnterFrom();
                String previousEnterMethod = poiFeedParam.getPreviousEnterMethod();
                if (C1027510cji.LIZ(previousEnterFrom)) {
                    lifeShareExt.put("poi_enter_page", previousEnterFrom);
                    sharePackage.getExtras().putString("poi_inner_poi_enter_page", previousEnterFrom);
                }
                if (C1027510cji.LIZ(previousEnterMethod)) {
                    lifeShareExt.put("poi_enter_method", previousEnterMethod);
                    sharePackage.getExtras().putString("poi_inner_poi_enter_method", previousEnterMethod);
                }
            }
        }, new InterfaceC1028570clQ(listListOf) { // from class: X.0clJ
            public final List<String> LIZ;

            {
                Intrinsics.checkNotNullParameter(listListOf, "keyInfo");
                this.LIZ = listListOf;
            }

            @Override // X.InterfaceC1028570clQ
            public final void LIZ(SharePackage sharePackage, JSONObject lifeShareExt) throws JSONException {
                Intrinsics.checkNotNullParameter(lifeShareExt, "lifeShareExt");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                for (String str : this.LIZ) {
                    String string = sharePackage.getExtras().getString(str);
                    if (C1027510cji.LIZ(string)) {
                        lifeShareExt.put(str, string);
                    }
                }
            }

            @Override // X.InterfaceC1028570clQ
            public final void LIZIZ(JSONObject lifeShareExt, Context context, AwemeSharePackage sharePackage) throws JSONException {
                Intrinsics.checkNotNullParameter(lifeShareExt, "lifeShareExt");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                for (String str : this.LIZ) {
                    String string = sharePackage.getExtras().getString(str);
                    if (string != null && C1027510cji.LIZ(string)) {
                        lifeShareExt.put(str, string);
                    }
                }
            }
        }, new InterfaceC1028570clQ(mapMapOf) { // from class: X.0clI
            public final Map<String, String> LIZ;

            {
                Intrinsics.checkNotNullParameter(mapMapOf, "extraKeyAndMobKeyPairList");
                this.LIZ = mapMapOf;
            }

            @Override // X.InterfaceC1028570clQ
            public final void LIZ(SharePackage sharePackage, JSONObject lifeShareExt) throws JSONException {
                Intrinsics.checkNotNullParameter(lifeShareExt, "lifeShareExt");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                for (Map.Entry<String, String> entry : this.LIZ.entrySet()) {
                    String string = sharePackage.getExtras().getString(entry.getKey());
                    if (C1027510cji.LIZ(string)) {
                        lifeShareExt.put(entry.getValue(), string);
                    }
                }
            }

            @Override // X.InterfaceC1028570clQ
            public final void LIZIZ(JSONObject lifeShareExt, Context context, AwemeSharePackage sharePackage) throws JSONException {
                String str;
                Intrinsics.checkNotNullParameter(lifeShareExt, "lifeShareExt");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                if (!(context instanceof Application) || (context = AppMonitor.INSTANCE.getCurrentActivity()) != null) {
                    C1994307ko.b.getClass();
                    FeedParam feedParamLIZ = C562730LvQ.LIZ(context);
                    for (Map.Entry<String, String> entry : this.LIZ.entrySet()) {
                        HashMap<String, String> map = feedParamLIZ.logExtra;
                        if (map != null && (str = map.get(entry.getKey())) != null && C1027510cji.LIZ(str)) {
                            FragmentBundleDataDelegateKt.put(sharePackage.getExtras(), entry.getKey(), str);
                            lifeShareExt.put(entry.getValue(), str);
                        }
                    }
                }
            }
        }});
    }
}
