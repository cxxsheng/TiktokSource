package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vNM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1744010vNM<T extends BaseContent> extends MonitorPipeLine<C579520MhP<T>, C579520MhP<T>> {
    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
    public final String LIZIZ() {
        return "image_upload";
    }

    public abstract void LJ(T t2, UrlModel urlModel);

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
    public final Observable LIZLLL(Object obj, final C1847130y3g shareContext) {
        String str;
        final C579520MhP input = (C579520MhP) obj;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        C1724620us5 c1724620us5 = shareContext.LIZ;
        final T t2 = input.LIZ;
        HashMap<String, String> map = new HashMap<>();
        Map<String, String> map2 = c1724620us5.LJIJI;
        if (map2 == null || (str = map2.get("upload_method")) == null) {
            str = "";
        }
        map.put("upload_method", str);
        t2.logParams = map;
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0vNO
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<C579520MhP<T>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                BaseContent baseContent = t2;
                iChatRoomServiceLIZIZ.LLIIIL(baseContent, new C1744020vNN(this, baseContent, it, input, shareContext));
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }
}
