package X;

import android.net.Uri;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0pvw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534810pvw {
    public static final List<String> LIZ;
    public static final List<String> LIZIZ;
    public static final List<String> LIZJ;
    public static final List<String> LIZLLL;

    static {
        BulletSettings bulletSettingsProvideBulletSettings;
        List<String> listEmptyList;
        List<String> listEmptyList2;
        List<String> listEmptyList3;
        List<String> listEmptyList4;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null) {
            bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings();
        } else {
            bulletSettingsProvideBulletSettings = null;
        }
        List<String> listAnnieLiteWhiteList = IConditionCallKt.annieLiteWhiteList();
        if (bulletSettingsProvideBulletSettings == null || (listEmptyList = bulletSettingsProvideBulletSettings.getBulletLitePageWhiteList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        LIZ = CollectionsKt___CollectionsKt.plus((Collection) listAnnieLiteWhiteList, (Iterable) listEmptyList);
        List<String> listAnnieLiteBlackList = IConditionCallKt.annieLiteBlackList();
        if (bulletSettingsProvideBulletSettings == null || (listEmptyList2 = bulletSettingsProvideBulletSettings.getBulletLitePageBlackList()) == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        LIZIZ = CollectionsKt___CollectionsKt.plus((Collection) listAnnieLiteBlackList, (Iterable) listEmptyList2);
        List<String> listAnnieFlowWhiteList = IConditionCallKt.annieFlowWhiteList();
        if (bulletSettingsProvideBulletSettings == null || (listEmptyList3 = bulletSettingsProvideBulletSettings.getBulletFlowPageWhiteList()) == null) {
            listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
        }
        LIZJ = CollectionsKt___CollectionsKt.plus((Collection) listAnnieFlowWhiteList, (Iterable) listEmptyList3);
        List<String> listAnnieFlowBlackList = IConditionCallKt.annieFlowBlackList();
        if (bulletSettingsProvideBulletSettings == null || (listEmptyList4 = bulletSettingsProvideBulletSettings.getBulletFlowPageBlackList()) == null) {
            listEmptyList4 = CollectionsKt__CollectionsKt.emptyList();
        }
        LIZLLL = CollectionsKt___CollectionsKt.plus((Collection) listAnnieFlowBlackList, (Iterable) listEmptyList4);
    }

    public static final String LIZIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String scheme = uri.getScheme();
        String str = "";
        if (scheme == null) {
            scheme = "";
        }
        String authority = uri.getAuthority();
        if (authority == null) {
            authority = "";
        }
        String path = uri.getPath();
        if (path != null) {
            str = path;
        }
        if (!Intrinsics.areEqual(scheme, "http") && !Intrinsics.areEqual(scheme, "https")) {
            if (!StringsKt__StringsJVMKt.endsWith$default(authority, "_popup", false, 2, null)) {
                if (!StringsKt__StringsJVMKt.endsWith$default(authority, "_page", false, 2, null) && !Intrinsics.areEqual(authority, "lynxview") && !Intrinsics.areEqual(authority, "webview")) {
                    if (!StringsKt__StringsJVMKt.endsWith$default(str, "_popup", false, 2, null)) {
                        if (StringsKt__StringsJVMKt.endsWith$default(str, "_page", false, 2, null) || Intrinsics.areEqual(str, "lynxview") || Intrinsics.areEqual(str, "webview")) {
                        }
                    }
                }
                return "_page";
            }
            return "_popup";
        }
        return "_unknown";
    }

    public static final boolean LIZ(C1490230om2 c1490230om2, Uri uri, boolean z, List<String> list, List<String> list2, String str) {
        if (!z) {
            return false;
        }
        String cdn = ExtKt.getCDN(uri, "default_bid");
        if (cdn == null) {
            cdn = uri.toString();
            Intrinsics.checkNotNullExpressionValue(cdn, "schema.toString()");
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) cdn, (CharSequence) it.next(), false, 2, (Object) null)) {
                return false;
            }
        }
        if (Intrinsics.areEqual(c1490230om2.LIZ, str)) {
            return true;
        }
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) cdn, (CharSequence) it2.next(), false, 2, (Object) null)) {
                c1490230om2.LIZ = str;
                return true;
            }
        }
        return false;
    }
}
