package X;

import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.internal.ShareStateRecordCache;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yEG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853690yEG extends MonitorPipeLine<C579520MhP<?>, C1847620y4T> {
    public static final C1853690yEG LIZ = new C1853690yEG();

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
    public final String LIZIZ() {
        return "wait_send_resp";
    }

    public static Pair LJ(Message message) {
        String str;
        Map<String, Boolean> map;
        Boolean boolRemove;
        C1724660us9 c1724660us9LIZ = C1743660vMn.LIZ(message);
        if (c1724660us9LIZ instanceof C1724620us5) {
            C1724620us5 c1724620us5 = (C1724620us5) c1724660us9LIZ;
            if (!TextUtils.isEmpty(c1724620us5.LJIILL) && (str = c1724620us5.LJIILL) != null) {
                ShareStateRecordCache shareStateRecordCache = C1853680yEF.LIZ;
                C1853710yEI c1853710yEI = (C1853710yEI) shareStateRecordCache.get((Object) str);
                if (c1853710yEI == null || (map = c1853710yEI.LIZJ) == null || (boolRemove = map.remove(message.getConversationId())) == null) {
                    return null;
                }
                boolean zBooleanValue = boolRemove.booleanValue();
                Map<String, Boolean> map2 = c1853710yEI.LIZJ;
                if (map2 == null || map2.isEmpty()) {
                    shareStateRecordCache.remove((Object) str);
                }
                String itemType = c1853710yEI.LIZ.LIZJ.getItemType();
                String conversationId = message.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                return TuplesKt.to(new C1847620y4T(message, itemType, conversationId, zBooleanValue), c1853710yEI);
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
    public final Observable<C1847620y4T> LIZLLL(C579520MhP<?> input, final C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        Observable<C1847620y4T> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0yEH
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<C1847620y4T> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                C1847130y3g c1847130y3g = shareContext;
                C1853710yEI c1853710yEI = (C1853710yEI) C1853680yEF.LIZ.get((Object) c1847130y3g.LIZIZ);
                if (c1853710yEI == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("process id ");
                    sb.append(c1847130y3g.LIZIZ);
                    sb.append(" not found in stateMap");
                    it.onError(new RuntimeException(StringBuilderCache.release(sb)));
                    return;
                }
                c1853710yEI.LIZIZ = it;
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }
}
