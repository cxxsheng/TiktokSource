package X;

import android.view.View;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.karaokestation.model.SecondLevelTabViewSelectedType;

/* renamed from: X.0PfZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC654820PfZ {
    FirstLevelTab getFirstLevelTab();

    String getFirstLevelTabFragmentName();

    void onFirstLevelTabSelectStateChange(boolean z);

    void onSecondLevelTabViewSelected(C270860Acj c270860Acj, SecondLevelTabViewSelectedType secondLevelTabViewSelectedType);

    void resetData();

    void setCartAnimView(View view, View view2, View view3);
}
