package X;

import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.RealTimeUpdateUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareUserContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MMb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571300MMb extends BasicViewHolder<C571340MMf> {
    public static final /* synthetic */ int U4 = 0;
    public RemoteImageView M4;
    public DmtTextView N4;
    public DmtTextView O4;
    public RemoteImageView P4;
    public RemoteImageView Q4;
    public RemoteImageView R4;
    public TextView S4;
    public final AdapterController<Message> T4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final C571770MNw O3() {
        return new C571770MNw(R.id.content, false, false, 6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        ShareUserContent shareUserContent;
        String str;
        String source;
        String str2;
        ShareUserContent shareUserContent2;
        super.onAttachedToWindow();
        Z2().getSender();
        T t2 = this.v2;
        if (t2 != 0 && (shareUserContent2 = (ShareUserContent) t2.LIZIZ) != null) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1849290y7A shopping = platformAbility.getShopping();
            String ecomShareTrackParams = shareUserContent2.getEcomShareTrackParams();
            platformAbility.getShopping().LJJIFFI();
            int conversationType = Z2().getConversationType();
            String conversationId = Z2().getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            shopping.LJJIIZ(conversationType, ecomShareTrackParams, "personal_detail", conversationId);
        }
        BaseContent baseContent = this.C1;
        if ((baseContent instanceof ShareUserContent) && (shareUserContent = (ShareUserContent) baseContent) != null) {
            if (Z2().isSelf()) {
                str = "sender";
            } else {
                str = "receiver";
            }
            String source2 = shareUserContent.getSource();
            if (source2 != null && source2.length() != 0) {
                source = shareUserContent.getSource();
            } else {
                source = "others";
            }
            InterfaceC1847830y4o relation = PlatformAbility.LIZIZ.getRelation();
            BaseContent baseContent2 = this.C1;
            if (baseContent2 != null && baseContent2.getType() == 2502) {
                str2 = "ai_role";
            } else {
                str2 = "page";
            }
            relation.LJIILL(str, source, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(PushMessageHelper.MESSAGE_TYPE, str2)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        super.s3();
        View itemView = this.y;
        if (itemView == null) {
            itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        }
        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon_iv);
        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vz6);
        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fw7);
        this.P4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.li0);
        this.Q4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.li1);
        this.R4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.li2);
        this.S4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jev);
        if (ABIMExperienceOptPart1.LJFF()) {
            RemoteImageView remoteImageView = this.P4;
            if (remoteImageView != null && (hierarchy2 = remoteImageView.getHierarchy()) != null) {
                hierarchy2.setRoundingParams(RoundingParams.fromCornersRadii(0.0f, 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL()));
            }
            RemoteImageView remoteImageView2 = this.R4;
            if (remoteImageView2 != null && (hierarchy = remoteImageView2.getHierarchy()) != null) {
                hierarchy.setRoundingParams(RoundingParams.fromCornersRadii(0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL(), 0.0f));
            }
        }
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 150));
        }
        TextView textView = this.S4;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS50S0100000_13(this, 151));
        }
        this.V1.LJIIL(this.x);
        this.V1.LJIIJ(this.S4);
    }

    public final String p4(ShareUserContent shareUserContent) {
        String strLIZ = C571310MMc.LIZ(Z2());
        if (strLIZ == null) {
            return shareUserContent.getName();
        }
        return strLIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C571300MMb(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.T4 = (AdapterController) InjectionViewModelKt.LIZJ(this, "DelegateAdapter");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(msg.isSelf());
        if (c0mysLIZ != null) {
            ContentViewContainer contentViewContainer = this.x;
            if (contentViewContainer != null) {
                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
            }
            DmtTextView dmtTextView = this.N4;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), c0mysLIZ.LJIIJJI));
            }
            DmtTextView dmtTextView2 = this.O4;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MMh
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                return C231900oE.LIZ;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return C231900oE.LIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0234  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r15, int r16, java.util.List r17) {
        /*
            Method dump skipped, instructions count: 739
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C571300MMb.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }

    public final void o4(RemoteImageView remoteImageView, String str, UrlModel urlModel, int i) {
        if (remoteImageView == null) {
            return;
        }
        GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
        if (RealTimeUpdateUtil.LJ(Z2(), str)) {
            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
            c555440Ljf.LIZ.setUrlModel(urlModel);
            c555440Ljf.LIZ("cause_ShareUserViewHolder5");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            if (hierarchy != null) {
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                return;
            }
            return;
        }
        C555440Ljf c555440Ljf2 = new C555440Ljf(remoteImageView);
        c555440Ljf2.LIZ.LJ = R.drawable.im_ic_placeholder_attention;
        c555440Ljf2.LIZ("cause_ShareUserViewHolder4");
        ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
        if (hierarchy != null) {
            hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER);
        }
        remoteImageView.setBackground(RealTimeUpdateUtil.LIZJ(i));
    }
}
