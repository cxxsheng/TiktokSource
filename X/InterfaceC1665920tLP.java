package X;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.photos.IPhotosViewPager;

/* renamed from: X.0tLP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1665920tLP extends IPhotosViewPager {
    void LIZ();

    Bitmap LIZIZ();

    int LIZLLL();

    void LJI(int i);

    View LJII();

    InterfaceC1661570tEO LJIIIZ();

    void addImageLoadListener(HorizonImageLoadListener horizonImageLoadListener);

    void changeToFullPreview(boolean z);

    int getCurrentPosition();

    ViewGroup getParentContainer();

    <T extends C1658310t98> InterfaceC1657760t8F<T> getPinchController();

    View getPinchOriginView();

    HandyViewPager getSlidesViewPager();

    int getTotalCount();

    void setClickListener(View.OnClickListener onClickListener);

    void setLongClickListener(View.OnLongClickListener onLongClickListener);

    void setOnLongPressInterceptor(C0B9O c0b9o);

    void setProgressVisible(boolean z);

    void setSelectBySeekBar(boolean z);
}
