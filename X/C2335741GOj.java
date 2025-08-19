package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1GOj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335741GOj implements InterfaceC2335851GOu {
    public final Map<String, AbstractC2335801GOp> LIZ = new ConcurrentHashMap();

    @Override // X.InterfaceC2335851GOu
    public void onTrackEvent(View view, AbstractC2335681GOd abstractC2335681GOd) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("track_call_start:");
        sb.append(abstractC2335681GOd.toString());
        StringBuilderCache.release(sb);
        String str = abstractC2335681GOd.LIZIZ;
        AbstractC2335801GOp abstractC2335801GOp = (AbstractC2335801GOp) ((ConcurrentHashMap) this.LIZ).get(str);
        if (abstractC2335801GOp == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("track_tracker_invalid:no tracker available for ");
            sb2.append(str);
            StringBuilderCache.release(sb2);
            return;
        }
        abstractC2335801GOp.onTrackEvent(view, abstractC2335681GOd);
    }
}
