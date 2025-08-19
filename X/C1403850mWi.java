package X;

import Y.AObjectS166S0100000_29;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.closefriends.CloseUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mWi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403850mWi extends AbstractC1403370mVw implements Observer<Pair<? extends String, ? extends C1405530mZQ>> {
    public final AObjectS166S0100000_29 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1403850mWi(C1405340mZ7 mExtHelper) {
        super(mExtHelper);
        Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
        this.e = new AObjectS166S0100000_29(this, 87);
    }

    @Override // X.AbstractC1403370mVw
    public final void LLI(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        InterfaceC1403840mWh interfaceC1403840mWhLIZ = LIZ();
        interfaceC1403840mWhLIZ.LJIJ().observe(lifecycleOwner, this);
        interfaceC1403840mWhLIZ.LJIJJ().observe(lifecycleOwner, this.e);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String str;
        Pair pair = (Pair) obj;
        if (pair != null && (str = (String) pair.getFirst()) != null) {
            C1405530mZQ c1405530mZQ = (C1405530mZQ) pair.getSecond();
            if (TextUtils.equals(str, "TopListDataNode") && LIZ().LJFF(str) == 1) {
                List<Aweme> listLIZ = c1405530mZQ.LIZ();
                if ((listLIZ == null || listLIZ.isEmpty()) && !c1405530mZQ.LIZIZ() && !CloseUtils.LIZLLL(LJIIJ().getEnterFrom())) {
                    String enterFrom = LJIIJ().getEnterFrom();
                    if (C8284035j.LIZ()) {
                        if (TextUtils.equals(enterFrom, "message_circle") || TextUtils.equals(enterFrom, "homepage_familiar_circle")) {
                            EventBusWrapper.post(new C1407020mbp(5, null));
                        }
                    }
                }
            }
        }
    }
}
