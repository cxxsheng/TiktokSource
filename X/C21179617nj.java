package X;

import android.app.Activity;
import com.bytedance.android.livesdkapi.depend.model.wallet.DetailChargeDeal;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.17nj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21179617nj implements InterfaceC21182717oE, C07VH {
    public final InterfaceC1417570msq a;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        this.a.LJIIIIZZ();
    }

    public C21179617nj(InterfaceC1417570msq cjPayService) {
        Intrinsics.checkNotNullParameter(cjPayService, "cjPayService");
        this.a = cjPayService;
    }

    @Override // X.InterfaceC21182717oE
    public final void LJJLIIIJJIZ(Activity activity, C21171417mP c21171417mP, DetailChargeDeal detailChargeDeal) throws JSONException {
        C21168217lt.LIZ(activity, c21171417mP, detailChargeDeal);
    }
}
