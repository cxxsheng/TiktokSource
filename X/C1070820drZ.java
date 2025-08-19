package X;

import android.graphics.drawable.GradientDrawable;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.experiment.CommentImagePublishAwemeConfig;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeActionBarStruct;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0drZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070820drZ {
    public static final /* synthetic */ int LIZ = 0;

    public static GradientDrawable LIZIZ(String str) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        sb.append(str);
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb)));
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 12.0f));
        return gradientDrawable;
    }

    @JvmStatic
    public static final boolean LIZ(C1070830dra param) {
        Comment commentLIZJ;
        C2242301Cin c2242301Cin;
        List<NoticeActionBarStruct> listLIZ;
        NoticeActionBarStruct noticeActionBarStruct;
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(param, "param");
        BaseNotice baseNotice = param.LIZ;
        if (baseNotice == null || (commentLIZJ = C2242311Cio.LIZJ(baseNotice)) == null || (c2242301Cin = param.LIZIZ) == null || (listLIZ = c2242301Cin.LIZ()) == null || (noticeActionBarStruct = (NoticeActionBarStruct) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0)) == null || noticeActionBarStruct.getActionBarType() != 2) {
            return false;
        }
        List<String> list = param.LIZJ;
        if (list != null && list.contains(param.LIZ.getNid())) {
            return true;
        }
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("digg_image_publish_frequency_cid", 1);
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("digg_image_publish_frequency_day", 1);
        int i = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getInt(commentLIZJ.getCid(), 0);
        Integer numLJIIIZ = CommentImagePublishAwemeConfig.LIZ().LJIIIZ();
        if (numLJIIIZ != null) {
            iIntValue = numLJIIIZ.intValue();
        } else {
            iIntValue = 1;
        }
        if (i < iIntValue) {
            int i2 = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.getInt("number", 0);
            Integer numLJIIJ = CommentImagePublishAwemeConfig.LIZ().LJIIJ();
            if (numLJIIJ != null) {
                iIntValue2 = numLJIIJ.intValue();
            } else {
                iIntValue2 = 3;
            }
            if (i2 < iIntValue2) {
                return true;
            }
            if (System.currentTimeMillis() - kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.getLong("time", 0L) > 86400000) {
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.storeInt("number", 0);
                return true;
            }
        }
        return false;
    }
}
