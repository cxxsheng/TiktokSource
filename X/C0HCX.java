package X;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.permission.PermissionRequestCallback;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutEntity;
import com.bytedance.bdp.appbase.util.RomUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: X.0HCX, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HCX {
    public static int LIZIZ(Cursor cursor) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex("intent");
        }
        Object[] objArr = {"intent"};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex("intent");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(734662742);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex("intent");
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static boolean LJFF(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).isRequestPinShortcutSupported();
        }
        if (ContextCompat.checkSelfPermission(context, "com.android.launcher.permission.INSTALL_SHORTCUT") != 0) {
            return false;
        }
        return true;
    }

    public static String LIZJ(ShortcutEntity shortcutEntity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(shortcutEntity.getId());
        sb.append(shortcutEntity.getIcon());
        sb.append(shortcutEntity.getLabel());
        return CharacterUtils.md5Hex(StringBuilderCache.release(sb));
    }

    public static C441290HCa LJ(Context context, ShortcutEntity shortcutEntity) {
        C441290HCa c441290HCa = new C441290HCa();
        ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
        if (shortcutManager == null) {
            return c441290HCa;
        }
        Iterator<ShortcutInfo> it = shortcutManager.getPinnedShortcuts().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ShortcutInfo next = it.next();
            if (TextUtils.equals(next.getId(), shortcutEntity.getId())) {
                c441290HCa.LIZ = true;
                PersistableBundle extras = next.getExtras();
                if (extras != null) {
                    if (!TextUtils.equals(LIZJ(shortcutEntity), extras.getString("key_shortcut_id"))) {
                        c441290HCa.LIZIZ = true;
                    }
                }
            }
        }
        return c441290HCa;
    }

    public static C441290HCa LIZLLL(Context context, ShortcutEntity shortcutEntity) {
        String str;
        C441290HCa c441290HCa = new C441290HCa();
        if (context != null && shortcutEntity != null) {
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                BdpLogger.e("CustomShortcutManagerCompat", "should not query in main thread");
            }
            if (Build.VERSION.SDK_INT > 25) {
                return LJ(context, shortcutEntity);
            }
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.HOME");
            PackageManager packageManager = context.getPackageManager();
            ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
            if (resolveInfoResolveActivity == null) {
                BdpLogger.i("CustomShortcutManagerCompat", "resolveInfo not found");
            } else {
                ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
                List<ProviderInfo> listQueryContentProviders = packageManager.queryContentProviders(activityInfo.packageName, activityInfo.applicationInfo.uid, 8);
                if (listQueryContentProviders == null) {
                    BdpLogger.i("CustomShortcutManagerCompat", "providerInfoList not found");
                } else {
                    for (ProviderInfo providerInfo : listQueryContentProviders) {
                        if (!TextUtils.isEmpty(providerInfo.readPermission) && Pattern.matches(".*launcher.*READ_SETTINGS", providerInfo.readPermission)) {
                            str = providerInfo.authority;
                            break;
                        }
                    }
                }
            }
            str = "";
            if (TextUtils.isEmpty(str)) {
                BdpLogger.e("CustomShortcutManagerCompat", "launcherAuthority not found");
                str = "com.android.launcher3.settings";
            }
            StringBuffer stringBuffer = new StringBuffer("content://");
            stringBuffer.append(str);
            stringBuffer.append("/favorites?notify=true");
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
            try {
                try {
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), Uri.parse(stringBuffer.toString()), null, "title=? ", new String[]{shortcutEntity.getLabel()}, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.se.sho2.sup3.cus28", "qlau2", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("CustomShortcutManagerCompat", e);
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null || cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                        return c441290HCa;
                    }
                }
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
                    return c441290HCa;
                }
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                    c441290HCa.LIZ = true;
                    Intent uri = Intent.parseUri(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(LIZIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query)), 0);
                    if (!TextUtils.equals(uri.getStringExtra("key_shortcut_id"), LIZJ(shortcutEntity))) {
                        c441290HCa.LIZIZ = true;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get shortcut intent");
                    sb.append(uri);
                    BdpLogger.e("CustomShortcutManagerCompat", StringBuilderCache.release(sb));
                    if (!cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                    }
                }
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                    return c441290HCa;
                }
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                return c441290HCa;
            } catch (Throwable th) {
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null && !cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                }
                throw th;
            }
        }
        BdpLogger.e("CustomShortcutManagerCompat", "query params error");
        return c441290HCa;
    }

    public static void LJII(final Activity activity, final RomUtil.RomEntity romEntity, final C0HCZ c0hcz) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("com.android.launcher.permission.INSTALL_SHORTCUT");
        ((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).requestPermissions(activity, (String[]) arrayList.toArray(new String[0]), new PermissionRequestCallback() { // from class: X.0HCY
            @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
            public final void onGranted() {
                C0HCX.LIZ(activity, romEntity, c0hcz);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
            public final void onDenied(List<BdpPermissionResult> list) {
                C0HCZ c0hcz2 = c0hcz;
                if (c0hcz2 != null) {
                    c0hcz2.onDenied(0);
                }
            }
        }, "bpea-miniapp_CustomShortcutManager_permission");
    }

    public static boolean LJI(Context context, C0HF8 c0hf8, final IntentSender intentSender) {
        if (Build.VERSION.SDK_INT >= 26) {
            return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).requestPinShortcut(c0hf8.LIZ(), intentSender);
        }
        if (!LJFF(context)) {
            return false;
        }
        Intent intent = new Intent("com.android.launcher.action.INSTALL_SHORTCUT");
        intent.putExtra("android.intent.extra.shortcut.INTENT", c0hf8.LIZJ[r1.length - 1]).putExtra("android.intent.extra.shortcut.NAME", c0hf8.LIZLLL.toString());
        C441300HCb c441300HCb = c0hf8.LJ;
        if (c441300HCb != null) {
            intent.putExtra("android.intent.extra.shortcut.ICON", (Bitmap) c441300HCb.LIZ);
        }
        if (intentSender == null) {
            context.sendBroadcast(intent);
            return true;
        }
        context.sendOrderedBroadcast(intent, null, new BroadcastReceiver() { // from class: X.0Gzo
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent2) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(context2, intent2);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Context context2, Intent intent2) throws IntentSender.SendIntentException {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent2);
                LocationManagerLancet.dealWithLocationEnableChanged(intent2);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent2 != null && !JatoBoostLancet.ignoreActionList.contains(intent2.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                try {
                    intentSender.sendIntent(context2, 0, null, null, null);
                } catch (IntentSender.SendIntentException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.se.sho2.sup3.CustomShortcutManagerCompat$1", "com_bytedance_bdp_appbase_service_shortcut_supprot_CustomShortcutManagerCompat$1__onReceive$___twin___", "android/content/IntentSender$SendIntentException", ProfileManager.VERSION);
                }
            }
        }, null, -1, null, null);
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0222, code lost:
    
        if (r8 != true) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003e, code lost:
    
        if (r1.equals("primary") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0142, code lost:
    
        if (r1 == null) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0213, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 26) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x021b, code lost:
    
        if (r1 == null) goto L102;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r18, com.bytedance.bdp.appbase.util.RomUtil.RomEntity r19, X.C0HCZ r20) {
        /*
            Method dump skipped, instructions count: 600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HCX.LIZ(android.content.Context, com.bytedance.bdp.appbase.util.RomUtil$RomEntity, X.0HCZ):void");
    }
}
