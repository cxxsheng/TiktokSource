package X;

import X.C577040MdP;
import Y.ACListenerS40S0100000_2;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MXJ, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class C0MXJ<T extends C577040MdP<? extends BaseContent>> extends C0MXN<T> {
    public ViewGroup O4;
    public SmartImageView P4;
    public DuxTextView Q4;
    public C1732510v4o R4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean H3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean J2(Message curMsg, boolean z) {
        Intrinsics.checkNotNullParameter(curMsg, "curMsg");
        return false;
    }

    public abstract void v4(C577040MdP c577040MdP, List list);

    public abstract void x4(View view);

    public final SmartImageView w4() {
        SmartImageView smartImageView = this.P4;
        if (smartImageView != null) {
            return smartImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public void s3() {
        super.s3();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content_layout);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.O4 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.laq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.P4 = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lap);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.Q4 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        C1732510v4o c1732510v4o = new C1732510v4o();
        c1732510v4o.LJIIIZ = false;
        this.R4 = c1732510v4o;
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            C1732510v4o.LJ(c1732510v4o, itemView, contentViewContainer);
        }
        ContentViewContainer contentViewContainer2 = this.x;
        if (contentViewContainer2 != null) {
            contentViewContainer2.LIZLLL(new ACListenerS40S0100000_2(this, 4701));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MXJ(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.g2);
        DuxTextView duxTextView = this.Q4;
        ViewGroup viewGroup = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descTv");
            duxTextView = null;
        }
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LIZLLL));
        ViewGroup viewGroup2 = this.O4;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
        } else {
            viewGroup = viewGroup2;
        }
        viewGroup.setBackgroundResource(c0mysLIZ.LIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1709500uTh P3(final com.bytedance.im.core.model.Message r10, final com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r11) {
        /*
            r9 = this;
            java.lang.String r0 = "message"
            r2 = r10
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r5 = r2.getMsgType()
            r0 = 8
            if (r5 == r0) goto L4d
            r0 = 12
            if (r5 == r0) goto L4d
            r0 = 27
            r1 = 1
            if (r5 == r0) goto L48
            r0 = 30
            if (r5 == r0) goto L48
            r0 = 77
            if (r5 == r0) goto L4d
            r0 = 108(0x6c, float:1.51E-43)
            if (r5 == r0) goto L4d
            r0 = 111(0x6f, float:1.56E-43)
            if (r5 == r0) goto L40
            r0 = 116(0x74, float:1.63E-43)
            if (r5 == r0) goto L40
            r0 = 117(0x75, float:1.64E-43)
            if (r5 == r0) goto L4d
        L2f:
            r4 = 1
        L30:
            r6 = r9
            android.view.View r0 = r6.itemView
            android.content.Context r7 = r0.getContext()
            boolean r8 = r6.u2
            X.0MSW r1 = new X.0MSW
            r3 = r11
            r1.<init>(r3, r4, r5, r6, r7, r8)
            return r1
        L40:
            boolean r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJLL(r2)
            if (r0 == 0) goto L2f
            r4 = 0
            goto L30
        L48:
            boolean r4 = X.C574620MYv.LIZJ(r2, r1)
            goto L30
        L4d:
            boolean r4 = X.C1732790v5G.LJIIIIZZ(r2)
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0MXJ.P3(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent):X.0uTh");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx splitDataEx, int i, List payloads) {
        C577040MdP item = (C577040MdP) splitDataEx;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        C1732510v4o c1732510v4o = this.R4;
        if (c1732510v4o == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invalidHolder");
            c1732510v4o = null;
        }
        c1732510v4o.LIZ(this.itemView, Z2(), (BaseContent) item.LIZJ(), payloads);
        if (CommonExtKt.LJJJLL(Z2())) {
            SmartImageView smartImageViewW4 = w4();
            if (smartImageViewW4 != null) {
                Resources resources = smartImageViewW4.getContext().getResources();
                smartImageViewW4.getHierarchy().setBackgroundImage(ResourcesCompat.getDrawable(resources, R.color.BGInput, null));
                FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartImageViewW4);
                frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.CENTER_INSIDE;
                frescoLoadParams.LJ = R.drawable.im_ic_rip_media;
                if (smartImageViewW4.getLayoutParams().width > 0 && smartImageViewW4.getLayoutParams().height > 0) {
                    frescoLoadParams.LJI = smartImageViewW4.getLayoutParams().height;
                    frescoLoadParams.LJFF = smartImageViewW4.getLayoutParams().width;
                } else {
                    frescoLoadParams.LJI = resources.getDimensionPixelOffset(R.dimen.__res_0x7f070655);
                    frescoLoadParams.LJFF = resources.getDimensionPixelOffset(R.dimen.__res_0x7f070656);
                }
                frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
                frescoLoadParams.setCallerId(r4());
                frescoLoadParams.setFrescoDisplayListener(null);
                ImFrescoHelper.loadFresco(frescoLoadParams);
                return;
            }
            return;
        }
        v4(item, payloads);
    }
}
