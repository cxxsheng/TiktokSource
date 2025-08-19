package X;

import android.content.res.ApkAssets;
import android.content.res.AssetManager;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.19uz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21734219uz {
    public static final Method LIZ = C21733819uv.LIZJ(AssetManager.class, "getApkAssets", new Class[0]);
    public static final Method LIZIZ = C21733819uv.LIZJ(AssetManager.class, "getStringBlockCount", new Class[0]);
    public static final Method LIZJ = C21733819uv.LIZJ(AssetManager.class, "getCookieName", Integer.TYPE);

    public static List<String> LIZ(AssetManager assetManager) {
        int length;
        ArrayList arrayList = new ArrayList();
        if (assetManager == null) {
            return arrayList;
        }
        try {
            if (C21734319v0.LIZ()) {
                ApkAssets[] apkAssetsArr = (ApkAssets[]) LIZ.invoke(assetManager, new Object[0]);
                if (apkAssetsArr != null && apkAssetsArr.length != 0) {
                    length = apkAssetsArr.length;
                } else {
                    length = 0;
                }
                for (int i = 0; i < length; i++) {
                    ApkAssets apkAssets = apkAssetsArr[i];
                    if (!TextUtils.isEmpty(apkAssets.getAssetPath())) {
                        arrayList.add(apkAssets.getAssetPath());
                    }
                }
            } else {
                int iIntValue = ((Integer) LIZIZ.invoke(assetManager, new Object[0])).intValue();
                int i2 = 0;
                while (i2 < iIntValue) {
                    i2++;
                    String str = (String) LIZJ.invoke(assetManager, Integer.valueOf(i2));
                    if (!TextUtils.isEmpty(str)) {
                        arrayList.add(str);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    public static Map<String, Object> LIZIZ(AssetManager assetManager) {
        int length;
        HashMap map = new HashMap();
        if (assetManager == null) {
            return map;
        }
        try {
            if (C21734319v0.LIZ()) {
                ApkAssets[] apkAssetsArr = (ApkAssets[]) LIZ.invoke(assetManager, new Object[0]);
                if (apkAssetsArr != null && apkAssetsArr.length != 0) {
                    length = apkAssetsArr.length;
                } else {
                    length = 0;
                }
                for (int i = 0; i < length; i++) {
                    ApkAssets apkAssets = apkAssetsArr[i];
                    String assetPath = apkAssets.getAssetPath();
                    if (!TextUtils.isEmpty(assetPath)) {
                        map.put(assetPath, apkAssets);
                    }
                }
            } else {
                int iIntValue = ((Integer) LIZIZ.invoke(assetManager, new Object[0])).intValue();
                int i2 = 0;
                while (i2 < iIntValue) {
                    i2++;
                    String str = (String) LIZJ.invoke(assetManager, Integer.valueOf(i2));
                    if (!TextUtils.isEmpty(str)) {
                        map.put(str, null);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return map;
    }
}
