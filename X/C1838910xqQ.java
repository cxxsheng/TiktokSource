package X;

import android.content.Context;
import com.ss.android.ugc.aweme.im.group.impl.business.create.config.exp.IMCreateGroupShareQrcodeExp;
import com.ss.android.ugc.aweme.im.group.impl.business.create.config.exp.IMCreateGroupShareQrcodeExpWhiteList;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0xqQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1838910xqQ {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context, ShareParams shareParams, CreateGroupParams createGroupParams, ChatEnterParams chatEnterParams, Function0 dismissCaller) {
        SharePackage sharePackage;
        String string;
        String string2;
        Map map;
        List list;
        Map map2;
        List list2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dismissCaller, "dismissCaller");
        if (shareParams != null) {
            sharePackage = shareParams.c;
        } else {
            sharePackage = null;
        }
        if (sharePackage == null || (string = sharePackage.getExtras().getString("enter_from")) == null || (string2 = sharePackage.getExtras().getString("enter_method")) == null) {
            return false;
        }
        if ((!StringsKt__StringsJVMKt.startsWith$default(string, "homepage", false, 2, null) && ((map2 = (Map) ((Map) IMCreateGroupShareQrcodeExpWhiteList.LIZJ.getValue()).get("qrCode")) == null || (list2 = (List) map2.get("enter_from_white_list")) == null || !list2.contains(string))) || (map = (Map) ((Map) IMCreateGroupShareQrcodeExpWhiteList.LIZJ.getValue()).get("qrCode")) == null || (list = (List) map.get("enter_method_white_list")) == null || !list.contains(string2) || !Intrinsics.areEqual(sharePackage.getItemType(), "aweme") || ((Number) IMCreateGroupShareQrcodeExp.LIZ.getValue()).intValue() == 0) {
            return false;
        }
        C1838840xqJ.LIZIZ.LJI().LJIIIZ(context, shareParams, createGroupParams, chatEnterParams, dismissCaller);
        return true;
    }
}
