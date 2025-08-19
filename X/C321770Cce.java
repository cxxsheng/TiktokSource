package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321770Cce extends LinearLayout {
    public final InterfaceC321930Ccu a;
    public final C320340CaL b;

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.ind1.AnchorV4FindSameIndicator", "com_bytedance_android_shopping_anchorv4_voavhs_head_indicator_AnchorV4FindSameIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C321770Cce(Context context, InterfaceC321930Ccu interfaceC321930Ccu, C320340CaL c320340CaL) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = interfaceC321930Ccu;
        this.b = c320340CaL;
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0ccc, this, true);
        setBackgroundResource(R.drawable.__res_0x7f0810de);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.InterfaceC321780Ccf r14, com.bytedance.android.shopping.anchorv4.voavhs.head.CommonFindSameElement r15, X.C321950Ccw r16) {
        /*
            r13 = this;
            r4 = 1
            r2 = 3
            r8 = 0
            r3 = 0
            r11 = r14
            if (r11 == 0) goto Lb3
            java.util.List r1 = r11.getFeedStruct()
            if (r1 == 0) goto L19
            int r0 = r1.size()
            if (r0 < r2) goto L19
            java.util.List r1 = r1.subList(r8, r2)
            if (r1 != 0) goto L29
        L19:
            java.util.List r1 = r11.getBusinessDataStruct()
            if (r1 == 0) goto Lb3
            int r0 = r1.size()
            if (r0 < r2) goto Lb3
            java.util.List r1 = r1.subList(r8, r2)
        L29:
            r0 = 8
            r10 = r13
            r10.setVisibility(r0)
            X.0CaL r0 = r10.b
            if (r0 == 0) goto L36
            r0.LJ(r3)
        L36:
            r9 = r15
            if (r1 == 0) goto Lb6
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r7 = r1.iterator()
        L42:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Lb6
            java.lang.Object r6 = r7.next()
            int r5 = r8 + 1
            if (r8 >= 0) goto L53
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L53:
            java.io.Serializable r6 = (java.io.Serializable) r6
            java.util.List r0 = com.bytedance.commerce.base.view.ViewKt.getChildren(r10)
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r0, r8)
            boolean r0 = r1 instanceof com.facebook.drawee.view.SimpleDraweeView
            if (r0 == 0) goto L7d
            com.facebook.drawee.view.GenericDraweeView r1 = (com.facebook.drawee.view.GenericDraweeView) r1
            if (r1 == 0) goto L7d
            boolean r0 = r6 instanceof com.bytedance.android.shopping.anchorv4.dto.business.SameGoodsItem
            if (r0 == 0) goto L95
            r0 = r6
            com.bytedance.android.shopping.anchorv4.dto.business.SameGoodsItem r0 = (com.bytedance.android.shopping.anchorv4.dto.business.SameGoodsItem) r0
            if (r0 == 0) goto L95
            X.0CeD r0 = r0.getProduct()
            if (r0 == 0) goto L95
            com.bytedance.android.ec.model.ECUrlModel r0 = r0.LIZ()
            if (r0 == 0) goto L95
            com.bytedance.android.ec.core.utils.ECFrescoHelper.bindImage(r1, r0)
        L7d:
            X.0Ccu r1 = r10.a
            if (r1 == 0) goto L91
            if (r9 == 0) goto L93
            java.lang.Integer r0 = r9.getType()
        L87:
            r1.LJJIL(r4, r3, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 == 0) goto L91
            r2.add(r0)
        L91:
            r8 = r5
            goto L42
        L93:
            r0 = r3
            goto L87
        L95:
            boolean r0 = r6 instanceof com.bytedance.android.shopping.anchorv4.dto.business.PicSearchGoodsData
            if (r0 == 0) goto L7d
            com.bytedance.android.shopping.anchorv4.dto.business.PicSearchGoodsData r6 = (com.bytedance.android.shopping.anchorv4.dto.business.PicSearchGoodsData) r6
            if (r6 == 0) goto L7d
            com.bytedance.android.shopping.anchorv4.dto.business.PicSearchItemData r0 = r6.getData()
            if (r0 == 0) goto L7d
            com.bytedance.android.shopping.anchorv4.dto.business.ProductInfo r0 = r0.getProductInfo()
            if (r0 == 0) goto L7d
            java.lang.String r0 = r0.getImg()
            if (r0 == 0) goto L7d
            com.bytedance.android.ec.core.utils.ECFrescoHelper.bindImage(r1, r0)
            goto L7d
        Lb3:
            r1 = r3
            goto L29
        Lb6:
            Y.ACListenerS5S0400000_7 r7 = new Y.ACListenerS5S0400000_7
            r12 = 1
            r8 = r16
            r7.<init>(r8, r9, r10, r11, r12)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r10, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C321770Cce.LIZ(X.0Ccf, com.bytedance.android.shopping.anchorv4.voavhs.head.CommonFindSameElement, X.0Ccw):void");
    }
}
