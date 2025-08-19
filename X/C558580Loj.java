package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Loj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C558580Loj {
    public static final UrlModel LIZIZ(C558590Lok c558590Lok) {
        String str;
        Intrinsics.checkNotNullParameter(c558590Lok, "<this>");
        EncryptUrlModel encryptUrlModelLIZ = LIZ(c558590Lok);
        if (StringExtKt.isNotNullOrEmpty(c558590Lok.LIZIZ())) {
            str = "large";
        } else if (!StringExtKt.isNotNullOrEmpty(c558590Lok.LIZLLL()) && StringExtKt.isNotNullOrEmpty(c558590Lok.LJFF())) {
            str = "";
        } else {
            str = "medium";
        }
        UrlModel urlModelConvert = EncryptUrlModel.convert(encryptUrlModelLIZ, str);
        Intrinsics.checkNotNullExpressionValue(urlModelConvert, "convert(...)");
        return urlModelConvert;
    }

    public static final EncryptUrlModel LIZ(C558590Lok c558590Lok) {
        Intrinsics.checkNotNullParameter(c558590Lok, "<this>");
        EncryptUrlModel encryptUrlModel = new EncryptUrlModel();
        encryptUrlModel.setOid(c558590Lok.LJ());
        encryptUrlModel.setSkey(c558590Lok.LJI());
        encryptUrlModel.setMd5(c558590Lok.LIZJ());
        encryptUrlModel.setThumbUrlList(CollectionsKt__CollectionsJVMKt.listOf(c558590Lok.LJII()));
        encryptUrlModel.setMediumUrlList(CollectionsKt__CollectionsJVMKt.listOf(c558590Lok.LIZLLL()));
        encryptUrlModel.setLargeUrlList(CollectionsKt__CollectionsJVMKt.listOf(c558590Lok.LIZIZ()));
        encryptUrlModel.setOriginUrlList(CollectionsKt__CollectionsJVMKt.listOf(c558590Lok.LJFF()));
        return encryptUrlModel;
    }
}
