package com.bytedance.android.livesdk.dynamic.util;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class OffsetLinearLayoutManager extends LinearLayoutManager {
    public final HashMap<Integer, Integer> a;

    public OffsetLinearLayoutManager(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.a = new HashMap<>();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition >= 0 && iFindLastVisibleItemPosition >= 0 && iFindLastVisibleItemPosition >= iFindFirstVisibleItemPosition) {
            while (iFindFirstVisibleItemPosition < iFindLastVisibleItemPosition) {
                View childAt = getChildAt(iFindFirstVisibleItemPosition);
                if (childAt != null) {
                    this.a.put(Integer.valueOf(iFindFirstVisibleItemPosition), Integer.valueOf(childAt.getHeight()));
                }
                iFindFirstVisibleItemPosition++;
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollOffset(RecyclerView.State state) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(state, "state");
        int top = 0;
        if (getChildCount() == 0) {
            return 0;
        }
        try {
            int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
            View viewFindViewByPosition = findViewByPosition(iFindFirstVisibleItemPosition);
            int i = 0;
            for (int i2 = 0; i2 < iFindFirstVisibleItemPosition; i2++) {
                Integer num = this.a.get(Integer.valueOf(i2));
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                i += iIntValue;
            }
            if (viewFindViewByPosition != null) {
                top = viewFindViewByPosition.getTop();
            }
            top = i - top;
            return top;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.dy.uti.off31", "com8ver2scr1off1", "java/lang/Exception", ProfileManager.VERSION);
            return top;
        }
    }
}
