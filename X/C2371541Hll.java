package X;

import android.ss.com.vboost.CapabilityType;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* renamed from: X.1Hll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2371541Hll {
    public final LinkedHashMap<String, String> LIZ = new LinkedHashMap<>(64);

    public final void LIZIZ(CapabilityType capabilityType, List<C2371551Hlm> list) {
        String str = capabilityType.getName() + "_limit_rule";
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                LIZLLL(str, sb.toString());
                return;
            }
            C2371551Hlm c2371551Hlm = (C2371551Hlm) arrayList.get(i);
            sb.append("(0:");
            c2371551Hlm.getClass();
            sb.append(c2371551Hlm.LIZ);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(c2371551Hlm.LIZIZ);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(c2371551Hlm.LIZJ ? ProfileManager.VERSION : "0");
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(c2371551Hlm.LIZLLL);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(c2371551Hlm.LJ ? ProfileManager.VERSION : "0");
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(c2371551Hlm.LJFF);
            sb.append(")");
            if (i != arrayList.size() - 1) {
                sb.append(',');
            }
            i++;
        }
    }

    public final void LIZJ(C2371561Hln c2371561Hln) {
        LIZLLL("task_priority_limit_rule", c2371561Hln.LIZ + Constants.ACCEPT_TIME_SEPARATOR_SP + c2371561Hln.LIZIZ + ",1");
    }

    public final void LJ(Set<CapabilityType> set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = ((HashSet) set).iterator();
        while (it.hasNext()) {
            sb.append(((CapabilityType) it.next()).getIndex());
            if (it.hasNext()) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        LIZLLL("support_capability_set", sb.toString());
    }

    public final Set<CapabilityType> LIZ() {
        String str = this.LIZ.get("support_capability_set");
        if (str != null) {
            TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(',');
            simpleStringSplitter.setString(str);
            HashSet hashSet = new HashSet();
            Iterator<String> it = simpleStringSplitter.iterator();
            while (it.hasNext()) {
                hashSet.add(CapabilityType.valueOf(Integer.parseInt(it.next())));
            }
            if (hashSet.size() != 0) {
                return hashSet;
            }
        }
        return null;
    }

    public final void LIZLLL(String str, String str2) {
        if (str.indexOf(61) == -1 && str.indexOf(59) == -1 && str.indexOf(0) == -1) {
            if (str2.indexOf(61) == -1 && str2.indexOf(59) == -1 && str2.indexOf(0) == -1) {
                this.LIZ.remove(str);
                this.LIZ.put(str, str2);
                return;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Value \"");
                sb.append(str2);
                sb.append("\" contains invalid character (= or ; or \\0)");
                StringBuilderCache.release(sb);
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Key \"");
            sb2.append(str);
            sb2.append("\" contains invalid character (= or ; or \\0)");
            StringBuilderCache.release(sb2);
        }
        C2371831HmE.LIZIZ("android.ss.com.vboost.g.a");
    }
}
