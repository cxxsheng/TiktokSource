package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.account.business.experiment.AccountOneKeyLoginConflictInterceptExp;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.OneKeyLoginTransformer;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.OneKeyLoginTransformer$subscribe$oneKeyLoginAdapter$1;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginUtils;

/* renamed from: X.0Uzd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794660Uzd implements C0VIV {
    public final /* synthetic */ OneKeyLoginTransformer LIZ;
    public final /* synthetic */ AbstractC794690Uzg LIZIZ;

    @Override // X.C0VIV
    public final void LJ(C0V1C c0v1c) {
        this.LIZIZ.LJ(c0v1c);
    }

    @Override // X.C0VIV
    public final void LIZ(Bundle bundle) {
        String string;
        if (AccountOneKeyLoginConflictInterceptExp.LIZ()) {
            if (bundle != null) {
                string = bundle.getString("security_phone");
            } else {
                string = null;
            }
            if (!OneKeyLoginUtils.LIZLLL(this.LIZ.LIZLLL.getMobile(), string)) {
                LJ(new C0V1C("invalid mobile"));
                return;
            }
        }
        this.LIZIZ.LIZ(bundle);
    }

    public C794660Uzd(OneKeyLoginTransformer$subscribe$oneKeyLoginAdapter$1 oneKeyLoginTransformer$subscribe$oneKeyLoginAdapter$1, OneKeyLoginTransformer oneKeyLoginTransformer) {
        this.LIZ = oneKeyLoginTransformer;
        this.LIZIZ = oneKeyLoginTransformer$subscribe$oneKeyLoginAdapter$1;
    }
}
