package X;

import X.C0XNL;
import X.C1167760gNv;
import Y.ATListenerS632S0100000_26;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.model.AISearchBarStateViewModel;
import com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment;
import com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInputBarAiConfig;
import com.ss.android.ugc.aweme.search.abtest.settings.AISearchBarGradientEnableSettings;
import com.ss.android.ugc.aweme.search.abtest.settings.AISearchBarHeightFixSettings;
import com.ss.android.ugc.aweme.search.mob.DeepThinkClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.DeepThinkShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.ui.SearchEditText;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0gNv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167760gNv extends AbstractC1167660gNl {
    public static final /* synthetic */ int LJJIJL = 0;
    public final String LJIILIIL;
    public final int LJIILJJIL;
    public LinearLayout LJIILL;
    public ImageView LJIILLIIL;
    public TextView LJIIZILJ;
    public FrameLayout LJIJ;
    public FrameLayout LJIJI;
    public ImageView LJIJJ;
    public ImageView LJIJJLI;
    public ConstraintLayout LJIL;
    public TextView LJJ;
    public View LJJI;
    public ConstraintLayout LJJIFFI;
    public ConstraintLayout LJJII;
    public FrameLayout LJJIII;
    public boolean LJJIIJ;
    public int LJJIIJZLJL;
    public String LJJIIZ;
    public final Lazy LJJIIZI;
    public final Lazy LJJIJ;
    public boolean LJJIJIIJI;
    public WeakReference<DuxPopover> LJJIJIIJIL;
    public ViewOnLayoutChangeListenerC1167780gNx LJJIJIL;

    @Override // X.AbstractC1167660gNl, X.InterfaceC1167670gNm
    public final void unBind() {
        ViewOnLayoutChangeListenerC1167780gNx viewOnLayoutChangeListenerC1167780gNx = this.LJJIJIL;
        if (viewOnLayoutChangeListenerC1167780gNx != null) {
            ConstraintLayout constraintLayout = this.LJJII;
            if (constraintLayout != null) {
                constraintLayout.removeOnLayoutChangeListener(viewOnLayoutChangeListenerC1167780gNx);
            }
            this.LJJIJIL = null;
        }
    }

    public final void LJIILIIL() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = this.LJI;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams != null) {
                    marginLayoutParams.topMargin = UnitExtKt.LIZIZ(17);
                }
            } else {
                marginLayoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }

    public final void LJII() {
        SearchEditText searchEditText;
        CharSequence hint;
        SearchEditText searchEditText2;
        if (((Boolean) AISearchBarHeightFixSettings.LIZ.getValue()).booleanValue() && (searchEditText = this.LJII) != null && (hint = searchEditText.getHint()) != null && hint.length() == 0 && StringExtKt.isNotNullOrEmpty(this.LJJIIZ) && (searchEditText2 = this.LJII) != null) {
            searchEditText2.setHint(this.LJJIIZ);
        }
    }

    public final void LJI() {
        ConstraintLayout constraintLayout = this.LJJII;
        if (constraintLayout != null) {
            constraintLayout.setPadding(UnitExtKt.LIZIZ(19), UnitExtKt.LIZIZ(12), UnitExtKt.LIZIZ(19), UnitExtKt.LIZIZ(23));
        }
        SearchEditText searchEditText = this.LJII;
        if (searchEditText != null) {
            searchEditText.setPadding(UnitExtKt.LIZIZ(0), UnitExtKt.LIZIZ(0), UnitExtKt.LIZIZ(0), UnitExtKt.LIZIZ(0));
        }
        ConstraintLayout constraintLayout2 = this.LJJII;
        if (constraintLayout2 != null) {
            ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = -2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams);
            constraintLayout2.setBackground(C1167830gO2.LIZ(0, this.LJIIL));
        }
        ConstraintLayout constraintLayout3 = this.LJIL;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(0);
        }
        FrameLayout frameLayout = this.LJIJ;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        TextView textView = this.LJJ;
        if (textView != null) {
            textView.setVisibility(0);
        }
        View view = this.LJJI;
        if (view != null) {
            view.setVisibility(0);
        }
        LJIILIIL();
    }

    public final void LJIIIIZZ() {
        ConstraintLayout constraintLayout = this.LJJII;
        if (constraintLayout != null) {
            constraintLayout.setPadding(UnitExtKt.LIZIZ(19), UnitExtKt.LIZIZ(12), UnitExtKt.LIZIZ(19), UnitExtKt.LIZIZ(20));
        }
        SearchEditText searchEditText = this.LJII;
        if (searchEditText != null) {
            searchEditText.setPadding(UnitExtKt.LIZIZ(6), UnitExtKt.LIZIZ(0), UnitExtKt.LIZIZ(0), UnitExtKt.LIZIZ(0));
        }
        int iLIZIZ = UnitExtKt.LIZIZ(61);
        ConstraintLayout constraintLayout2 = this.LJJII;
        if (constraintLayout2 != null) {
            ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = iLIZIZ;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams);
            constraintLayout2.setBackground(C1167830gO2.LIZ(0, this.LJIIL));
        }
        ConstraintLayout constraintLayout3 = this.LJIL;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(8);
        }
        TextView textView = this.LJJ;
        if (textView != null) {
            textView.setVisibility(0);
        }
        View view = this.LJJI;
        if (view != null) {
            view.setVisibility(0);
        }
        LJIILIIL();
    }

    public final void LJIIL() {
        if (LIZIZ().Dl1() && !this.LJJIJIIJI) {
            LIZIZ().bl1().setValue(Boolean.FALSE);
            return;
        }
        if (!LIZIZ().Dl1() || !this.LJJIJIIJI) {
            return;
        }
        NextLiveData<Boolean> nextLiveDataBl1 = LIZIZ().bl1();
        Boolean value = LIZIZ().al1().getValue();
        boolean z = false;
        if (value != null && value.booleanValue()) {
            z = true;
        }
        nextLiveDataBl1.setValue(Boolean.valueOf(z));
    }

    public final void LJ(int i) {
        SearchEditText searchEditText = this.LJII;
        if (searchEditText != null) {
            if (i != 1) {
                if (i == 2) {
                    searchEditText.setHorizontallyScrolling(false);
                }
            } else {
                searchEditText.setHorizontallyScrolling(true);
            }
            searchEditText.setImeOptions(3);
            searchEditText.setMaxLines(i);
        }
    }

    public final void LJFF(String param) {
        String enterSearchFrom;
        String groupId;
        DeepThinkShowMobEvent deepThinkShowMobEvent = new DeepThinkShowMobEvent(0);
        Intrinsics.checkNotNullParameter(param, "param");
        deepThinkShowMobEvent.LJJI("button_position", param);
        SearchEnterParam searchEnterParam = LIZ().a;
        String str = "";
        if (searchEnterParam == null || (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) == null) {
            enterSearchFrom = "";
        }
        deepThinkShowMobEvent.LJJIJIIJI(enterSearchFrom);
        SearchEnterParam searchEnterParam2 = LIZ().a;
        if (searchEnterParam2 != null && (groupId = searchEnterParam2.getGroupId()) != null) {
            str = groupId;
        }
        deepThinkShowMobEvent.LJJIJIL(str);
        deepThinkShowMobEvent.LJJIIJ("a1128.b9768.c085726.d0");
        deepThinkShowMobEvent.post();
    }

    public final void LJIILL(boolean z) {
        final SearchEditText searchEditText;
        if (((Boolean) AISearchBarGradientEnableSettings.LIZ.getValue()).booleanValue() && (searchEditText = this.LJII) != null) {
            final TextPaint paint = searchEditText.getPaint();
            if (z) {
                TimonTransmit.android_view_View_post(searchEditText, new Runnable() { // from class: X.0WpK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int[] iArr = {searchEditText.getTextColors().getDefaultColor(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"), searchEditText.getTextColors().getDefaultColor()};
                        SearchEditText searchEditText2 = searchEditText;
                        TextPaint textPaint = paint;
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, searchEditText2.getWidth() - UnitExtKt.LIZ(5.5f), 0.0f, iArr, new float[]{0.85f, 1.0f, 0.0f}, Shader.TileMode.CLAMP);
                        if (textPaint != null) {
                            textPaint.setShader(linearGradient);
                        }
                        searchEditText2.requestLayout();
                        searchEditText2.invalidate();
                    }
                });
            } else {
                C1167810gO0.LIZ(searchEditText);
            }
        }
    }

    public final void LJIILLIIL(boolean z) {
        ImageView imageView = this.LJIJJ;
        if (imageView != null) {
            if (z) {
                C1167770gNw.LIZIZ(true, imageView);
                LIZIZ().dl1().setValue(Boolean.TRUE);
            } else {
                imageView.setImageResource(R.drawable.__res_0x7f08290e);
                LIZIZ().dl1().setValue(Boolean.FALSE);
            }
        }
    }

    @Override // X.AbstractC1167660gNl
    public final void LIZJ(int i) {
        String str;
        DuxPopover duxPopover;
        ((AISearchBarStateViewModel) this.LJJIIZI.getValue()).Yk1().setValue(Integer.valueOf(i));
        ((AISearchBarStateViewModel) this.LJJIIZI.getValue()).Zk1().setValue(-1);
        if (this.LJIIJJI == i) {
            return;
        }
        this.LJIIJJI = i;
        WeakReference<DuxPopover> weakReference = this.LJJIJIIJIL;
        if (weakReference != null && (duxPopover = weakReference.get()) != null) {
            duxPopover.LJFF();
        }
        C1167800gNz c1167800gNzLIZ = C1219190his.LIZ(this.LIZ);
        if (i != 0) {
            boolean zBooleanValue = false;
            if (i != 1) {
                if (i != 2 && i != 3) {
                    return;
                }
                c1167800gNzLIZ.Zk1(false);
                LJIIJJI(2);
                LJIIL();
                Boolean value = LIZIZ().bl1().getValue();
                if (value != null) {
                    zBooleanValue = value.booleanValue();
                }
                LJIILLIIL(zBooleanValue);
                if (SearchInputBarAiConfig.LIZ().getMaxLine() <= 1) {
                    return;
                }
                if (LIZIZ().Dl1()) {
                    str = "result_page_sug";
                } else {
                    str = "middle_page_sug";
                }
                LJFF(str);
                return;
            }
            c1167800gNzLIZ.Zk1(false);
            LJIIJJI(0);
            LJIIL();
            Boolean value2 = LIZIZ().bl1().getValue();
            if (value2 != null) {
                zBooleanValue = value2.booleanValue();
            }
            LJIILLIIL(zBooleanValue);
            LJFF("middle_page");
            return;
        }
        LJIIJJI(3);
    }

    public final void LJIIJJI(int i) {
        SearchEditText searchEditText;
        CharSequence hint;
        if (this.LJJIIJZLJL == i) {
            return;
        }
        this.LJJIIJZLJL = i;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        FrameLayout frameLayout = this.LJIJ;
                        if (frameLayout != null) {
                            frameLayout.setVisibility(8);
                        }
                        ImageButton imageButton = this.LJIIIIZZ;
                        if (imageButton != null) {
                            imageButton.setVisibility(0);
                        }
                        FrameLayout frameLayout2 = this.LJJIII;
                        if (frameLayout2 != null) {
                            frameLayout2.setVisibility(0);
                        }
                        LJII();
                        LJIIIIZZ();
                        LJ(1);
                        LIZLLL(this.LJIILJJIL);
                        LJIILL(true);
                        return;
                    }
                    return;
                }
                Lazy lazy = AISearchBarHeightFixSettings.LIZ;
                if (((Boolean) lazy.getValue()).booleanValue()) {
                    SearchEditText searchEditText2 = this.LJII;
                    if (searchEditText2 != null) {
                        hint = searchEditText2.getHint();
                    } else {
                        hint = null;
                    }
                    this.LJJIIZ = String.valueOf(hint);
                }
                LJIILL(false);
                int maxLine = SearchInputBarAiConfig.LIZ().getMaxLine();
                if (maxLine != 1) {
                    if (maxLine == 2) {
                        if (((Boolean) lazy.getValue()).booleanValue() && (searchEditText = this.LJII) != null) {
                            searchEditText.setHint("");
                        }
                        ImageButton imageButton2 = this.LJIIIIZZ;
                        if (imageButton2 != null) {
                            imageButton2.setVisibility(0);
                        }
                        FrameLayout frameLayout3 = this.LJJIII;
                        if (frameLayout3 != null) {
                            frameLayout3.setVisibility(0);
                        }
                        LJI();
                        LJ(2);
                    }
                } else {
                    FrameLayout frameLayout4 = this.LJIJ;
                    if (frameLayout4 != null) {
                        frameLayout4.setVisibility(0);
                    }
                    ImageButton imageButton3 = this.LJIIIIZZ;
                    if (imageButton3 != null) {
                        imageButton3.setVisibility(0);
                    }
                    FrameLayout frameLayout5 = this.LJJIII;
                    if (frameLayout5 != null) {
                        frameLayout5.setVisibility(0);
                    }
                    LJIIIIZZ();
                    LJ(1);
                }
                LIZLLL(0);
                return;
            }
            LJII();
            LJIILL(false);
            FrameLayout frameLayout6 = this.LJIJ;
            if (frameLayout6 != null) {
                frameLayout6.setVisibility(0);
            }
            LJ(1);
            ImageButton imageButton4 = this.LJIIIIZZ;
            if (imageButton4 != null) {
                imageButton4.setVisibility(8);
            }
            FrameLayout frameLayout7 = this.LJJIII;
            if (frameLayout7 != null) {
                frameLayout7.setVisibility(8);
            }
            LJIIIIZZ();
            LIZLLL(0);
            return;
        }
        LJII();
        LJIILL(false);
        ImageButton imageButton5 = this.LJIIIIZZ;
        if (imageButton5 != null) {
            imageButton5.setVisibility(8);
        }
        FrameLayout frameLayout8 = this.LJJIII;
        if (frameLayout8 != null) {
            frameLayout8.setVisibility(8);
        }
        LJI();
        LJ(1);
        LIZLLL(0);
    }

    public final void LIZLLL(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ConstraintLayout.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ConstraintLayout.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        ConstraintSet constraintSet = new ConstraintSet();
        ConstraintLayout constraintLayout = this.LJJIFFI;
        if (constraintLayout != null) {
            constraintSet.clone(constraintLayout);
            ViewGroup.MarginLayoutParams marginLayoutParams5 = null;
            if (i == 0) {
                int iLIZIZ = UnitExtKt.LIZIZ(28);
                FrameLayout frameLayout = this.LJIJ;
                if (frameLayout != null) {
                    ViewGroup.LayoutParams layoutParams3 = frameLayout.getLayoutParams();
                    if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams3;
                        if (marginLayoutParams4 != null) {
                            marginLayoutParams4.setMarginStart(iLIZIZ);
                        }
                    } else {
                        marginLayoutParams4 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams4);
                }
                View view = this.LJI;
                if (view != null) {
                    view.setPadding(UnitExtKt.LIZIZ(24), UnitExtKt.LIZIZ(0), UnitExtKt.LIZIZ(0), UnitExtKt.LIZIZ(0));
                }
                SearchEditText searchEditText = this.LJII;
                if (searchEditText != null) {
                    ViewGroup.LayoutParams layoutParams4 = searchEditText.getLayoutParams();
                    if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4;
                        if (marginLayoutParams3 != null) {
                            marginLayoutParams3.setMarginStart(UnitExtKt.LIZIZ(0));
                        }
                    } else {
                        marginLayoutParams3 = null;
                    }
                    ViewGroup.LayoutParams layoutParams5 = searchEditText.getLayoutParams();
                    if ((layoutParams5 instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams5) != null) {
                        layoutParams2.goneStartMargin = UnitExtKt.LIZIZ(30);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchEditText, marginLayoutParams3);
                }
                ConstraintLayout constraintLayout2 = this.LJJII;
                if (constraintLayout2 != null) {
                    ViewGroup.LayoutParams layoutParams6 = constraintLayout2.getLayoutParams();
                    if ((layoutParams6 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams6) != null) {
                        marginLayoutParams5.setMarginStart(UnitExtKt.LIZIZ(2));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, marginLayoutParams5);
                    return;
                }
                return;
            }
            if (i != this.LJIILJJIL) {
                return;
            }
            int iLIZIZ2 = UnitExtKt.LIZIZ(0);
            FrameLayout frameLayout2 = this.LJIJ;
            if (frameLayout2 != null) {
                ViewGroup.LayoutParams layoutParams7 = frameLayout2.getLayoutParams();
                if (layoutParams7 instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams7;
                    if (marginLayoutParams2 != null) {
                        marginLayoutParams2.setMarginStart(iLIZIZ2);
                    }
                } else {
                    marginLayoutParams2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, marginLayoutParams2);
            }
            View view2 = this.LJI;
            if (view2 != null) {
                view2.setPadding(UnitExtKt.LIZIZ(16), UnitExtKt.LIZIZ(0), UnitExtKt.LIZIZ(0), UnitExtKt.LIZIZ(0));
            }
            SearchEditText searchEditText2 = this.LJII;
            if (searchEditText2 != null) {
                ViewGroup.LayoutParams layoutParams8 = searchEditText2.getLayoutParams();
                if (layoutParams8 instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams8;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.setMarginStart(UnitExtKt.LIZIZ(0));
                    }
                } else {
                    marginLayoutParams = null;
                }
                ViewGroup.LayoutParams layoutParams9 = searchEditText2.getLayoutParams();
                if ((layoutParams9 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams9) != null) {
                    layoutParams.goneStartMargin = 0;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchEditText2, marginLayoutParams);
            }
            ImageButton imageButton = this.LJIIIIZZ;
            if (imageButton != null) {
                imageButton.setVisibility(0);
            }
            FrameLayout frameLayout3 = this.LJJIII;
            if (frameLayout3 != null) {
                frameLayout3.setVisibility(0);
            }
            ConstraintLayout constraintLayout3 = this.LJJII;
            if (constraintLayout3 == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams10 = constraintLayout3.getLayoutParams();
            if ((layoutParams10 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams10) != null) {
                marginLayoutParams5.setMarginStart(UnitExtKt.LIZIZ(41));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout3, marginLayoutParams5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x010d  */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0WTm] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0WTq] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(boolean r7) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1167760gNv.LJIILJJIL(boolean):void");
    }

    public final void LJIIJ(View fragmentRoot) {
        Drawable drawableLIZIZ;
        Drawable drawableLIZIZ2;
        TextView textView;
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(fragmentRoot, R.id.sv9);
        ViewGroup.LayoutParams layoutParams = viewStub.getLayoutParams();
        layoutParams.height = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub, layoutParams);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d30eb);
        if (SearchInputBarAiConfig.LIZ().getOptInflate()) {
            viewStub.setLayoutInflater(new C1167820gO1(fragmentRoot.getContext()));
        }
        this.LJFF = viewStub.inflate();
        Intrinsics.checkNotNullParameter(fragmentRoot, "fragmentRoot");
        View view = this.LJFF;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (view != null) {
            this.LJIILL = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pgh);
            this.LJIILLIIL = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mun);
            this.LJIIZILJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._134_res_0x7f0ab67b);
            LJIILJJIL(false);
            String aiIconStr = SearchInputBarAiConfig.LIZ().getAiIconStr();
            if (aiIconStr == null) {
                aiIconStr = "问问AI";
            }
            if (StringExtKt.isNotNullOrEmpty(aiIconStr) && (textView = this.LJIIZILJ) != null) {
                textView.setText(aiIconStr);
            }
            LinearLayout linearLayout = this.LJIILL;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.search.searchbar.AISearchBarComponent$initSearchBarView$1$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, AISearchBarComponent$initSearchBarView$1$1.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(AISearchBarComponent$initSearchBarView$1$1 aISearchBarComponent$initSearchBarView$1$1, View view2) {
                        String simpleName;
                        ConstraintLayout constraintLayout;
                        final C1167760gNv c1167760gNv;
                        LinearLayout linearLayout2;
                        LinearLayout linearLayout3 = aISearchBarComponent$initSearchBarView$1$1.a.LJIILL;
                        if (linearLayout3 != null && linearLayout3.getVisibility() == 0 && (constraintLayout = aISearchBarComponent$initSearchBarView$1$1.a.LJIL) != null && constraintLayout.getVisibility() == 0 && (linearLayout2 = (c1167760gNv = aISearchBarComponent$initSearchBarView$1$1.a).LJIILL) != null) {
                            TimonTransmit.android_view_View_post(linearLayout2, new Runnable() { // from class: X.0gNj
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    String str;
                                    String enterSearchFrom;
                                    String groupId;
                                    C1167760gNv c1167760gNv2 = c1167760gNv;
                                    int i = c1167760gNv2.LJIIJJI;
                                    if (i != 0) {
                                        String str2 = "";
                                        if (i != 1) {
                                            if (i != 2 && i != 3) {
                                                str = "";
                                            } else if (c1167760gNv2.LIZIZ().Dl1()) {
                                                str = "result_page_sug";
                                            } else {
                                                str = "middle_page_sug";
                                            }
                                        } else {
                                            str = "middle_page";
                                        }
                                        DeepThinkClickMobEvent deepThinkClickMobEvent = new DeepThinkClickMobEvent();
                                        deepThinkClickMobEvent.LJJI("button_position", str);
                                        SearchEnterParam searchEnterParam = c1167760gNv2.LIZ().a;
                                        if (searchEnterParam == null || (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) == null) {
                                            enterSearchFrom = "";
                                        }
                                        deepThinkClickMobEvent.LJJIJIIJI(enterSearchFrom);
                                        SearchEnterParam searchEnterParam2 = c1167760gNv2.LIZ().a;
                                        if (searchEnterParam2 != null && (groupId = searchEnterParam2.getGroupId()) != null) {
                                            str2 = groupId;
                                        }
                                        deepThinkClickMobEvent.LJJIJIL(str2);
                                        deepThinkClickMobEvent.LJJIIJ("a1128.b9768.c085726.d0");
                                        deepThinkClickMobEvent.post();
                                    }
                                }
                            });
                        }
                        ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20(aISearchBarComponent$initSearchBarView$1$1.a, 672);
                        C1167760gNv c1167760gNv2 = aISearchBarComponent$initSearchBarView$1$1.a;
                        if (c1167760gNv2.LJJIIJ) {
                            aLambdaS851S0100000_20.invoke();
                        } else {
                            c1167760gNv2.LJIIIZ(aLambdaS851S0100000_20, new ALambdaS851S0100000_20(c1167760gNv2, 671));
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(aISearchBarComponent$initSearchBarView$1$1.toString());
                                sb.append(',');
                                if (view2 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.sea1.AISearchBarComponent$initSearchBarView$1$1", "com_ss_android_ugc_aweme_search_searchbar_AISearchBarComponent$initSearchBarView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nt__res_0x7f0a5ca9);
            if (imageView != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageView, new ATListenerS632S0100000_26(this, 10));
            } else {
                imageView = null;
            }
            this.LJIJJLI = imageView;
            this.LJIJI = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xgl);
            FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xgk);
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.search.searchbar.AISearchBarComponent$initSearchBarView$1$3$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, AISearchBarComponent$initSearchBarView$1$3$1.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:20:0x0090  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public static void LIZ(com.ss.android.ugc.aweme.search.searchbar.AISearchBarComponent$initSearchBarView$1$3$1 r6, android.view.View r7) {
                        /*
                            X.0gNv r2 = r6.a
                            int r0 = r2.LJIIJJI
                            r4 = 0
                            if (r0 == 0) goto L98
                            kotlin.jvm.internal.ALambdaS551S0200000_26 r1 = new kotlin.jvm.internal.ALambdaS551S0200000_26
                            r0 = 62
                            r1.<init>(r2, r7, r0)
                            r0 = 788(0x314, float:1.104E-42)
                            kotlin.jvm.internal.AFLambdaS324S0000000_26 r0 = kotlin.jvm.internal.AFLambdaS324S0000000_26.get$arr$(r0)
                            kotlin.jvm.internal.AFLambdaS324S0000000_26 r0 = (kotlin.jvm.internal.AFLambdaS324S0000000_26) r0
                            r2.LJIIIZ(r1, r0)
                            X.0gNv r2 = r6.a
                            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = r2.LIZIZ()
                            boolean r0 = r0.Fl1()
                            if (r0 == 0) goto L95
                            java.lang.String r3 = "general_search"
                        L27:
                            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = r2.LIZIZ()
                            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.al1()
                            java.lang.Object r1 = r0.getValue()
                            java.lang.Boolean r0 = java.lang.Boolean.TRUE
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                            if (r0 == 0) goto L92
                            java.lang.String r5 = "deep_thinking"
                        L3d:
                            X.0gfN r0 = X.C1178580gfN.LIZ
                            com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider r1 = r0.LIZ()
                            if (r1 == 0) goto L90
                            kotlin.Lazy r0 = r2.LJJIJ
                            java.lang.Object r0 = r0.getValue()
                            com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel r0 = (com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel) r0
                            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.Zk1()
                            java.lang.Object r0 = r0.getValue()
                            com.ss.android.ugc.aweme.helper.ambient.TabInfo r0 = (com.ss.android.ugc.aweme.helper.ambient.TabInfo) r0
                            if (r0 == 0) goto L8e
                            int r0 = r0.LIZ
                        L5b:
                            com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam r0 = r1.LJII(r0)
                            if (r0 == 0) goto L90
                            java.lang.String r1 = r0.LIZ
                        L63:
                            com.ss.android.ugc.aweme.search.mob.SwitchModeBtnClickMobEvent r2 = new com.ss.android.ugc.aweme.search.mob.SwitchModeBtnClickMobEvent
                            r2.<init>()
                            java.lang.String r0 = "btn_type"
                            r2.LJJI(r0, r5)
                            r2.LJJLL(r1)
                            X.1IUN r0 = X.C1IUN.LIZJ
                            java.lang.String r1 = r0.getSearchSessionId()
                            java.lang.String r0 = "searchSessionId"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                            java.lang.String r0 = "search_session_id"
                            r2.LJJI(r0, r1)
                            java.lang.String r0 = "enter_page_type"
                            r2.LJJI(r0, r3)
                            java.lang.String r0 = "a1128.b9768.c085726.d0"
                            r2.LJJIIJ(r0)
                            r2.post()
                            goto L98
                        L8e:
                            r0 = 0
                            goto L5b
                        L90:
                            r1 = r4
                            goto L63
                        L92:
                            java.lang.String r5 = "normal"
                            goto L3d
                        L95:
                            java.lang.String r3 = "middle_page"
                            goto L27
                        L98:
                            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Le4
                            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Le4
                            if (r0 == 0) goto Lf0
                            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Le4
                            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Le4
                            if (r0 == 0) goto Lf0
                            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Le4
                            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Le4
                            r2.<init>()     // Catch: java.lang.Exception -> Le4
                            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Le4
                            r2.append(r0)     // Catch: java.lang.Exception -> Le4
                            java.lang.String r0 = ",2,"
                            r2.append(r0)     // Catch: java.lang.Exception -> Le4
                            java.lang.String r0 = r6.toString()     // Catch: java.lang.Exception -> Le4
                            r2.append(r0)     // Catch: java.lang.Exception -> Le4
                            r1 = 44
                            r2.append(r1)     // Catch: java.lang.Exception -> Le4
                            if (r7 == 0) goto Ld1
                            java.lang.Class r0 = r7.getClass()     // Catch: java.lang.Exception -> Le4
                            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Le4
                        Ld1:
                            r2.append(r4)     // Catch: java.lang.Exception -> Le4
                            r2.append(r1)     // Catch: java.lang.Exception -> Le4
                            r2.append(r3)     // Catch: java.lang.Exception -> Le4
                            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Le4
                            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Le4
                            r0.LIZ(r1)     // Catch: java.lang.Exception -> Le4
                            return
                        Le4:
                            r4 = move-exception
                            java.lang.String r3 = "c.s.a.u.aw.sea.sea1.AISearchBarComponent$initSearchBarView$1$3$1"
                            java.lang.String r2 = "com_ss_android_ugc_aweme_search_searchbar_AISearchBarComponent$initSearchBarView$1$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
                            java.lang.String r1 = "java/lang/Exception"
                            java.lang.String r0 = "1"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                        Lf0:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.searchbar.AISearchBarComponent$initSearchBarView$1$3$1.LIZ(com.ss.android.ugc.aweme.search.searchbar.AISearchBarComponent$initSearchBarView$1$3$1, android.view.View):void");
                    }
                });
            } else {
                frameLayout = null;
            }
            this.LJIJ = frameLayout;
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bju);
            if (imageView2 != null) {
                imageView2.setImageDrawable(C1166390gLi.LIZIZ(R.drawable.__res_0x7f0829f6, 0, this.LIZ));
            } else {
                imageView2 = null;
            }
            this.LJI = imageView2;
            this.LJIJJ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nhq);
            this.LJIL = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dr__res_0x7f0a1cb1);
            this.LJJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._288_res_0x7f0abd98);
            ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dr_);
            this.LJJII = constraintLayout;
            ViewOnLayoutChangeListenerC1167780gNx viewOnLayoutChangeListenerC1167780gNx = this.LJJIJIL;
            if (viewOnLayoutChangeListenerC1167780gNx != null && constraintLayout != null) {
                constraintLayout.addOnLayoutChangeListener(viewOnLayoutChangeListenerC1167780gNx);
            }
            this.LJIIIZ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bp0);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cnn);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && this.LJIIL && (drawableLIZIZ2 = C1166390gLi.LIZIZ(R.drawable.__res_0x7f082a7f, 0, this.LIZ)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(drawableLIZIZ2);
            }
            ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nt__res_0x7f0a5ca9);
            if (imageView3 != null && this.LJIIL && (drawableLIZIZ = C1166390gLi.LIZIZ(R.drawable.__res_0x7f083001, 0, this.LIZ)) != null) {
                imageView3.setImageDrawable(drawableLIZIZ);
            }
            this.LJJIFFI = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wbb);
            this.LJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._360_res_0x7f0ac38e);
            SearchEditText searchEditText = (SearchEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.et_search_kw);
            if (searchEditText != null) {
                searchEditText.setBackgroundColor(0);
            } else {
                searchEditText = null;
            }
            this.LJII = searchEditText;
            ImageButton imageButton = (ImageButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.btn_clear);
            if (imageButton != null) {
                imageButton.setBackground(C1166390gLi.LIZJ(this.LIZ, R.drawable.__res_0x7f083025, R.color.__res_0x7f0600f3, 0));
            } else {
                imageButton = null;
            }
            this.LJIIIIZZ = imageButton;
            this.LJJIII = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ivx);
        }
        LJ(SearchInputBarAiConfig.LIZ().getMaxLine());
        TextView textView2 = this.LJJ;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        View view2 = this.LJJI;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && (iLargeFontModeServiceLIZ.isElderModeEnable() || iLargeFontModeServiceLIZ.isLargeFontMode())) {
            int iLIZIZ = UnitExtKt.LIZIZ(2);
            SearchEditText searchEditText2 = this.LJII;
            if (searchEditText2 != null) {
                ViewGroup.LayoutParams layoutParams2 = searchEditText2.getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams.topMargin = iLIZIZ;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchEditText2, marginLayoutParams);
            }
        } else {
            int iLIZIZ2 = UnitExtKt.LIZIZ(4);
            SearchEditText searchEditText3 = this.LJII;
            if (searchEditText3 != null) {
                ViewGroup.LayoutParams layoutParams3 = searchEditText3.getLayoutParams();
                if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    marginLayoutParams.topMargin = iLIZIZ2;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchEditText3, marginLayoutParams);
            }
        }
        SearchEnterParam searchEnterParam = LIZ().a;
        if (searchEnterParam != null && searchEnterParam.isPassiveSearch()) {
            LJIIJJI(3);
        } else {
            LJIIJJI(0);
        }
        C0YIN.LIZJ(this.LJI, UnitExtKt.getDp2px(50.0f), UnitExtKt.getDp2px(38.0f), false);
        C0YIN.LIZJ(this.LJIILL, UnitExtKt.getDp2px(126.0f), UnitExtKt.getDp2px(48.0f), false);
        C0YIN.LIZJ(this.LJIIIZ, UnitExtKt.getDp2px(38.0f), UnitExtKt.getDp2px(38.0f), false);
        C0YIN.LIZJ(this.LJIJJLI, UnitExtKt.getDp2px(59.0f), UnitExtKt.getDp2px(38.0f), false);
        C0YIN.LIZJ(this.LJJ, UnitExtKt.getDp2px(72.0f), UnitExtKt.getDp2px(45.0f), false);
        C0YIN.LIZJ(this.LJJIII, UnitExtKt.getDp2px(28.0f), UnitExtKt.getDp2px(42.0f), false);
        C0YIN.LIZJ(this.LJIJ, UnitExtKt.getDp2px(33.0f), UnitExtKt.getDp2px(42.0f), false);
        LIZIZ().yl1().observe(this.LIZ, new C1169990gRW(new ALambdaS910S0100000_26((AbstractC1167660gNl) this, 544)));
        LIZIZ().bl1().setValue(Boolean.FALSE);
        LIZIZ().bl1().observe(this.LIZIZ, new C515170K2e(new ALambdaS910S0100000_26(this, 540)));
        LIZIZ().al1().observe(this.LIZIZ, new C515170K2e(new ALambdaS910S0100000_26(this, 541)));
        ((SearchTabStatusViewModel) this.LJJIJ.getValue()).Zk1().observe(this.LIZIZ, new C515170K2e(new ALambdaS910S0100000_26(this, 542)));
        ((AISearchBarStateViewModel) this.LJJIIZI.getValue()).bl1().observe(this.LIZIZ, new C515170K2e(new ALambdaS910S0100000_26(this, 543)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0gNx] */
    public C1167760gNv(FragmentActivity activity, BaseDiscoveryAndSearchFragment searchFragment) {
        super(activity, searchFragment, null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(searchFragment, "searchFragment");
        this.LJIILIIL = "AISearchBarComponent";
        this.LJIILJJIL = 1;
        this.LJJIIJZLJL = -1;
        this.LJJIIZ = "";
        this.LJJIIZI = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(activity, 998));
        this.LJJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(activity, 947));
        this.LJJIJIIJI = true;
        this.LJJIJIL = new View.OnLayoutChangeListener() { // from class: X.0gNx
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                ConstraintLayout constraintLayout;
                C1167760gNv c1167760gNv = this.a;
                int i9 = c1167760gNv.LJIIJJI;
                if ((i9 != 2 && i9 != 3) || (constraintLayout = c1167760gNv.LJJII) == null) {
                    return;
                }
                constraintLayout.setBackground(C1167830gO2.LIZ(0, c1167760gNv.LJIIL));
            }
        };
    }

    public final void LJIIIZ(final Function0<Unit> function0, final Function0<Unit> function02) {
        if (AccountProxyService.userService().isLogin()) {
            function0.invoke();
            this.LJJIIJ = true;
            return;
        }
        ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
        IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
        loginParamBuilder.setActivity(this.LIZ);
        loginParamBuilder.setEnterFrom(this.LJIILIIL);
        loginParamBuilder.setEnterMethod(this.LJIILIIL);
        loginParamBuilder.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: X.0gNy
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
            public final void onResult(int i, int i2, Object obj) {
                if (i == 1) {
                    if (i2 == 1) {
                        function0.invoke();
                    } else {
                        function02.invoke();
                    }
                }
            }
        });
        iLoginServiceLoginService.LIZJ(loginParamBuilder.build());
    }
}
