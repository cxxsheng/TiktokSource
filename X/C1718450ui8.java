package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultChatRoomFlavorService;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ui8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718450ui8 extends AbstractC1718440ui7 {
    public final int LJIIJ;

    @Override // X.AbstractC1722200uoB
    public final boolean LJII(Context context, Fragment fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return this.LJIIJ;
    }

    @Override // X.AbstractC1718440ui7
    public final int LJIIJ() {
        if (ABIMExperienceOptPart1.LJFF()) {
            return R.drawable.im_ic_gif_search_new;
        }
        DefaultChatRoomFlavorService.LIZLLL().LIZIZ(this.LIZ);
        return R.drawable.im_ic_im_chat_search_gif;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1718450ui8(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJ = 33;
        this.LJIIIIZZ = false;
    }

    @Override // X.AbstractC1718440ui7
    public final C1718500uiD LJIIIZ(Context context) {
        float f;
        Intrinsics.checkNotNullParameter(context, "context");
        AhaUtil.Companion.getClass();
        if (ABIMExperienceOptPart1.LJFF()) {
            f = 7.0f;
        } else {
            f = 5.0f;
        }
        int iLIZ = C1865690yXc.LIZ(f);
        if (this.LIZ.LIZ.isConsultChat()) {
            return new C1718500uiD(ZoomUtils.LJI(context, 44), ZoomUtils.LJI(context, 44), iLIZ);
        }
        return new C1718500uiD(ZoomUtils.LJI(context, 44), ZoomUtils.LJI(context, 44), iLIZ);
    }

    @Override // X.AbstractC1718440ui7
    public final boolean LJIIIIZZ(String str, Activity activity) {
        boolean z;
        if (str == null || str.length() == 0) {
            return false;
        }
        IMUser singleChatFromUser = this.LIZ.LIZ.getSingleChatFromUser();
        if (singleChatFromUser != null && singleChatFromUser.isEnterprise()) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        if (!this.LIZ.LJIIIIZZ || !z2) {
            return false;
        }
        return true;
    }
}
