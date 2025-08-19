package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.titlemenu.BdpMenuItem;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0J8c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C491230J8c extends PagerAdapter {
    public final int a = 10;
    public final int b = 5;
    public final Context c;
    public List<BdpMenuItem> d;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void notifyDataSetChanged() {
        getCount();
        super.notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        if (this.d != null) {
            return (int) Math.ceil(r0.size() / this.a);
        }
        return 0;
    }

    public C491230J8c(Context context, List<BdpMenuItem> list) {
        this.c = context;
        this.d = list;
        list.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup viewGroup, final int i) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i) == null) {
            final ArrayList arrayList = new ArrayList();
            int i2 = this.a;
            int i3 = (i + 1) * i2;
            for (int i4 = i * i2; i4 < this.d.size() && i4 < i3; i4++) {
                View view = this.d.get(i4).getView();
                if (view.getParent() != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) view.getParent(), view);
                }
                arrayList.add(view);
            }
            final Context context = this.c;
            final int i5 = this.b;
            viewGroup.addView(new RelativeLayout(i5, i, context, arrayList) { // from class: X.04F9
                public final List<C0JJY> a;
                public final int b;
                public final boolean c;
                public final int d;

                @Override // android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.v.MenuPageLayout", "com_minigame_merge_miniapp_titlemenu_view_MenuPageLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                @Override // android.widget.RelativeLayout, android.view.View
                public final void onMeasure(int i6, int i7) {
                    int i8;
                    int iLIZIZ;
                    boolean z;
                    int itemWidth = this.a.get(0).getItemWidth();
                    int itemHeight = this.a.get(0).getItemHeight();
                    if (this.b > 1) {
                        if (((C0JJY) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0)) != null) {
                            getContext();
                            iLIZIZ = (int) C496360JRv.LIZIZ(16 - r0.getIconMarginWidth());
                        } else {
                            iLIZIZ = 0;
                        }
                        int measuredWidth = getMeasuredWidth();
                        int i9 = this.b;
                        i8 = ((measuredWidth - (itemWidth * i9)) - (iLIZIZ * 2)) / (i9 - 1);
                    } else {
                        int measuredWidth2 = getMeasuredWidth();
                        int i10 = this.b;
                        i8 = (measuredWidth2 - (itemWidth * i10)) / (i10 + 1);
                        iLIZIZ = 0;
                    }
                    getContext();
                    int iLIZIZ2 = (int) C496360JRv.LIZIZ(26.0f);
                    getContext();
                    int iLIZIZ3 = (int) C496360JRv.LIZIZ(36.0f);
                    if (getContext().getResources().getConfiguration().orientation == 2) {
                        getContext();
                        iLIZIZ2 = (int) C496360JRv.LIZIZ(20.0f);
                        getContext();
                        iLIZIZ3 = (int) C496360JRv.LIZIZ(22.0f);
                    }
                    if (this.a.size() <= this.b && this.d > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    for (int i11 = 0; i11 < this.b && i11 < this.a.size(); i11++) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i11);
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                        layoutParams.topMargin = iLIZIZ2;
                        if (z) {
                            layoutParams.bottomMargin = iLIZIZ3 + iLIZIZ2 + itemHeight;
                        }
                        if (iLIZIZ > 0) {
                            if (i11 == 0) {
                                layoutParams.setMarginStart(iLIZIZ);
                            } else {
                                layoutParams.setMarginStart(iLIZIZ + itemWidth + ((i8 + itemWidth) * (i11 - 1)) + i8);
                            }
                        } else {
                            layoutParams.setMarginStart(((i8 + itemWidth) * i11) + i8);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
                    }
                    if (this.c) {
                        for (int i12 = this.b; i12 < this.b * 2 && i12 < this.a.size(); i12++) {
                            C0JJY c0jjy = this.a.get(i12);
                            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                            layoutParams2.topMargin = iLIZIZ2 + itemHeight + iLIZIZ3;
                            layoutParams2.bottomMargin = iLIZIZ2;
                            if (iLIZIZ > 0) {
                                int i13 = this.b;
                                if (i12 == i13) {
                                    layoutParams2.setMarginStart(iLIZIZ);
                                } else {
                                    layoutParams2.setMarginStart(iLIZIZ + itemWidth + ((i8 + itemWidth) * ((i12 - i13) - 1)) + i8);
                                }
                            } else {
                                layoutParams2.setMarginStart(((i8 + itemWidth) * (i12 - this.b)) + i8);
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0jjy, layoutParams2);
                        }
                    }
                    super.onMeasure(i6, i7);
                }

                {
                    boolean z;
                    super(context);
                    this.a = arrayList;
                    this.b = i5;
                    ArrayList arrayList2 = (ArrayList) arrayList;
                    if (arrayList2.size() > i5) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.c = z;
                    this.d = i;
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        addView((View) it.next());
                    }
                }
            });
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (View) obj);
    }
}
