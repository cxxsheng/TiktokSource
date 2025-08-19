package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cUw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1018350cUw implements IRouteListener {
    public static C1018350cUw a;

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void onFailed(String tabId, String url, IRouteListener.FailType type) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void onSuccess(String tabId, IRouteListener.SuccessType type) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void Lx(Bundle params, String tabId, String scene) {
        Bundle extras;
        Intent intent;
        Intent intent2;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(params, "params");
        C1013620cNJ.LIZ(tabId, scene, params);
        if (!Intrinsics.areEqual(tabId, "homepage_mall")) {
            return;
        }
        Activity mainActivity = ActivityStack.getMainActivity();
        if (mainActivity != null && (intent2 = mainActivity.getIntent()) != null && (extras = intent2.getExtras()) != null) {
            ArrayList arrayList = new ArrayList();
            Set<String> setKeySet = params.keySet();
            String str = "";
            if (setKeySet != null) {
                for (String str2 : setKeySet) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str2);
                    sb.append('=');
                    Object obj = params.get(str2);
                    if (obj == null) {
                        obj = "";
                    }
                    sb.append(obj);
                    arrayList.add(StringBuilderCache.release(sb));
                }
            }
            extras.putString("routerParams", CollectionsKt___CollectionsKt.joinToString$default(arrayList, "&", null, null, 0, null, null, 62, null));
            String string = params.getString("enter_from");
            if (string != null) {
                str = string;
            }
            extras.putString("enter_from", str);
        } else {
            extras = null;
        }
        Activity mainActivity2 = ActivityStack.getMainActivity();
        if (mainActivity2 != null && (intent = mainActivity2.getIntent()) != null) {
            intent.replaceExtras(extras);
        }
    }
}
