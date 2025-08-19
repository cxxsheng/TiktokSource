package X;

import Y.AObjectS507S0100000_28;
import android.text.TextUtils;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.ui.SearchSchoolDialog;

/* renamed from: X.0kXu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1327710kXu implements C08TH {
    public final /* synthetic */ SearchSchoolDialog LIZ;

    public C1327710kXu(SearchSchoolDialog searchSchoolDialog) {
        this.LIZ = searchSchoolDialog;
    }

    public final void LIZ(String str) {
        if (TextUtils.equals(str, this.LIZ.mContext.getString(R.string.__res_0x7f117001))) {
            C1323790kRa.LIZ(this.LIZ.getOwnerActivity(), TokenCert.with("bpea-profile_nearby_school_request_permissions"), new AObjectS507S0100000_28(this, 12));
            return;
        }
        InterfaceC1327740kXx interfaceC1327740kXx = this.LIZ.onSchoolSelectListener;
        if (interfaceC1327740kXx != null) {
            interfaceC1327740kXx.LIZ(str);
        }
        this.LIZ.dismiss();
    }
}
