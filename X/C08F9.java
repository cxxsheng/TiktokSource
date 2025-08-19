package X;

import android.view.View;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.common.widget.DiggLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.views.AdjustTouchAreaLottieAnimView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

/* renamed from: X.08F9, reason: invalid class name */
/* loaded from: classes45.dex */
public class C08F9 implements InterfaceC1971107h4 {
    public final /* synthetic */ Aweme LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ float LIZJ;
    public final /* synthetic */ float LIZLLL;
    public final /* synthetic */ BaseListFragmentPanel LJ;

    public final AdjustTouchAreaLottieAnimView LIZ() {
        final DiggLayout diggLayout = this.LJ.mDiggLayout;
        float f = this.LIZJ;
        float f2 = this.LIZLLL;
        diggLayout.getClass();
        AdjustTouchAreaLottieAnimView adjustTouchAreaLottieAnimView = new AdjustTouchAreaLottieAnimView(diggLayout.b);
        adjustTouchAreaLottieAnimView.setFocusable(false);
        adjustTouchAreaLottieAnimView.setClickable(false);
        adjustTouchAreaLottieAnimView.setRotation(ThreadLocalRandom.current().nextInt(-15, 15));
        int i = diggLayout.f;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
        float f3 = diggLayout.f / 2;
        layoutParams.setMargins((int) (f - f3), (int) (f2 - f3), 0, 0);
        if (adjustTouchAreaLottieAnimView.getParent() == null) {
            diggLayout.addView(adjustTouchAreaLottieAnimView, layoutParams);
        }
        final WeakReference weakReference = new WeakReference(adjustTouchAreaLottieAnimView);
        adjustTouchAreaLottieAnimView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.08FA
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                ((ArrayList) diggLayout.h).remove(weakReference);
            }
        });
        ((ArrayList) diggLayout.h).add(weakReference);
        return adjustTouchAreaLottieAnimView;
    }

    public C08F9(BaseListFragmentPanel baseListFragmentPanel, Aweme aweme, String str, float f, float f2) {
        this.LJ = baseListFragmentPanel;
        this.LIZ = aweme;
        this.LIZIZ = str;
        this.LIZJ = f;
        this.LIZLLL = f2;
    }
}
