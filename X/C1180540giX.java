package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.search.tabguide.mob.BaseTabGuideMobEvent;
import com.ss.android.ugc.aweme.search.tabguide.model.ExitInfo;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: X.0giX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1180540giX extends ViewModel {
    public static final /* synthetic */ int h = 0;
    public volatile int a;
    public long b;
    public int c;
    public ExitInfo d;
    public volatile C1180760git f;
    public final LinkedBlockingQueue<BaseTabGuideMobEvent<?>> e = new LinkedBlockingQueue<>();
    public final Map<String, List<InterfaceC1174880gZP>> g = Collections.synchronizedMap(new LinkedHashMap());
}
