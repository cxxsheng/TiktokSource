package X;

import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.viewpager.AbsPagerAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.lang.reflect.Field;

/* renamed from: X.1ASF, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ASF extends PagerAdapter {
    public static final Field c;
    public final PagerAdapter a;
    public boolean b = true;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void notifyDataSetChanged() {
        this.a.notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Parcelable saveState() {
        return this.a.saveState();
    }

    static {
        try {
            Field declaredField = PagerAdapter.class.getDeclaredField("mViewPagerObserver");
            c = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.inf41", "<clinit>", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public final void LJJ() throws IllegalAccessException, IllegalArgumentException {
        try {
            Field field = c;
            Object obj = field.get(this);
            Object obj2 = field.get(this.a);
            if (obj == null && obj2 != null) {
                field.set(this.a, null);
            }
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.inf41", "bestu", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() throws IllegalAccessException, IllegalArgumentException {
        try {
            Field field = c;
            field.set(this.a, field.get(this));
            if (this.b && this.a.getCount() != 1) {
                return UserPublishActiveness.INVALID_VALUE;
            }
            return this.a.getCount();
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.inf41", "gcou", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void finishUpdate(ViewGroup viewGroup) {
        this.a.finishUpdate(viewGroup);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        return this.a.getPageTitle(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final float getPageWidth(int i) {
        return this.a.getPageWidth(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void registerDataSetObserver(DataSetObserver dataSetObserver) {
        this.a.registerDataSetObserver(dataSetObserver);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        this.a.unregisterDataSetObserver(dataSetObserver);
    }

    public C1ASF(AbsPagerAdapter absPagerAdapter) {
        absPagerAdapter.getClass();
        this.a = absPagerAdapter;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void finishUpdate(View view) {
        this.a.finishUpdate(view);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void startUpdate(ViewGroup viewGroup) throws IllegalAccessException, IllegalArgumentException {
        LJJ();
        this.a.startUpdate(viewGroup);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void startUpdate(View view) throws IllegalAccessException, IllegalArgumentException {
        LJJ();
        this.a.startUpdate(view);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        return this.a.isViewFromObject(view, obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void restoreState(Parcelable parcelable, ClassLoader classLoader) {
        this.a.restoreState(parcelable, classLoader);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(View view, int i) {
        int count = this.a.getCount();
        if (count == 0) {
            return null;
        }
        return this.a.instantiateItem(view, i % count);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup viewGroup, int i) {
        int count = this.a.getCount();
        if (count == 0) {
            return null;
        }
        return this.a.instantiateItem(viewGroup, i % count);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(View view, int i, Object obj) {
        this.a.setPrimaryItem(view, i, obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        int count = this.a.getCount();
        if (count == 0) {
            return;
        }
        this.a.destroyItem(viewGroup, i / count, obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        this.a.setPrimaryItem(viewGroup, i, obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(View view, int i, Object obj) {
        int count = this.a.getCount();
        if (count == 0) {
            return;
        }
        this.a.destroyItem(view, i / count, obj);
    }
}
