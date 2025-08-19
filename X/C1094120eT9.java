package X;

import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.share.group.GroupShareQrCodeParams;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eT9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1094120eT9 extends C1094140eTB {
    public final String b;
    public final String c;

    @Override // X.C1094140eTB, com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f1141c8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1094120eT9(String conversationId, String enterFrom) {
        super((String) null, 3);
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.b = conversationId;
        this.c = enterFrom;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public void execute(Context context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C970390bFa.LIZ(this.b);
        String string = sharePackage.getExtras().getString("enter_from", "");
        if (!TextUtils.isEmpty(this.c)) {
            sharePackage.getExtras().putString("enter_from", this.c);
        }
        new QrCodeSharePlatformAction(42, sharePackage, null, GroupShareQrCodeParams.INSTANCE).execute(context, sharePackage);
        String str = C1848800y6N.LIZ;
        String str2 = this.b;
        Intrinsics.checkNotNull(string);
        C1848800y6N.LJJII(str2, string, "qrcode");
    }
}
