package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.ss.android.ad.applinksdk.model.AppLinkResult;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* renamed from: X.12Vm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19808712Vm {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZJ(C19807512Va nativeAppLinkModel) throws JSONException {
        Intrinsics.checkNotNullParameter(nativeAppLinkModel, "nativeAppLinkModel");
        String str = nativeAppLinkModel.LIZLLL.LJFF;
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "__back_url__", false, 2, (Object) null)) {
            String str2 = nativeAppLinkModel.LIZLLL.LJFF;
            Intrinsics.checkNotNull(str2);
            Uri.Builder builderBuildUpon = Uri.parse(nativeAppLinkModel.LIZLLL.LJII).buildUpon();
            builderBuildUpon.appendQueryParameter("cid", String.valueOf(nativeAppLinkModel.LIZJ));
            String string = builderBuildUpon.toString();
            Intrinsics.checkNotNullExpressionValue(string, "backUrlBuilder.toString()");
            if (string.length() == 0) {
                C19808612Vl.LJFF("backUrl is null", nativeAppLinkModel);
                return str2;
            }
            String strEncode = Uri.encode(string);
            Intrinsics.checkNotNullExpressionValue(strEncode, "encode(backUrl)");
            return StringsKt__StringsJVMKt.replace$default(str2, "__back_url__", strEncode, false, 4, (Object) null);
        }
        C19808612Vl.LJFF("backUrlHolder not exist", nativeAppLinkModel);
        return nativeAppLinkModel.LIZLLL.LJFF;
    }

    public static AppLinkResult LIZIZ(String str, Context context, C19807512Va c19807512Va) {
        Intent intent;
        int i = c19807512Va.LIZLLL.LJIJJ;
        if (str == null) {
            intent = null;
        } else {
            Uri uri = Uri.parse(str);
            intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.addFlags(i);
            intent.putExtra("open_url", str);
            intent.putExtra("start_only_for_android", true);
        }
        return LIZ(context, intent, c19807512Va);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ad.applinksdk.model.AppLinkResult LIZ(android.content.Context r13, android.content.Intent r14, X.C19807512Va r15) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19808712Vm.LIZ(android.content.Context, android.content.Intent, X.12Va):com.ss.android.ad.applinksdk.model.AppLinkResult");
    }
}
