package X;

import android.R;
import android.content.pm.ActivityInfo;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.mira.Mira;
import com.bytedance.mira.core.MiraResourcesManager;
import com.bytedance.mira.log.MiraLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Hrl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458540Hrl {
    public static int LIZJ(AssetManager assetManager) {
        try {
            if (C457930Hqm.LIZIZ()) {
                Object[] objArr = (Object[]) C02TI.LIZLLL(assetManager, "getApkAssets", new Object[0]);
                if (objArr == null) {
                    return 0;
                }
                return objArr.length;
            }
            return ((Integer) C02TI.LIZLLL(assetManager, "getStringBlockCount", new Object[0])).intValue();
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }

    public static List<String> LIZ(AssetManager assetManager) {
        ArrayList arrayList = new ArrayList();
        if (assetManager == null) {
            return arrayList;
        }
        try {
            if (C457930Hqm.LIZIZ()) {
                Object[] objArr = (Object[]) C02TI.LIZLLL(assetManager, "getApkAssets", new Object[0]);
                if (objArr != null && objArr.length > 0) {
                    for (Object obj : objArr) {
                        arrayList.add((String) C02TI.LIZLLL(obj, "getAssetPath", new Object[0]));
                    }
                }
            } else {
                int iIntValue = ((Integer) C02TI.LIZLLL(assetManager, "getStringBlockCount", new Object[0])).intValue();
                int i = 0;
                while (i < iIntValue) {
                    i++;
                    String str = (String) C02TI.LIZLLL(assetManager, "getCookieName", Integer.valueOf(i));
                    if (!TextUtils.isEmpty(str)) {
                        arrayList.add(str);
                    }
                }
            }
        } catch (Throwable th) {
            MiraLogger.LIZIZ(null, "GetAssetsPaths error. ", th);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return arrayList;
    }

    public static String LIZIZ(AssetManager assetManager) {
        List<String> listLIZ = LIZ(assetManager);
        StringBuilder sb = new StringBuilder("[");
        ArrayList arrayList = (ArrayList) listLIZ;
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
                sb.append(" , ");
            }
            sb.delete(sb.lastIndexOf(" , "), sb.length());
        }
        sb.append("]");
        return sb.toString();
    }

    public static boolean LIZLLL(ActivityInfo activityInfo) throws Resources.NotFoundException {
        Resources resourcesLIZJ;
        Bundle bundle = activityInfo.metaData;
        if ((bundle == null || !bundle.getBoolean("isTranslucent", false)) && activityInfo.getThemeResource() != 16973839 && activityInfo.getThemeResource() != 16973840 && activityInfo.getThemeResource() != 16973841) {
            MiraResourcesManager.LJ().getClass();
            if (!C440040H7f.LIZJ(Mira.LIZ) || (resourcesLIZJ = MiraResourcesManager.LIZJ()) == null) {
                return false;
            }
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = resourcesLIZJ.newTheme();
            themeNewTheme.applyStyle(activityInfo.getThemeResource(), true);
            themeNewTheme.resolveAttribute(R.attr.windowIsTranslucent, typedValue, true);
            TypedArray typedArrayObtainStyledAttributes = themeNewTheme.obtainStyledAttributes(typedValue.resourceId, new int[]{R.attr.windowIsTranslucent});
            boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
            typedArrayObtainStyledAttributes.recycle();
            return z;
        }
        return true;
    }
}
