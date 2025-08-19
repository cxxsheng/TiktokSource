package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.operators.OperatorConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.03Q6, reason: invalid class name */
/* loaded from: classes12.dex */
public abstract class C03Q6 extends AbstractC8318036r {
    public final C03P5 b = new C03P5();
    public final String c = "user_act2";

    public abstract int LJIIL();

    @Override // X.InterfaceC886503Rs
    public final InterfaceC885603Rj LJI() {
        return this.b;
    }

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return this.c;
    }

    @Override // X.AbstractC886003Rn, X.InterfaceC886503Rs
    public final List<OperatorConfig> LJIIIIZZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf(String.valueOf(LJIIL()))), new OperatorConfig("or", null)});
    }

    public boolean LJIIJJI(JSONObject jSONObject) {
        String strOptString;
        String strOptString2;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("from_page");
        } else {
            strOptString = null;
        }
        if (Intrinsics.areEqual(strOptString, "graphic_minidetail") || jSONObject == null || (strOptString2 = jSONObject.optString("is_outer")) == null || Intrinsics.areEqual(strOptString2, ProfileManager.VERSION) || jSONObject.optInt("item_rank") == 1) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC8318036r
    public final void LJIIJ(long j, JSONObject jSONObject) {
        String strOptString;
        String strLIZ = C03QE.LIZ(jSONObject);
        if (strLIZ == null || !C03QE.LIZIZ(strLIZ) || LJIIJJI(jSONObject) || jSONObject == null || (strOptString = jSONObject.optString("group_id")) == null || StringsKt__StringsKt.isBlank(strOptString)) {
            return;
        }
        C03P5 c03p5 = this.b;
        c03p5.LIZIZ = strLIZ;
        c03p5.LIZJ = strOptString;
        SequenceWorkThread.LIZ(new Runnable() { // from class: X.03QD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C03Q6 c03q6 = this.a;
                c03q6.a.LIZ(Integer.valueOf(c03q6.LJIIL()));
            }
        });
    }
}
