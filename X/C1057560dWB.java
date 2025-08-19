package X;

import X.C1FT6;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS61S0100000_24;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.ui.page.topbutton.fullscreen.FullScreenUIModule$initTopButtons$1;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.feed.api.GlobalApiKt;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS202S0101000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dWB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1057560dWB extends C1038650d1g<C1057510dW6, C1057400dVv> implements InterfaceC1058110dX4 {
    public final C1057070dVO e;
    public CommentColorMode f;
    public ViewGroup g;
    public ViewGroup h;
    public ImageView i;
    public ImageView j;
    public View k;
    public View l;

    public final void LJJIIJZLJL() {
        int i;
        if (this.e.LJFF.LJFF) {
            i = R.drawable.__res_0x7f08302f;
        } else {
            i = R.drawable.__res_0x7f083034;
        }
        GlobalApiKt.ifNotNull(LJJ(), this.i, new ALambdaS202S0101000_24(i, this, 0));
    }

    public final void LJJIIJ() {
        if (this.e.LIZIZ.getShowGrabber()) {
            View view = this.k;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.l;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            View view3 = this.l;
            if (view3 != null) {
                view3.setBackground(this.e.LIZLLL.getResources().getDrawable(R.drawable.__res_0x7f081092, null));
                return;
            }
            return;
        }
        View view4 = this.k;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        View view5 = this.l;
        if (view5 == null) {
            return;
        }
        view5.setVisibility(8);
    }

    @Override // X.InterfaceC1058110dX4
    public final void CR0(int i) {
        ImageView imageView = this.i;
        if (imageView != null) {
            imageView.setVisibility(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        CommentColorMode commentColorModeYk1;
        DmtTabLayout dmtTabLayoutO6;
        Context context;
        ImageView imageView;
        int i;
        CommentColorViewModel commentColorViewModelLIZIZ;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        FragmentActivity fragmentActivity = this.e.LIZJ;
        if (fragmentActivity == null || (commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(fragmentActivity)) == null || (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) == null) {
            commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
        }
        this.f = commentColorModeYk1;
        this.h = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ixe);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.back_btn);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._0v8_res_0x7f0aaef4);
        this.g = viewGroup;
        if (viewGroup != null) {
            if (this.e.LIZIZ.getHideTopBarBtn()) {
                i = 8;
            } else {
                i = 0;
            }
            viewGroup.setVisibility(i);
        }
        ViewGroup viewGroup2 = this.h;
        ViewGroup viewGroup3 = this.g;
        C1048390dHO c1048390dHO = InterfaceC1048380dHN.j2;
        C1058840dYF c1058840dYF = this.e.LIZLLL;
        c1048390dHO.getClass();
        InterfaceC1048380dHN interfaceC1048380dHNLIZ = C1048390dHO.LIZ(c1058840dYF);
        Drawable background = null;
        if (interfaceC1048380dHNLIZ != null) {
            dmtTabLayoutO6 = interfaceC1048380dHNLIZ.o6();
        } else {
            dmtTabLayoutO6 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.e0a);
        FullScreenUIModule$initTopButtons$1 allNotNull = (FullScreenUIModule$initTopButtons$1) new Function4<ViewGroup, ViewGroup, DmtTabLayout, ViewGroup, Unit>() { // from class: com.ss.android.ugc.aweme.comment.ui.page.topbutton.fullscreen.FullScreenUIModule$initTopButtons$1
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(ViewGroup viewGroup4, ViewGroup viewGroup5, DmtTabLayout dmtTabLayout, ViewGroup viewGroup6) {
                ViewGroup bgView = viewGroup4;
                ViewGroup topBarBtns = viewGroup5;
                DmtTabLayout tabLayout = dmtTabLayout;
                ViewGroup headerView = viewGroup6;
                Intrinsics.checkNotNullParameter(bgView, "bgView");
                Intrinsics.checkNotNullParameter(topBarBtns, "topBarBtns");
                Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
                Intrinsics.checkNotNullParameter(headerView, "headerView");
                final C1FT6 c1ft6 = new C1FT6(bgView, topBarBtns, CollectionsKt__CollectionsKt.listOf((Object[]) new ViewGroup[]{headerView, tabLayout}));
                c1ft6.LJ = headerView;
                c1ft6.LIZ.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.1FT5
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                        Object next;
                        C1FT6 c1ft62 = c1ft6;
                        Iterator<T> it = c1ft62.LIZJ.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                View view2 = (View) next;
                                if (view2.getVisibility() == 0 && view2.getHeight() > 0) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        View view3 = (View) next;
                        if (Intrinsics.areEqual(c1ft62.LIZLLL, view3)) {
                            View view4 = c1ft62.LJ;
                            if (view4 != null && Intrinsics.areEqual(view3, view4) && c1ft62.LJFF != view4.getHeight()) {
                                C1214150hak.LJIIIIZZ(c1ft62.LIZIZ, (view4.getHeight() / 2) - (c1ft62.LIZIZ.getHeight() / 2));
                                c1ft62.LJFF = view4.getHeight();
                                c1ft62.LIZ.requestLayout();
                                return;
                            }
                            return;
                        }
                        for (View view5 : c1ft62.LIZJ) {
                            if (Intrinsics.areEqual(view3, view5)) {
                                C1214150hak.LJII(view5, c1ft62.LIZIZ.getWidth());
                                C1214150hak.LJIIIIZZ(c1ft62.LIZIZ, (view5.getHeight() / 2) - (c1ft62.LIZIZ.getHeight() / 2));
                            } else {
                                C1214150hak.LJII(view5, 0);
                            }
                        }
                        if (view3 == null) {
                            C1214150hak.LJIIIIZZ(c1ft62.LIZIZ, UnitUtils.dp2px(2));
                        }
                        c1ft62.LIZLLL = view3;
                        c1ft62.LIZ.requestLayout();
                    }
                });
                return Unit.INSTANCE;
            }
        };
        Intrinsics.checkNotNullParameter(allNotNull, "allNotNull");
        if (viewGroup2 != null && viewGroup3 != null && dmtTabLayoutO6 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            allNotNull.invoke(viewGroup2, viewGroup3, dmtTabLayoutO6, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.jnn);
        this.i = imageView2;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS43S0100000_6(this, 422));
        }
        C1065250dia.LIZJ(this.i);
        ImageView imageView3 = this.i;
        if (imageView3 != null) {
            imageView3.setContentDescription(C1044620dBJ.LJJJJZ(R.string.__res_0x7f110962));
        }
        ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.os6);
        this.j = imageView4;
        C1065250dia.LIZJ(imageView4);
        ImageView imageView5 = this.j;
        if (imageView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView5, new ACListenerS61S0100000_24(this, 67));
        }
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.gih);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.j70);
        LJJIIJ();
        CommentColorMode mode = this.f;
        ViewGroup viewGroup4 = this.h;
        LJJIIJZLJL();
        Intrinsics.checkNotNullParameter(mode, "mode");
        C1058840dYF c1058840dYF2 = this.e.LIZLLL;
        if (c1058840dYF2 != null && (context = c1058840dYF2.getContext()) != null && (imageView = this.j) != null) {
            imageView.setImageDrawable(CommentColorUtil.tintDrawable(context, R.drawable.__res_0x7f0829f6, R.color.TextPrimary, mode));
        }
        if (this.e.LIZ()) {
            if (viewGroup4 != null) {
                background = viewGroup4.getBackground();
            }
            if (background instanceof GradientDrawable) {
                ((GradientDrawable) background).setCornerRadius(0.0f);
            }
        }
        C1056400dUJ.LIZLLL(InterfaceC1058110dX4.class, this, this.e.LIZLLL);
        VM vm = this.a;
        InterfaceC1056560dUZ interfaceC1056560dUZ = new InterfaceC1056560dUZ() { // from class: X.0dWA
            @Override // X.InterfaceC1056560dUZ
            public void onEventReceive(C08TW event) {
                ImageView imageView6;
                Intrinsics.checkNotNullParameter(event, "event");
                int i2 = 8;
                if (event instanceof C1047950dGg) {
                    ViewGroup viewGroup5 = this.LIZ.g;
                    if (viewGroup5 != null) {
                        if (!((C1047950dGg) event).LIZ.getHideTopBarBtn()) {
                            i2 = 0;
                        }
                        viewGroup5.setVisibility(i2);
                    }
                    this.LIZ.LJJIIJ();
                    return;
                }
                if (event instanceof C1056960dVD) {
                    C1057560dWB c1057560dWB = this.LIZ;
                    Boolean boolValueOf = Boolean.valueOf(((C1056960dVD) event).LIZ);
                    c1057560dWB.LJJIIJZLJL();
                    if (!Intrinsics.areEqual(boolValueOf, Boolean.FALSE) || (imageView6 = c1057560dWB.j) == null) {
                        return;
                    }
                    imageView6.setVisibility(8);
                    return;
                }
                if (!(event instanceof C1057160dVX) || !((C1057160dVX) event).LIZ) {
                    return;
                }
                ImageView imageView7 = this.LIZ.j;
                if (imageView7 != null) {
                    imageView7.setVisibility(8);
                }
                this.LIZ.LJJIIJZLJL();
            }
        };
        vm.getClass();
        vm.e = interfaceC1056560dUZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1057560dWB(C1057400dVv vm, C1057070dVO cmtContext) {
        super(vm);
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        this.e = cmtContext;
        this.f = CommentColorMode.MODE_LIGHT;
    }

    @Override // X.InterfaceC1058110dX4
    public final void F31(CharSequence announce, CharSequence description) {
        Intrinsics.checkNotNullParameter(announce, "announce");
        Intrinsics.checkNotNullParameter(description, "description");
        C1038260d13.LIZ(this.i, announce);
        ImageView imageView = this.i;
        if (imageView != null) {
            imageView.setContentDescription(description);
        }
    }
}
