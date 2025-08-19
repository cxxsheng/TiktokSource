package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.teen.discovery.model.BallBlock;
import com.ss.android.ugc.aweme.teen.discovery.model.TeenBallSquareInfo;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k0l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307160k0l extends AbstractC1306360jzT {
    public final String d;
    public final BulletContainerView e;
    public TeenBallSquareInfo f;

    @Override // X.AbstractC1306360jzT
    public final void LJJIL() {
        int size;
        TeenBallSquareInfo teenBallSquareInfo = this.f;
        if (teenBallSquareInfo != null) {
            List<BallBlock> itemList = teenBallSquareInfo.getItemList();
            if (itemList != null) {
                size = itemList.size();
            } else {
                size = 0;
            }
            String enterMethod = this.a.getEnterMethod();
            List<BallBlock> itemList2 = teenBallSquareInfo.getItemList();
            if (itemList2 != null) {
                int i = 0;
                for (Object obj : itemList2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    BallBlock ballBlock = (BallBlock) obj;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("album_index_id", ballBlock.getResourceId());
                    eventMapBuilderNewBuilder.appendParam("album_index_name", ballBlock.getTitle());
                    eventMapBuilderNewBuilder.appendParam("show_type", "");
                    eventMapBuilderNewBuilder.appendParam("channel_id", teenBallSquareInfo.getChannelId());
                    eventMapBuilderNewBuilder.appendParam("channel_title", teenBallSquareInfo.getChannelName());
                    eventMapBuilderNewBuilder.appendParam("rank", i);
                    eventMapBuilderNewBuilder.appendParam("index_cnt", size);
                    if (enterMethod.length() > 0) {
                        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
                    }
                    C1298460jmj c1298460jmj = C1298460jmj.LIZ;
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    c1298460jmj.onEvent("teen_album_index_show", mapBuilder);
                    i = i2;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1307160k0l(View rootView, InterfaceC1306350jzS fragmentContext) {
        String str;
        super(rootView, fragmentContext);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(fragmentContext, "fragmentContext");
        if (C1532060prV.LJFF()) {
            str = "https://tosv.byted.org/obj/gecko-internal/10732/gecko/resource/ky_fe_discovery_lynx/lynx/kyApp/components/BallSquare/template.js";
        } else {
            str = "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10731/gecko/resource/ky_fe_discovery_lynx/lynx/kyApp/components/BallSquare/template.js";
        }
        this.d = str;
        this.e = (BulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.z63);
    }
}
