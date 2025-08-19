package Y;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.live.hostbusiness.QrDailyChannel;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiGetPresetDataMethod;
import com.ss.android.ugc.aweme.poi.data.PoiCommentImage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class AContinuationS15S0500000_12 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$0(AContinuationS15S0500000_12 aContinuationS15S0500000_12, final Task task) {
        String enterFrom;
        if (!AccountProxyService.userService().isLogin()) {
            Context context = (Context) aContinuationS15S0500000_12.l0;
            ShareParams shareParams = (ShareParams) ((Ref.ObjectRef) aContinuationS15S0500000_12.l1).element;
            if (shareParams == null || (enterFrom = shareParams.getEnterFrom()) == null) {
                enterFrom = "";
            }
            final QrDailyChannel qrDailyChannel = (QrDailyChannel) aContinuationS15S0500000_12.l2;
            final Context context2 = (Context) aContinuationS15S0500000_12.l0;
            final Bitmap bitmap = (Bitmap) aContinuationS15S0500000_12.l3;
            final Ref.ObjectRef objectRef = (Ref.ObjectRef) aContinuationS15S0500000_12.l1;
            final Function1 function1 = (Function1) aContinuationS15S0500000_12.l4;
            AccountProxyService.showLogin(context, enterFrom, "click_shareim_button", null, new AccountProxyService.OnLoginCallback() { // from class: X.0LDT
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    QrDailyChannel qrDailyChannel2 = qrDailyChannel;
                    Context context3 = context2;
                    Bitmap bitmap2 = bitmap;
                    Task<String> task2 = task;
                    Intrinsics.checkNotNull(task2);
                    qrDailyChannel2.LJIIIIZZ(context3, bitmap2, task2, objectRef.element, function1);
                }
            });
        } else {
            QrDailyChannel qrDailyChannel2 = (QrDailyChannel) aContinuationS15S0500000_12.l2;
            Context context3 = (Context) aContinuationS15S0500000_12.l0;
            Bitmap bitmap2 = (Bitmap) aContinuationS15S0500000_12.l3;
            Intrinsics.checkNotNull(task);
            qrDailyChannel2.LJIIIIZZ(context3, bitmap2, task, (ShareParams) ((Ref.ObjectRef) aContinuationS15S0500000_12.l1).element, (Function1) aContinuationS15S0500000_12.l4);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS15S0500000_12 aContinuationS15S0500000_12, Task task) {
        PoiCommentImage poiCommentImage;
        String str;
        List list = (List) task.getResult();
        if (list == null) {
            return null;
        }
        ArrayList arrayList = (ArrayList) aContinuationS15S0500000_12.l0;
        ArrayList arrayList2 = (ArrayList) aContinuationS15S0500000_12.l1;
        XPoiGetPresetDataMethod xPoiGetPresetDataMethod = (XPoiGetPresetDataMethod) aContinuationS15S0500000_12.l2;
        List list2 = (List) aContinuationS15S0500000_12.l3;
        List list3 = (List) aContinuationS15S0500000_12.l4;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str2 = (String) obj;
            if (i >= 0 && i < arrayList.size() && (poiCommentImage = (PoiCommentImage) arrayList.get(i)) != null) {
                if (i >= 0 && i < arrayList2.size()) {
                    str = (String) arrayList2.get(i);
                } else {
                    str = "";
                }
                Intrinsics.checkNotNull(str);
                if (str.length() == 0) {
                    ((ArrayList) xPoiGetPresetDataMethod.e).add(poiCommentImage);
                }
                xPoiGetPresetDataMethod.getClass();
                list2.add(XPoiGetPresetDataMethod.LJI(poiCommentImage, i, str, str2));
                list3.add(XPoiGetPresetDataMethod.LJ(str, poiCommentImage, str2));
            }
            i = i2;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AContinuationS15S0500000_12(Object obj, Context context, Ref.ObjectRef<ShareParams> objectRef, QrDailyChannel qrDailyChannel, Bitmap bitmap, Function1<? super Boolean, Unit> function1) {
        this.$t = function1;
        this.l0 = obj;
        this.l1 = context;
        this.l2 = objectRef;
        this.l3 = qrDailyChannel;
        this.l4 = bitmap;
    }
}
