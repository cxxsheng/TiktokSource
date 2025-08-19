package X;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.tokenunion.dataunion.model.DataUnionStrategy;
import com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionConfigManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.0Hvv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461120Hvv implements InterfaceC461100Hvt {
    public volatile Set<String> LIZ = new HashSet();
    public volatile Set<String> LIZIZ = new HashSet();
    public volatile CopyOnWriteArraySet<WeakReference<InterfaceC461100Hvt>> LIZJ = new CopyOnWriteArraySet<>();

    public static String LIZJ(Set set) {
        StringBuilder sb = new StringBuilder();
        if (set != null) {
            HashSet hashSet = (HashSet) set;
            if (hashSet.size() > 0) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!TextUtils.isEmpty(str)) {
                        sb.append(str);
                        sb.append(", ");
                    }
                }
                return sb.toString();
            }
        }
        return sb.toString();
    }

    @Override // X.InterfaceC461100Hvt
    public final synchronized void LIZ(String str, String str2) {
        InterfaceC461100Hvt interfaceC461100Hvt;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDataUnion() on call; key = ");
        sb.append(str);
        sb.append("; value = ");
        sb.append(str2);
        C461510HwY.LIZIZ("DataUnionHelper", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Iterator<WeakReference<InterfaceC461100Hvt>> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC461100Hvt> next = it.next();
            if (next != null && (interfaceC461100Hvt = next.get()) != null) {
                interfaceC461100Hvt.LIZ(str, str2);
            }
        }
        ((HashSet) this.LIZIZ).remove(str);
        ((HashSet) this.LIZ).add(str);
    }

    public final synchronized void LIZIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doSetUnionValue() key = ");
        sb.append(str);
        sb.append("; value = ");
        sb.append(str2);
        C461510HwY.LIZIZ("DataUnionHelper", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Context context = C461220Hw5.LIZ.LIZ;
        if (context == null) {
            return;
        }
        Set hashSet = C461090Hvs.LIZ.LIZIZ;
        if (hashSet == null) {
            hashSet = new HashSet();
        }
        if (hashSet.contains(DataUnionStrategy.UNION_ACCOUNT)) {
            C461060Hvp.LJFF(context, str, str2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("doSetUnionValue() DataUnionAccountUtils; value = ");
            sb2.append(str2);
            C461510HwY.LIZIZ("DataUnionHelper", StringBuilderCache.release(sb2));
        }
        if (hashSet.contains(DataUnionStrategy.UNION_FILE)) {
            C461050Hvo.LIZLLL(context, str, str2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("doSetUnionValue() DataUnionFileUtils; value = ");
            sb3.append(str2);
            C461510HwY.LIZIZ("DataUnionHelper", StringBuilderCache.release(sb3));
        }
    }

    public final void LIZLLL(final String str, final String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUnionValue() value = ");
        sb.append(str2);
        C461510HwY.LIZIZ("DataUnionHelper", StringBuilderCache.release(sb));
        Context context = C461220Hw5.LIZ.LIZ;
        if (context == null) {
            return;
        }
        C461170Hw0.LIZ(context).LIZ.edit().putString(str, str2).apply();
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            TokenUnionConfigManager.getInstance().LIZIZ(new Runnable() { // from class: X.0Hw2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.LIZIZ(str, str2);
                }
            });
        } else {
            LIZIZ(str, str2);
        }
    }
}
