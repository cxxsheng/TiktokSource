package X;

import Y.ACListenerS36S0200000_23;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bxl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997780bxl extends AbstractC992160boh {
    public InterfaceC997790bxm n;

    @Override // X.AbstractC992160boh, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C997780bxl(InterfaceC997190bwo videoContext) {
        super(videoContext);
        Intrinsics.checkNotNullParameter(videoContext, "videoContext");
    }

    @Override // X.AbstractC992160boh
    public final void LJII(C988120biB model) {
        View view;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC997790bxm interfaceC997790bxm = this.n;
        if (interfaceC997790bxm != null) {
            NearbyC2CardData nearbyC2CardData = this.f;
            if (nearbyC2CardData != null) {
                aweme = nearbyC2CardData.getAweme();
            } else {
                aweme = null;
            }
            interfaceC997790bxm.LIZIZ(aweme, this.c.getPageType());
        }
        InterfaceC997790bxm interfaceC997790bxm2 = this.n;
        if (interfaceC997790bxm2 != null && (view = interfaceC997790bxm2.getView()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS36S0200000_23(view, this, 5));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005a  */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.view.View, com.ss.android.ugc.aweme.bizmodule.c2feed.feed.card.C2CardCoverBottomTagView, java.lang.Object] */
    @Override // X.AbstractC992160boh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(android.view.View r9) {
        /*
            r8 = this;
            java.lang.String r0 = "itemView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 2131392183(0x7f0a76b7, float:1.8404987E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            X.0bxu r3 = (X.AbstractC997870bxu) r3
            r0 = 2131392234(0x7f0a76ea, float:1.840509E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            X.0bxu r2 = (X.AbstractC997870bxu) r2
            r0 = 2131367694(0x7f0a170e, float:1.8355317E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            com.ss.android.ugc.aweme.bizmodule.c2feed.feed.card.C2CardCoverBottomTagView r4 = (com.ss.android.ugc.aweme.bizmodule.c2feed.feed.card.C2CardCoverBottomTagView) r4
            r0 = 2
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType[] r5 = new com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType[r0]
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r1 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.TAB_GROUP_BUY
            r0 = 0
            r5[r0] = r1
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.PAGE_GROUP_BUY
            r1 = 1
            r5[r1] = r0
            X.0bwo r0 = r8.c
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r0.getPageType()
            boolean r7 = kotlin.collections.ArraysKt.contains(r5, r0)
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData r0 = r8.f
            r6 = 0
            if (r0 == 0) goto Ld1
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardType r5 = X.C986890bgC.LIZ(r0)
        L40:
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardType r0 = com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardType.VIDEO_CARD
            if (r5 != r0) goto Lac
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData r0 = r8.f
            if (r0 == 0) goto Lac
            X.0bPf r0 = r0.getShowStyle()
            if (r0 == 0) goto Lac
            java.lang.Integer r0 = r0.LIZIZ()
            if (r0 == 0) goto Lac
            int r0 = r0.intValue()
            if (r0 != r1) goto Lac
        L5a:
            r0 = 1
        L5b:
            if (r7 == 0) goto L7b
            if (r0 == 0) goto L7b
            if (r2 == 0) goto L64
            com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r2)
        L64:
            if (r3 == 0) goto L69
            com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r3)
        L69:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r3 = r4
        L6d:
            r8.n = r3
            if (r3 == 0) goto L7a
            android.view.View r0 = r3.getView()
            if (r0 == 0) goto L7a
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIIIZZ(r0)
        L7a:
            return
        L7b:
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData r0 = r8.f
            if (r0 == 0) goto L9e
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L9e
            com.ss.ugc.aweme.NearbyFeedDualAnchorInfoStruct r0 = r0.nearbyFeedDualAnchorInfo
            if (r0 == 0) goto L9e
            int r0 = r0.getUiStyle()
            if (r0 != r1) goto L9e
            if (r4 == 0) goto L94
            com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r4)
        L94:
            if (r3 == 0) goto L99
            com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r3)
        L99:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r3 = r2
            goto L6d
        L9e:
            if (r4 == 0) goto La3
            com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r4)
        La3:
            if (r2 == 0) goto La8
            com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r2)
        La8:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            goto L6d
        Lac:
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData r0 = r8.f
            if (r0 == 0) goto Lb4
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardType r6 = X.C986890bgC.LIZ(r0)
        Lb4:
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardType r0 = com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardType.LIVE_CARD
            if (r6 != r0) goto Lcf
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData r0 = r8.f
            if (r0 == 0) goto Lcf
            X.0bPf r0 = r0.getShowStyle()
            if (r0 == 0) goto Lcf
            java.lang.Integer r0 = r0.LIZ()
            if (r0 == 0) goto Lcf
            int r0 = r0.intValue()
            if (r0 != r1) goto Lcf
            goto L5a
        Lcf:
            r0 = 0
            goto L5b
        Ld1:
            r5 = r6
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C997780bxl.LJIIJJI(android.view.View):void");
    }
}
