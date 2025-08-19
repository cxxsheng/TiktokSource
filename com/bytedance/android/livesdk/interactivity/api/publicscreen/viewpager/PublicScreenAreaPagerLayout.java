package com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager;

import X.C0O99;
import X.C0XNL;
import X.C1578990r5C;
import X.C1621630sBy;
import X.C919490ZvU;
import X.C919510ZvW;
import X.InterfaceC1162204Zt;
import X.InterfaceC1578940r57;
import X.InterfaceC1578950r58;
import X.InterfaceC1578960r59;
import X.InterfaceC1586480rHH;
import X.InterfaceC1591810rPs;
import X.InterfaceC15983067m;
import android.content.Context;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.uikit.viewpager.SSViewPager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPagerIndicatorV2;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPagerLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PublicScreenAreaPagerLayout extends SSViewPager implements InterfaceC15983067m {
    public static final int q = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d27) + C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d28);
    public final List<View> a;
    public final List<InterfaceC1578960r59> b;
    public InterfaceC1586480rHH c;
    public boolean d;
    public boolean e;
    public final C0O99 f;
    public InterfaceC1578950r58 g;
    public InterfaceC1578940r57 h;
    public boolean i;
    public boolean j;
    public final String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public float f6579m;
    public float n;
    public boolean o;
    public boolean p;

    @Override // X.InterfaceC15983067m
    public final boolean LJFF() {
        return this.j;
    }

    public final boolean getEnableOnTouchEvent() {
        return this.i;
    }

    public final int getPageCount() {
        return ((ArrayList) this.b).size();
    }

    public final int getTabHeight() {
        View view;
        Object obj = this.g;
        if (obj instanceof View) {
            view = (View) obj;
        } else {
            view = null;
        }
        if (view == null || view.getVisibility() != 0) {
            return 0;
        }
        return q;
    }

    public final void LJIIJJI() {
        View view;
        View view2;
        if (getCount() > 1 && this.e) {
            Object obj = this.g;
            if ((obj instanceof View) && (view2 = (View) obj) != null) {
                view2.setVisibility(0);
                return;
            }
            return;
        }
        Object obj2 = this.g;
        if (!(obj2 instanceof View) || (view = (View) obj2) == null) {
            return;
        }
        view.setVisibility(8);
    }

    public final void setEnableOnTouchEvent(boolean z) {
        this.i = z;
    }

    public final void setEnableSmoothScroll(boolean z) {
        this.d = z;
    }

    public final void setSwitchListener(InterfaceC1578940r57 interfaceC1578940r57) {
        this.h = interfaceC1578940r57;
    }

    public final void setPagerTabVisible(boolean z) {
        this.e = z;
        LJIIJJI();
    }

    public final void LJII(InterfaceC1578960r59 page) {
        Intrinsics.checkNotNullParameter(page, "page");
        InterfaceC1586480rHH interfaceC1586480rHH = this.c;
        if (interfaceC1586480rHH == null) {
            return;
        }
        View viewLLLZ = page.LLLZ(interfaceC1586480rHH);
        page.LLLZIIL(interfaceC1586480rHH);
        ((ArrayList) this.b).add(page);
        ((ArrayList) this.a).add(viewLLLZ);
        notifyDataSetChanged();
    }

    public final boolean LJIIIIZZ(PublicScreenAreaPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Iterator it = ((ArrayList) this.b).iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((InterfaceC1578960r59) it.next()).getPageType() == pageType) {
                if (i < 0) {
                    return false;
                }
                return true;
            }
            i++;
        }
        return false;
    }

    @Override // com.bytedance.android.live.uikit.viewpager.SSViewPager, androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (this.i) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            zOnTouchEvent = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.api.pub.vie4.PublicScreenAreaPagerLayout", "com_bytedance_android_livesdk_interactivity_api_publicscreen_viewpager_PublicScreenAreaPagerLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIIZ(PublicScreenAreaPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(pageType, 501);
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC1578960r59> it = this.b.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            if (((Boolean) aLambdaS916S0100000_32.invoke(it.next())).booleanValue()) {
                arrayList.add(Integer.valueOf(i));
            }
            i = i2;
        }
        CollectionsKt___CollectionsKt.sortDescending(arrayList);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Number) it2.next()).intValue();
            InterfaceC1586480rHH interfaceC1586480rHH = this.c;
            if (interfaceC1586480rHH != null) {
                ((InterfaceC1578960r59) ((ArrayList) this.b).get(iIntValue)).LLLZIL(interfaceC1586480rHH);
            }
            ((ArrayList) this.b).remove(iIntValue);
            ((ArrayList) this.a).remove(iIntValue);
        }
        notifyDataSetChanged();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        IRoomContextService iRoomContextService;
        boolean z;
        boolean z2;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJa;
        Intrinsics.checkNotNullParameter(ev, "ev");
        this.j = true;
        int action = ev.getAction();
        if (action == 3 || action == 1) {
            this.j = false;
        }
        C919510ZvW c919510ZvW = C919510ZvW.LJFF;
        if (!C919490ZvU.LIZ().LIZIZ() || ((iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class)) != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (interfaceC1162204ZtJa = roomDataContext.Ja()) != null && !interfaceC1162204ZtJa.getValue().booleanValue())) {
            return super.dispatchTouchEvent(ev);
        }
        if (getCurrentItem() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getCurrentItem() == getCount() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        int action2 = ev.getAction();
        if (action2 == 0) {
            this.f6579m = ev.getX();
            this.n = ev.getY();
            this.o = false;
            getParent().requestDisallowInterceptTouchEvent(true);
            this.p = true;
        } else if (action2 == 2) {
            float x = ev.getX() - this.f6579m;
            if (Math.abs(x) > Math.abs(ev.getY() - this.n)) {
                if (x > 0.0f && z && !this.o) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                } else if (x < 0.0f && z2 && !this.o) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                } else {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    this.o = true;
                }
            } else if (this.p) {
                this.p = false;
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        } else if (action2 == 1 || action2 == 3) {
            getParent().requestDisallowInterceptTouchEvent(false);
            this.p = false;
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0O99, androidx.viewpager.widget.PagerAdapter] */
    public PublicScreenAreaPagerLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = true;
        this.e = true;
        this.i = true;
        final ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = new ArrayList();
        ?? r1 = new PagerAdapter(arrayList) { // from class: X.0O99
            public final List<View> a;

            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return this.a.size();
            }

            {
                Intrinsics.checkNotNullParameter(arrayList, "viewList");
                this.a = arrayList;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getItemPosition(Object obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                if (CollectionsKt___CollectionsKt.contains(this.a, obj)) {
                    return CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) this.a, obj);
                }
                return -2;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final boolean isViewFromObject(View view, Object obj) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(obj, "obj");
                return Intrinsics.areEqual(view, obj);
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final Object instantiateItem(ViewGroup container, int i) {
                Intrinsics.checkNotNullParameter(container, "container");
                View view = this.a.get(i);
                ViewPager.LayoutParams layoutParams = new ViewPager.LayoutParams();
                ((ViewGroup.LayoutParams) layoutParams).width = -1;
                ((ViewGroup.LayoutParams) layoutParams).height = -2;
                container.addView(view, layoutParams);
                return this.a.get(i);
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final void destroyItem(ViewGroup container, int i, Object obj) {
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(obj, "obj");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) obj);
            }
        };
        this.f = r1;
        setAdapter(r1);
        r1.registerDataSetObserver(new DataSetObserver() { // from class: X.0r9i
            @Override // android.database.DataSetObserver
            public final void onChanged() {
                this.LIZ.LJIIJJI();
            }
        });
        addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0r56
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                C1578910r54 currentChannelTrackInfo;
                PublicScreenAreaPagerIndicatorV2 publicScreenAreaPagerIndicatorV2;
                boolean channelRedDotVisibility = false;
                int i2 = 0;
                for (InterfaceC1578960r59 interfaceC1578960r59 : this.a.b) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    InterfaceC1578960r59 interfaceC1578960r592 = interfaceC1578960r59;
                    if (i2 == i) {
                        interfaceC1578960r592.LLLLZLLLI();
                    } else {
                        interfaceC1578960r592.LLLLLIL();
                    }
                    i2 = i3;
                }
                PublicScreenAreaPagerLayout publicScreenAreaPagerLayout = this.a;
                InterfaceC1578940r57 interfaceC1578940r57 = publicScreenAreaPagerLayout.h;
                if (interfaceC1578940r57 != null) {
                    interfaceC1578940r57.LIZ((InterfaceC1578960r59) ((ArrayList) publicScreenAreaPagerLayout.b).get(i));
                }
                if (i == 1) {
                    IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
                    if (iInteractivityInjectService != null && (currentChannelTrackInfo = iInteractivityInjectService.getCurrentChannelTrackInfo()) != null) {
                        PublicScreenAreaPagerLayout publicScreenAreaPagerLayout2 = this.a;
                        InterfaceC1578950r58 interfaceC1578950r58 = publicScreenAreaPagerLayout2.g;
                        if ((interfaceC1578950r58 instanceof PublicScreenAreaPagerIndicatorV2) && (publicScreenAreaPagerIndicatorV2 = (PublicScreenAreaPagerIndicatorV2) interfaceC1578950r58) != null) {
                            channelRedDotVisibility = publicScreenAreaPagerIndicatorV2.getChannelRedDotVisibility();
                        }
                        C1578900r53.LIZ(publicScreenAreaPagerLayout2.l, channelRedDotVisibility, currentChannelTrackInfo.LIZIZ, currentChannelTrackInfo.LJFF, currentChannelTrackInfo.LIZ, currentChannelTrackInfo.LIZJ, currentChannelTrackInfo.LIZLLL, currentChannelTrackInfo.LJ);
                    }
                    PublicScreenAreaPagerLayout publicScreenAreaPagerLayout3 = this.a;
                    publicScreenAreaPagerLayout3.l = publicScreenAreaPagerLayout3.k;
                }
                this.a.requestLayout();
            }
        });
        this.k = "slide_bottom_tab";
        this.l = "slide_bottom_tab";
    }

    public final void LJIIJ(PublicScreenAreaPageType pageType, PublicScreenAreaPageChangeSource triggerSource) throws Resources.NotFoundException {
        String str;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(triggerSource, "triggerSource");
        Iterator it = ((ArrayList) this.b).iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((InterfaceC1578960r59) it.next()).getPageType() == pageType) {
                if (i != -1) {
                    if (i == 1) {
                        switch (C1578990r5C.LIZ[triggerSource.ordinal()]) {
                            case 1:
                                str = "click_bottom_tab";
                                break;
                            case 2:
                                str = "create";
                                break;
                            case 3:
                            case 4:
                                str = "join";
                                break;
                            case 5:
                                str = "click_entry";
                                break;
                            case 6:
                                str = "manage";
                                break;
                            default:
                                str = "slide_bottom_tab";
                                break;
                        }
                        this.l = str;
                    }
                    setCurrentItem(i, this.d);
                    return;
                }
                return;
            }
            i++;
        }
    }
}
