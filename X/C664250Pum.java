package X;

import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.theme.MultiLinkThemedCompetitionBusinessLayer;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pum, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664250Pum extends C664280Pup {
    @Override // X.AbstractC662910Psc
    public final int LJ() {
        return R.layout.__res_0x7f0d41a0;
    }

    @Override // X.AbstractC662910Psc
    public final String LJII() {
        return "MultiLinkVideoCommonThemedCompetitionBusinessLayer";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C664250Pum(final C664700PvV basicLayer, final MicSeatScene scene, final InterfaceC664060PuT interfaceC664060PuT) {
        new MultiLinkThemedCompetitionBusinessLayer(basicLayer, scene, interfaceC664060PuT) { // from class: X.0Pup
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(basicLayer, scene, interfaceC664060PuT);
                Intrinsics.checkNotNullParameter(basicLayer, "basicLayer");
                Intrinsics.checkNotNullParameter(scene, "scene");
            }
        };
        Intrinsics.checkNotNullParameter(basicLayer, "basicLayer");
        Intrinsics.checkNotNullParameter(scene, "scene");
    }
}
