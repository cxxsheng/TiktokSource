package X;

import com.bytedance.als.ui.state.UIEvent;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.nativetext.NativeStylePanelTab;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EHE, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EHE {
    public final Integer LIZ;
    public final boolean LIZIZ;
    public final float LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final NativeStylePanelTab LJFF;
    public final List<NativeStylePanelTab> LJI;
    public final int LJII;
    public final boolean LJIIIIZZ;
    public final float LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public final int LJIILL;
    public final C1EHF LJIILLIIL;
    public final int LJIIZILJ;
    public final int LJIJ;
    public final int LJIJI;
    public final C693630R2o<Boolean> LJIJJ;
    public final boolean LJIJJLI;
    public final int LJIL;
    public final int LJJ;
    public final boolean LJJI;
    public final String LJJIFFI;
    public final float LJJII;
    public final String LJJIII;
    public final int LJJIIJ;
    public final TextStickerEditText.FillMode LJJIIJZLJL;
    public final int LJJIIZ;
    public final int LJJIIZI;
    public final int LJJIJ;
    public final int LJJIJIIJI;
    public final boolean LJJIJIIJIL;
    public final boolean LJJIJIL;
    public final boolean LJJIJL;
    public final int LJJIJLIJ;
    public final int LJJIL;
    public final UIEvent<Unit> LJJIZ;
    public final UIEvent<String> LJJJ;
    public final UIEvent<User> LJJJI;
    public final UIEvent<C0U4F> LJJJIL;
    public final UIEvent<String> LJJJJ;
    public final UIEvent<Pair<String, List<TextExtraStruct>>> LJJJJI;
    public final UIEvent<Unit> LJJJJIZL;
    public final UIEvent<Unit> LJJJJJ;
    public final UIEvent<Unit> LJJJJJL;
    public final UIEvent<Integer> LJJJJL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1EHE)) {
            return false;
        }
        C1EHE c1ehe = (C1EHE) obj;
        return Intrinsics.areEqual(this.LIZ, c1ehe.LIZ) && this.LIZIZ == c1ehe.LIZIZ && Float.compare(this.LIZJ, c1ehe.LIZJ) == 0 && this.LIZLLL == c1ehe.LIZLLL && this.LJ == c1ehe.LJ && this.LJFF == c1ehe.LJFF && Intrinsics.areEqual(this.LJI, c1ehe.LJI) && this.LJII == c1ehe.LJII && this.LJIIIIZZ == c1ehe.LJIIIIZZ && Float.compare(this.LJIIIZ, c1ehe.LJIIIZ) == 0 && this.LJIIJ == c1ehe.LJIIJ && this.LJIIJJI == c1ehe.LJIIJJI && this.LJIIL == c1ehe.LJIIL && this.LJIILIIL == c1ehe.LJIILIIL && this.LJIILJJIL == c1ehe.LJIILJJIL && this.LJIILL == c1ehe.LJIILL && Intrinsics.areEqual(this.LJIILLIIL, c1ehe.LJIILLIIL) && this.LJIIZILJ == c1ehe.LJIIZILJ && this.LJIJ == c1ehe.LJIJ && this.LJIJI == c1ehe.LJIJI && Intrinsics.areEqual(this.LJIJJ, c1ehe.LJIJJ) && this.LJIJJLI == c1ehe.LJIJJLI && this.LJIL == c1ehe.LJIL && this.LJJ == c1ehe.LJJ && this.LJJI == c1ehe.LJJI && Intrinsics.areEqual(this.LJJIFFI, c1ehe.LJJIFFI) && Float.compare(this.LJJII, c1ehe.LJJII) == 0 && Intrinsics.areEqual(this.LJJIII, c1ehe.LJJIII) && this.LJJIIJ == c1ehe.LJJIIJ && this.LJJIIJZLJL == c1ehe.LJJIIJZLJL && this.LJJIIZ == c1ehe.LJJIIZ && this.LJJIIZI == c1ehe.LJJIIZI && this.LJJIJ == c1ehe.LJJIJ && this.LJJIJIIJI == c1ehe.LJJIJIIJI && this.LJJIJIIJIL == c1ehe.LJJIJIIJIL && this.LJJIJIL == c1ehe.LJJIJIL && this.LJJIJL == c1ehe.LJJIJL && this.LJJIJLIJ == c1ehe.LJJIJLIJ && this.LJJIL == c1ehe.LJJIL && Intrinsics.areEqual(this.LJJIZ, c1ehe.LJJIZ) && Intrinsics.areEqual(this.LJJJ, c1ehe.LJJJ) && Intrinsics.areEqual(this.LJJJI, c1ehe.LJJJI) && Intrinsics.areEqual(this.LJJJIL, c1ehe.LJJJIL) && Intrinsics.areEqual(this.LJJJJ, c1ehe.LJJJJ) && Intrinsics.areEqual(this.LJJJJI, c1ehe.LJJJJI) && Intrinsics.areEqual(this.LJJJJIZL, c1ehe.LJJJJIZL) && Intrinsics.areEqual(this.LJJJJJ, c1ehe.LJJJJJ) && Intrinsics.areEqual(this.LJJJJJL, c1ehe.LJJJJJL) && Intrinsics.areEqual(this.LJJJJL, c1ehe.LJJJJL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (((((((((num == null ? 0 : num.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        NativeStylePanelTab nativeStylePanelTab = this.LJFF;
        int iHashCode2 = (((((((((((((((((((((iHashCode + (nativeStylePanelTab == null ? 0 : nativeStylePanelTab.hashCode())) * 31) + this.LJI.hashCode()) * 31) + this.LJII) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LJIIIZ)) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31) + this.LJIIL) * 31) + this.LJIILIIL) * 31) + this.LJIILJJIL) * 31) + this.LJIILL) * 31;
        C1EHF c1ehf = this.LJIILLIIL;
        int iHashCode3 = (((((((iHashCode2 + (c1ehf == null ? 0 : c1ehf.hashCode())) * 31) + this.LJIIZILJ) * 31) + this.LJIJ) * 31) + this.LJIJI) * 31;
        C693630R2o<Boolean> c693630R2o = this.LJIJJ;
        int iHashCode4 = (((((((((((((((((((((((((((((((((((((iHashCode3 + (c693630R2o == null ? 0 : c693630R2o.hashCode())) * 31) + (this.LJIJJLI ? 1231 : 1237)) * 31) + this.LJIL) * 31) + this.LJJ) * 31) + (this.LJJI ? 1231 : 1237)) * 31) + this.LJJIFFI.hashCode()) * 31) + Float.floatToIntBits(this.LJJII)) * 31) + this.LJJIII.hashCode()) * 31) + this.LJJIIJ) * 31) + this.LJJIIJZLJL.hashCode()) * 31) + this.LJJIIZ) * 31) + this.LJJIIZI) * 31) + this.LJJIJ) * 31) + this.LJJIJIIJI) * 31) + (this.LJJIJIIJIL ? 1231 : 1237)) * 31) + (this.LJJIJIL ? 1231 : 1237)) * 31) + (this.LJJIJL ? 1231 : 1237)) * 31) + this.LJJIJLIJ) * 31) + this.LJJIL) * 31;
        UIEvent<Unit> uIEvent = this.LJJIZ;
        int iHashCode5 = (iHashCode4 + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31;
        UIEvent<String> uIEvent2 = this.LJJJ;
        int iHashCode6 = (iHashCode5 + (uIEvent2 == null ? 0 : uIEvent2.hashCode())) * 31;
        UIEvent<User> uIEvent3 = this.LJJJI;
        int iHashCode7 = (iHashCode6 + (uIEvent3 == null ? 0 : uIEvent3.hashCode())) * 31;
        UIEvent<C0U4F> uIEvent4 = this.LJJJIL;
        int iHashCode8 = (iHashCode7 + (uIEvent4 == null ? 0 : uIEvent4.hashCode())) * 31;
        UIEvent<String> uIEvent5 = this.LJJJJ;
        int iHashCode9 = (iHashCode8 + (uIEvent5 == null ? 0 : uIEvent5.hashCode())) * 31;
        UIEvent<Pair<String, List<TextExtraStruct>>> uIEvent6 = this.LJJJJI;
        int iHashCode10 = (iHashCode9 + (uIEvent6 == null ? 0 : uIEvent6.hashCode())) * 31;
        UIEvent<Unit> uIEvent7 = this.LJJJJIZL;
        int iHashCode11 = (iHashCode10 + (uIEvent7 == null ? 0 : uIEvent7.hashCode())) * 31;
        UIEvent<Unit> uIEvent8 = this.LJJJJJ;
        int iHashCode12 = (iHashCode11 + (uIEvent8 == null ? 0 : uIEvent8.hashCode())) * 31;
        UIEvent<Unit> uIEvent9 = this.LJJJJJL;
        int iHashCode13 = (iHashCode12 + (uIEvent9 == null ? 0 : uIEvent9.hashCode())) * 31;
        UIEvent<Integer> uIEvent10 = this.LJJJJL;
        return iHashCode13 + (uIEvent10 != null ? uIEvent10.hashCode() : 0);
    }

    public final String toString() {
        return "TextInputSceneStates(screenWidth=" + this.LIZ + ", nextBtnEnable=" + this.LIZIZ + ", nextBtnAlpha=" + this.LIZJ + ", stylePanelTabsShowState=" + this.LIZLLL + ", stylePanelViewPagerShowState=" + this.LJ + ", stylePanelCurrentSelectedTab=" + this.LJFF + ", stylePanelTabs=" + this.LJI + ", viewPagerHeight=" + this.LJII + ", completeBtnEnable=" + this.LJIIIIZZ + ", completeBtnAlpha=" + this.LJIIIZ + ", completeBtnBgDrawableRes=" + this.LJIIJ + ", completeBtnTextColor=" + this.LJIIJJI + ", cancelBtnBgDrawableRes=" + this.LJIIL + ", cancelBtnTextColor=" + this.LJIILIIL + ", fontSizeSeekBarProgress=" + this.LJIILJJIL + ", stylePanelBgColorSelectState=" + this.LJIILL + ", generateContentOfEachLineWithTextStyleAndSizeWhenComplete=" + this.LJIILLIIL + ", rootViewBgColor=" + this.LJIIZILJ + ", rootViewHorizontalMargin=" + this.LJIJ + ", editTextContainerBgDrawableRes=" + this.LJIJI + ", showOrHideKeyboard=" + this.LJIJJ + ", keyboardShowState=" + this.LJIJJLI + ", topMargin=" + this.LJIL + ", bottomPlaceHolderHeight=" + this.LJJ + ", inputCursorShowState=" + this.LJJI + ", inputContent=" + this.LJJIFFI + ", fontSize=" + this.LJJII + ", fontType=" + this.LJJIII + ", fontColor=" + this.LJJIIJ + ", fontMode=" + this.LJJIIJZLJL + ", fontAlignType=" + this.LJJIIZ + ", textTipLengthLarge=" + this.LJJIIZI + ", textTipLengthExceed=" + this.LJJIJ + ", inputAreaHeight=" + this.LJJIJIIJI + ", showImgDot=" + this.LJJIJIIJIL + ", mentionContainerShowState=" + this.LJJIJIL + ", hashtagContainerShowState=" + this.LJJIJL + ", mentionIconDrawableRes=" + this.LJJIJLIJ + ", hashtagIconDrawableRes=" + this.LJJIL + ", restMentionListEvent=" + this.LJJIZ + ", searchMentionEvent=" + this.LJJJ + ", selectMentionUserEvent=" + this.LJJJI + ", selectHashtagEvent=" + this.LJJJIL + ", searchHashtagEvent=" + this.LJJJJ + ", updateTextContentEvent=" + this.LJJJJI + ", appendMentionEvent=" + this.LJJJJIZL + ", appendHashtagEvent=" + this.LJJJJJ + ", checkToChangeTextSizeEvent=" + this.LJJJJJL + ", calculateInputAreaHeightEvent=" + this.LJJJJL + ')';
    }

    public static C1EHE LIZ(C1EHE c1ehe, Integer num, boolean z, float f, boolean z2, boolean z3, NativeStylePanelTab nativeStylePanelTab, int i, boolean z4, float f2, int i2, int i3, int i4, int i5, int i6, int i7, C1EHF c1ehf, int i8, int i9, int i10, C693630R2o c693630R2o, boolean z5, int i11, boolean z6, String str, float f3, String str2, int i12, TextStickerEditText.FillMode fillMode, int i13, int i14, boolean z7, boolean z8, boolean z9, int i15, int i16, UIEvent uIEvent, UIEvent uIEvent2, UIEvent uIEvent3, UIEvent uIEvent4, UIEvent uIEvent5, UIEvent uIEvent6, UIEvent uIEvent7, UIEvent uIEvent8, UIEvent uIEvent9, UIEvent uIEvent10, int i17, int i18) {
        List<NativeStylePanelTab> stylePanelTabs;
        int i19;
        int i20;
        int i21;
        UIEvent uIEvent11 = uIEvent9;
        UIEvent uIEvent12 = uIEvent8;
        int i22 = i8;
        UIEvent uIEvent13 = uIEvent7;
        UIEvent uIEvent14 = uIEvent5;
        UIEvent uIEvent15 = uIEvent4;
        int i23 = i6;
        UIEvent uIEvent16 = uIEvent3;
        C693630R2o c693630R2o2 = c693630R2o;
        UIEvent uIEvent17 = uIEvent6;
        TextStickerEditText.FillMode fontMode = fillMode;
        int i24 = i5;
        UIEvent uIEvent18 = uIEvent2;
        float f4 = f3;
        NativeStylePanelTab nativeStylePanelTab2 = nativeStylePanelTab;
        int i25 = i10;
        int i26 = i4;
        UIEvent uIEvent19 = uIEvent;
        String inputContent = str;
        boolean z10 = z6;
        int i27 = i3;
        int i28 = i16;
        float f5 = f2;
        boolean z11 = z9;
        int i29 = i15;
        int i30 = i2;
        Integer num2 = num;
        int i31 = i12;
        boolean z12 = z;
        C1EHF c1ehf2 = c1ehf;
        boolean z13 = z4;
        boolean z14 = z8;
        boolean z15 = z5;
        int i32 = i;
        boolean z16 = z7;
        String fontType = str2;
        UIEvent uIEvent20 = uIEvent10;
        int i33 = i14;
        int i34 = i13;
        int i35 = i9;
        boolean z17 = z3;
        int i36 = i11;
        boolean z18 = z2;
        float f6 = f;
        int i37 = i7;
        if ((i17 & 1) != 0) {
            num2 = c1ehe.LIZ;
        }
        if ((i17 & 2) != 0) {
            z12 = c1ehe.LIZIZ;
        }
        if ((i17 & 4) != 0) {
            f6 = c1ehe.LIZJ;
        }
        if ((i17 & 8) != 0) {
            z18 = c1ehe.LIZLLL;
        }
        if ((i17 & 16) != 0) {
            z17 = c1ehe.LJ;
        }
        if ((i17 & 32) != 0) {
            nativeStylePanelTab2 = c1ehe.LJFF;
        }
        if ((i17 & 64) != 0) {
            stylePanelTabs = c1ehe.LJI;
        } else {
            stylePanelTabs = null;
        }
        if ((i17 & 128) != 0) {
            i32 = c1ehe.LJII;
        }
        if ((i17 & 256) != 0) {
            z13 = c1ehe.LJIIIIZZ;
        }
        if ((i17 & 512) != 0) {
            f5 = c1ehe.LJIIIZ;
        }
        if ((i17 & 1024) != 0) {
            i30 = c1ehe.LJIIJ;
        }
        if ((i17 & 2048) != 0) {
            i27 = c1ehe.LJIIJJI;
        }
        if ((i17 & 4096) != 0) {
            i26 = c1ehe.LJIIL;
        }
        if ((i17 & 8192) != 0) {
            i24 = c1ehe.LJIILIIL;
        }
        if ((i17 & 16384) != 0) {
            i23 = c1ehe.LJIILJJIL;
        }
        if ((32768 & i17) != 0) {
            i37 = c1ehe.LJIILL;
        }
        if ((65536 & i17) != 0) {
            c1ehf2 = c1ehe.LJIILLIIL;
        }
        if ((131072 & i17) != 0) {
            i22 = c1ehe.LJIIZILJ;
        }
        if ((262144 & i17) != 0) {
            i35 = c1ehe.LJIJ;
        }
        if ((524288 & i17) != 0) {
            i25 = c1ehe.LJIJI;
        }
        if ((1048576 & i17) != 0) {
            c693630R2o2 = c1ehe.LJIJJ;
        }
        if ((2097152 & i17) != 0) {
            z15 = c1ehe.LJIJJLI;
        }
        if ((4194304 & i17) != 0) {
            i19 = c1ehe.LJIL;
        } else {
            i19 = 0;
        }
        if ((8388608 & i17) != 0) {
            i36 = c1ehe.LJJ;
        }
        if ((16777216 & i17) != 0) {
            z10 = c1ehe.LJJI;
        }
        if ((33554432 & i17) != 0) {
            inputContent = c1ehe.LJJIFFI;
        }
        if ((67108864 & i17) != 0) {
            f4 = c1ehe.LJJII;
        }
        if ((134217728 & i17) != 0) {
            fontType = c1ehe.LJJIII;
        }
        if ((268435456 & i17) != 0) {
            i31 = c1ehe.LJJIIJ;
        }
        if ((536870912 & i17) != 0) {
            fontMode = c1ehe.LJJIIJZLJL;
        }
        if ((1073741824 & i17) != 0) {
            i34 = c1ehe.LJJIIZ;
        }
        if ((i17 & Integer.MIN_VALUE) != 0) {
            i20 = c1ehe.LJJIIZI;
        } else {
            i20 = 0;
        }
        if ((i18 & 1) != 0) {
            i21 = c1ehe.LJJIJ;
        } else {
            i21 = 0;
        }
        if ((i18 & 2) != 0) {
            i33 = c1ehe.LJJIJIIJI;
        }
        if ((i18 & 4) != 0) {
            z16 = c1ehe.LJJIJIIJIL;
        }
        if ((i18 & 8) != 0) {
            z14 = c1ehe.LJJIJIL;
        }
        if ((i18 & 16) != 0) {
            z11 = c1ehe.LJJIJL;
        }
        if ((i18 & 32) != 0) {
            i29 = c1ehe.LJJIJLIJ;
        }
        if ((i18 & 64) != 0) {
            i28 = c1ehe.LJJIL;
        }
        if ((i18 & 128) != 0) {
            uIEvent19 = c1ehe.LJJIZ;
        }
        if ((i18 & 256) != 0) {
            uIEvent18 = c1ehe.LJJJ;
        }
        if ((i18 & 512) != 0) {
            uIEvent16 = c1ehe.LJJJI;
        }
        if ((i18 & 1024) != 0) {
            uIEvent15 = c1ehe.LJJJIL;
        }
        if ((i18 & 2048) != 0) {
            uIEvent14 = c1ehe.LJJJJ;
        }
        if ((i18 & 4096) != 0) {
            uIEvent17 = c1ehe.LJJJJI;
        }
        if ((i18 & 8192) != 0) {
            uIEvent13 = c1ehe.LJJJJIZL;
        }
        if ((i18 & 16384) != 0) {
            uIEvent12 = c1ehe.LJJJJJ;
        }
        if ((32768 & i18) != 0) {
            uIEvent11 = c1ehe.LJJJJJL;
        }
        if ((65536 & i18) != 0) {
            uIEvent20 = c1ehe.LJJJJL;
        }
        c1ehe.getClass();
        Intrinsics.checkNotNullParameter(stylePanelTabs, "stylePanelTabs");
        Intrinsics.checkNotNullParameter(inputContent, "inputContent");
        Intrinsics.checkNotNullParameter(fontType, "fontType");
        Intrinsics.checkNotNullParameter(fontMode, "fontMode");
        UIEvent uIEvent21 = uIEvent14;
        UIEvent uIEvent22 = uIEvent17;
        UIEvent uIEvent23 = uIEvent13;
        UIEvent uIEvent24 = uIEvent12;
        UIEvent uIEvent25 = uIEvent11;
        UIEvent uIEvent26 = uIEvent20;
        return new C1EHE(num2, z12, f6, z18, z17, nativeStylePanelTab2, stylePanelTabs, i32, z13, f5, i30, i27, i26, i24, i23, i37, c1ehf2, i22, i35, i25, c693630R2o2, z15, i19, i36, z10, inputContent, f4, fontType, i31, fontMode, i34, i20, i21, i33, z16, z14, z11, i29, i28, uIEvent19, uIEvent18, uIEvent16, uIEvent15, uIEvent21, uIEvent22, uIEvent23, uIEvent24, uIEvent25, uIEvent26);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1EHE(Integer num, boolean z, float f, boolean z2, boolean z3, NativeStylePanelTab nativeStylePanelTab, List<? extends NativeStylePanelTab> stylePanelTabs, int i, boolean z4, float f2, int i2, int i3, int i4, int i5, int i6, int i7, C1EHF c1ehf, int i8, int i9, int i10, C693630R2o<Boolean> c693630R2o, boolean z5, int i11, int i12, boolean z6, String inputContent, float f3, String fontType, int i13, TextStickerEditText.FillMode fontMode, int i14, int i15, int i16, int i17, boolean z7, boolean z8, boolean z9, int i18, int i19, UIEvent<Unit> uIEvent, UIEvent<String> uIEvent2, UIEvent<User> uIEvent3, UIEvent<C0U4F> uIEvent4, UIEvent<String> uIEvent5, UIEvent<Pair<String, List<TextExtraStruct>>> uIEvent6, UIEvent<Unit> uIEvent7, UIEvent<Unit> uIEvent8, UIEvent<Unit> uIEvent9, UIEvent<Integer> uIEvent10) {
        Intrinsics.checkNotNullParameter(stylePanelTabs, "stylePanelTabs");
        Intrinsics.checkNotNullParameter(inputContent, "inputContent");
        Intrinsics.checkNotNullParameter(fontType, "fontType");
        Intrinsics.checkNotNullParameter(fontMode, "fontMode");
        this.LIZ = num;
        this.LIZIZ = z;
        this.LIZJ = f;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = nativeStylePanelTab;
        this.LJI = stylePanelTabs;
        this.LJII = i;
        this.LJIIIIZZ = z4;
        this.LJIIIZ = f2;
        this.LJIIJ = i2;
        this.LJIIJJI = i3;
        this.LJIIL = i4;
        this.LJIILIIL = i5;
        this.LJIILJJIL = i6;
        this.LJIILL = i7;
        this.LJIILLIIL = c1ehf;
        this.LJIIZILJ = i8;
        this.LJIJ = i9;
        this.LJIJI = i10;
        this.LJIJJ = c693630R2o;
        this.LJIJJLI = z5;
        this.LJIL = i11;
        this.LJJ = i12;
        this.LJJI = z6;
        this.LJJIFFI = inputContent;
        this.LJJII = f3;
        this.LJJIII = fontType;
        this.LJJIIJ = i13;
        this.LJJIIJZLJL = fontMode;
        this.LJJIIZ = i14;
        this.LJJIIZI = i15;
        this.LJJIJ = i16;
        this.LJJIJIIJI = i17;
        this.LJJIJIIJIL = z7;
        this.LJJIJIL = z8;
        this.LJJIJL = z9;
        this.LJJIJLIJ = i18;
        this.LJJIL = i19;
        this.LJJIZ = uIEvent;
        this.LJJJ = uIEvent2;
        this.LJJJI = uIEvent3;
        this.LJJJIL = uIEvent4;
        this.LJJJJ = uIEvent5;
        this.LJJJJI = uIEvent6;
        this.LJJJJIZL = uIEvent7;
        this.LJJJJJ = uIEvent8;
        this.LJJJJJL = uIEvent9;
        this.LJJJJL = uIEvent10;
    }
}
