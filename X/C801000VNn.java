package X;

import android.content.Context;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.network.transformer.VerifyFaceLiveTransformer;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VNn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C801000VNn {
    public static C1629570sOm LIZIZ(BaseAccountFlowFragment baseAccountFlowFragment, C0VMD request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return NetworkHelper.LJJIII(baseAccountFlowFragment, new VerifyFaceLiveTransformer(request));
    }

    public static Single LIZ(final int i, final int i2, final Context context, final String str, final String str2, final String TAG) {
        Intrinsics.checkNotNullParameter(TAG, "TAG");
        Intrinsics.checkNotNullParameter(context, "context");
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0VNt
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<AbstractC801020VNp> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                String str3 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDetectFaceLiveFinish errCode(");
                sb.append(i);
                sb.append(") httpCode(");
                sb.append(i2);
                sb.append(") errMsg(");
                sb.append(str);
                sb.append(") reqOrderNo(");
                sb.append(str2);
                sb.append(')');
                AccountLog.LIZJ(str3, StringBuilderCache.release(sb));
                if (i == 4999) {
                    AccountLog.LIZJ(TAG, "刷脸界面取消");
                    it.onSuccess(new C801010VNo(Integer.valueOf(i), str));
                    return;
                }
                if (i2 == 50007) {
                    AccountLog.LIZJ(TAG, "刷脸失败已达最大限制");
                    DmtToast.makeNeutralToast(context, R.string.__res_0x7f11b44b).show();
                    it.onSuccess(new C801010VNo(Integer.valueOf(i), "刷脸失败已达最大限制"));
                    return;
                }
                String str4 = str2;
                if (str4 != null && str4.length() != 0) {
                    if (i != 0) {
                        Context context2 = context;
                        String string = str;
                        if (string == null) {
                            string = "";
                        }
                        if (string.length() == 0) {
                            string = context2.getString(R.string.__res_0x7f112c8d);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        }
                        DmtToast.makeNeutralToast(context2, string).show();
                        it.onSuccess(new C801010VNo(Integer.valueOf(i), str));
                        return;
                    }
                    it.onSuccess(new C801030VNq());
                    return;
                }
                AccountLog.LIZJ(TAG, "reqOrderNo is null");
                DmtToast.makeNeutralToast(context, R.string.__res_0x7f116154).show();
                it.onSuccess(new C801010VNo(Integer.valueOf(i), "reqOrderNo is null"));
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }
}
