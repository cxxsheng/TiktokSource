package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BZ4, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BZ4 extends RecyclerView.Adapter<C0BZ5> {
    public final List<FeedItem> a;
    public final Function2<String, String, Unit> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0BZ4(List<? extends FeedItem> dataList, Function2<? super String, ? super String, Unit> onClick) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.a = dataList;
        this.b = onClick;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3c51, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0BZ5(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
    }

    public final void LLLLIL(int i, Map<String, String> commonParams) {
        String idStr;
        String ownerUserIdString;
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        if (i > 0 && i <= this.a.size()) {
            int i2 = 0;
            do {
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                Room room = this.a.get(i2).getRoom();
                String str = "";
                if (room == null || (idStr = room.getIdStr()) == null) {
                    idStr = "";
                }
                commonParams.put("room_id", idStr);
                Room room2 = this.a.get(i2).getRoom();
                if (room2 != null && (ownerUserIdString = room2.getOwnerUserIdString()) != null) {
                    str = ownerUserIdString;
                }
                commonParams.put("anchor_id", str);
                commonParams.put("is_tablive_guide_card", ProfileManager.VERSION);
                iLiveLoggerLIZLLL.sendLog("livesdk_live_feed_tablive_guide_live_show", commonParams, new Object[0]);
                i2++;
            } while (i2 < i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0192, code lost:
    
        if (4 >= r7.length()) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x019a, code lost:
    
        if (r7.charAt(4) != 8419) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x016a, code lost:
    
        if (r1 < 12954) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x018b, code lost:
    
        if (r1 != 11088) goto L100;
     */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x016d  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r12, int r13) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0BZ4.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
