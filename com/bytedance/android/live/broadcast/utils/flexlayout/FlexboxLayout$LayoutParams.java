package com.bytedance.android.live.broadcast.utils.flexlayout;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.bytedance.android.live.broadcast.utils.flexlayout.FlexboxLayout$LayoutParams;

/* loaded from: classes46.dex */
public class FlexboxLayout$LayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
    public static final Parcelable.Creator<FlexboxLayout$LayoutParams> CREATOR = new Parcelable.Creator<FlexboxLayout$LayoutParams>() { // from class: X.1E4e
        @Override // android.os.Parcelable.Creator
        public final FlexboxLayout$LayoutParams[] newArray(int i) {
            return new FlexboxLayout$LayoutParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FlexboxLayout$LayoutParams createFromParcel(Parcel parcel) {
            return new FlexboxLayout$LayoutParams(parcel);
        }
    };
    public final int a;
    public final float b;
    public final float c;
    public final int d;
    public final float e;
    public int f;
    public int g;
    public final int h;
    public final int i;
    public final boolean j;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
    public final int LJJJJLI() {
        return this.i;
    }

    @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
    public final float LJLJI() {
        return this.e;
    }

    @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
    public final float LJZ() {
        return this.b;
    }

    @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
    public final int LLFII() {
        return this.d;
    }

    @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
    public final boolean LLFZ() {
        return this.j;
    }

    @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
    public final float LLIIIZ() {
        return this.c;
    }

    @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
    public final int getHeight() {
        return ((ViewGroup.MarginLayoutParams) this).height;
    }

    @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
    public final int getMarginBottom() {
        return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
    }

    @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
    public final int getMarginLeft() {
        return ((ViewGroup.MarginLayoutParams) this).leftMargin;
    }

    @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
    public final int getMarginRight() {
        return ((ViewGroup.MarginLayoutParams) this).rightMargin;
    }

    @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
    public final int getMarginTop() {
        return ((ViewGroup.MarginLayoutParams) this).topMargin;
    }

    @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
    public final int getMaxWidth() {
        return this.h;
    }

    @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
    public final int getMinHeight() {
        return this.g;
    }

    @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
    public final int getMinWidth() {
        return this.f;
    }

    @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
    public final int getWidth() {
        return ((ViewGroup.MarginLayoutParams) this).width;
    }

    @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
    public final void B(int i) {
        this.f = i;
    }

    @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
    public final void v(int i) {
        this.g = i;
    }

    public FlexboxLayout$LayoutParams(Parcel parcel) {
        super(0, 0);
        this.a = 1;
        this.c = 1.0f;
        this.d = -1;
        this.e = -1.0f;
        this.f = -1;
        this.g = -1;
        this.h = ViewCompat.MEASURED_SIZE_MASK;
        this.i = ViewCompat.MEASURED_SIZE_MASK;
        this.a = parcel.readInt();
        this.b = parcel.readFloat();
        this.c = parcel.readFloat();
        this.d = parcel.readInt();
        this.e = parcel.readFloat();
        this.f = parcel.readInt();
        this.g = parcel.readInt();
        this.h = parcel.readInt();
        this.i = parcel.readInt();
        this.j = parcel.readByte() != 0;
        ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
        ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
        ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
        ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
        ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
        ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeFloat(this.b);
        parcel.writeFloat(this.c);
        parcel.writeInt(this.d);
        parcel.writeFloat(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
        parcel.writeInt(this.i);
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
    }
}
