package X;

import android.text.TextUtils;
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

/* renamed from: X.03Pv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public abstract class AbstractC881603Pv extends AbstractC8318036r {
    public final C879303Oy b = new C879303Oy();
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
        String strOptString3;
        String strOptString4;
        String strOptString5 = null;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("enter_from");
            strOptString2 = jSONObject.optString("fanta_scene");
            strOptString3 = jSONObject.optString("fe_flag");
        } else {
            strOptString = null;
            strOptString2 = null;
            strOptString3 = null;
        }
        if (!TextUtils.equals(strOptString, "search_middle_page") && !TextUtils.equals(strOptString2, "search_middle_page")) {
            return true;
        }
        if (TextUtils.equals(strOptString3, "lynx")) {
            return false;
        }
        if (jSONObject != null) {
            strOptString5 = jSONObject.optString("from_page");
        }
        if (!Intrinsics.areEqual(strOptString5, "graphic_minidetail") && jSONObject != null && (strOptString4 = jSONObject.optString("is_outer")) != null && !Intrinsics.areEqual(strOptString4, ProfileManager.VERSION) && jSONObject.optInt("item_rank") != 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC8318036r
    public final void LJIIJ(long j, JSONObject jSONObject) {
        String strOptString;
        if (jSONObject == null || (strOptString = jSONObject.optString("group_id")) == null || LJIIJJI(jSONObject) || StringsKt__StringsKt.isBlank(strOptString)) {
            return;
        }
        if (TextUtils.equals(jSONObject.optString("fe_flag"), "lynx")) {
            this.b.LIZIZ = "search_middle_page";
        } else {
            C879303Oy c879303Oy = this.b;
            String strOptString2 = jSONObject.optString("enter_from");
            if (strOptString2 == null) {
                return;
            } else {
                c879303Oy.LIZIZ = strOptString2;
            }
        }
        this.b.LIZJ = strOptString;
        SequenceWorkThread.LIZ(new Runnable() { // from class: X.03Pw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC881603Pv abstractC881603Pv = this.a;
                abstractC881603Pv.a.LIZ(Integer.valueOf(abstractC881603Pv.LJIIL()));
            }
        });
    }
}
