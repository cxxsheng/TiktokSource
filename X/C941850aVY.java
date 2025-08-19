package X;

/* renamed from: X.0aVY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C941850aVY implements InterfaceC941870aVa {
    public boolean a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final int g;
    public InterfaceC941860aVZ h;

    @Override // com.bytedance.dux.banner.BannerData
    public String getHolderKey() {
        return "PadDuxBannerViewHolder";
    }

    public C941850aVY() {
        this.f = -1;
    }

    @Override // X.InterfaceC941870aVa
    public final void LIZ(InterfaceC941860aVZ interfaceC941860aVZ) {
        this.h = interfaceC941860aVZ;
    }

    public C941850aVY(int i, String str, String str2, String str3, String str4) {
        this.f = -1;
        this.f = i;
        this.e = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public C941850aVY(int i, int i2, String str, String str2, String str3, String str4) {
        this.f = -1;
        this.f = i;
        this.e = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.g = i2;
    }
}
