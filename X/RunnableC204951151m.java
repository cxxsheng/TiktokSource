package X;

import android.content.SharedPreferences;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.151m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class RunnableC204951151m implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;

    public RunnableC204951151m(String str) {
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<String> list;
        CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) C204945151g.LJIIIIZZ;
        if (!copyOnWriteArraySet.isEmpty()) {
            C204945151g.LJFF();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str != null && ((list = C204945151g.LIZJ) == null || !list.contains(str))) {
                C151U c151u = C151N.LIZ;
                C151S c151sLIZIZ = C151N.LIZIZ(ILuckyDogCommonSettingsService.Channel.STATIC);
                if (c151sLIZIZ != null) {
                    Object objLJIIIZ = c151sLIZIZ.LJIIIZ(str);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("save key on ");
                    sb.append(this.a);
                    sb.append(", key: ");
                    sb.append(str);
                    sb.append(", value: ");
                    sb.append(objLJIIIZ);
                    LuckyDogALog.i("launch_optimize LuckyDogStaticSettingsCache", StringBuilderCache.release(sb));
                    C204945151g.LJ(objLJIIIZ, str);
                    linkedHashSet.add(str);
                }
            }
        }
        SharedPreferences.Editor editorLIZ = C204945151g.LIZ();
        if (editorLIZ != null) {
            editorLIZ.putStringSet("static_settings_snapshot_keys", linkedHashSet);
            editorLIZ.apply();
        }
    }
}
