package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.core.event.DetailPageState;
import com.ss.android.ugc.aweme.feed.core.event.EntryName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.19fa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21638719fa extends C21638819fb {
    public final Integer[] LJFF = {2, 3, 1002, 1003, 4, 14};

    public final void LIZIZ(DetailPageState detailPageState) {
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        InterfaceC21638619fZ interfaceC21638619fZ = this.LIZ;
        Aweme awemeLLJILJIL = null;
        if (interfaceC21638619fZ != null) {
            awemeLLJILJIL = interfaceC21638619fZ.LLJILJIL();
        }
        if ((awemeLLJILJIL instanceof Aweme) && awemeLLJILJIL != null && (commonAnchorStruct = awemeLLJILJIL.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null) {
            int i = commonAnchorBasicInfoStruct.type;
            if (detailPageState == null) {
                if (ArraysKt___ArraysKt.contains(this.LJFF, Integer.valueOf(i))) {
                    detailPageState = DetailPageState.OPEN_EVENT;
                } else {
                    detailPageState = DetailPageState.OPEN_LIFECYCLE_CLICK;
                }
            }
            LIZJ(detailPageState);
        }
    }

    public final void LIZJ(DetailPageState detailPageState) {
        String aid;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        InterfaceC21638619fZ interfaceC21638619fZ = this.LIZ;
        Aweme awemeLLJILJIL = null;
        if (interfaceC21638619fZ != null) {
            awemeLLJILJIL = interfaceC21638619fZ.LLJILJIL();
        }
        if ((awemeLLJILJIL instanceof Aweme) && awemeLLJILJIL != null && (aid = awemeLLJILJIL.getAid()) != null && (commonAnchorStruct = awemeLLJILJIL.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null) {
            onDetailPageEvent(new C21639019fd(EntryName.Anchor.getValue(), aid, String.valueOf(commonAnchorBasicInfoStruct.type), detailPageState, this.LJ));
        }
    }

    @Subscribe
    public final void onPoiDetailDismiss(C20795416Iz event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("poi eventMethod = ");
        sb.append(event.LIZIZ);
        C21641219fz.LIZIZ("FeedAnchorStayTimeManager", StringBuilderCache.release(sb));
        onDetailPageEvent(new C21639019fd(EntryName.Anchor.getValue(), event.LIZ, String.valueOf(2), DetailPageState.CLOSE_EVENT, this.LJ));
    }
}
