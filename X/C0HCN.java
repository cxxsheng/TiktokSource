package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.storage.MainProcessSettingsProvider;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0HCN, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HCN implements C0HCP {
    public static final ConcurrentHashMap<String, C0HCH> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C0HCH> LIZIZ = new ConcurrentHashMap<>();

    @Override // X.C0HCP
    public final C0HCH LIZ(Context context, String str, String str2, boolean z) {
        C0HCH c0hco;
        if (z) {
            ConcurrentHashMap<String, C0HCH> concurrentHashMap = LIZIZ;
            C0HCH c0hch = concurrentHashMap.get(str);
            if (c0hch == null || (!TextUtils.isEmpty(str2) && (c0hch instanceof C441230HBu))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SharedPreferenceStorageFactory#create : storageKey is ");
                sb.append(str);
                StringBuilderCache.release(sb);
                boolean zLIZLLL = C442440HGl.LIZIZ().LIZLLL(context);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SharedPreferenceStorageFactory#create allowStartOthersProcessFromSp is ");
                sb2.append(zLIZLLL);
                StringBuilderCache.release(sb2);
                if (zLIZLLL) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("SharedPreferenceStorageFactory#buildStorageWithAllowStartOthersProcess storageKey is ");
                    sb3.append(str);
                    StringBuilderCache.release(sb3);
                    if (!TextUtils.equals(str2, "smp") && !TextUtils.equals(str2, "main")) {
                        if (MainProcessSettingsProvider.isInProviderProcess(context)) {
                            c0hco = new C0HCO(context, str);
                        } else {
                            c0hco = new C441230HBu(context, str);
                        }
                    } else {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("originProcess is  ：");
                        sb4.append(str2);
                        sb4.append(" ， use MPProviderProcessStorage!");
                        StringBuilderCache.release(sb4);
                        c0hco = new C0HCO(context, str);
                    }
                } else if (!TextUtils.equals(str2, "smp") && !TextUtils.equals(str2, "main")) {
                    C442440HGl.LIZIZ().LIZJ(context);
                    String strLIZ = C442440HGl.LIZIZ().LIZ(context);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("firstProcess is  ：");
                    sb5.append(strLIZ);
                    StringBuilderCache.release(sb5);
                    if (TextUtils.equals(C0H7Y.LIZ(context), strLIZ)) {
                        c0hco = new C0HCO(context, str);
                    } else if (!TextUtils.isEmpty(strLIZ) && strLIZ.endsWith(":smp")) {
                        c0hco = new C441230HBu(context, str, 0);
                    } else {
                        TextUtils.isEmpty(strLIZ);
                        if (MainProcessSettingsProvider.isInProviderProcess(context)) {
                            c0hco = new C0HCO(context, str);
                        } else {
                            c0hco = new C441230HBu(context, str);
                        }
                    }
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("originProcess is  ：");
                    sb6.append(str2);
                    sb6.append(" ， use MPProviderProcessStorage!");
                    StringBuilderCache.release(sb6);
                    c0hco = new C0HCO(context, str);
                }
                concurrentHashMap.put(str, c0hco);
                return c0hco;
            }
            return c0hch;
        }
        ConcurrentHashMap<String, C0HCH> concurrentHashMap2 = LIZ;
        C0HCH c0hch2 = concurrentHashMap2.get(str);
        if (c0hch2 != null) {
            return c0hch2;
        }
        C0HCM c0hcm = new C0HCM(context, str);
        concurrentHashMap2.put(str, c0hcm);
        return c0hcm;
    }
}
