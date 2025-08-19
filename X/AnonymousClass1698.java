package X;

import Y.AObjectS179S0100000_42;
import android.app.Activity;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.anchor.IEvent;
import com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2;
import com.ss.android.ugc.aweme.poi.anchor.v2.category.CategoryEventHelperV2;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtilsV2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1698, reason: invalid class name */
/* loaded from: classes38.dex */
public abstract class AnonymousClass1698 extends BaseAnchorV2<AnonymousClass1689<C16A6>, C207709169o, CategoryEventHelperV2> {
    public final Activity A;
    public AObjectS179S0100000_42 B;

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final void LJJIJIIJIL() {
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final void LJJIJIL() {
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final C16B1 LJJIL() {
        return new C207709169o(this.d);
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final IEvent LJIILL() {
        return new CategoryEventHelperV2(LJJI());
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    public void onDestroyView() {
        super.onDestroyView();
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1699
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass1698 anonymousClass1698 = this.a;
                AObjectS179S0100000_42 aObjectS179S0100000_42 = anonymousClass1698.B;
                if (aObjectS179S0100000_42 != null) {
                    anonymousClass1698.LJJI().j.removeObserver(aObjectS179S0100000_42);
                }
                this.a.B = null;
            }
        });
        LJJ().reset();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass1698(ViewGroup parent, Activity activity, String str) {
        super(parent, str);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.A = activity;
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    public void LJIIJ(Aweme aweme, JSONObject jSONObject, C1025120cfr c1025120cfr) {
        super.LJIIJ(aweme, jSONObject, c1025120cfr);
        if (this.B == null) {
            if (this.A instanceof LifecycleOwner) {
                AObjectS179S0100000_42 aObjectS179S0100000_42 = new AObjectS179S0100000_42(this, 126);
                LJJI().j.observe((LifecycleOwner) this.A, aObjectS179S0100000_42);
                this.B = aObjectS179S0100000_42;
            } else {
                PoiMobUtilsV2.LJIIL(this.b, 2160, this.k, "CategoryAnchor.prepare");
                throw new IllegalStateException("host activity must be a lifecycle");
            }
        }
        C207709169o c207709169oLJJI = LJJI();
        String str = this.b;
        if (str == null) {
            str = "";
        }
        c207709169oLJJI.al1(aweme, str, jSONObject);
        C16XP.LIZ();
        C1523430pda.LIZ.LIZLLL();
    }
}
