package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.chatroom.view.PreviewType;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.match.CollectionItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0s64, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1617970s64 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1617960s63 a;
    public final /* synthetic */ int b;

    public RunnableC1617970s64(C1617960s63 c1617960s63, int i) {
        this.a = c1617960s63;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String collectionId;
        CollectionItem collectionItem;
        C1617960s63 c1617960s63 = this.a;
        Map<Integer, C1618030s6A> map = c1617960s63.f;
        int i = this.b;
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            C1618030s6A c1618030s6A = (C1618030s6A) entry.getValue();
            if (iIntValue != c1617960s63.i) {
                c1618030s6A.LIZIZ();
            } else {
                if (c1617960s63.k) {
                    List<CollectionItem> list = c1617960s63.h.d;
                    if (list == null || (collectionItem = (CollectionItem) CollectionsKt___CollectionsKt.getOrNull(list, i)) == null || (collectionId = collectionItem.getCollectionId()) == null) {
                        collectionId = "";
                    }
                    ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                    Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("highlights_group_id", collectionId));
                    C274780Aj3 c274780Aj3 = new C274780Aj3();
                    c274780Aj3.LIZ = "live";
                    c274780Aj3.LJFF = "show";
                    c274780Aj3.LIZIZ = "live_detail";
                    iLiveLoggerLIZLLL.sendLogNoPrefix("sjb_highlights_client_show", mapMutableMapOf, c274780Aj3, Room.class);
                }
                if (c1618030s6A.LJIIIZ == PreviewType.VIDEO) {
                    SimpleMediaView simpleMediaView = c1618030s6A.LIZJ;
                    if (simpleMediaView != null) {
                        simpleMediaView.setLoop(true);
                    }
                    c1618030s6A.LIZ(false);
                }
            }
        }
        C1617960s63 c1617960s632 = this.a;
        if (!c1617960s632.k && TextUtils.isEmpty(c1617960s632.h.c)) {
            C1617960s63 c1617960s633 = this.a;
            if ((c1617960s633.h.getRoom() != null || c1617960s633.h.g != null) && c1617960s633.h.j == null) {
                this.a.LJJ(this.b);
                this.a.k = true;
            }
        }
    }
}
