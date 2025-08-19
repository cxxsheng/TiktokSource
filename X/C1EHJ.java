package X;

import android.text.Editable;
import android.view.View;
import com.ss.android.ugc.aweme.nativetext.NativeTextContentData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.composer.track.TrackingContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EHJ, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EHJ implements C1EHH {
    public final Function2<Boolean, View, Unit> a;
    public final Function1<NativeTextContentData, Unit> b;
    public final C1EHH c;

    @Override // X.InterfaceC1636270sZa
    public final void LIZ(String searchKey) {
        Intrinsics.checkNotNullParameter(searchKey, "searchKey");
        this.c.LIZ(searchKey);
    }

    @Override // X.InterfaceC1636270sZa
    public final void LIZIZ() {
        this.c.LIZIZ();
    }

    @Override // X.C1EHH
    public final Function4<CharSequence, Integer, Integer, Integer, Unit> LIZJ() {
        return this.c.LIZJ();
    }

    @Override // X.C1EHH
    public final Function0<String> LIZLLL() {
        return this.c.LIZLLL();
    }

    @Override // X.C1EHH
    public final Function0<C738400Sr5> LJ() {
        return this.c.LJ();
    }

    @Override // X.InterfaceC1385080m2R
    public final boolean LJFF() {
        return this.c.LJFF();
    }

    @Override // X.C1EHH
    public final Function0<TrackingContext> LJI() {
        return this.c.LJI();
    }

    @Override // X.C1EHH
    public final Function0<Unit> LJII() {
        return this.c.LJII();
    }

    @Override // X.C1EHH
    public final Function0<String> LJIIIIZZ() {
        return this.c.LJIIIIZZ();
    }

    @Override // X.C0U3G
    public final boolean LJIIIZ() {
        return this.c.LJIIIZ();
    }

    @Override // X.C1EHH
    public final Function4<CharSequence, Integer, Integer, Integer, Unit> LJIIJ() {
        return this.c.LJIIJ();
    }

    @Override // X.InterfaceC1636270sZa
    public final void LJIIJJI(boolean z) {
        this.c.LJIIJJI(z);
    }

    @Override // X.InterfaceC1636270sZa
    public final boolean LJIIL() {
        return this.c.LJIIL();
    }

    @Override // X.InterfaceC1636270sZa
    public final boolean LJIILIIL() {
        return this.c.LJIILIIL();
    }

    @Override // X.InterfaceC1636270sZa
    public final int LJIILJJIL() {
        return this.c.LJIILJJIL();
    }

    @Override // X.C1EHH
    public final Function0<Unit> LJIILL() {
        return this.c.LJIILL();
    }

    @Override // X.C1EHH
    public final Function0<String> LJIILLIIL() {
        return this.c.LJIILLIIL();
    }

    @Override // X.C1EHO
    public final void LJIIZILJ(String str) {
        this.c.LJIIZILJ(str);
    }

    @Override // X.C1EHH
    public final Function0<String> LJIJ() {
        return this.c.LJIJ();
    }

    @Override // X.C1EHO
    public final boolean LJIJI() {
        return this.c.LJIJI();
    }

    @Override // X.C1EHO
    public final int LJIJJ() {
        return this.c.LJIJJ();
    }

    @Override // X.C1EHO
    public final void LJIJJLI(boolean z) {
        this.c.LJIJJLI(z);
    }

    @Override // X.C1EHH
    public final Function0<String> LJIL() {
        return this.c.LJIL();
    }

    @Override // X.C1EHO
    public final void LJJ() {
        this.c.LJJ();
    }

    @Override // X.C1EHO
    public final boolean LJJI() {
        return this.c.LJJI();
    }

    @Override // X.C1EHH
    public final Function1<Float, Unit> LJJIFFI() {
        return this.c.LJJIFFI();
    }

    @Override // X.C1EHH
    public final Function1<Integer, Unit> LJJIII() {
        return this.c.LJJIII();
    }

    @Override // X.C1EHH
    public final Function1<Editable, Unit> LJJIIJ() {
        return this.c.LJJIIJ();
    }

    @Override // X.InterfaceC1636270sZa
    public final void LJJIIZ() {
        this.c.LJJIIZ();
    }

    @Override // X.InterfaceC1385060m2P
    public final void LJJJJ(User user) {
        this.c.LJJJJ(user);
    }

    @Override // X.C0U3E
    public final void LJJII(View view, int i, C0U4F c0u4f) {
        this.c.LJJII(view, i, c0u4f);
    }

    public C1EHJ(Function2 backToRecord, Function1 clickNext, C739770StI baseActions) {
        Intrinsics.checkNotNullParameter(backToRecord, "backToRecord");
        Intrinsics.checkNotNullParameter(clickNext, "clickNext");
        Intrinsics.checkNotNullParameter(baseActions, "baseActions");
        this.a = backToRecord;
        this.b = clickNext;
        this.c = baseActions;
    }
}
