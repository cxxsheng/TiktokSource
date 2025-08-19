package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.book.book.share.BookSharePackage;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.14UP, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14UP {
    public static BookSharePackage LIZIZ(C1349230l6c c1349230l6c) {
        String strLJ;
        String strLIZJ;
        String strLIZIZ;
        String strLIZ;
        Object objCreateFailure;
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("book");
        C10EY c10ey = c1349230l6c.LIZIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        if (c10ey == null || (strLJ = c10ey.LJ()) == null) {
            strLJ = "";
        }
        builder.getClass();
        builder.LIZJ = strLJ;
        C10EY c10ey2 = c1349230l6c.LIZIZ;
        if (c10ey2 == null || (strLIZJ = c10ey2.LIZJ()) == null) {
            strLIZJ = "";
        }
        builder.LIZLLL = strLIZJ;
        C192270103t c192270103t = c1349230l6c.LJ;
        UrlModel urlModel = null;
        if (c192270103t != null && (strLIZ = c192270103t.LIZ()) != null) {
            try {
                objCreateFailure = new JSONObject(strLIZ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.boo.boo.sha.boo10", "gimex", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("msgType", c192270103t.LIZIZ()), TuplesKt.to("msgContent", objCreateFailure), TuplesKt.to("logExtra", MapsKt__MapsKt.mapOf(TuplesKt.to("book_id", c1349230l6c.LIZ), TuplesKt.to("enter_from", "book_detail"), TuplesKt.to("card_type", "book_card"))))));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            }
        }
        builder.LIZJ("im_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        BookSharePackage bookSharePackage = new BookSharePackage(builder, c1349230l6c);
        Bundle extras = bookSharePackage.getExtras();
        C10EY c10ey3 = c1349230l6c.LIZIZ;
        if (c10ey3 != null && (strLIZIZ = c10ey3.LIZIZ()) != null && !TextUtils.isEmpty(strLIZIZ)) {
            urlModel = new UrlModel();
            ArrayList arrayList = new ArrayList();
            arrayList.add(strLIZIZ);
            urlModel.setUrlList(arrayList);
        }
        extras.putSerializable("video_cover", urlModel);
        return bookSharePackage;
    }

    public static CommandSharePlatformChannel LIZ(BookSharePackage bookSharePackage, IntentChannel intentChannel) {
        return new CommandSharePlatformChannel(54, bookSharePackage, intentChannel, (C20662215mT) null, 24);
    }
}
