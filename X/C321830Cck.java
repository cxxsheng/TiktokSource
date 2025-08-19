package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.detail.viewholder.header.TabClickType;
import com.bytedance.android.shopping.anchorv4.voavhs.head.CommonFindSameElement;
import com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321830Cck extends FrameLayout implements InterfaceC320350CaM {
    public final C320340CaL a;
    public final InterfaceC321930Ccu b;
    public final CommonFindSameElement c;
    public final FrameLayout d;
    public boolean e;
    public View f;
    public C321770Cce g;
    public String h;
    public Integer i;
    public final C322380Cdd j;

    @Override // X.InterfaceC320350CaM
    public CommonFindSameElement getFindSameElement() {
        return this.c;
    }

    public final Integer getInitDownTabVisibility() {
        return this.i;
    }

    public final InterfaceC321930Ccu getLogAction() {
        return this.b;
    }

    public final C320340CaL getTabLogicInterceptor() {
        return this.a;
    }

    public final void setInitDownTabVisibility(Integer num) {
        this.i = num;
    }

    @Override // X.InterfaceC320350CaM
    public final void LIZ(boolean z) {
        int i;
        C321770Cce c321770Cce = this.g;
        if (c321770Cce != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            c321770Cce.setVisibility(i);
        }
    }

    @Override // X.InterfaceC320350CaM
    public final void LJFF(boolean z) {
        int i;
        C322380Cdd c322380Cdd = this.j;
        if (z && this.e) {
            i = 0;
        } else {
            i = 8;
        }
        c322380Cdd.setVisibility(i);
    }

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.ind1.AnchorV4DownTabIndicator", "com_bytedance_android_shopping_anchorv4_voavhs_head_indicator_AnchorV4DownTabIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC320350CaM
    public final void LIZJ(List<String> titleTags, List<C321160Cbf> originTags, List<String> tabTypes) {
        int i;
        Intrinsics.checkNotNullParameter(titleTags, "titleTags");
        Intrinsics.checkNotNullParameter(originTags, "originTags");
        Intrinsics.checkNotNullParameter(tabTypes, "tabTypes");
        this.j.LIZIZ(CollectionsKt___CollectionsKt.filterNotNull(titleTags), CollectionsKt___CollectionsKt.filterNotNull(tabTypes));
        C322380Cdd c322380Cdd = this.j;
        ArrayList arrayList = (ArrayList) titleTags;
        boolean z = false;
        if (arrayList.size() > 1) {
            i = 0;
        } else {
            i = 8;
        }
        c322380Cdd.setVisibility(i);
        if (arrayList.size() > 1) {
            z = true;
        }
        this.e = z;
    }

    @Override // X.InterfaceC320350CaM
    public final void LIZIZ(int i, Integer num, String str, boolean z) {
        if (num != null) {
            this.j.LIZ(num.intValue(), str, z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C321830Cck(Context context, C320340CaL c320340CaL, InterfaceC321930Ccu interfaceC321930Ccu, CommonFindSameElement commonFindSameElement, String str, FrameLayout frameLayout) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = c320340CaL;
        this.b = interfaceC321930Ccu;
        this.c = commonFindSameElement;
        this.d = frameLayout;
        this.e = true;
        this.i = frameLayout != null ? Integer.valueOf(frameLayout.getVisibility()) : null;
        C322380Cdd c322380Cdd = new C322380Cdd(context, new InterfaceC322420Cdh() { // from class: X.0Ccj
            @Override // X.InterfaceC322420Cdh
            public final void LIZ(int i) {
                C320340CaL tabLogicInterceptor = this.LIZ.getTabLogicInterceptor();
                if (tabLogicInterceptor != null) {
                    tabLogicInterceptor.LIZJ(i);
                }
            }

            @Override // X.InterfaceC322420Cdh
            public final void LIZIZ(int i, boolean z, boolean z2, boolean z3, String str2, String str3) {
                Object obj;
                C320340CaL tabLogicInterceptor;
                Function0<InterfaceC321870Cco> function0;
                InterfaceC321870Cco interfaceC321870CcoInvoke;
                String type;
                InterfaceC321930Ccu logAction;
                Object next;
                Integer numLJI;
                C329630CpK c329630CpK;
                C320660Car.LJJIJIL.getClass();
                HashMap<Integer, String> map = C320660Car.LJJIJL;
                if (str2 == null) {
                    obj = -1;
                } else {
                    obj = str2;
                }
                String str4 = map.get(obj);
                if (str4 == null) {
                    str4 = "";
                }
                if (!z3 && (tabLogicInterceptor = this.LIZ.getTabLogicInterceptor()) != null && (function0 = tabLogicInterceptor.LIZLLL) != null && (interfaceC321870CcoInvoke = function0.invoke()) != null && !interfaceC321870CcoInvoke.LIZJ()) {
                    if (z2) {
                        type = TabClickType.TYPE_EXPAND.getType();
                    } else if (z) {
                        type = TabClickType.TYPE_CLICK.getType();
                    } else {
                        type = TabClickType.TYPE_DRAW.getType();
                    }
                    if (!Intrinsics.areEqual(this.LIZ.h, str2) && (logAction = this.LIZ.getLogAction()) != null) {
                        C321550CcI.b.getClass();
                        Iterator it = C321550CcI.LIZ().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                C320660Car c320660Car = (C320660Car) next;
                                C320660Car.LJJIJIL.getClass();
                                if (Intrinsics.areEqual(str4, C320660Car.LJJIJL.get(5)) && Intrinsics.areEqual(c320660Car.LIZ, HeadViewType.GOOD_COMMENT.getType())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C320660Car c320660Car2 = (C320660Car) next;
                        if (c320660Car2 != null && (c329630CpK = c320660Car2.LJIIIIZZ) != null) {
                            numLJI = c329630CpK.LJI();
                        } else {
                            numLJI = null;
                        }
                        logAction.LJIILLIIL(type, str4, numLJI, null);
                    }
                    this.LIZ.h = str2;
                }
            }
        }, str, 6);
        this.j = c322380Cdd;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, C357840Dtj.LIZIZ(20));
        layoutParams.gravity = 17;
        addView(c322380Cdd, layoutParams);
    }
}
