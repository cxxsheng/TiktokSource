package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.shopping.yata.biz.popup.behavior.SheetBaseBehavior;
import com.bytedance.android.ui.base.widget.round.BackgroundDrawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E2v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C362460E2v implements InterfaceC362450E2u {
    public final C361570Dzk LIZ;
    public final String LIZIZ;
    public Function1<? super InterfaceC362450E2u, Unit> LIZJ;
    public C0E39 LIZLLL;
    public InterfaceC362440E2t LJ;
    public final ArrayList<C0E32> LJFF;
    public final ViewOnClickListenerC362470E2w LJI;

    public C362460E2v() {
        throw null;
    }

    @Override // X.InterfaceC362450E2u
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC362450E2u
    public final void dismiss() {
        ViewOnClickListenerC362470E2w viewOnClickListenerC362470E2w = this.LJI;
        if (viewOnClickListenerC362470E2w != null) {
            viewOnClickListenerC362470E2w.LIZLLL();
        }
    }

    public final int hashCode() {
        return this.LIZIZ.hashCode();
    }

    public final View LIZIZ() {
        ViewOnClickListenerC362470E2w viewOnClickListenerC362470E2w = this.LJI;
        if (viewOnClickListenerC362470E2w != null) {
            return viewOnClickListenerC362470E2w.e;
        }
        return null;
    }

    public final InterfaceC361150Dz4 LIZ() {
        C0E34 c0e34;
        ViewOnClickListenerC362470E2w viewOnClickListenerC362470E2w = this.LJI;
        if (viewOnClickListenerC362470E2w != null) {
            c0e34 = viewOnClickListenerC362470E2w.d;
        } else {
            c0e34 = null;
        }
        if (!(c0e34 instanceof InterfaceC361150Dz4)) {
            return null;
        }
        return (InterfaceC361150Dz4) c0e34;
    }

    @Override // X.InterfaceC362450E2u
    public final void init() {
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup;
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view2;
        Object objCreateFailure;
        BackgroundDrawable backgroundDrawable;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        Number number;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        InterfaceC362440E2t interfaceC362440E2t = this.LJ;
        if (interfaceC362440E2t != null) {
            interfaceC362440E2t.LIZLLL(this.LIZ);
        }
        Iterator<C0E32> it = this.LJFF.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(this.LIZ);
        }
        ViewOnClickListenerC362470E2w viewOnClickListenerC362470E2w = this.LJI;
        if (viewOnClickListenerC362470E2w != null) {
            viewOnClickListenerC362470E2w.c = this;
            viewOnClickListenerC362470E2w.d = new C362490E2y(viewOnClickListenerC362470E2w.a, (String) viewOnClickListenerC362470E2w.LIZIZ("", "schema"), viewOnClickListenerC362470E2w.c);
            ViewGroup.LayoutParams layoutParams = null;
            View viewInflate = View.inflate(viewOnClickListenerC362470E2w.a, R.layout.__res_0x7f0d4579, null);
            viewOnClickListenerC362470E2w.e = viewInflate;
            if (viewInflate != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.efx)) != null) {
                Intrinsics.checkNotNull(viewGroup);
                ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
                if (layoutParams2 instanceof CoordinatorLayout.LayoutParams) {
                    CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams2).getBehavior();
                    if (behavior instanceof SheetBaseBehavior) {
                        SheetBaseBehavior<?> sheetBaseBehavior = (SheetBaseBehavior) behavior;
                        Boolean bool = Boolean.TRUE;
                        sheetBaseBehavior.a = ((Boolean) viewOnClickListenerC362470E2w.LIZIZ(bool, "hide_able")).booleanValue();
                        if (((Boolean) viewOnClickListenerC362470E2w.LIZIZ(Boolean.FALSE, "enable_pull_up")).booleanValue()) {
                            sheetBaseBehavior.setPeekHeight((int) ((Number) viewOnClickListenerC362470E2w.LIZIZ(Float.valueOf(0.0f), "collapsed_height")).floatValue());
                            z = false;
                        } else {
                            z = true;
                        }
                        sheetBaseBehavior.c = z;
                        sheetBaseBehavior.d = ((Boolean) viewOnClickListenerC362470E2w.LIZIZ(bool, "disable_drag_down")).booleanValue();
                        sheetBaseBehavior.b = viewOnClickListenerC362470E2w;
                        viewOnClickListenerC362470E2w.g = sheetBaseBehavior;
                        int iFloatValue = (int) ((Number) viewOnClickListenerC362470E2w.LIZIZ(Float.valueOf(-1.0f), "height")).floatValue();
                        int iIntValue = -1;
                        if (iFloatValue == -1) {
                            iFloatValue = (int) (ScreenUtils.getScreenHeight(viewOnClickListenerC362470E2w.a) * 0.73f);
                        }
                        ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
                        layoutParams3.height = iFloatValue;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams3);
                        View view3 = viewOnClickListenerC362470E2w.e;
                        if (view3 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.lv__res_0x7f0a504e);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                            }
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                        }
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            marginLayoutParams.bottomMargin = ((Number) viewOnClickListenerC362470E2w.LIZIZ(0, "bottom_offset")).intValue();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, marginLayoutParams);
                        }
                        C0E34 c0e34 = viewOnClickListenerC362470E2w.d;
                        if (c0e34 != null && (view2 = c0e34.getView()) != null) {
                            viewGroup.addView(view2);
                            Iterable iterable = (Iterable) viewOnClickListenerC362470E2w.LIZIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{20, 20, 0, 0}), "radius");
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
                            for (Object obj : iterable) {
                                if ((obj instanceof Number) && (number = (Number) obj) != null) {
                                    fFloatValue4 = number.floatValue();
                                } else {
                                    fFloatValue4 = 0.0f;
                                }
                                arrayList.add(Float.valueOf(fFloatValue4));
                            }
                            try {
                                ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
                                String str = (String) viewOnClickListenerC362470E2w.LIZIZ("#FFFFFF", "bg_color");
                                eCColorUtils.getClass();
                                objCreateFailure = ECColorUtils.LIZIZ(str);
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.sh.y.biz.po.com3.pop28", "inbotshe1ba", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = null;
                            }
                            Integer num = (Integer) objCreateFailure;
                            if (num != null) {
                                iIntValue = num.intValue();
                            }
                            Drawable background = viewGroup.getBackground();
                            if ((background instanceof BackgroundDrawable) && (backgroundDrawable = (BackgroundDrawable) background) != null) {
                                backgroundDrawable.setBgColor(iIntValue);
                                Float f = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
                                float fFloatValue5 = 20.0f;
                                if (f != null) {
                                    fFloatValue = f.floatValue();
                                } else {
                                    fFloatValue = 20.0f;
                                }
                                backgroundDrawable.setCornerRadiusTL(C357840Dtj.LIZIZ(Float.valueOf(fFloatValue)));
                                Float f2 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 1);
                                if (f2 != null) {
                                    fFloatValue5 = f2.floatValue();
                                }
                                backgroundDrawable.setCornerRadiusTR(C357840Dtj.LIZIZ(Float.valueOf(fFloatValue5)));
                                Float f3 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 2);
                                if (f3 != null) {
                                    fFloatValue2 = f3.floatValue();
                                } else {
                                    fFloatValue2 = 0.0f;
                                }
                                backgroundDrawable.setCornerRadiusBR(C357840Dtj.LIZIZ(Float.valueOf(fFloatValue2)));
                                Float f4 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 3);
                                if (f4 != null) {
                                    fFloatValue3 = f4.floatValue();
                                } else {
                                    fFloatValue3 = 0.0f;
                                }
                                backgroundDrawable.setCornerRadiusBL(C357840Dtj.LIZIZ(Float.valueOf(fFloatValue3)));
                                backgroundDrawable.invalidate();
                            }
                            if (((Boolean) viewOnClickListenerC362470E2w.LIZIZ(Boolean.TRUE, "render_safe_area")).booleanValue()) {
                                viewGroup.setPadding(0, 0, 0, C357840Dtj.LIZIZ(20));
                            } else {
                                viewGroup.setPadding(0, 0, 0, 0);
                            }
                        }
                    } else {
                        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
                    }
                } else {
                    throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
                }
            }
            Boolean bool2 = Boolean.FALSE;
            boolean zBooleanValue = ((Boolean) viewOnClickListenerC362470E2w.LIZIZ(bool2, "has_mask")).booleanValue();
            viewOnClickListenerC362470E2w.i = zBooleanValue;
            if (zBooleanValue && (view = viewOnClickListenerC362470E2w.e) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eiw)) != null) {
                viewOnClickListenerC362470E2w.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                viewOnClickListenerC362470E2w.j = ((Boolean) viewOnClickListenerC362470E2w.LIZIZ(bool2, "allow_close_by_touch_mask")).booleanValue();
                View view4 = viewOnClickListenerC362470E2w.f;
                if (view4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, viewOnClickListenerC362470E2w);
                }
                int iIntValue2 = ((Number) viewOnClickListenerC362470E2w.LIZIZ(0, "mask_color")).intValue();
                View view5 = viewOnClickListenerC362470E2w.f;
                if (view5 != null) {
                    view5.setBackgroundColor(iIntValue2);
                }
                View view6 = viewOnClickListenerC362470E2w.f;
                if (view6 != null) {
                    view6.setAlpha(0.0f);
                }
            }
        }
        Function1<? super InterfaceC362450E2u, Unit> function1 = this.LIZJ;
        if (function1 != null) {
            function1.invoke(this);
        }
        InterfaceC362440E2t interfaceC362440E2t2 = this.LJ;
        if (interfaceC362440E2t2 != null) {
            interfaceC362440E2t2.LJFF(this);
        }
        Iterator<C0E32> it2 = this.LJFF.iterator();
        while (it2.hasNext()) {
            it2.next().LJFF(this);
        }
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C362460E2v.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.shopping.yata.biz.popup.PopupCard");
        if (Intrinsics.areEqual(this.LIZIZ, ((C362460E2v) obj).LIZIZ)) {
            return true;
        }
        return false;
    }

    public C362460E2v(WeakReference contextRef, C361570Dzk c361570Dzk) {
        String id = c361570Dzk.LIZIZ();
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = c361570Dzk;
        this.LIZIZ = id;
        this.LIZJ = null;
        this.LJFF = new ArrayList<>();
        Context context = (Context) contextRef.get();
        this.LJI = context != null ? new ViewOnClickListenerC362470E2w(context, c361570Dzk) : null;
    }
}
