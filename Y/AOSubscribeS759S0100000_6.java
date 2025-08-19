package Y;

import X.C1606010rmm;
import android.content.SharedPreferences;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.LinkMicJsBridgeHelper;
import com.bytedance.android.live.search.impl.search.LiveSearchHistoryManager;
import com.bytedance.android.live.search.impl.search.helper.LiveSearchSPHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes52.dex */
public class AOSubscribeS759S0100000_6 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<JSONArray> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AOSubscribeS759S0100000_6(List list, List<? extends ILinkPlayerInfoBridge> list2) {
        this.$t = list2;
        this.l0 = list;
    }

    public static final void subscribe$0(AOSubscribeS759S0100000_6 aOSubscribeS759S0100000_6, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.onNext(LinkMicJsBridgeHelper.LIZJ((List) aOSubscribeS759S0100000_6.l0));
    }

    public static final void subscribe$1(AOSubscribeS759S0100000_6 aOSubscribeS759S0100000_6, ObservableEmitter emitter) {
        SharedPreferences.Editor editorPutString;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        String curUserId = C1606010rmm.LIZIZ.user().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("search_history");
        sb.append(curUserId);
        String key = StringBuilderCache.release(sb);
        List value = (List) aOSubscribeS759S0100000_6.l0;
        synchronized (LiveSearchHistoryManager.class) {
            Lazy lazy = LiveSearchSPHelper.LIZ;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            SharedPreferences.Editor editor = LiveSearchSPHelper.LIZIZ;
            if (editor != null && (editorPutString = editor.putString(key, GsonProtectorUtils.toJson(GsonHelper.get(), value))) != null) {
                editorPutString.commit();
            }
        }
    }
}
