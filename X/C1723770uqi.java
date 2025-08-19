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

/* renamed from: X.0uqi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723770uqi extends AbstractC1718440ui7 {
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
    public C1723770uqi(InputPanelParams params, String str) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJ = str;
        this.LJIIJJI = 31;
        this.LJIIL = R.drawable.im_ic_kol_send_good_channel;
        this.LJIILIIL = R.string.__res_0x7f114951;
    }

    @Override // X.AbstractC1722200uoB
    public final boolean LJII(Context context, Fragment fragment) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = ((C1723800uql) IMPigeonKolSettings.LIZIZ.getValue()).LIZ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("chat_type", this.LIZ.LIZJ());
        jSONObject.put("enter_from", "chat");
        jSONObject.put("conversation_id", this.LIZ.LIZ.getConversationId());
        jSONObject.put("to_user_id", this.LJIIJ);
        C1866710yZG.LJI("chat_goods_click", jSONObject);
        if (strLIZ == null || StringsKt__StringsKt.isBlank(strLIZ)) {
            return false;
        }
        C1726060uuP.LIZIZ(AnonymousClass0286.LIZ(AnonymousClass0286.LIZ(strLIZ, "other_pigeon_uid", this.LJIIJ), "cid", this.LIZ.LIZ.getConversationId()), "send_goods_channel");
        return true;
    }
}
