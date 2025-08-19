package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMPigeonKolSettings;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0uqj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723780uqj extends AbstractC1718440ui7 {
    public final String LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return this.LJIIJJI;
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJ() {
        return this.LJIIL;
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJFF() {
        return this.LJIILIIL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1723780uqj(InputPanelParams params, String str) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJ = str;
        this.LJIIJJI = 32;
        this.LJIIL = R.drawable.im_ic_kol_send_order_channel;
        this.LJIILIIL = R.string.__res_0x7f114956;
    }

    @Override // X.AbstractC1722200uoB
    public final boolean LJII(Context context, Fragment fragment) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZJ = ((C1723800uql) IMPigeonKolSettings.LIZIZ.getValue()).LIZJ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("chat_type", this.LIZ.LIZJ());
        jSONObject.put("enter_from", "chat");
        jSONObject.put("conversation_id", this.LIZ.LIZ.getConversationId());
        jSONObject.put("to_user_id", this.LJIIJ);
        C1866710yZG.LJI("chat_order_click", jSONObject);
        if (strLIZJ == null || StringsKt__StringsKt.isBlank(strLIZJ)) {
            return false;
        }
        C1726060uuP.LIZIZ(AnonymousClass0286.LIZ(AnonymousClass0286.LIZ(strLIZJ, "other_pigeon_uid", this.LJIIJ), "cid", this.LIZ.LIZ.getConversationId()), "send_order_channel");
        return true;
    }
}
