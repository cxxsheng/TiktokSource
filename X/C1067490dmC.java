package X;

import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dmC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067490dmC {
    public static final /* synthetic */ C1067490dmC LIZ = new C1067490dmC();

    public static InterfaceC1067450dm8 LIZ(IFeedViewHolder iFeedViewHolder) {
        InterfaceC1067450dm8 trackNode;
        if (iFeedViewHolder != null) {
            trackNode = iFeedViewHolder.getTrackNode();
        } else {
            trackNode = null;
        }
        return LIZJ(trackNode);
    }

    public static InterfaceC1067450dm8 LIZJ(final InterfaceC1067450dm8 interfaceC1067450dm8) {
        if (interfaceC1067450dm8 == null) {
            return C1067470dmA.a;
        }
        if (interfaceC1067450dm8 instanceof InterfaceC1067480dmB) {
            return interfaceC1067450dm8;
        }
        return new InterfaceC1067480dmB(interfaceC1067450dm8) { // from class: X.0dm9
            public final InterfaceC1067450dm8 a;

            @Override // X.InterfaceC1067450dm8
            public final ITrackContext mh() {
                return this.a.mh();
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 parentTrackNode() {
                return this.a.parentTrackNode();
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 referrerTrackNode() {
                return this.a.referrerTrackNode();
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC1067450dm8, "delegate");
                this.a = interfaceC1067450dm8;
            }

            @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
            public final void w9(C03B7 params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.a.w9(params);
                params.LIZJ(1, "track_node_event", false, "default");
            }
        };
    }

    public static InterfaceC1067450dm8 LIZIZ(VideoItemParams videoItemParams) {
        IFeedViewHolder viewHolderByAwemeId;
        InterfaceC1067450dm8 trackNode = null;
        if (videoItemParams != null) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
            Aweme aweme = videoItemParams.getAweme();
            if (aweme != null) {
                if (interfaceC1659530tB6 != null && (viewHolderByAwemeId = interfaceC1659530tB6.getViewHolderByAwemeId(aweme.getAid())) != null) {
                    trackNode = viewHolderByAwemeId.getTrackNode();
                }
                return LIZJ(trackNode);
            }
        }
        return LIZJ(null);
    }
}
