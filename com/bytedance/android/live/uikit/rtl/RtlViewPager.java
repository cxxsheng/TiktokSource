package com.bytedance.android.live.uikit.rtl;

import X.C0XNL;
import X.C1AS8;
import X.C1ASA;
import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.ParcelableCompat;
import androidx.core.os.ParcelableCompatCreatorCallbacks;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.live.uikit.rtl.RtlViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashMap;

/* loaded from: classes42.dex */
public class RtlViewPager extends ViewPager {
    public int a;
    public final HashMap<ViewPager.OnPageChangeListener, C1AS8> b;

    public final boolean isRtl() {
        if (this.a == 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void clearOnPageChangeListeners() {
        super.clearOnPageChangeListeners();
        this.b.clear();
    }

    @Override // androidx.viewpager.widget.ViewPager
    public PagerAdapter getAdapter() {
        C1ASA c1asa = (C1ASA) super.getAdapter();
        if (c1asa == null) {
            return null;
        }
        return c1asa.a;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), this.a);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public int getCurrentItem() {
        int currentItem = super.getCurrentItem();
        if (super.getAdapter() != null && isRtl()) {
            return (r1.getCount() - currentItem) - 1;
        }
        return currentItem;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void addOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        C1AS8 c1as8 = new C1AS8(this, onPageChangeListener);
        this.b.put(onPageChangeListener, c1as8);
        super.addOnPageChangeListener(c1as8);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void removeOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        C1AS8 c1as8Remove = this.b.remove(onPageChangeListener);
        if (c1as8Remove != null) {
            super.removeOnPageChangeListener(c1as8Remove);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setAdapter(final PagerAdapter pagerAdapter) throws Resources.NotFoundException {
        if (pagerAdapter != null) {
            pagerAdapter = new C1ASA(pagerAdapter) { // from class: X.1AS9
                @Override // X.C1ASA, androidx.viewpager.widget.PagerAdapter
                public final int getItemPosition(Object obj) {
                    int itemPosition = super.getItemPosition(obj);
                    if (this.b.isRtl()) {
                        if (itemPosition != -1 && itemPosition != -2) {
                            return (getCount() - itemPosition) - 1;
                        }
                        return -2;
                    }
                    return itemPosition;
                }

                @Override // X.C1ASA, androidx.viewpager.widget.PagerAdapter
                public final CharSequence getPageTitle(int i) {
                    if (this.b.isRtl()) {
                        i = (getCount() - i) - 1;
                    }
                    return super.getPageTitle(i);
                }

                @Override // X.C1ASA, androidx.viewpager.widget.PagerAdapter
                public final float getPageWidth(int i) {
                    if (this.b.isRtl()) {
                        i = (getCount() - i) - 1;
                    }
                    return super.getPageWidth(i);
                }

                @Override // X.C1ASA, androidx.viewpager.widget.PagerAdapter
                public final Object instantiateItem(View view, int i) {
                    if (this.b.isRtl()) {
                        i = (getCount() - i) - 1;
                    }
                    return super.instantiateItem(view, i);
                }

                @Override // X.C1ASA, androidx.viewpager.widget.PagerAdapter
                public final Object instantiateItem(ViewGroup viewGroup, int i) {
                    if (this.b.isRtl()) {
                        i = (getCount() - i) - 1;
                    }
                    return super.instantiateItem(viewGroup, i);
                }

                @Override // X.C1ASA, androidx.viewpager.widget.PagerAdapter
                public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
                    if (this.b.isRtl()) {
                        i = (getCount() - i) - 1;
                    }
                    super.destroyItem(viewGroup, i, obj);
                }

                @Override // X.C1ASA, androidx.viewpager.widget.PagerAdapter
                public final void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
                    if (this.b.isRtl()) {
                        i = (getCount() - i) - 1;
                    }
                    super.setPrimaryItem(viewGroup, i, obj);
                }

                @Override // X.C1ASA, androidx.viewpager.widget.PagerAdapter
                public final void destroyItem(View view, int i, Object obj) {
                    if (this.b.isRtl()) {
                        i = (getCount() - i) - 1;
                    }
                    super.destroyItem(view, i, obj);
                }

                @Override // X.C1ASA, androidx.viewpager.widget.PagerAdapter
                public final void setPrimaryItem(View view, int i, Object obj) {
                    if (this.b.isRtl()) {
                        i = (getCount() - i) - 1;
                    }
                    super.setPrimaryItem(view, i, obj);
                }
            };
        }
        super.setAdapter(pagerAdapter);
        setCurrentItem(0);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        super.setOnPageChangeListener(new C1AS8(this, onPageChangeListener));
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) throws Resources.NotFoundException {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.a = savedState.b;
        super.onRestoreInstanceState(savedState.a);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i) throws Resources.NotFoundException {
        PagerAdapter adapter = super.getAdapter();
        if (adapter != null && isRtl()) {
            i = (adapter.getCount() - i) - 1;
        }
        super.setCurrentItem(i);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) throws Resources.NotFoundException {
        super.onRtlPropertiesChanged(i);
        int currentItem = 0;
        int i2 = 1;
        if (i != 1) {
            i2 = 0;
        }
        if (i2 != this.a) {
            PagerAdapter adapter = super.getAdapter();
            if (adapter != null) {
                currentItem = getCurrentItem();
            }
            this.a = i2;
            if (adapter != null) {
                adapter.notifyDataSetChanged();
                setCurrentItem(currentItem);
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.uik.rtl.rtl", "com_bytedance_android_live_uikit_rtl_RtlViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = ParcelableCompat.newCreator(new ParcelableCompatCreatorCallbacks<SavedState>() { // from class: X.1ASU
            @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
            public final RtlViewPager.SavedState[] newArray(int i) {
                return new RtlViewPager.SavedState[i];
            }

            @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
            public final RtlViewPager.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new RtlViewPager.SavedState(parcel, classLoader);
            }
        });
        public final Parcelable a;
        public final int b;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public SavedState(Parcelable parcelable, int i) {
            this.a = parcelable;
            this.b = i;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.a, i);
            parcel.writeInt(this.b);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            this.a = parcel.readParcelable(classLoader == null ? getClass().getClassLoader() : classLoader);
            this.b = parcel.readInt();
        }
    }

    public RtlViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new HashMap<>();
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException {
        if (View.MeasureSpec.getMode(i2) == 0) {
            int i3 = 0;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                View childAt = getChildAt(i4);
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(0, 0));
                int measuredHeight = childAt.getMeasuredHeight();
                if (measuredHeight > i3) {
                    i3 = measuredHeight;
                }
            }
            i2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void setCurrentItem(int i, boolean z) throws Resources.NotFoundException {
        PagerAdapter adapter = super.getAdapter();
        if (adapter != null && isRtl()) {
            i = (adapter.getCount() - i) - 1;
        }
        super.setCurrentItem(i, z);
    }
}
