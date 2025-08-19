package X;

import Y.ACListenerS20S0200000_7;
import Y.ACListenerS5S0201000_7;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.detail.viewholder.header.TabClickType;
import com.bytedance.android.shopping.anchorv4.voavhs.head.CommonFindSameElement;
import com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewType;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import t.TimonTransmit;

/* renamed from: X.0Ccy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321970Ccy extends FrameLayout implements InterfaceC320350CaM {
    public final C320340CaL a;
    public final InterfaceC321930Ccu b;
    public final CommonFindSameElement c;
    public boolean d;
    public C321770Cce e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public String i;
    public final C322380Cdd j;
    public final C322370Cdc k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public View f1455m;

    @Override // X.InterfaceC320350CaM
    public CommonFindSameElement getFindSameElement() {
        return this.c;
    }

    public final InterfaceC321930Ccu getLogAction() {
        return this.b;
    }

    public final C320340CaL getTabLogicInterceptor() {
        return this.a;
    }

    @Override // X.InterfaceC320350CaM
    public final void LIZ(boolean z) {
        int i;
        C321770Cce c321770Cce = this.e;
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
        if (!this.f) {
            C322380Cdd c322380Cdd = this.j;
            if (z && this.d) {
                i = 0;
            } else {
                i = 8;
            }
            c322380Cdd.setVisibility(i);
        }
        if (this.h) {
            C0DU9.LJII(this.k, z);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.ind1.AnchorV4HeadIndicator", "com_bytedance_android_shopping_anchorv4_voavhs_head_indicator_AnchorV4HeadIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC320350CaM
    public final void LIZJ(List<String> titleTags, List<C321160Cbf> originTags, List<String> tabTypes) {
        String str;
        Integer numValueOf;
        String str2;
        Integer numValueOf2;
        int i;
        Intrinsics.checkNotNullParameter(titleTags, "titleTags");
        Intrinsics.checkNotNullParameter(originTags, "originTags");
        Intrinsics.checkNotNullParameter(tabTypes, "tabTypes");
        int i2 = 1;
        i2 = 1;
        if (!this.f) {
            this.j.LIZIZ(CollectionsKt___CollectionsKt.filterNotNull(titleTags), CollectionsKt___CollectionsKt.filterNotNull(tabTypes));
            C322380Cdd c322380Cdd = this.j;
            if (((ArrayList) titleTags).size() > 1) {
                i = 0;
            } else {
                i = 8;
            }
            c322380Cdd.setVisibility(i);
        }
        if (this.h) {
            C322370Cdc c322370Cdc = this.k;
            List indicatorTags = CollectionsKt___CollectionsKt.filterNotNull(titleTags);
            List tabTypes2 = CollectionsKt___CollectionsKt.filterNotNull(tabTypes);
            c322370Cdc.getClass();
            Intrinsics.checkNotNullParameter(indicatorTags, "indicatorTags");
            Intrinsics.checkNotNullParameter(tabTypes2, "tabTypes");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c322370Cdc.d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c322370Cdc.e);
            ((ArrayList) c322370Cdc.h).clear();
            ((ArrayList) c322370Cdc.l).clear();
            for (C321160Cbf c321160Cbf : originTags) {
                Iterator<T> it = c321160Cbf.LIZJ.iterator();
                while (it.hasNext()) {
                    it.next();
                    ((ArrayList) c322370Cdc.l).add(c321160Cbf.LIZ);
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : originTags) {
                if (((C321160Cbf) obj).LIZ != null) {
                    arrayList.add(obj);
                }
            }
            int i3 = 0;
            for (Object obj2 : indicatorTags) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str3 = (String) obj2;
                C321160Cbf c321160Cbf2 = (C321160Cbf) CollectionsKt___CollectionsKt.getOrNull(arrayList, i3);
                if (c321160Cbf2 != null && Intrinsics.areEqual(c321160Cbf2.LIZ, str3)) {
                    str = c321160Cbf2.LJ;
                } else {
                    str = null;
                }
                if (i3 == 0) {
                    C2222908ga c2222908ga = C322370Cdc.p;
                    Context context = c322370Cdc.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str3);
                    C320340CaL c320340CaL = c322370Cdc.a;
                    if (c320340CaL != null) {
                        numValueOf = Integer.valueOf(c320340CaL.LIZLLL());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(C333640Cvn.LJ(R.string.__res_0x7f118350, 1, Integer.valueOf(C337620D5h.LJI(numValueOf))));
                    TextView textViewLIZ = C2222908ga.LIZ(c2222908ga, context, StringBuilderCache.release(sb));
                    c322370Cdc.j = textViewLIZ;
                    c322370Cdc.e.addView(textViewLIZ, new FrameLayout.LayoutParams(-2, C357840Dtj.LIZIZ(20)));
                    C322400Cdf c322400Cdf = new C322400Cdf(c322370Cdc.j, str3, str);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c322370Cdc.j, new ACListenerS5S0201000_7(i3, c322370Cdc, c322400Cdf, 4));
                    ((ArrayList) c322370Cdc.h).add(c322400Cdf);
                    c322370Cdc.k = str3;
                    boolean z = true;
                    if (indicatorTags.size() > 1) {
                        str2 = str3;
                    } else {
                        str2 = "";
                    }
                    if (indicatorTags.size() != 1) {
                        z = false;
                    }
                    c322370Cdc.f1456m = z;
                    C2222908ga c2222908ga2 = C322370Cdc.p;
                    Context context2 = c322370Cdc.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str2);
                    C320340CaL c320340CaL2 = c322370Cdc.a;
                    if (c320340CaL2 != null) {
                        numValueOf2 = Integer.valueOf(c320340CaL2.LIZLLL());
                    } else {
                        numValueOf2 = null;
                    }
                    sb2.append(C333640Cvn.LJ(R.string.__res_0x7f118350, 1, Integer.valueOf(C337620D5h.LJI(numValueOf2))));
                    TextView textViewLIZ2 = C2222908ga.LIZ(c2222908ga2, context2, sb2.toString());
                    textViewLIZ2.setBackgroundDrawable(ResUtilKt.getDrawable(R.drawable.__res_0x7f080439));
                    c322370Cdc.i = textViewLIZ2;
                    c322370Cdc.d.addView(textViewLIZ2, new FrameLayout.LayoutParams(-2, C357840Dtj.LIZIZ(20)));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c322370Cdc.i, new ACListenerS5S0201000_7(i3, c322370Cdc, new C322400Cdf(c322370Cdc.i, str3, null), 6));
                } else {
                    C2222908ga c2222908ga3 = C322370Cdc.p;
                    Context context3 = c322370Cdc.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    TextView textViewLIZ3 = C2222908ga.LIZ(c2222908ga3, context3, str3);
                    C322400Cdf c322400Cdf2 = new C322400Cdf(textViewLIZ3, str3, str);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textViewLIZ3, new ACListenerS5S0201000_7(i3, c322370Cdc, c322400Cdf2, 5));
                    c322370Cdc.e.addView(textViewLIZ3, new FrameLayout.LayoutParams(-2, C357840Dtj.LIZIZ(20)));
                    ((ArrayList) c322370Cdc.h).add(c322400Cdf2);
                    if (i3 == 1) {
                        C2222908ga c2222908ga4 = C322370Cdc.p;
                        Context context4 = c322370Cdc.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        c2222908ga4.getClass();
                        final ImageView imageView = new ImageView(context4);
                        imageView.setImageResource(R.drawable.__res_0x7f08197e);
                        int iDip2Px = (int) UIUtils.dip2Px(context4, 4.0f);
                        imageView.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
                        TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.041e
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ViewGroup.MarginLayoutParams marginLayoutParams;
                                ImageView imageView2 = imageView;
                                ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
                                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                    marginLayoutParams.rightMargin = C357840Dtj.LIZIZ(4);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, marginLayoutParams);
                                }
                            }
                        });
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS20S0200000_7(new C322400Cdf(imageView, str3, null), c322370Cdc, 47));
                        c322370Cdc.d.setContentDescription("展开");
                        c322370Cdc.d.addView(imageView, new FrameLayout.LayoutParams(-2, C357840Dtj.LIZIZ(20)));
                    }
                }
                c322370Cdc.LIZLLL(0, (String) CollectionsKt___CollectionsKt.getOrNull(tabTypes2, 0), true);
                i2 = 1;
                i3 = i4;
            }
        }
        boolean z2 = i2;
        if (((ArrayList) titleTags).size() <= i2) {
            z2 = 0;
        }
        this.d = z2;
    }

    @Override // X.InterfaceC320350CaM
    public final void LIZIZ(int i, Integer num, String str, boolean z) {
        Integer numValueOf;
        if (num != null) {
            if (!this.f) {
                this.j.LIZ(num.intValue(), str, z);
            }
            if (this.h) {
                this.k.LIZIZ(i, num, str, z);
            }
        }
        TextView textView = this.l;
        Integer numValueOf2 = Integer.valueOf(i + 1);
        C320340CaL c320340CaL = this.a;
        if (c320340CaL != null) {
            numValueOf = Integer.valueOf(c320340CaL.LIZLLL());
        } else {
            numValueOf = null;
        }
        textView.setText(C333640Cvn.LJ(R.string.__res_0x7f118350, numValueOf2, Integer.valueOf(C337620D5h.LJI(numValueOf))));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Ccl] */
    public C321970Ccy(Context context, C320340CaL c320340CaL, InterfaceC321930Ccu interfaceC321930Ccu, CommonFindSameElement commonFindSameElement, boolean z) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = c320340CaL;
        this.b = interfaceC321930Ccu;
        this.c = commonFindSameElement;
        this.d = true;
        C322150CdG.LIZ.getClass();
        boolean zLIZ = C322150CdG.LIZ();
        this.f = zLIZ;
        boolean zLIZIZ = C322150CdG.LIZIZ();
        this.g = zLIZIZ;
        boolean zLIZJ = C322150CdG.LIZJ();
        this.h = zLIZJ;
        C322380Cdd c322380Cdd = new C322380Cdd(context, new InterfaceC322420Cdh() { // from class: X.0Ccm
            @Override // X.InterfaceC322420Cdh
            public final void LIZ(int i) {
                C320340CaL tabLogicInterceptor = this.LIZ.getTabLogicInterceptor();
                if (tabLogicInterceptor != null) {
                    tabLogicInterceptor.LIZJ(i);
                }
            }

            @Override // X.InterfaceC322420Cdh
            public final void LIZIZ(int i, boolean z2, boolean z3, boolean z4, String str, String str2) {
                Object obj;
                C320340CaL tabLogicInterceptor;
                Function0<InterfaceC321870Cco> function0;
                InterfaceC321870Cco interfaceC321870CcoInvoke;
                String type;
                InterfaceC321930Ccu logAction;
                Integer numLJI;
                Object next;
                C329630CpK c329630CpK;
                C320660Car.LJJIJIL.getClass();
                HashMap<Integer, String> map = C320660Car.LJJIJL;
                if (str == null) {
                    obj = -1;
                } else {
                    obj = str;
                }
                String str3 = map.get(obj);
                if (str3 == null) {
                    str3 = "";
                }
                if (!z4 && (tabLogicInterceptor = this.LIZ.getTabLogicInterceptor()) != null && (function0 = tabLogicInterceptor.LIZLLL) != null && (interfaceC321870CcoInvoke = function0.invoke()) != null && !interfaceC321870CcoInvoke.LIZJ()) {
                    if (z3) {
                        type = TabClickType.TYPE_EXPAND.getType();
                    } else if (z2) {
                        type = TabClickType.TYPE_CLICK.getType();
                    } else {
                        type = TabClickType.TYPE_DRAW.getType();
                    }
                    if (!Intrinsics.areEqual(this.LIZ.i, str) && (logAction = this.LIZ.getLogAction()) != null) {
                        C321550CcI.b.getClass();
                        Iterator it = C321550CcI.LIZ().iterator();
                        while (true) {
                            numLJI = null;
                            if (it.hasNext()) {
                                next = it.next();
                                C320660Car c320660Car = (C320660Car) next;
                                C320660Car.LJJIJIL.getClass();
                                if (Intrinsics.areEqual(str3, C320660Car.LJJIJL.get(5)) && Intrinsics.areEqual(c320660Car.LIZ, HeadViewType.GOOD_COMMENT.getType())) {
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
                        }
                        logAction.LJIILLIIL(type, str3, numLJI, Integer.valueOf(i));
                    }
                    this.LIZ.i = str;
                }
            }
        }, null, 22);
        this.j = c322380Cdd;
        C322370Cdc c322370Cdc = new C322370Cdc(context, c320340CaL, interfaceC321930Ccu, z, new InterfaceC322420Cdh() { // from class: X.0Ccl
            @Override // X.InterfaceC322420Cdh
            public final void LIZ(int i) {
                C320340CaL tabLogicInterceptor = this.LIZ.getTabLogicInterceptor();
                if (tabLogicInterceptor != null) {
                    tabLogicInterceptor.LIZJ(i);
                }
            }

            @Override // X.InterfaceC322420Cdh
            public final void LIZIZ(int i, boolean z2, boolean z3, boolean z4, String str, String str2) {
                int iIntValue;
                C320340CaL tabLogicInterceptor;
                Function0<InterfaceC321870Cco> function0;
                InterfaceC321870Cco interfaceC321870CcoInvoke;
                String type;
                InterfaceC321930Ccu logAction;
                Integer numLJI;
                Object next;
                C329630CpK c329630CpK;
                Integer intOrNull;
                C320660Car.LJJIJIL.getClass();
                HashMap<Integer, String> map = C320660Car.LJJIJL;
                if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = -1;
                }
                String str3 = map.get(Integer.valueOf(iIntValue));
                if (str3 == null) {
                    str3 = "";
                }
                String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str2);
                if (strTakeIfNotEmpty == null) {
                    strTakeIfNotEmpty = str3;
                }
                if (!z4 && (tabLogicInterceptor = this.LIZ.getTabLogicInterceptor()) != null && (function0 = tabLogicInterceptor.LIZLLL) != null && (interfaceC321870CcoInvoke = function0.invoke()) != null && !interfaceC321870CcoInvoke.LIZJ()) {
                    if (z3) {
                        type = TabClickType.TYPE_EXPAND.getType();
                    } else if (z2) {
                        type = TabClickType.TYPE_CLICK.getType();
                    } else {
                        type = TabClickType.TYPE_DRAW.getType();
                    }
                    if (!Intrinsics.areEqual(this.LIZ.i, str) && (logAction = this.LIZ.getLogAction()) != null) {
                        C321550CcI.b.getClass();
                        Iterator it = C321550CcI.LIZ().iterator();
                        while (true) {
                            numLJI = null;
                            if (it.hasNext()) {
                                next = it.next();
                                C320660Car c320660Car = (C320660Car) next;
                                C320660Car.LJJIJIL.getClass();
                                if (Intrinsics.areEqual(str3, C320660Car.LJJIJL.get(5)) && Intrinsics.areEqual(c320660Car.LIZ, HeadViewType.GOOD_COMMENT.getType())) {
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
                        }
                        logAction.LJIILLIIL(type, strTakeIfNotEmpty, numLJI, Integer.valueOf(i));
                    }
                    this.LIZ.i = str;
                }
            }
        });
        this.k = c322370Cdc;
        C321740Ccb.b.getClass();
        TextView textView = new TextView(context);
        textView.setBackgroundResource(R.drawable.__res_0x7f08110b);
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{android.R.attr.state_selected}, new int[0]}, new int[]{ViewCompat.MEASURED_STATE_MASK, -1});
        int iDip2Px = (int) UIUtils.dip2Px(textView.getContext(), 10.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(textView.getContext(), 2.5f);
        textView.setTextSize(12.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextColor(colorStateList);
        textView.setPadding(iDip2Px, iDip2Px2, iDip2Px, iDip2Px2);
        textView.setText("");
        textView.setGravity(17);
        this.l = textView;
        if (zLIZJ) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, C357840Dtj.LIZIZ(20));
            layoutParams.gravity = 8388693;
            layoutParams.rightMargin = C357840Dtj.LIZIZ(12);
            addView(c322370Cdc, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, C357840Dtj.LIZIZ(Integer.valueOf(zLIZ ? 24 : 20)));
        layoutParams2.gravity = 8388693;
        layoutParams2.rightMargin = C357840Dtj.LIZIZ(12);
        addView(textView, layoutParams2);
        if (zLIZIZ) {
            return;
        }
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        addView(c322380Cdd, layoutParams3);
    }
}
