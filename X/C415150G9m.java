package X;

import android.net.Uri;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.smartverify.VerifyBusiness;
import com.bytedance.ies.ugc.aweme.smartverify.VerifyBusiness$submitSmartVerify$1;
import com.bytedance.ies.ugc.aweme.smartverify.VerifyConfig;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* renamed from: X.0G9m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C415150G9m extends AbstractC1335600kkd implements InterfaceC415160G9n {
    public static final C415150G9m LJFF = new C415150G9m();

    @Override // X.InterfaceC415160G9n
    public final void LIZ(Function1<? super AbstractC1335600kkd, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (!((Boolean) VerifyConfig.LIZ.getValue()).booleanValue()) {
            return;
        }
        block.invoke(this);
    }

    @Override // X.AbstractC1335600kkd
    public final JSONObject LIZIZ(String str) {
        List listFilterNotNull;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        String scheme = uri.getScheme();
        String authority = uri.getAuthority();
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments != null) {
            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(pathSegments);
        } else {
            listFilterNotNull = null;
        }
        return CommonUtilsKt.LJJIIJ(new C5728025b(scheme, authority, listFilterNotNull, CommonUtilsKt.LJIIJJI(uri)));
    }

    @Override // X.AbstractC1335600kkd
    public final void LIZJ(String scene, JSONObject param) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(param, "param");
        VerifyBusiness.LIZ.getClass();
        if (!((Boolean) VerifyConfig.LIZ.getValue()).booleanValue()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) VerifyBusiness.LIZIZ.getValue(), null, null, new VerifyBusiness$submitSmartVerify$1(scene, param, null), 3, null);
    }
}
