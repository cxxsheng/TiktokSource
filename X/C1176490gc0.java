package X;

import androidx.lifecycle.ViewModel;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.settings.SearchCustomCrashInfoSettings;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0gc0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1176490gc0 extends ViewModel {
    public static final Map<String, String> e = new LinkedHashMap();
    public TabFeedManager a;
    public final C1176480gbz b = new C1176480gbz(this);
    public final C1176520gc3 c = new C1176520gc3(this);
    public WeakReference<ViewPager> d;

    static {
        if (SearchCustomCrashInfoSettings.LIZ()) {
            Npth.addAttachUserData(new AttachUserData() { // from class: X.0gc1
                @Override // com.bytedance.crash.AttachUserData
                public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                    return C1176490gc0.e;
                }
            }, CrashType.ALL);
        }
    }
}
