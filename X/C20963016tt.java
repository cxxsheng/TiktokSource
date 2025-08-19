package X;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16tt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20963016tt implements InterfaceC1487800oi7 {
    public int LJ;
    public Bundle LJI;
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJFF = "";

    @Override // X.InterfaceC1487800oi7
    public final String getActionType() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1487800oi7
    public final Bundle getBundle() {
        return this.LJI;
    }

    @Override // X.InterfaceC1487800oi7
    public final String getEnterFrom() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1487800oi7
    public final int getFromType() {
        return this.LJ;
    }

    @Override // X.InterfaceC1487800oi7
    public final String getImageUrl() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1487800oi7
    public final String getMessage() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1487800oi7
    public final String getSource() {
        return this.LIZJ;
    }

    public C20963016tt() {
        Bundle EMPTY = Bundle.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        this.LJI = EMPTY;
    }

    @Override // X.InterfaceC1487800oi7
    public final void LIZ(int i) {
        this.LJ = i;
    }

    @Override // X.InterfaceC1487800oi7
    public final void setActionType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    @Override // X.InterfaceC1487800oi7
    public final void setBundle(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<set-?>");
        this.LJI = bundle;
    }

    @Override // X.InterfaceC1487800oi7
    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    @Override // X.InterfaceC1487800oi7
    public final void setImageUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJFF = str;
    }

    @Override // X.InterfaceC1487800oi7
    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    @Override // X.InterfaceC1487800oi7
    public final void setSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }
}
