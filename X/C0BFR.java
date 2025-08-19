package X;

import android.view.View;
import com.bytedance.android.livesdk.feed.widget.LiveTabIndicator;
import java.util.List;

/* renamed from: X.0BFR, reason: invalid class name */
/* loaded from: classes52.dex */
public class C0BFR implements View.OnLayoutChangeListener {
    public List<C2284211EMe> a;
    public final /* synthetic */ LiveTabIndicator b;

    public C0BFR(LiveTabIndicator liveTabIndicator, List<C2284211EMe> list) {
        this.b = liveTabIndicator;
        this.a = list;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.b.LIZ(this.a);
        this.b.removeOnLayoutChangeListener(this);
    }
}
