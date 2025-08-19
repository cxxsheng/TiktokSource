package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.viewbinder.LiveTypeForMultiLink;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PuB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C663880PuB extends C0XF0<C663070Pss, C663100Psv> {
    public final LiveTypeForMultiLink b;
    public final InterfaceC664060PuT c;
    public boolean d;

    public C663880PuB(LiveTypeForMultiLink liveTypeForMultiLink, C664350Puw linkSeatAbilityProvider) {
        Intrinsics.checkNotNullParameter(liveTypeForMultiLink, "liveTypeForMultiLink");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        this.b = liveTypeForMultiLink;
        this.c = linkSeatAbilityProvider;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004f, code lost:
    
        r4 = X.C307960BvT.LIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0053, code lost:
    
        if (r4 == null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
    
        com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(r4, "empty_seat_render", 0, 2, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
    
        r10.d = true;
     */
    @Override // X.C0XF0
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C663100Psv r11, X.C663070Pss r12) {
        /*
            r10 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r11.getClass()
            X.0Pu6<X.0Pss> r1 = r11.a
            int r0 = r12.LIZ
            r1.LIZIZ(r0, r12)
            boolean r0 = r10.d
            r9 = 0
            r3 = 1
            if (r0 != 0) goto L5f
            com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils r0 = X.C307960BvT.LIZ()
            if (r0 == 0) goto L23
            r0.LJFF()
        L23:
            int r1 = r11.getLayoutPosition()
            X.0XEz r0 = r10.a
            int r0 = r0.getItemCount()
            int r0 = r0 - r3
            if (r1 != r0) goto L5f
            X.0XEz r0 = r10.a
            java.util.List<?> r1 = r0.a
            java.lang.String r0 = "getItems(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Iterator r2 = r1.iterator()
        L3d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L4f
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.C663070Pss
            r0 = r0 ^ 1
            if (r0 == 0) goto L3d
            if (r1 != 0) goto L5f
        L4f:
            com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils r4 = X.C307960BvT.LIZ()
            if (r4 == 0) goto L5d
            java.lang.String r5 = "empty_seat_render"
            r6 = 0
            r8 = 2
            com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(r4, r5, r6, r8, r9)
        L5d:
            r10.d = r3
        L5f:
            X.0Q1r r2 = X.C309840ByV.LIZLLL()
            boolean r0 = r2 instanceof X.C664030PuQ
            if (r0 == 0) goto L85
            X.0PuQ r2 = (X.C664030PuQ) r2
            if (r2 == 0) goto L85
            boolean r0 = r2.LIZ
            if (r0 != 0) goto L85
            int r1 = r11.getLayoutPosition()
            X.0XEz r0 = r10.a
            int r0 = r0.getItemCount()
            int r0 = r0 - r3
            if (r1 != r0) goto L85
            if (r2 == 0) goto L85
            long r0 = java.lang.System.currentTimeMillis()
            r2.LIZIZ(r0)
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C663880PuB.LIZIZ(X.0Psv, X.0Pss):void");
    }

    @Override // X.C0XF0
    /* renamed from: LJIIIIZZ, reason: merged with bridge method [inline-methods] */
    public C663100Psv LIZLLL(LayoutInflater inflater, ViewGroup parent) {
        C663830Pu6 c663830Pu6LIZIZ;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.c.getLinkWindowLayoutConfig();
        if (this.b == LiveTypeForMultiLink.Video) {
            c663830Pu6LIZIZ = C663990PuM.LJFF(parent, MicSeatScene.VIDEO_LINK_EQUAL, linkWindowLayoutConfig, this.c);
        } else {
            C666630Pyc audioFeedLayerUIConfig = this.c.getAudioFeedLayerUIConfig();
            if (C311630C3i.LJ(linkWindowLayoutConfig.LJIJJ())) {
                c663830Pu6LIZIZ = C663990PuM.LJFF(parent, MicSeatScene.VIDEO_LINK_EQUAL, linkWindowLayoutConfig, this.c);
            } else if (linkWindowLayoutConfig.LJIJJ() == 21) {
                c663830Pu6LIZIZ = C663990PuM.LIZIZ(parent, MicSeatScene.AUDIO_LINK, audioFeedLayerUIConfig, linkWindowLayoutConfig, this.c);
            } else if (linkWindowLayoutConfig.LJIJJ() == 22) {
                c663830Pu6LIZIZ = C663990PuM.LIZIZ(parent, MicSeatScene.AUDIO_LINK_LARGE, audioFeedLayerUIConfig, linkWindowLayoutConfig, this.c);
            } else if (linkWindowLayoutConfig.LJIJJ() == 28) {
                c663830Pu6LIZIZ = C663990PuM.LIZIZ(parent, MicSeatScene.AUDIO_LINK_HAMLET_AVATAR, audioFeedLayerUIConfig, linkWindowLayoutConfig, this.c);
            } else if (linkWindowLayoutConfig.LJIJJ() == 30) {
                c663830Pu6LIZIZ = C663990PuM.LIZIZ(parent, MicSeatScene.AUDIO_LINK_STAGE_ENLARGE, audioFeedLayerUIConfig, linkWindowLayoutConfig, this.c);
            } else {
                c663830Pu6LIZIZ = C663990PuM.LIZIZ(parent, MicSeatScene.AUDIO_LINK, audioFeedLayerUIConfig, linkWindowLayoutConfig, this.c);
            }
        }
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
            multiSceneEnterRoomStatisticsUtilsLIZ.LJFF();
        }
        return new C663100Psv(c663830Pu6LIZIZ);
    }

    @Override // X.C0XF0
    public final void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder, List payloads) {
        Bundle bundle;
        C663100Psv holder = (C663100Psv) viewHolder;
        C663070Pss item = (C663070Pss) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.size() == 0) {
            LIZIZ(holder, item);
            return;
        }
        for (Object obj2 : payloads) {
            if ((obj2 instanceof Bundle) && (bundle = (Bundle) obj2) != null) {
                if (bundle.size() != 0 && !bundle.containsKey("payload_key_update_for_show_from")) {
                    holder.getClass();
                    holder.a.LJIIIZ(item, item.LIZ, bundle);
                } else {
                    LIZIZ(holder, item);
                }
            }
        }
    }
}
