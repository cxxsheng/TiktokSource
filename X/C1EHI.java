package X;

import android.text.Editable;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.nativetext.NativeStylePanelTab;
import com.ss.android.ugc.aweme.nativetext.NativeTextContentData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.composer.track.TrackingContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EHI, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EHI implements C1EHH, ViewPager.OnPageChangeListener {
    public final Function0<Unit> a;
    public final Function1<NativeTextContentData, Unit> b;
    public final Function1<NativeStylePanelTab, Unit> c;
    public final Function1<Integer, Unit> d;
    public final Function1<Long, Unit> e;
    public final Function1<Float, Unit> f;
    public final Function1<String, Unit> g;
    public final Function1<TextStickerEditText.FillMode, Unit> h;
    public final Function1<Integer, Unit> i;
    public final Function1<Integer, Unit> j;
    public final C1EHH k;

    @Override // X.InterfaceC1636270sZa
    public final void LIZ(String searchKey) {
        Intrinsics.checkNotNullParameter(searchKey, "searchKey");
        this.k.LIZ(searchKey);
    }

    @Override // X.InterfaceC1636270sZa
    public final void LIZIZ() {
        this.k.LIZIZ();
    }

    @Override // X.C1EHH
    public final Function4<CharSequence, Integer, Integer, Integer, Unit> LIZJ() {
        return this.k.LIZJ();
    }

    @Override // X.C1EHH
    public final Function0<String> LIZLLL() {
        return this.k.LIZLLL();
    }

    @Override // X.C1EHH
    public final Function0<C738400Sr5> LJ() {
        return this.k.LJ();
    }

    @Override // X.InterfaceC1385080m2R
    public final boolean LJFF() {
        return this.k.LJFF();
    }

    @Override // X.C1EHH
    public final Function0<TrackingContext> LJI() {
        return this.k.LJI();
    }

    @Override // X.C1EHH
    public final Function0<Unit> LJII() {
        return this.k.LJII();
    }

    @Override // X.C1EHH
    public final Function0<String> LJIIIIZZ() {
        return this.k.LJIIIIZZ();
    }

    @Override // X.C0U3G
    public final boolean LJIIIZ() {
        return this.k.LJIIIZ();
    }

    @Override // X.C1EHH
    public final Function4<CharSequence, Integer, Integer, Integer, Unit> LJIIJ() {
        return this.k.LJIIJ();
    }

    @Override // X.InterfaceC1636270sZa
    public final void LJIIJJI(boolean z) {
        this.k.LJIIJJI(z);
    }

    @Override // X.InterfaceC1636270sZa
    public final boolean LJIIL() {
        return this.k.LJIIL();
    }

    @Override // X.InterfaceC1636270sZa
    public final boolean LJIILIIL() {
        return this.k.LJIILIIL();
    }

    @Override // X.InterfaceC1636270sZa
    public final int LJIILJJIL() {
        return this.k.LJIILJJIL();
    }

    @Override // X.C1EHH
    public final Function0<Unit> LJIILL() {
        return this.k.LJIILL();
    }

    @Override // X.C1EHH
    public final Function0<String> LJIILLIIL() {
        return this.k.LJIILLIIL();
    }

    @Override // X.C1EHO
    public final void LJIIZILJ(String str) {
        this.k.LJIIZILJ(str);
    }

    @Override // X.C1EHH
    public final Function0<String> LJIJ() {
        return this.k.LJIJ();
    }

    @Override // X.C1EHO
    public final boolean LJIJI() {
        return this.k.LJIJI();
    }

    @Override // X.C1EHO
    public final int LJIJJ() {
        return this.k.LJIJJ();
    }

    @Override // X.C1EHO
    public final void LJIJJLI(boolean z) {
        this.k.LJIJJLI(z);
    }

    @Override // X.C1EHH
    public final Function0<String> LJIL() {
        return this.k.LJIL();
    }

    @Override // X.C1EHO
    public final void LJJ() {
        this.k.LJJ();
    }

    @Override // X.C1EHO
    public final boolean LJJI() {
        return this.k.LJJI();
    }

    @Override // X.C1EHH
    public final Function1<Float, Unit> LJJIFFI() {
        return this.k.LJJIFFI();
    }

    @Override // X.C1EHH
    public final Function1<Integer, Unit> LJJIII() {
        return this.k.LJJIII();
    }

    @Override // X.C1EHH
    public final Function1<Editable, Unit> LJJIIJ() {
        return this.k.LJJIIJ();
    }

    @Override // X.InterfaceC1636270sZa
    public final void LJJIIZ() {
        this.k.LJJIIZ();
    }

    @Override // X.InterfaceC1385060m2P
    public final void LJJJJ(User user) {
        this.k.LJJJJ(user);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        this.d.invoke(Integer.valueOf(i));
    }

    @Override // X.C0U3E
    public final void LJJII(View view, int i, C0U4F c0u4f) {
        this.k.LJJII(view, i, c0u4f);
    }

    public C1EHI(Function0 clickCancel, Function1 clickComplete, Function1 onTabClick, Function1 onPageSelected, Function1 onBackgroundColorChange, Function1 onFontSizeSeekBarProgressChange, Function1 onFontTypeChange, Function1 onFontModeChange, Function1 onFontColorChange, Function1 onFontAlignTypeChange, C739770StI baseActions) {
        Intrinsics.checkNotNullParameter(clickCancel, "clickCancel");
        Intrinsics.checkNotNullParameter(clickComplete, "clickComplete");
        Intrinsics.checkNotNullParameter(onTabClick, "onTabClick");
        Intrinsics.checkNotNullParameter(onPageSelected, "onPageSelected");
        Intrinsics.checkNotNullParameter(onBackgroundColorChange, "onBackgroundColorChange");
        Intrinsics.checkNotNullParameter(onFontSizeSeekBarProgressChange, "onFontSizeSeekBarProgressChange");
        Intrinsics.checkNotNullParameter(onFontTypeChange, "onFontTypeChange");
        Intrinsics.checkNotNullParameter(onFontModeChange, "onFontModeChange");
        Intrinsics.checkNotNullParameter(onFontColorChange, "onFontColorChange");
        Intrinsics.checkNotNullParameter(onFontAlignTypeChange, "onFontAlignTypeChange");
        Intrinsics.checkNotNullParameter(baseActions, "baseActions");
        this.a = clickCancel;
        this.b = clickComplete;
        this.c = onTabClick;
        this.d = onPageSelected;
        this.e = onBackgroundColorChange;
        this.f = onFontSizeSeekBarProgressChange;
        this.g = onFontTypeChange;
        this.h = onFontModeChange;
        this.i = onFontColorChange;
        this.j = onFontAlignTypeChange;
        this.k = baseActions;
    }
}
