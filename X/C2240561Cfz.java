package X;

import android.content.Context;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cfz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2240561Cfz {
    public final Context LIZ;
    public final BaseNotice LIZIZ;
    public final INoticeMobParams LIZJ;

    public final String LIZ(BaseNotice baseNotice) throws Resources.NotFoundException {
        boolean z;
        if (baseNotice != null && baseNotice.getType() == 454) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C2242301Cin interactiveGeneralNoticeStruct = baseNotice.getInteractiveGeneralNoticeStruct();
            if (interactiveGeneralNoticeStruct != null && interactiveGeneralNoticeStruct.LJJIIZ() == 1) {
                String string = this.LIZ.getResources().getString(R.string.__res_0x7f110bb8);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            C2242301Cin interactiveGeneralNoticeStruct2 = baseNotice.getInteractiveGeneralNoticeStruct();
            if (interactiveGeneralNoticeStruct2 != null && interactiveGeneralNoticeStruct2.LJJIIZ() == 2) {
                String string2 = this.LIZ.getResources().getString(R.string.__res_0x7f110bca);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }
            return "";
        }
        if (C2240661Cg9.LJIILIIL(baseNotice)) {
            String string3 = this.LIZ.getResources().getString(R.string.__res_0x7f110b8c);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        if (C2240661Cg9.LJIILL(baseNotice)) {
            String string4 = this.LIZ.getResources().getString(R.string.__res_0x7f110bc9);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        }
        if (baseNotice != null) {
            if (baseNotice.getType() == 460) {
                String string5 = this.LIZ.getResources().getString(R.string.__res_0x7f110b5f);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                return string5;
            }
            if (baseNotice.getType() == 523) {
                String string6 = this.LIZ.getResources().getString(R.string.__res_0x7f110bc2);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                return string6;
            }
            return "";
        }
        return "";
    }

    public C2240561Cfz(Context context, BaseNotice baseNotice, INoticeMobParams iNoticeMobParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = baseNotice;
        this.LIZJ = iNoticeMobParams;
    }
}
