package X;

import Y.AObjectS144S0100000_4;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.legacy.material.settings.XFeedTrigger;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.lang.ref.WeakReference;

/* renamed from: X.0ewK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1112210ewK implements InterfaceC2137908Ja {
    public AObjectS144S0100000_4 a;
    public WeakReference<FragmentActivity> b;
    public boolean c;
    public volatile int d;

    public final void LIZ() {
        FragmentActivity fragmentActivity;
        WeakReference<FragmentActivity> weakReference = this.b;
        if (weakReference != null && (fragmentActivity = weakReference.get()) != null && this.c) {
            this.c = false;
            CrashlyticsWrapper.log(4, "AwemeChangeObserve", "remove awemeChange Listener");
            C2002107m4.dl1(fragmentActivity, this.a);
            this.a = null;
        }
    }

    @Override // X.InterfaceC2137908Ja
    public final void Uj(Aweme aweme) {
        FragmentActivity fragmentActivity;
        if (aweme == null) {
            CrashlyticsWrapper.log(3, "AwemeChangeObserve", "AwemeChangeObserve checkXAweme: aweme=null");
            return;
        }
        this.d++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current read Feed Num is ");
        sb.append(this.d);
        CrashlyticsWrapper.log(3, "AwemeChangeObserve", StringBuilderCache.release(sb));
        WeakReference<FragmentActivity> weakReference = this.b;
        if (weakReference != null) {
            fragmentActivity = weakReference.get();
        } else {
            fragmentActivity = null;
        }
        XFeedTrigger xFeedTrigger = XFeedTrigger.LIZ;
        if (fragmentActivity == null || xFeedTrigger == null) {
            return;
        }
        PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, fragmentActivity, fragmentActivity), xFeedTrigger);
    }
}
