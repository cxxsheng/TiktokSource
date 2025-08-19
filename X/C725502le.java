package X;

import com.google.gson.JsonElement;

/* renamed from: X.02le, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C725502le extends C1GIA {
    public final Object LIZJ;

    @Override // X.C1GIA
    public final boolean LIZIZ(C1GI8 c1gi8) {
        return false;
    }

    public C725502le(JsonElement jsonElement) {
        this.LIZJ = jsonElement;
    }

    @Override // X.C1GIA
    public final void LIZJ(C1GI8 c1gi8) {
        c1gi8.LIZJ = Math.max(c1gi8.LIZJ, this.LIZIZ);
        c1gi8.LJ.add(this);
    }
}
