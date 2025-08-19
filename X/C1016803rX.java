package X;

import android.widget.TabHost;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;

/* renamed from: X.03rX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1016803rX implements TabHost.OnTabChangeListener {
    public final List<TabHost.OnTabChangeListener> a = new ArrayList();

    @Override // android.widget.TabHost.OnTabChangeListener
    @Deprecated(message = "Please use TabLayout And ViewPager")
    public final void onTabChanged(String str) {
        Iterator<TabHost.OnTabChangeListener> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onTabChanged(str);
        }
    }
}
