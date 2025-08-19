package com.bytedance.android.ec.model.live;

import X.C0ADD;
import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS836S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ECCustomizedElement {

    @SerializedName("position")
    public String LIZ;

    @SerializedName("element_type")
    public final int LIZIZ;

    @SerializedName("text")
    public String LIZJ;

    @SerializedName("text_color")
    public final String LIZLLL;

    @SerializedName("font_size")
    public final int LJ;

    @SerializedName("bold")
    public final boolean LJFF;

    @SerializedName("avatars")
    public final ECUrlModel LJI;

    @SerializedName("blank_width")
    public final int LJII;

    @SerializedName("image")
    public final ECUrlModel LJIIIIZZ;

    @SerializedName("countdown")
    public final ECCountDown LJIIIZ;

    @SerializedName("text_v2")
    public final ECElementText LJIIJ;

    @SerializedName("blank_v2")
    public final ECElementBlank LJIIJJI;

    @SerializedName("countdown_v2")
    public final ECElementCountDown LJIIL;

    @SerializedName("avatars_v2")
    public final ECElementAvatar LJIILIIL;

    @SerializedName("image_v2")
    public final ECElementImage LJIILJJIL;

    @SerializedName("loop_text")
    public final C0ADD LJIILL;

    @SerializedName("block_group")
    public final ECElementBlockGroup LJIILLIIL;

    @SerializedName("rich_text")
    public final ECElementRichText LJIIZILJ;

    @SerializedName("price")
    public final ECElementPrice LJIJ;

    @SerializedName("cart_add_destination")
    public final boolean LJIJI;
    public final Lazy LJIJJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECCustomizedElement)) {
            return false;
        }
        ECCustomizedElement eCCustomizedElement = (ECCustomizedElement) obj;
        return Intrinsics.areEqual(this.LIZ, eCCustomizedElement.LIZ) && this.LIZIZ == eCCustomizedElement.LIZIZ && Intrinsics.areEqual(this.LIZJ, eCCustomizedElement.LIZJ) && Intrinsics.areEqual(this.LIZLLL, eCCustomizedElement.LIZLLL) && this.LJ == eCCustomizedElement.LJ && this.LJFF == eCCustomizedElement.LJFF && Intrinsics.areEqual(this.LJI, eCCustomizedElement.LJI) && this.LJII == eCCustomizedElement.LJII && Intrinsics.areEqual(this.LJIIIIZZ, eCCustomizedElement.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, eCCustomizedElement.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, eCCustomizedElement.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, eCCustomizedElement.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, eCCustomizedElement.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, eCCustomizedElement.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, eCCustomizedElement.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, eCCustomizedElement.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, eCCustomizedElement.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, eCCustomizedElement.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, eCCustomizedElement.LJIJ) && this.LJIJI == eCCustomizedElement.LJIJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJ) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        ECUrlModel eCUrlModel = this.LJI;
        int iHashCode4 = (((iHashCode3 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31) + this.LJII) * 31;
        ECUrlModel eCUrlModel2 = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        ECCountDown eCCountDown = this.LJIIIZ;
        int iHashCode6 = (iHashCode5 + (eCCountDown == null ? 0 : eCCountDown.hashCode())) * 31;
        ECElementText eCElementText = this.LJIIJ;
        int iHashCode7 = (iHashCode6 + (eCElementText == null ? 0 : eCElementText.hashCode())) * 31;
        ECElementBlank eCElementBlank = this.LJIIJJI;
        int iHashCode8 = (iHashCode7 + (eCElementBlank == null ? 0 : eCElementBlank.hashCode())) * 31;
        ECElementCountDown eCElementCountDown = this.LJIIL;
        int iHashCode9 = (iHashCode8 + (eCElementCountDown == null ? 0 : eCElementCountDown.hashCode())) * 31;
        ECElementAvatar eCElementAvatar = this.LJIILIIL;
        int iHashCode10 = (iHashCode9 + (eCElementAvatar == null ? 0 : eCElementAvatar.hashCode())) * 31;
        ECElementImage eCElementImage = this.LJIILJJIL;
        int iHashCode11 = (iHashCode10 + (eCElementImage == null ? 0 : eCElementImage.hashCode())) * 31;
        C0ADD c0add = this.LJIILL;
        int iHashCode12 = (iHashCode11 + (c0add == null ? 0 : c0add.hashCode())) * 31;
        ECElementBlockGroup eCElementBlockGroup = this.LJIILLIIL;
        int iHashCode13 = (iHashCode12 + (eCElementBlockGroup == null ? 0 : eCElementBlockGroup.hashCode())) * 31;
        ECElementRichText eCElementRichText = this.LJIIZILJ;
        int iHashCode14 = (iHashCode13 + (eCElementRichText == null ? 0 : eCElementRichText.hashCode())) * 31;
        ECElementPrice eCElementPrice = this.LJIJ;
        return ((iHashCode14 + (eCElementPrice != null ? eCElementPrice.hashCode() : 0)) * 31) + (this.LJIJI ? 1231 : 1237);
    }

    public final String toString() {
        return "ECCustomizedElement(position=" + this.LIZ + ", elementType=" + this.LIZIZ + ", text=" + this.LIZJ + ", textColor=" + this.LIZLLL + ", fontSize=" + this.LJ + ", bold=" + this.LJFF + ", avatars=" + this.LJI + ", blankWidth=" + this.LJII + ", image=" + this.LJIIIIZZ + ", countDown=" + this.LJIIIZ + ", elementTextV2=" + this.LJIIJ + ", elementBlank=" + this.LJIIJJI + ", elementCountDown=" + this.LJIIL + ", elementAvatar=" + this.LJIILIIL + ", elementImage=" + this.LJIILJJIL + ", elementLoopText=" + this.LJIILL + ", blockGroup=" + this.LJIILLIIL + ", elementRichText=" + this.LJIIZILJ + ", elementPrice=" + this.LJIJ + ", cartAddDestination=" + this.LJIJI + ')';
    }

    public final C0ADD LIZ() {
        return this.LJIILL;
    }

    public final ECUrlModel getAvatars() {
        return this.LJI;
    }

    public final int getBlankWidth() {
        return this.LJII;
    }

    public final ECElementBlockGroup getBlockGroup() {
        return this.LJIILLIIL;
    }

    public final boolean getBold() {
        return this.LJFF;
    }

    public final boolean getCartAddDestination() {
        return this.LJIJI;
    }

    public final ECElementAvatar getElementAvatar() {
        return this.LJIILIIL;
    }

    public final ECElementBlank getElementBlank() {
        return this.LJIIJJI;
    }

    public final ECElementCountDown getElementCountDown() {
        return this.LJIIL;
    }

    public final ECElementImage getElementImage() {
        return this.LJIILJJIL;
    }

    public final ECElementPrice getElementPrice() {
        return this.LJIJ;
    }

    public final ECElementRichText getElementRichText() {
        return this.LJIIZILJ;
    }

    public final ECElementText getElementTextV2() {
        return this.LJIIJ;
    }

    public final int getElementType() {
        return this.LIZIZ;
    }

    public final int getFontSize() {
        return this.LJ;
    }

    public final ECUrlModel getImage() {
        return this.LJIIIIZZ;
    }

    public final String getPosition() {
        return this.LIZ;
    }

    public final String getText() {
        return this.LIZJ;
    }

    public final String getTextColor() {
        return this.LIZLLL;
    }

    public final ECUICountDown getUiCountDown() {
        return (ECUICountDown) this.LJIJJ.getValue();
    }

    public ECCustomizedElement() {
        this(null, 3, null, null, -1, false, null, 0, null, null, null, null, null, null, null, null, null, null, null, false);
    }

    public final void setPosition(String str) {
        this.LIZ = str;
    }

    public final void setText(String str) {
        this.LIZJ = str;
    }

    public ECCustomizedElement(String str, int i, String str2, String str3, int i2, boolean z, ECUrlModel eCUrlModel, int i3, ECUrlModel eCUrlModel2, ECCountDown eCCountDown, ECElementText eCElementText, ECElementBlank eCElementBlank, ECElementCountDown eCElementCountDown, ECElementAvatar eCElementAvatar, ECElementImage eCElementImage, C0ADD c0add, ECElementBlockGroup eCElementBlockGroup, ECElementRichText eCElementRichText, ECElementPrice eCElementPrice, boolean z2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = i2;
        this.LJFF = z;
        this.LJI = eCUrlModel;
        this.LJII = i3;
        this.LJIIIIZZ = eCUrlModel2;
        this.LJIIIZ = eCCountDown;
        this.LJIIJ = eCElementText;
        this.LJIIJJI = eCElementBlank;
        this.LJIIL = eCElementCountDown;
        this.LJIILIIL = eCElementAvatar;
        this.LJIILJJIL = eCElementImage;
        this.LJIILL = c0add;
        this.LJIILLIIL = eCElementBlockGroup;
        this.LJIIZILJ = eCElementRichText;
        this.LJIJ = eCElementPrice;
        this.LJIJI = z2;
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS836S0100000_5(this, 0));
    }
}
