package X;

import com.bytedance.android.live.broadcast.live.widget.SurfaceViewLayoutAdaptWidget;
import com.bytedance.android.live.broadcast.live.widget.roombind.BroadcastCommonOnRoomBindWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QJp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C672580QJp {
    public static final ArrayList<C0QKS<? extends Widget>> LIZ = CollectionsKt__CollectionsKt.arrayListOf(new C0QKS("BroadcastIMMessageWidget", C0QFB.class, -1), new C0QKS("BroadcastDownLoadWidget", C1456680ntv.class, -1), new C0QKS("SurfaceViewLayoutAdaptWidget", SurfaceViewLayoutAdaptWidget.class, R.id.ulw));
    public static final ArrayList<C0QKM> LIZIZ = CollectionsKt__CollectionsKt.arrayListOf(new AbstractC1444980nb3() { // from class: X.0QJq
        @Override // X.AbstractC1444980nb3
        public final String LIZJ() {
            return "VideoWidget3";
        }

        @Override // X.C0QKM
        public final C0QKL LIZIZ() {
            return new C0QKL() { // from class: X.0QJr
                @Override // X.C0QKL
                public final boolean LIZIZ() {
                    return true;
                }

                @Override // X.C0QKL
                public final <T extends InterfaceC1445080nbD> Widget LIZ(T t2) {
                    Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.live.streampage.BroadcastStreamScene");
                    return new C1439550nSI((C0QK6) t2);
                }
            };
        }

        @Override // X.AbstractC1444980nb3
        public final Integer LJ() {
            return -1;
        }
    });
    public static final ArrayList<C0QKS<? extends Widget>> LIZJ = CollectionsKt__CollectionsKt.arrayListOf(new C0QKS("BroadcastSilentHelpWidget", C0QJH.class, -1), new C0QKS("BroadcastCommonOnRoomBindWidget", BroadcastCommonOnRoomBindWidget.class, -1));
    public static final ArrayList<C0QKM> LIZLLL = CollectionsKt__CollectionsKt.arrayListOf(new C672430QJa());
}
