package com.bytedance.android.annie.scheme.vo.refactor;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.annie.scheme.vo.refactor.HybridKitType;
import com.bytedance.android.annie.scheme.vo.refactor.HybridSchemaParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class HybridSchemaParam implements Parcelable {
    public static final Parcelable.Creator<HybridSchemaParam> CREATOR = new Parcelable.Creator<HybridSchemaParam>() { // from class: X.0q1u
        @Override // android.os.Parcelable.Creator
        public final HybridSchemaParam[] newArray(int i) {
            return new HybridSchemaParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final HybridSchemaParam createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            boolean z9;
            boolean z10;
            Boolean boolValueOf;
            boolean z11;
            Integer numValueOf;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            boolean z16;
            boolean z17;
            boolean z18;
            boolean z19;
            boolean z20;
            boolean z21;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            HybridKitType hybridKitTypeValueOf = HybridKitType.valueOf(parcel.readString());
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (parcel.readInt() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            String string4 = parcel.readString();
            if (parcel.readInt() != 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            int i = parcel.readInt();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            if (parcel.readInt() != 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (parcel.readInt() != 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            Integer numValueOf2 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolValueOf = Boolean.valueOf(z10);
            }
            if (parcel.readInt() != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            String string9 = parcel.readString();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (parcel.readInt() != 0) {
                z13 = true;
            } else {
                z13 = false;
            }
            String string10 = parcel.readString();
            int i4 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (parcel.readInt() != 0) {
                z15 = true;
            } else {
                z15 = false;
            }
            int i5 = parcel.readInt();
            int i6 = parcel.readInt();
            String string11 = parcel.readString();
            if (parcel.readInt() != 0) {
                z16 = true;
            } else {
                z16 = false;
            }
            if (parcel.readInt() != 0) {
                z17 = true;
            } else {
                z17 = false;
            }
            int i7 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z18 = true;
            } else {
                z18 = false;
            }
            String string12 = parcel.readString();
            if (parcel.readInt() != 0) {
                z19 = true;
            } else {
                z19 = false;
            }
            if (parcel.readInt() != 0) {
                z20 = true;
            } else {
                z20 = false;
            }
            if (parcel.readInt() != 0) {
                z21 = true;
            } else {
                z21 = false;
            }
            return new HybridSchemaParam(hybridKitTypeValueOf, string, string2, string3, z, z2, z3, z4, z5, z6, string4, z7, i, string5, string6, z8, z9, boolValueOf, z11, string7, string8, numValueOf, numValueOf2, string9, i2, i3, z12, z13, string10, i4, z14, z15, i5, i6, string11, z16, z17, i7, z18, string12, z19, z20, z21);
        }
    };
    public final boolean A;
    public final boolean B;
    public final String C;
    public int D;
    public final boolean E;
    public final boolean F;
    public final int G;
    public final int H;
    public final String I;

    /* renamed from: J, reason: collision with root package name */
    public final boolean f5266J;
    public final boolean K;
    public final int L;
    public final boolean M;
    public final String N;

    /* renamed from: O, reason: collision with root package name */
    public final boolean f5267O;
    public final boolean P;
    public final boolean Q;
    public HybridKitType a;
    public String b;
    public String c;
    public final String d;
    public final boolean e;
    public boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final String k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final int f5268m;
    public final String n;
    public final String o;
    public final boolean p;
    public final boolean q;
    public final Boolean r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final String f5269t;
    public final String u;
    public final Integer v;
    public final Integer w;
    public final String x;
    public int y;
    public final int z;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.a.name());
        out.writeString(this.b);
        out.writeString(this.c);
        out.writeString(this.d);
        out.writeInt(this.e ? 1 : 0);
        out.writeInt(this.f ? 1 : 0);
        out.writeInt(this.g ? 1 : 0);
        out.writeInt(this.h ? 1 : 0);
        out.writeInt(this.i ? 1 : 0);
        out.writeInt(this.j ? 1 : 0);
        out.writeString(this.k);
        out.writeInt(this.l ? 1 : 0);
        out.writeInt(this.f5268m);
        out.writeString(this.n);
        out.writeString(this.o);
        out.writeInt(this.p ? 1 : 0);
        out.writeInt(this.q ? 1 : 0);
        Boolean bool = this.r;
        if (bool == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(bool.booleanValue() ? 1 : 0);
        }
        out.writeInt(this.s ? 1 : 0);
        out.writeString(this.f5269t);
        out.writeString(this.u);
        Integer num = this.v;
        if (num == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(num.intValue());
        }
        Integer num2 = this.w;
        if (num2 == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(num2.intValue());
        }
        out.writeString(this.x);
        out.writeInt(this.y);
        out.writeInt(this.z);
        out.writeInt(this.A ? 1 : 0);
        out.writeInt(this.B ? 1 : 0);
        out.writeString(this.C);
        out.writeInt(this.D);
        out.writeInt(this.E ? 1 : 0);
        out.writeInt(this.F ? 1 : 0);
        out.writeInt(this.G);
        out.writeInt(this.H);
        out.writeString(this.I);
        out.writeInt(this.f5266J ? 1 : 0);
        out.writeInt(this.K ? 1 : 0);
        out.writeInt(this.L);
        out.writeInt(this.M ? 1 : 0);
        out.writeString(this.N);
        out.writeInt(this.f5267O ? 1 : 0);
        out.writeInt(this.P ? 1 : 0);
        out.writeInt(this.Q ? 1 : 0);
    }

    public final String getUrl() {
        return this.b;
    }

    public HybridSchemaParam() {
        this(HybridKitType.WEB, "", "", "hybridkit_default_bid", false, false, false, false, false, false, null, false, 1, "", "", false, false, null, false, "default_lynx_group", "", null, null, "", -1, -1, false, true, "", 0, true, false, 0, -1, "", false, false, 0, false, "", false, true, false);
    }

    public HybridSchemaParam(HybridKitType engineType, String url, String fallbackUrl, String bid, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str, boolean z7, int i, String bundle, String channel, boolean z8, boolean z9, Boolean bool, boolean z10, String group, String initialData, Integer num, Integer num2, String preloadFonts, int i2, int i3, boolean z11, boolean z12, String surl, int i4, boolean z13, boolean z14, int i5, int i6, String secLinkScene, boolean z15, boolean z16, int i7, boolean z17, String preloadSettingsKeys, boolean z18, boolean z19, boolean z20) {
        Intrinsics.checkNotNullParameter(engineType, "engineType");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fallbackUrl, "fallbackUrl");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(initialData, "initialData");
        Intrinsics.checkNotNullParameter(preloadFonts, "preloadFonts");
        Intrinsics.checkNotNullParameter(surl, "surl");
        Intrinsics.checkNotNullParameter(secLinkScene, "secLinkScene");
        Intrinsics.checkNotNullParameter(preloadSettingsKeys, "preloadSettingsKeys");
        this.a = engineType;
        this.b = url;
        this.c = fallbackUrl;
        this.d = bid;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = z4;
        this.i = z5;
        this.j = z6;
        this.k = str;
        this.l = z7;
        this.f5268m = i;
        this.n = bundle;
        this.o = channel;
        this.p = z8;
        this.q = z9;
        this.r = bool;
        this.s = z10;
        this.f5269t = group;
        this.u = initialData;
        this.v = num;
        this.w = num2;
        this.x = preloadFonts;
        this.y = i2;
        this.z = i3;
        this.A = z11;
        this.B = z12;
        this.C = surl;
        this.D = i4;
        this.E = z13;
        this.F = z14;
        this.G = i5;
        this.H = i6;
        this.I = secLinkScene;
        this.f5266J = z15;
        this.K = z16;
        this.L = i7;
        this.M = z17;
        this.N = preloadSettingsKeys;
        this.f5267O = z18;
        this.P = z19;
        this.Q = z20;
    }
}
