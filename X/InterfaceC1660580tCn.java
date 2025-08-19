package X;

import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.horizon.base.IPlayController;
import com.bytedance.android.horizon.base.model.HorizonModel;

/* renamed from: X.0tCn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1660580tCn extends IPlayController, ViewPager.OnPageChangeListener {
    long MA();

    void bind(HorizonModel horizonModel);

    void onConfigChanged();

    void onDestroy();

    void onSelected(boolean z);

    void unbind();
}
