package X;

import android.R;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.CompoundButtonCompat;

/* renamed from: X.1CLv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2233161CLv {
    public final CompoundButton LIZ;
    public ColorStateList LIZIZ;
    public PorterDuff.Mode LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;

    public final void LIZ() {
        Drawable buttonDrawable = CompoundButtonCompat.getButtonDrawable(this.LIZ);
        if (buttonDrawable != null) {
            if (this.LIZLLL || this.LJ) {
                DrawableCompat.wrap(buttonDrawable);
                Drawable drawableMutate = buttonDrawable.mutate();
                if (this.LIZLLL) {
                    DrawableCompat.setTintList(drawableMutate, this.LIZIZ);
                }
                if (this.LJ) {
                    DrawableCompat.setTintMode(drawableMutate, this.LIZJ);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.LIZ.getDrawableState());
                }
                this.LIZ.setButtonDrawable(drawableMutate);
            }
        }
    }

    public C2233161CLv(CompoundButton compoundButton) {
        this.LIZ = compoundButton;
    }

    public final void LIZIZ(AttributeSet attributeSet, int i) {
        int resourceId;
        int resourceId2;
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(this.LIZ.getContext(), attributeSet, new int[]{R.attr.button, com.ss.android.ugc.aweme.R.attr.__res_0x7f0402f7, com.ss.android.ugc.aweme.R.attr.__res_0x7f040300, com.ss.android.ugc.aweme.R.attr.__res_0x7f040301}, i, 0);
        CompoundButton compoundButton = this.LIZ;
        ViewCompat.saveAttributeDataForStyleable(compoundButton, compoundButton.getContext(), new int[]{R.attr.button, com.ss.android.ugc.aweme.R.attr.__res_0x7f0402f7, com.ss.android.ugc.aweme.R.attr.__res_0x7f040300, com.ss.android.ugc.aweme.R.attr.__res_0x7f040301}, attributeSet, tintTypedArrayObtainStyledAttributes.LIZIZ, i, 0);
        try {
            if (tintTypedArrayObtainStyledAttributes.hasValue(1) && (resourceId2 = tintTypedArrayObtainStyledAttributes.getResourceId(1, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.LIZ;
                    compoundButton2.setButtonDrawable(AppCompatResources.getDrawable(compoundButton2.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
            } else if (tintTypedArrayObtainStyledAttributes.hasValue(0) && (resourceId = tintTypedArrayObtainStyledAttributes.getResourceId(0, 0)) != 0) {
                CompoundButton compoundButton3 = this.LIZ;
                compoundButton3.setButtonDrawable(AppCompatResources.getDrawable(compoundButton3.getContext(), resourceId));
            }
            if (tintTypedArrayObtainStyledAttributes.hasValue(2)) {
                C1381690lwy.LIZJ(this.LIZ, tintTypedArrayObtainStyledAttributes.getColorStateList(2));
            }
            if (tintTypedArrayObtainStyledAttributes.hasValue(3)) {
                C1381690lwy.LIZLLL(this.LIZ, C0XNE.LIZJ(tintTypedArrayObtainStyledAttributes.getInt(3, -1), null));
            }
        } finally {
            tintTypedArrayObtainStyledAttributes.recycle();
        }
    }
}
