package X;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.collection.RenamedArrayMap;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Method;

/* renamed from: X.0wP2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783490wP2 extends AbstractC1789160wYB {
    public final SparseIntArray LIZLLL;
    public final Parcel LJ;
    public final int LJFF;
    public final int LJI;
    public final String LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;

    @Override // X.AbstractC1789160wYB
    public final int LJIIIIZZ() {
        return this.LJ.readInt();
    }

    @Override // X.AbstractC1789160wYB
    public final String LJIIJJI() {
        return this.LJ.readString();
    }

    @Override // X.AbstractC1789160wYB
    public final boolean LJ() {
        if (this.LJ.readInt() != 0) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1789160wYB
    public final CharSequence LJI() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.LJ);
    }

    @Override // X.AbstractC1789160wYB
    public final <T extends Parcelable> T LJIIJ() {
        return (T) this.LJ.readParcelable(C1783490wP2.class.getClassLoader());
    }

    @Override // X.AbstractC1789160wYB
    public final byte[] LJFF() {
        int i = this.LJ.readInt();
        if (i < 0) {
            return null;
        }
        byte[] bArr = new byte[i];
        this.LJ.readByteArray(bArr);
        return bArr;
    }

    @Override // X.AbstractC1789160wYB
    public final C1783490wP2 LIZ() {
        Parcel parcel = this.LJ;
        int iDataPosition = parcel.dataPosition();
        int i = this.LJIIIZ;
        if (i == this.LJFF) {
            i = this.LJI;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJII);
        sb.append("  ");
        return new C1783490wP2(parcel, iDataPosition, i, StringBuilderCache.release(sb), this.LIZ, this.LIZIZ, this.LIZJ);
    }

    public final void LJIL() {
        int i = this.LJIIIIZZ;
        if (i >= 0) {
            int i2 = this.LIZLLL.get(i);
            int iDataPosition = this.LJ.dataPosition();
            this.LJ.setDataPosition(i2);
            this.LJ.writeInt(iDataPosition - i2);
            this.LJ.setDataPosition(iDataPosition);
        }
    }

    @Override // X.AbstractC1789160wYB
    public final void LJIILJJIL(boolean z) {
        this.LJ.writeInt(z ? 1 : 0);
    }

    @Override // X.AbstractC1789160wYB
    public final void LJIILLIIL(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.LJ, 0);
    }

    @Override // X.AbstractC1789160wYB
    public final void LJIIZILJ(int i) {
        this.LJ.writeInt(i);
    }

    @Override // X.AbstractC1789160wYB
    public final void LJIJI(Parcelable parcelable) {
        this.LJ.writeParcelable(parcelable, 0);
    }

    @Override // X.AbstractC1789160wYB
    public final void LJIJJ(String str) {
        this.LJ.writeString(str);
    }

    @Override // X.AbstractC1789160wYB
    public final void LJIILIIL(int i) {
        LJIL();
        this.LJIIIIZZ = i;
        this.LIZLLL.put(i, this.LJ.dataPosition());
        LJIIZILJ(0);
        LJIIZILJ(i);
    }

    @Override // X.AbstractC1789160wYB
    public final void LJIILL(byte[] bArr) {
        if (bArr != null) {
            this.LJ.writeInt(bArr.length);
            this.LJ.writeByteArray(bArr);
        } else {
            this.LJ.writeInt(-1);
        }
    }

    public C1783490wP2(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new RenamedArrayMap(), new RenamedArrayMap(), new RenamedArrayMap());
    }

    @Override // X.AbstractC1789160wYB
    public final boolean LJII(int i) {
        while (this.LJIIIZ < this.LJI) {
            int i2 = this.LJIIJ;
            if (i2 == i) {
                return true;
            }
            if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            this.LJ.setDataPosition(this.LJIIIZ);
            int i3 = this.LJ.readInt();
            this.LJIIJ = this.LJ.readInt();
            this.LJIIIZ += i3;
        }
        if (this.LJIIJ == i) {
            return true;
        }
        return false;
    }

    public C1783490wP2(Parcel parcel, int i, int i2, String str, RenamedArrayMap<String, Method> renamedArrayMap, RenamedArrayMap<String, Method> renamedArrayMap2, RenamedArrayMap<String, Class> renamedArrayMap3) {
        super(renamedArrayMap, renamedArrayMap2, renamedArrayMap3);
        this.LIZLLL = new SparseIntArray();
        this.LJIIIIZZ = -1;
        this.LJIIJ = -1;
        this.LJ = parcel;
        this.LJFF = i;
        this.LJI = i2;
        this.LJIIIZ = i;
        this.LJII = str;
    }
}
