package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v7c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1734250v7c extends AbstractC1722200uoB {
    public String LIZIZ;

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return 34;
    }

    @Override // X.AbstractC1722200uoB
    public final int LJ() {
        return 0;
    }

    @Override // X.AbstractC1722200uoB
    public final int LJFF() {
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1734250v7c(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ = "";
    }

    @Override // X.AbstractC1722200uoB
    public final boolean LJII(Context context, Fragment fragment) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        String singleChatFromUserId = this.LIZ.LIZ.getSingleChatFromUserId();
        if (singleChatFromUserId != null) {
            LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
            C1735060v8v c1735060v8v = new C1735060v8v();
            c1735060v8v.LJIILIIL(singleChatFromUserId);
            c1735060v8v.LIZJ(this.LIZIZ);
            C1734970v8m c1734970v8m = new C1734970v8m((String) null, (String) null, 7);
            if (C1748690vUu.LIZ(c1734970v8m.LIZ)) {
                str = c1734970v8m.LIZ;
            } else {
                str = "click_action_bar";
            }
            c1734970v8m.LIZ = str;
            c1734970v8m.LJI = true;
            c1734970v8m.LJ = "chat";
            c1735060v8v.LJI(c1734970v8m);
            c1735060v8v.LJII(new C1382170lxk(false, 2));
            C1735050v8u c1735050v8uLIZ = c1735060v8v.LIZ();
            lightInteractionService.getClass();
            LightInteractionService.LJIILLIIL(c1735050v8uLIZ);
        }
        return true;
    }
}
