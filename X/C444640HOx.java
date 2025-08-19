package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0HOx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444640HOx {
    public static List<String> LIZ;
    public static List<ServiceInfo> LIZIZ;
    public static List<ActivityInfo> LIZJ;
    public static List<ProviderInfo> LIZLLL;

    public static boolean LIZIZ(Context context, String str, String str2, List<String> list) {
        String[] strArr;
        if (LIZ == null) {
            synchronized (C444640HOx.class) {
                if (LIZ == null && (strArr = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 4096).requestedPermissions) != null) {
                    LIZ = Arrays.asList(strArr);
                }
            }
        }
        List<String> list2 = LIZ;
        if (list2 != null && !list2.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (String str3 : list) {
                if (!list2.contains(str3)) {
                    arrayList.add(str3);
                }
            }
            if (!arrayList.isEmpty()) {
                C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(".You need to declare permission(s) {");
                sb.append(arrayList);
                sb.append("} in AndroidManifest.xml");
                String strRelease = StringBuilderCache.release(sb);
                c447270HZa.getClass();
                C0HZA.LJ(str, strRelease);
                return false;
            }
            return true;
        }
        C447270HZa c447270HZa2 = C0HZ3.LJIJJLI.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str2);
        sb2.append(".You need to declare permission(s) {");
        sb2.append(list);
        sb2.append("} in AndroidManifest.xml");
        String strRelease2 = StringBuilderCache.release(sb2);
        c447270HZa2.getClass();
        C0HZA.LJ(str, strRelease2);
        return false;
    }

    public static boolean LIZ(Context context, String str, String str2, List<C444630HOw> list) {
        ProviderInfo[] providerInfoArr;
        if (list == null || list.isEmpty()) {
            return true;
        }
        if (LIZLLL == null) {
            synchronized (C444640HOx.class) {
                if (LIZLLL == null && (providerInfoArr = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 520).providers) != null) {
                    LIZLLL = Arrays.asList(providerInfoArr);
                }
            }
        }
        List<ProviderInfo> list2 = LIZLLL;
        if (list2 != null && list2.size() != 0) {
            ArrayList arrayList = new ArrayList();
            boolean z = true;
            for (C444630HOw c444630HOw : list) {
                Iterator<ProviderInfo> it = list2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        ProviderInfo next = it.next();
                        if (TextUtils.equals(next.name, c444630HOw.LIZIZ)) {
                            if (!TextUtils.equals(c444630HOw.LIZJ, next.processName)) {
                                C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(str2);
                                sb.append(c444630HOw.LIZIZ);
                                sb.append(" should be declared in process ");
                                sb.append(c444630HOw.LIZJ);
                                sb.append(", but now is ");
                                sb.append(next.processName);
                                String strRelease = StringBuilderCache.release(sb);
                                c447270HZa.getClass();
                                C0HZA.LJ(str, strRelease);
                                z = false;
                            }
                            if (!TextUtils.isEmpty(c444630HOw.LJ) && !TextUtils.equals(next.authority, c444630HOw.LJ)) {
                                C447270HZa c447270HZa2 = C0HZ3.LJIJJLI.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(str2);
                                sb2.append(c444630HOw.LIZIZ);
                                sb2.append(" need permission(s) {");
                                sb2.append(c444630HOw.LJ);
                                sb2.append("}, but now is");
                                sb2.append(next.authority);
                                String strRelease2 = StringBuilderCache.release(sb2);
                                c447270HZa2.getClass();
                                C0HZA.LJ(str, strRelease2);
                                z = false;
                            }
                        }
                    } else {
                        arrayList.add(c444630HOw);
                        break;
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                C447270HZa c447270HZa3 = C0HZ3.LJIJJLI.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str2);
                sb3.append(" .You should declare activities {");
                sb3.append(arrayList);
                sb3.append("} in AndroidManifest.xml");
                String strRelease3 = StringBuilderCache.release(sb3);
                c447270HZa3.getClass();
                C0HZA.LJ(str, strRelease3);
            }
            if (z && arrayList.isEmpty()) {
                return true;
            }
            return false;
        }
        C447270HZa c447270HZa4 = C0HZ3.LJIJJLI.LIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(str2);
        sb4.append(" need to declare ContentProvider(s) ");
        sb4.append(list);
        String strRelease4 = StringBuilderCache.release(sb4);
        c447270HZa4.getClass();
        C0HZA.LJ(str, strRelease4);
        return false;
    }

    public static boolean LIZJ(Context context, String str, String str2, List<C444630HOw> list) {
        ActivityInfo[] activityInfoArr;
        if (list != null && !list.isEmpty()) {
            if (LIZJ == null) {
                synchronized (C444640HOx.class) {
                    if (LIZJ == null && (activityInfoArr = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE).receivers) != null) {
                        LIZJ = Arrays.asList(activityInfoArr);
                    }
                }
            }
            List<ActivityInfo> list2 = LIZJ;
            if (list2 != null && list2.size() != 0) {
                ArrayList arrayList = new ArrayList();
                boolean z = true;
                for (C444630HOw c444630HOw : list) {
                    Iterator<ActivityInfo> it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            ActivityInfo next = it.next();
                            if (TextUtils.equals(next.name, c444630HOw.LIZIZ)) {
                                if (!TextUtils.equals(c444630HOw.LIZJ, next.processName)) {
                                    C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(str2);
                                    sb.append(" receiver configure error: ");
                                    sb.append(c444630HOw.LIZIZ);
                                    sb.append(" should be in");
                                    sb.append(c444630HOw.LIZJ);
                                    sb.append(",but now in ");
                                    sb.append(next.processName);
                                    sb.append(" process");
                                    String strRelease = StringBuilderCache.release(sb);
                                    c447270HZa.getClass();
                                    C0HZA.LJ(str, strRelease);
                                    z = false;
                                }
                                if (!TextUtils.isEmpty(c444630HOw.LIZLLL) && !TextUtils.equals(next.permission, c444630HOw.LIZLLL)) {
                                    C447270HZa c447270HZa2 = C0HZ3.LJIJJLI.LIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(str2);
                                    sb2.append(" receiver configure error: ");
                                    sb2.append(c444630HOw.LIZIZ);
                                    sb2.append(" need permission ");
                                    sb2.append(c444630HOw.LIZLLL);
                                    sb2.append(", but now the permission is:");
                                    sb2.append(next.permission);
                                    String strRelease2 = StringBuilderCache.release(sb2);
                                    c447270HZa2.getClass();
                                    C0HZA.LJ(str, strRelease2);
                                    z = false;
                                }
                                List<C0HP0> list3 = c444630HOw.LIZ;
                                if (list3 != null) {
                                    Iterator it2 = ((ArrayList) list3).iterator();
                                    boolean z2 = true;
                                    while (it2.hasNext()) {
                                        C0HP0 c0hp0 = (C0HP0) it2.next();
                                        List<String> list4 = c0hp0.LIZ;
                                        if (list4 != null) {
                                            for (String str3 : list4) {
                                                String str4 = c444630HOw.LIZIZ;
                                                Intent intent = new Intent();
                                                intent.setPackage(context.getPackageName());
                                                List<String> list5 = c0hp0.LIZIZ;
                                                if (list5 != null) {
                                                    Iterator<String> it3 = list5.iterator();
                                                    while (it3.hasNext()) {
                                                        intent.addCategory(it3.next());
                                                    }
                                                }
                                                intent.setAction(str3);
                                                if (!TextUtils.isEmpty(null)) {
                                                    intent.setType(null);
                                                }
                                                List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 576);
                                                if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
                                                    Iterator<ResolveInfo> it4 = listQueryBroadcastReceivers.iterator();
                                                    while (it4.hasNext()) {
                                                        ActivityInfo activityInfo = it4.next().activityInfo;
                                                        if (activityInfo == null || !TextUtils.equals(activityInfo.name, str4)) {
                                                        }
                                                    }
                                                }
                                                C447270HZa c447270HZa3 = C0HZ3.LJIJJLI.LIZ;
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append(str2);
                                                sb3.append(" ");
                                                sb3.append(c444630HOw.LIZIZ);
                                                sb3.append(" configure error，need action : ");
                                                sb3.append(str3);
                                                String strRelease3 = StringBuilderCache.release(sb3);
                                                c447270HZa3.getClass();
                                                C0HZA.LJ(str, strRelease3);
                                                z2 = false;
                                            }
                                        }
                                    }
                                    if (!z2) {
                                        z = false;
                                    }
                                }
                            }
                        } else {
                            arrayList.add(c444630HOw);
                            break;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    C447270HZa c447270HZa4 = C0HZ3.LJIJJLI.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(str2);
                    sb4.append(" receiver configure error: ");
                    sb4.append(arrayList);
                    String strRelease4 = StringBuilderCache.release(sb4);
                    c447270HZa4.getClass();
                    C0HZA.LJ(str, strRelease4);
                }
                if (z && arrayList.isEmpty()) {
                    return true;
                }
                return false;
            }
            C447270HZa c447270HZa5 = C0HZ3.LJIJJLI.LIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(str2);
            sb5.append(" error configuration:");
            sb5.append(list);
            String strRelease5 = StringBuilderCache.release(sb5);
            c447270HZa5.getClass();
            C0HZA.LJ(str, strRelease5);
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(Context context, String str, String str2, List<C444630HOw> list) {
        boolean zEquals;
        ServiceInfo[] serviceInfoArr;
        if (list != null && !list.isEmpty()) {
            if (LIZIZ == null) {
                synchronized (C444640HOx.class) {
                    if (LIZIZ == null && (serviceInfoArr = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 516).services) != null) {
                        LIZIZ = Arrays.asList(serviceInfoArr);
                    }
                }
            }
            List<ServiceInfo> list2 = LIZIZ;
            if (list2 != null && list2.size() != 0) {
                ArrayList arrayList = new ArrayList();
                boolean z = true;
                for (C444630HOw c444630HOw : list) {
                    Iterator<ServiceInfo> it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            ServiceInfo next = it.next();
                            if (TextUtils.equals(next.name, c444630HOw.LIZIZ)) {
                                boolean zEquals2 = TextUtils.equals(c444630HOw.LIZJ, next.processName);
                                if (!TextUtils.isEmpty(c444630HOw.LIZLLL)) {
                                    zEquals = TextUtils.equals(next.permission, c444630HOw.LIZLLL);
                                } else {
                                    zEquals = true;
                                }
                                if (!zEquals2) {
                                    C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(str2);
                                    sb.append(" service configure error: ");
                                    sb.append(c444630HOw.LIZIZ);
                                    sb.append(" should be declared in process ");
                                    sb.append(c444630HOw.LIZJ);
                                    sb.append(", but now in ");
                                    sb.append(next.processName);
                                    String strRelease = StringBuilderCache.release(sb);
                                    c447270HZa.getClass();
                                    C0HZA.LJ(str, strRelease);
                                    z = false;
                                }
                                if (!zEquals) {
                                    C447270HZa c447270HZa2 = C0HZ3.LJIJJLI.LIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(str2);
                                    sb2.append(" service configure error: ");
                                    sb2.append(c444630HOw.LIZIZ);
                                    sb2.append(" need permission(s) {");
                                    sb2.append(c444630HOw.LIZLLL);
                                    sb2.append("}, but now ");
                                    sb2.append(next.permission);
                                    String strRelease2 = StringBuilderCache.release(sb2);
                                    c447270HZa2.getClass();
                                    C0HZA.LJ(str, strRelease2);
                                    z = false;
                                }
                                List<C0HP0> list3 = c444630HOw.LIZ;
                                if (list3 != null) {
                                    Iterator it2 = ((ArrayList) list3).iterator();
                                    boolean z2 = true;
                                    while (it2.hasNext()) {
                                        C0HP0 c0hp0 = (C0HP0) it2.next();
                                        List<String> list4 = c0hp0.LIZ;
                                        if (list4 != null) {
                                            for (String str3 : list4) {
                                                String str4 = c444630HOw.LIZIZ;
                                                Intent intent = new Intent();
                                                intent.setPackage(context.getPackageName());
                                                List<String> list5 = c0hp0.LIZIZ;
                                                if (list5 != null) {
                                                    Iterator<String> it3 = list5.iterator();
                                                    while (it3.hasNext()) {
                                                        intent.addCategory(it3.next());
                                                    }
                                                }
                                                intent.setAction(str3);
                                                List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 576);
                                                if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                                                    for (ResolveInfo resolveInfo : listQueryIntentServices) {
                                                        if (resolveInfo.serviceInfo == null || (!TextUtils.isEmpty(str4) && !TextUtils.equals(resolveInfo.serviceInfo.name, str4))) {
                                                        }
                                                    }
                                                }
                                                C447270HZa c447270HZa3 = C0HZ3.LJIJJLI.LIZ;
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append(str2);
                                                sb3.append(c444630HOw.LIZIZ);
                                                sb3.append(" need to declare {");
                                                sb3.append(str3);
                                                sb3.append("} action(s) in AndroidManifest.xml");
                                                String strRelease3 = StringBuilderCache.release(sb3);
                                                c447270HZa3.getClass();
                                                C0HZA.LJ(str, strRelease3);
                                                z2 = false;
                                            }
                                        }
                                    }
                                    if (!z2) {
                                        z = false;
                                    }
                                }
                            }
                        } else {
                            arrayList.add(c444630HOw);
                            break;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    C447270HZa c447270HZa4 = C0HZ3.LJIJJLI.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(str2);
                    sb4.append(" need to declare service(s) {");
                    sb4.append(arrayList);
                    sb4.append("} in AndroidManifest.xml");
                    String strRelease4 = StringBuilderCache.release(sb4);
                    c447270HZa4.getClass();
                    C0HZA.LJ(str, strRelease4);
                }
                if (z && arrayList.isEmpty()) {
                    return true;
                }
                return false;
            }
            C447270HZa c447270HZa5 = C0HZ3.LJIJJLI.LIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(str2);
            sb5.append(". You need to declare service(s) {");
            sb5.append(list);
            sb5.append("} in AndroidManifest.xml");
            String strRelease5 = StringBuilderCache.release(sb5);
            c447270HZa5.getClass();
            C0HZA.LJ(str, strRelease5);
            return false;
        }
        return true;
    }
}
