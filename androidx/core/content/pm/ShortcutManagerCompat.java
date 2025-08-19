package androidx.core.content.pm;

import X.AbstractC442070HFa;
import X.AbstractC442090HFc;
import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.core.content.ContextCompat;
import androidx.core.content.pm.ShortcutInfoCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes3.dex */
public class ShortcutManagerCompat {
    public static volatile List<AbstractC442090HFc> sShortcutInfoChangeListeners;
    public static volatile AbstractC442070HFa<?> sShortcutInfoCompatSaver;

    public static List androidx_core_content_pm_ShortcutManagerCompat_1656872096_android_content_pm_PackageManager_queryIntentActivities(PackageManager packageManager, Intent intent, int i) {
        if (HeliosOptimize.shouldSkip(101311, packageManager)) {
            return packageManager.queryIntentActivities(intent, i);
        }
        Object[] objArr = {intent, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101311, packageManager, objArr)) {
            return packageManager.queryIntentActivities(intent, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;I)Ljava/util/List;");
        extraInfo.setHashTokenValue(1656872096);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101311, "android/content/pm/PackageManager", "queryIntentActivities", packageManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : packageManager.queryIntentActivities(intent, i);
    }

    public static List<AbstractC442090HFc> getShortcutInfoChangeListeners() {
        return sShortcutInfoChangeListeners;
    }

    public static void setShortcutInfoChangeListeners(List<AbstractC442090HFc> list) {
        sShortcutInfoChangeListeners = list;
    }

    public static void setShortcutInfoCompatSaver(AbstractC442070HFa<Void> abstractC442070HFa) {
        sShortcutInfoCompatSaver = abstractC442070HFa;
    }

    public static int getIconMaxHeight(Context context) {
        context.getClass();
        if (Build.VERSION.SDK_INT >= 25) {
            return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getIconMaxHeight();
        }
        return getIconDimensionInternal(context, false);
    }

    public static int getIconMaxWidth(Context context) {
        context.getClass();
        if (Build.VERSION.SDK_INT >= 25) {
            return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getIconMaxWidth();
        }
        return getIconDimensionInternal(context, true);
    }

    public static int getMaxShortcutCountPerActivity(Context context) {
        context.getClass();
        if (Build.VERSION.SDK_INT >= 25) {
            return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getMaxShortcutCountPerActivity();
        }
        return 5;
    }

    public static String getShortcutInfoCompatWithLowestRank(List<ShortcutInfoCompat> list) {
        int rank = -1;
        String id = null;
        for (ShortcutInfoCompat shortcutInfoCompat : list) {
            if (shortcutInfoCompat.getRank() > rank) {
                id = shortcutInfoCompat.getId();
                rank = shortcutInfoCompat.getRank();
            }
        }
        return id;
    }

    public static AbstractC442070HFa<?> getShortcutInfoSaverInstance(Context context) {
        if (sShortcutInfoCompatSaver == null) {
            try {
                sShortcutInfoCompatSaver = (AbstractC442070HFa) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("androidx.sharetarget.ShortcutInfoCompatSaverImpl", false, ShortcutManagerCompat.class.getClassLoader()).getMethod("getInstance", Context.class), null, new Object[]{context});
            } catch (Exception unused) {
            }
            if (sShortcutInfoCompatSaver == null) {
                sShortcutInfoCompatSaver = new AbstractC442070HFa<Void>() { // from class: X.0HFb
                    @Override // X.AbstractC442070HFa
                    public final /* bridge */ /* synthetic */ void LIZ() {
                    }

                    @Override // X.AbstractC442070HFa
                    public final /* bridge */ /* synthetic */ void LIZIZ() {
                    }

                    @Override // X.AbstractC442070HFa
                    public final /* bridge */ /* synthetic */ void LIZJ() {
                    }
                };
            }
        }
        return sShortcutInfoCompatSaver;
    }

    public static boolean isRateLimitingActive(Context context) {
        context.getClass();
        if (Build.VERSION.SDK_INT >= 25) {
            return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).isRateLimitingActive();
        }
        if (getShortcuts(context, 3).size() == getMaxShortcutCountPerActivity(context)) {
            return true;
        }
        return false;
    }

    public static void removeAllDynamicShortcuts(Context context) {
        if (Build.VERSION.SDK_INT >= 25) {
            ((ShortcutManager) context.getSystemService(ShortcutManager.class)).removeAllDynamicShortcuts();
        }
        getShortcutInfoSaverInstance(context).LIZIZ();
        Iterator<AbstractC442090HFc> it = getShortcutInfoListeners(context).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    public static List<ShortcutInfoCompat> getDynamicShortcuts(Context context) {
        if (Build.VERSION.SDK_INT >= 25) {
            List<ShortcutInfo> dynamicShortcuts = ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getDynamicShortcuts();
            ArrayList arrayList = new ArrayList(dynamicShortcuts.size());
            Iterator<ShortcutInfo> it = dynamicShortcuts.iterator();
            while (it.hasNext()) {
                arrayList.add(new ShortcutInfoCompat.Builder(context, it.next()).build());
            }
            return arrayList;
        }
        try {
            getShortcutInfoSaverInstance(context).getClass();
            return new ArrayList();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public static List<AbstractC442090HFc> getShortcutInfoListeners(Context context) {
        Bundle bundle;
        String string;
        if (sShortcutInfoChangeListeners == null) {
            ArrayList arrayList = new ArrayList();
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("androidx.core.content.pm.SHORTCUT_LISTENER");
            intent.setPackage(context.getPackageName());
            Iterator it = androidx_core_content_pm_ShortcutManagerCompat_1656872096_android_content_pm_PackageManager_queryIntentActivities(packageManager, intent, 128).iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = ((ResolveInfo) it.next()).activityInfo;
                if (activityInfo != null && (bundle = activityInfo.metaData) != null && (string = bundle.getString("androidx.core.content.pm.shortcut_listener_impl")) != null) {
                    try {
                        arrayList.add((AbstractC442090HFc) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(string, false, ShortcutManagerCompat.class.getClassLoader()).getMethod("getInstance", Context.class), null, new Object[]{context}));
                    } catch (Exception unused) {
                    }
                }
            }
            if (sShortcutInfoChangeListeners == null) {
                sShortcutInfoChangeListeners = arrayList;
            }
        }
        return sShortcutInfoChangeListeners;
    }

    public static boolean isRequestPinShortcutSupported(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).isRequestPinShortcutSupported();
        }
        if (ContextCompat.checkSelfPermission(context, "com.android.launcher.permission.INSTALL_SHORTCUT") != 0) {
            return false;
        }
        Iterator<ResolveInfo> it = context.getPackageManager().queryBroadcastReceivers(new Intent("com.android.launcher.action.INSTALL_SHORTCUT"), 0).iterator();
        while (it.hasNext()) {
            String str = it.next().activityInfo.permission;
            if (TextUtils.isEmpty(str) || "com.android.launcher.permission.INSTALL_SHORTCUT".equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static void convertUriIconsToBitmapIcons(Context context, List<ShortcutInfoCompat> list) {
        Iterator it = new ArrayList(list).iterator();
        while (it.hasNext()) {
            ShortcutInfoCompat shortcutInfoCompat = (ShortcutInfoCompat) it.next();
            if (!convertUriIconToBitmapIcon(context, shortcutInfoCompat)) {
                list.remove(shortcutInfoCompat);
            }
        }
    }

    public static boolean convertUriIconToBitmapIcon(Context context, ShortcutInfoCompat shortcutInfoCompat) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
        IconCompat iconCompatCreateWithBitmap;
        IconCompat iconCompat = shortcutInfoCompat.mIcon;
        if (iconCompat == null) {
            return false;
        }
        int i = iconCompat.mType;
        if (i != 6 && i != 4) {
            return true;
        }
        InputStream uriInputStream = iconCompat.getUriInputStream(context);
        if (uriInputStream == null || (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(uriInputStream)) == null) {
            return false;
        }
        if (i == 6) {
            iconCompatCreateWithBitmap = IconCompat.createWithAdaptiveBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream);
        } else {
            iconCompatCreateWithBitmap = IconCompat.createWithBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream);
        }
        shortcutInfoCompat.mIcon = iconCompatCreateWithBitmap;
        return true;
    }

    public static Intent createShortcutResultIntent(Context context, ShortcutInfoCompat shortcutInfoCompat) throws PackageManager.NameNotFoundException {
        Intent intent;
        if (Build.VERSION.SDK_INT < 26 || (intent = ((ShortcutManager) context.getSystemService(ShortcutManager.class)).createShortcutResultIntent(shortcutInfoCompat.toShortcutInfo())) == null) {
            intent = new Intent();
        }
        shortcutInfoCompat.addToIntent(intent);
        return intent;
    }

    public static int getIconDimensionInternal(Context context, boolean z) {
        int i;
        float f;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null && !activityManager.isLowRamDevice()) {
            i = 96;
        } else {
            i = 48;
        }
        int iMax = Math.max(1, i);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (z) {
            f = displayMetrics.xdpi;
        } else {
            f = displayMetrics.ydpi;
        }
        return (int) (iMax * (f / 160.0f));
    }

    public static void removeDynamicShortcuts(Context context, List<String> list) {
        if (Build.VERSION.SDK_INT >= 25) {
            ((ShortcutManager) context.getSystemService(ShortcutManager.class)).removeDynamicShortcuts(list);
        }
        getShortcutInfoSaverInstance(context).LIZJ();
        Iterator<AbstractC442090HFc> it = getShortcutInfoListeners(context).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    public static void removeLongLivedShortcuts(Context context, List<String> list) {
        if (Build.VERSION.SDK_INT < 30) {
            removeDynamicShortcuts(context, list);
            return;
        }
        ((ShortcutManager) context.getSystemService(ShortcutManager.class)).removeLongLivedShortcuts(list);
        getShortcutInfoSaverInstance(context).LIZJ();
        Iterator<AbstractC442090HFc> it = getShortcutInfoListeners(context).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    public static List<ShortcutInfoCompat> removeShortcutsExcludedFromSurface(List<ShortcutInfoCompat> list, int i) {
        Objects.requireNonNull(list);
        if (Build.VERSION.SDK_INT > 32) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list);
        for (ShortcutInfoCompat shortcutInfoCompat : list) {
            if (shortcutInfoCompat.isExcludedFromSurfaces(i)) {
                arrayList.remove(shortcutInfoCompat);
            }
        }
        return arrayList;
    }

    public static void reportShortcutUsed(Context context, String str) {
        context.getClass();
        str.getClass();
        if (Build.VERSION.SDK_INT >= 25) {
            ((ShortcutManager) context.getSystemService(ShortcutManager.class)).reportShortcutUsed(str);
        }
        for (AbstractC442090HFc abstractC442090HFc : getShortcutInfoListeners(context)) {
            Collections.singletonList(str);
            abstractC442090HFc.getClass();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean addDynamicShortcuts(android.content.Context r5, java.util.List<androidx.core.content.pm.ShortcutInfoCompat> r6) {
        /*
            r3 = 1
            java.util.List r4 = removeShortcutsExcludedFromSurface(r6, r3)
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 29
            if (r1 > r0) goto L12
            convertUriIconsToBitmapIcons(r5, r4)
            r0 = 25
            if (r1 < r0) goto L3f
        L12:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r4.iterator()
        L1b:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r1.next()
            androidx.core.content.pm.ShortcutInfoCompat r0 = (androidx.core.content.pm.ShortcutInfoCompat) r0
            android.content.pm.ShortcutInfo r0 = r0.toShortcutInfo()
            r2.add(r0)
            goto L1b
        L2f:
            java.lang.Class<android.content.pm.ShortcutManager> r0 = android.content.pm.ShortcutManager.class
            java.lang.Object r0 = r5.getSystemService(r0)
            android.content.pm.ShortcutManager r0 = (android.content.pm.ShortcutManager) r0
            boolean r0 = r0.addDynamicShortcuts(r2)
            if (r0 != 0) goto L3f
            r0 = 0
            return r0
        L3f:
            X.0HFa r0 = getShortcutInfoSaverInstance(r5)
            r0.LIZ()
            java.util.List r0 = getShortcutInfoListeners(r5)
            java.util.Iterator r1 = r0.iterator()
        L4e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r1.next()
            r0.getClass()
            goto L4e
        L5c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.pm.ShortcutManagerCompat.addDynamicShortcuts(android.content.Context, java.util.List):boolean");
    }

    public static void enableShortcuts(Context context, List<ShortcutInfoCompat> list) {
        List<ShortcutInfoCompat> listRemoveShortcutsExcludedFromSurface = removeShortcutsExcludedFromSurface(list, 1);
        if (Build.VERSION.SDK_INT >= 25) {
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<ShortcutInfoCompat> it = listRemoveShortcutsExcludedFromSurface.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().mId);
            }
            ((ShortcutManager) context.getSystemService(ShortcutManager.class)).enableShortcuts(arrayList);
        }
        getShortcutInfoSaverInstance(context).LIZ();
        Iterator<AbstractC442090HFc> it2 = getShortcutInfoListeners(context).iterator();
        while (it2.hasNext()) {
            it2.next().getClass();
        }
    }

    public static List<ShortcutInfoCompat> getShortcuts(Context context, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            return ShortcutInfoCompat.fromShortcuts(context, ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getShortcuts(i));
        }
        if (i2 >= 25) {
            ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
            ArrayList arrayList = new ArrayList();
            if ((i & 1) != 0) {
                arrayList.addAll(shortcutManager.getManifestShortcuts());
            }
            if ((i & 2) != 0) {
                arrayList.addAll(shortcutManager.getDynamicShortcuts());
            }
            if ((i & 4) != 0) {
                arrayList.addAll(shortcutManager.getPinnedShortcuts());
            }
            return ShortcutInfoCompat.fromShortcuts(context, arrayList);
        }
        if ((i & 2) != 0) {
            try {
                getShortcutInfoSaverInstance(context).getClass();
                return new ArrayList();
            } catch (Exception unused) {
            }
        }
        return Collections.emptyList();
    }

    public static boolean setDynamicShortcuts(Context context, List<ShortcutInfoCompat> list) {
        context.getClass();
        list.getClass();
        List<ShortcutInfoCompat> listRemoveShortcutsExcludedFromSurface = removeShortcutsExcludedFromSurface(list, 1);
        if (Build.VERSION.SDK_INT >= 25) {
            ArrayList arrayList = new ArrayList(listRemoveShortcutsExcludedFromSurface.size());
            Iterator<ShortcutInfoCompat> it = listRemoveShortcutsExcludedFromSurface.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().toShortcutInfo());
            }
            if (!((ShortcutManager) context.getSystemService(ShortcutManager.class)).setDynamicShortcuts(arrayList)) {
                return false;
            }
        }
        getShortcutInfoSaverInstance(context).LIZIZ();
        getShortcutInfoSaverInstance(context).LIZ();
        Iterator<AbstractC442090HFc> it2 = getShortcutInfoListeners(context).iterator();
        while (it2.hasNext()) {
            it2.next().getClass();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean updateShortcuts(android.content.Context r5, java.util.List<androidx.core.content.pm.ShortcutInfoCompat> r6) {
        /*
            r3 = 1
            java.util.List r4 = removeShortcutsExcludedFromSurface(r6, r3)
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 29
            if (r1 > r0) goto L12
            convertUriIconsToBitmapIcons(r5, r4)
            r0 = 25
            if (r1 < r0) goto L3f
        L12:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r4.iterator()
        L1b:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r1.next()
            androidx.core.content.pm.ShortcutInfoCompat r0 = (androidx.core.content.pm.ShortcutInfoCompat) r0
            android.content.pm.ShortcutInfo r0 = r0.toShortcutInfo()
            r2.add(r0)
            goto L1b
        L2f:
            java.lang.Class<android.content.pm.ShortcutManager> r0 = android.content.pm.ShortcutManager.class
            java.lang.Object r0 = r5.getSystemService(r0)
            android.content.pm.ShortcutManager r0 = (android.content.pm.ShortcutManager) r0
            boolean r0 = r0.updateShortcuts(r2)
            if (r0 != 0) goto L3f
            r0 = 0
            return r0
        L3f:
            X.0HFa r0 = getShortcutInfoSaverInstance(r5)
            r0.LIZ()
            java.util.List r0 = getShortcutInfoListeners(r5)
            java.util.Iterator r1 = r0.iterator()
        L4e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r1.next()
            r0.getClass()
            goto L4e
        L5c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.pm.ShortcutManagerCompat.updateShortcuts(android.content.Context, java.util.List):boolean");
    }

    public static boolean pushDynamicShortcut(Context context, ShortcutInfoCompat shortcutInfoCompat) {
        context.getClass();
        shortcutInfoCompat.getClass();
        int i = Build.VERSION.SDK_INT;
        if (i <= 32 && shortcutInfoCompat.isExcludedFromSurfaces(1)) {
            for (AbstractC442090HFc abstractC442090HFc : getShortcutInfoListeners(context)) {
                Collections.singletonList(shortcutInfoCompat);
                abstractC442090HFc.getClass();
            }
            return true;
        }
        int maxShortcutCountPerActivity = getMaxShortcutCountPerActivity(context);
        if (maxShortcutCountPerActivity == 0) {
            return false;
        }
        if (i <= 29) {
            convertUriIconToBitmapIcon(context, shortcutInfoCompat);
            if (i >= 25) {
                ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
                if (shortcutManager.isRateLimitingActive()) {
                    return false;
                }
                List<ShortcutInfo> dynamicShortcuts = shortcutManager.getDynamicShortcuts();
                if (dynamicShortcuts.size() >= maxShortcutCountPerActivity) {
                    String[] strArr = new String[1];
                    int rank = -1;
                    String id = null;
                    for (ShortcutInfo shortcutInfo : dynamicShortcuts) {
                        if (shortcutInfo.getRank() > rank) {
                            id = shortcutInfo.getId();
                            rank = shortcutInfo.getRank();
                        }
                    }
                    strArr[0] = id;
                    shortcutManager.removeDynamicShortcuts(Arrays.asList(strArr));
                }
                shortcutManager.addDynamicShortcuts(Arrays.asList(shortcutInfoCompat.toShortcutInfo()));
            }
        } else {
            ((ShortcutManager) context.getSystemService(ShortcutManager.class)).pushDynamicShortcut(shortcutInfoCompat.toShortcutInfo());
        }
        AbstractC442070HFa<?> shortcutInfoSaverInstance = getShortcutInfoSaverInstance(context);
        try {
            shortcutInfoSaverInstance.getClass();
            ArrayList arrayList = new ArrayList();
            if (arrayList.size() >= maxShortcutCountPerActivity) {
                Arrays.asList(getShortcutInfoCompatWithLowestRank(arrayList));
                shortcutInfoSaverInstance.LIZJ();
            }
            Arrays.asList(shortcutInfoCompat);
            shortcutInfoSaverInstance.LIZ();
            for (AbstractC442090HFc abstractC442090HFc2 : getShortcutInfoListeners(context)) {
                Collections.singletonList(shortcutInfoCompat);
                abstractC442090HFc2.getClass();
            }
            reportShortcutUsed(context, shortcutInfoCompat.getId());
            return true;
        } catch (Exception unused) {
            for (AbstractC442090HFc abstractC442090HFc3 : getShortcutInfoListeners(context)) {
                Collections.singletonList(shortcutInfoCompat);
                abstractC442090HFc3.getClass();
            }
            reportShortcutUsed(context, shortcutInfoCompat.getId());
            return false;
        } catch (Throwable th) {
            for (AbstractC442090HFc abstractC442090HFc4 : getShortcutInfoListeners(context)) {
                Collections.singletonList(shortcutInfoCompat);
                abstractC442090HFc4.getClass();
            }
            reportShortcutUsed(context, shortcutInfoCompat.getId());
            throw th;
        }
    }

    public static void disableShortcuts(Context context, List<String> list, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 25) {
            ((ShortcutManager) context.getSystemService(ShortcutManager.class)).disableShortcuts(list, charSequence);
        }
        getShortcutInfoSaverInstance(context).LIZJ();
        Iterator<AbstractC442090HFc> it = getShortcutInfoListeners(context).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    public static boolean requestPinShortcut(Context context, ShortcutInfoCompat shortcutInfoCompat, final IntentSender intentSender) throws PackageManager.NameNotFoundException {
        int i = Build.VERSION.SDK_INT;
        if (i <= 32) {
            if (shortcutInfoCompat.isExcludedFromSurfaces(1)) {
                return false;
            }
            if (i < 26) {
                if (!isRequestPinShortcutSupported(context)) {
                    return false;
                }
                Intent intent = new Intent("com.android.launcher.action.INSTALL_SHORTCUT");
                shortcutInfoCompat.addToIntent(intent);
                if (intentSender == null) {
                    context.sendBroadcast(intent);
                    return true;
                }
                context.sendOrderedBroadcast(intent, null, new BroadcastReceiver() { // from class: X.0Gzp
                    public AsyncContext _async_context;

                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context2, Intent intent2) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent2);
                            LocationManagerLancet.dealWithLocationEnableChanged(intent2);
                            if (!AppMonitor.INSTANCE.isAppBackground() && intent2 != null && !JatoBoostLancet.ignoreActionList.contains(intent2.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                PlayerJatoHelper.onReceiverReceive();
                            }
                            try {
                                intentSender.sendIntent(context2, 0, null, null, null);
                            } catch (IntentSender.SendIntentException unused) {
                            }
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }
                }, null, -1, null, null);
                return true;
            }
        }
        return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).requestPinShortcut(shortcutInfoCompat.toShortcutInfo(), intentSender);
    }
}
