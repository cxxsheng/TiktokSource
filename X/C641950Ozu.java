package X;

import android.graphics.Bitmap;
import com.bytedance.android.livelinksdk.Client;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ozu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C641950Ozu implements C170S {
    public final Client.RTCWaterMarkRegion a;

    @Override // X.C170S, X.InterfaceC406280Fpf
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public Client.RTCWaterMarkRegion LIZ() {
        return this.a;
    }

    @Override // X.C170S
    public int LJJIL() {
        return LIZ().LJ;
    }

    @Override // X.C170S
    public float getH() {
        return LIZ().LIZLLL;
    }

    @Override // X.C170S
    public float getW() {
        return LIZ().LIZJ;
    }

    @Override // X.C170S
    public float getX() {
        return LIZ().LIZ;
    }

    @Override // X.C170S
    public float getY() {
        return LIZ().LIZIZ;
    }

    @Override // X.C170S
    public Bitmap getImage() {
        Bitmap bitmap = LIZ().LJII;
        Intrinsics.checkNotNullExpressionValue(bitmap, "getImage(...)");
        return bitmap;
    }

    @Override // X.C170S
    public void LJJIIJZLJL(int i) {
        LIZ().LJ = i;
    }

    @Override // X.C170S
    public void setH(float f) {
        LIZ().LIZLLL = f;
    }

    @Override // X.C170S
    public void setW(float f) {
        LIZ().LIZJ = f;
    }

    @Override // X.C170S
    public void setX(float f) {
        LIZ().LIZ = f;
    }

    @Override // X.C170S
    public void setY(float f) {
        LIZ().LIZIZ = f;
    }

    public C641950Ozu(Client.RTCWaterMarkRegion real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }

    @Override // X.C170S
    public void LLIIIJ(Bitmap value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LIZ().LJII = value;
    }
}
