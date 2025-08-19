package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0oYV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1481840oYV {
    public static final String LIZLLL(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        if (!Intrinsics.areEqual(uri.getScheme(), "http") && !Intrinsics.areEqual(uri.getScheme(), "https")) {
            String strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(uri, "a_surl");
            if (strSafeGetQueryParameter == null) {
                String strSafeGetQueryParameter2 = ExtKt.safeGetQueryParameter(uri, "surl");
                if (strSafeGetQueryParameter2 == null) {
                    return ExtKt.safeGetQueryParameter(uri, "url");
                }
                return strSafeGetQueryParameter2;
            }
            return strSafeGetQueryParameter;
        }
        return uri.toString();
    }

    public static final boolean LIZ(C1481870oYY pageOptContainer, Uri uri) {
        Intrinsics.checkNotNullParameter(pageOptContainer, "pageOptContainer");
        Intrinsics.checkNotNullParameter(uri, "uri");
        ArrayList arrayList = new ArrayList();
        List<? extends String> value = new SSettingKey<List<? extends String>>() { // from class: X.01jH
            {
                new ArrayList();
                new ArrayList();
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        arrayList.addAll(value);
        ArrayList arrayList2 = new ArrayList();
        List<? extends String> value2 = new SSettingKey<List<? extends String>>() { // from class: X.01jJ
            {
                new ArrayList();
                new ArrayList();
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        arrayList2.addAll(value2);
        Boolean value3 = new SSettingKey<Boolean>() { // from class: X.0OlX
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        return LIZJ(pageOptContainer, uri, arrayList, arrayList2, "flow", value3.booleanValue());
    }

    public static final boolean LIZIZ(C1481870oYY pageOptContainer, Uri uri) {
        Intrinsics.checkNotNullParameter(pageOptContainer, "pageOptContainer");
        Intrinsics.checkNotNullParameter(uri, "uri");
        ArrayList arrayList = new ArrayList();
        List<? extends String> value = new SSettingKey<List<? extends String>>() { // from class: X.01jK
            {
                new ArrayList();
                new ArrayList();
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        arrayList.addAll(value);
        ArrayList arrayList2 = new ArrayList();
        List<? extends String> value2 = C458501jg.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        arrayList2.addAll(value2);
        Boolean value3 = new SSettingKey<Boolean>() { // from class: X.0OlZ
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        return LIZJ(pageOptContainer, uri, arrayList, arrayList2, "lite_page", value3.booleanValue());
    }

    public static final boolean LJ(String str, Context context, Uri uri, Bundle bundle, String tag) {
        IBaseBrowserService iBaseBrowserService;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.areEqual(str, "lite_page") && (context = ActivityUtil.LIZJ(context, false)) == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前有效的activity为: ");
        sb.append(context);
        ALogger.i(tag, StringBuilderCache.release(sb));
        if (ServiceManager.getService(IBrowserService.class) == null || (iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class)) == null) {
            return false;
        }
        if (uri.getQueryParameter("page_type_opt") == null || !Intrinsics.areEqual(uri.getQueryParameter("page_type_opt"), str)) {
            Uri.Builder builderAppendQueryParameter = uri.buildUpon().appendQueryParameter("page_type_opt", str);
            String strLIZLLL = LIZLLL(uri);
            if (strLIZLLL == null) {
                strLIZLLL = uri.toString();
                Intrinsics.checkNotNullExpressionValue(strLIZLLL, "toString(...)");
            }
            List<? extends String> value = new SSettingKey<List<? extends String>>() { // from class: X.01jI
                {
                    new ArrayList();
                    new ArrayList();
                }
            }.getValue();
            Intrinsics.checkNotNull(value);
            Iterator<T> it = value.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) strLIZLLL, (CharSequence) it.next(), false, 2, (Object) null)) {
                    builderAppendQueryParameter.appendQueryParameter("enable_engine_preload", "false");
                    break;
                }
            }
            uri = builderAppendQueryParameter.build();
            Intrinsics.checkNotNull(uri);
        }
        return iBaseBrowserService.showLitePage(context, uri, new CommonLifecycle(), bundle);
    }

    public static final boolean LIZJ(C1481870oYY c1481870oYY, Uri uri, List<String> list, List<String> list2, String str, boolean z) {
        if (!z) {
            return false;
        }
        String strLIZLLL = LIZLLL(uri);
        if (strLIZLLL == null) {
            strLIZLLL = uri.toString();
            Intrinsics.checkNotNullExpressionValue(strLIZLLL, "toString(...)");
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) strLIZLLL, (CharSequence) it.next(), false, 2, (Object) null)) {
                return false;
            }
        }
        if (Intrinsics.areEqual(c1481870oYY.LIZ, str)) {
            return true;
        }
        Iterator it2 = ((ArrayList) list2).iterator();
        while (it2.hasNext()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) strLIZLLL, (CharSequence) it2.next(), false, 2, (Object) null)) {
                c1481870oYY.LIZ = str;
                return true;
            }
        }
        return false;
    }
}
