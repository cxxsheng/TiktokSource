package X;

import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChatWallpaperCardContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MFc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C569490MFc extends BasicViewHolder<C0MKF> {
    public RemoteImageView M4;
    public DmtTextView N4;
    public DmtTextView O4;
    public DmtTextView P4;
    public View Q4;
    public final String R4;
    public ChatWallpaperCardContent S4;
    public Conversation T4;
    public boolean U4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean H3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean v3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U4 = false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View itemView = this.y;
        if (itemView == null) {
            itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        }
        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon_iv);
        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vz6);
        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fw7);
        this.P4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vj3);
        this.Q4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5w);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 280));
            this.V1.LJIIL(this.x);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C569490MFc(View itemView) {
        String str;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (this.g2) {
            str = "IMChatBgSend";
        } else {
            str = "IMChatBgRecv";
        }
        this.R4 = str;
    }

    public final void p4(String str) {
        this.U4 = false;
        C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
        c555440Ljf.LIZ.LIZLLL = null;
        c555440Ljf.LIZ("cause_ChatWallpaperCardViewHolder2");
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJ = R.drawable.im_bg_chat_wallpaper_card_defalut;
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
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
            DmtTextView dmtTextView3 = this.P4;
            if (dmtTextView3 != null) {
                dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), c0mysLIZ.LJIILIIL));
            }
            View view = this.Q4;
            if (view != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), c0mysLIZ.LJIILJJIL));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MFf
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    public final void o4(UrlModel urlModel, String str, Message message) {
        this.U4 = false;
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.M4);
        Resources resources = C1740710vI2.LIZJ().getResources();
        frescoLoadParams.setUrlModel(urlModel);
        frescoLoadParams.setConfig(Bitmap.Config.RGB_565);
        frescoLoadParams.LJJIIJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060040));
        frescoLoadParams.setCallerId("cause_ChatWallpaperCardViewHolder");
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.LJFF = new C1892540zEv(resources.getDimensionPixelSize(R.dimen.__res_0x7f070641), 0.0f, 0.0f, resources.getDimensionPixelSize(R.dimen.__res_0x7f070641));
        frescoLoadParams.LJJ = builder.build();
        String picturePath = null;
        if (!TextUtils.isEmpty(null)) {
            frescoLoadParams.setLowUrl(null);
            ImFrescoHelper.loadFresco(frescoLoadParams);
            return;
        }
        ChatWallpaperCardContent chatWallpaperCardContent = this.S4;
        if (chatWallpaperCardContent != null) {
            picturePath = chatWallpaperCardContent.getPicturePath(message);
        }
        String strLIZ = C0MGX.LIZ(picturePath);
        if (!TextUtils.isEmpty(strLIZ)) {
            frescoLoadParams.setLowUrl(strLIZ);
            MediaHelper.INSTANCE.getClass();
            if (MediaHelper.LIZIZ > 0 && MediaHelper.LIZJ > 0) {
                frescoLoadParams.LJIILL = MediaHelper.LIZIZ;
                frescoLoadParams.LJIILLIIL = MediaHelper.LIZJ;
            }
            ImFrescoHelper.loadFresco(frescoLoadParams);
            return;
        }
        ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        String oid;
        final EncryptUrlModel encryptUrlModel;
        EncryptUrlModel encryptUrlModel2;
        String picturePath;
        EncryptUrlModel encryptUrlModel3;
        GenericDraweeHierarchy hierarchy;
        String strLIZ;
        String title;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        final Message message = item.LIZ;
        n4(message);
        this.S4 = (ChatWallpaperCardContent) item.LIZIZ;
        this.T4 = C1723450uqC.LIZ().LJII(message.getConversationId());
        DmtTextView dmtTextView = this.N4;
        if (dmtTextView != null) {
            ChatWallpaperCardContent chatWallpaperCardContent = (ChatWallpaperCardContent) item.LIZIZ;
            if (chatWallpaperCardContent != null) {
                title = chatWallpaperCardContent.getTitle();
            } else {
                title = null;
            }
            dmtTextView.setText(title);
        }
        DmtTextView dmtTextView2 = this.O4;
        if (dmtTextView2 != null) {
            Conversation conversation = this.T4;
            if (CommonExtKt.LJJJLL(message)) {
                strLIZ = C0FEA.LIZ(R.string.__res_0x7f113cf8);
            } else if (message.isSelf()) {
                strLIZ = C0FEA.LIZ(R.string.__res_0x7f113cf9);
            } else {
                long jLIZLLL = C558280LoF.LIZLLL(conversation);
                int iLIZJ = C558280LoF.LIZJ(conversation);
                IMModuleTag iMModuleTag = IMModuleTag.CHAT_THEME;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("card state ");
                sb.append(jLIZLLL);
                sb.append(' ');
                sb.append(iLIZJ);
                sb.append(' ');
                sb.append(message.getMsgId());
                sb.append(' ');
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (jLIZLLL == message.getMsgId() && iLIZJ != 0) {
                    if (iLIZJ != 1) {
                        if (iLIZJ != 2 || IMChatThemeEntranceExp.LIZ()) {
                            strLIZ = C0FEA.LIZ(R.string.__res_0x7f113cf6);
                        } else {
                            strLIZ = C0FEA.LIZ(R.string.__res_0x7f113cf5);
                        }
                    } else {
                        strLIZ = C0FEA.LIZ(R.string.__res_0x7f113cf7);
                    }
                } else {
                    strLIZ = C0FEA.LIZ(R.string.__res_0x7f113cf6);
                }
            }
            dmtTextView2.setText(strLIZ);
        }
        DmtTextView dmtTextView3 = this.O4;
        if (dmtTextView3 != null) {
            dmtTextView3.setVisibility(0);
        }
        if (CommonExtKt.LJJJLL(item.LIZ)) {
            Resources resources = C1740710vI2.LIZJ().getResources();
            RemoteImageView remoteImageView = this.M4;
            if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
                hierarchy.setBackgroundImage(resources.getDrawable(R.color.BGInput));
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER);
                hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(resources.getDimensionPixelSize(R.dimen.__res_0x7f070641)));
            }
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.M4);
            frescoLoadParams.LJ = R.drawable.im_ic_rip_media_card;
            frescoLoadParams.LJI = (int) resources.getDimension(R.dimen.__res_0x7f070653);
            frescoLoadParams.LJFF = (int) resources.getDimension(R.dimen.__res_0x7f070654);
            frescoLoadParams.setCallerId(this.R4);
            frescoLoadParams.LJJIIJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060040));
            ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
            return;
        }
        ChatWallpaperCardContent chatWallpaperCardContent2 = this.S4;
        if (chatWallpaperCardContent2 != null && (encryptUrlModel3 = chatWallpaperCardContent2.getEncryptUrlModel()) != null) {
            oid = encryptUrlModel3.getOid();
        } else {
            oid = null;
        }
        ChatWallpaperCardContent chatWallpaperCardContent3 = this.S4;
        if (chatWallpaperCardContent3 != null) {
            encryptUrlModel = chatWallpaperCardContent3.getEncryptUrlModel();
        } else {
            encryptUrlModel = null;
        }
        if (this.U4 || encryptUrlModel == null) {
            return;
        }
        if (oid != null && oid.length() != 0) {
            boolean zHasUrlList = encryptUrlModel.hasUrlList("medium");
            if (!C0MGX.LJI(message, null, false, 6) && !zHasUrlList) {
                this.U4 = true;
                encryptUrlModel.fetchUrlList("medium", new InterfaceC558320LoJ() { // from class: X.0MFd
                    @Override // X.InterfaceC558320LoJ
                    public final void LIZ(C408980Fu1 result) {
                        String picturePath2;
                        Intrinsics.checkNotNullParameter(result, "result");
                        C569490MFc c569490MFc = this.LIZ;
                        ChatWallpaperCardContent chatWallpaperCardContent4 = c569490MFc.S4;
                        if (chatWallpaperCardContent4 != null) {
                            Message message2 = message;
                            UrlModel urlModelConvert = EncryptUrlModel.convert(chatWallpaperCardContent4.getEncryptUrlModel(), "medium");
                            ChatWallpaperCardContent chatWallpaperCardContent5 = c569490MFc.S4;
                            if (chatWallpaperCardContent5 != null) {
                                picturePath2 = chatWallpaperCardContent5.getPicturePath(message2);
                            } else {
                                picturePath2 = null;
                            }
                            c569490MFc.o4(C0MGX.LJ(urlModelConvert, picturePath2), null, message2);
                            message2.updateContent(chatWallpaperCardContent4);
                            UpdateMessageParam.LJIIIIZZ.getClass();
                            C1736770vBg.LJJIFFI(message2, UpdateMessageParam.LJIIJ);
                        }
                    }

                    @Override // X.InterfaceC558320LoJ
                    public final void onFailure(Throwable t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Failed fetching url_list! oid = ");
                        sb2.append(encryptUrlModel.getOid());
                        sb2.append(", size = medium");
                        IMLog.LIZJ(StringBuilderCache.release(sb2));
                        this.LIZ.p4(null);
                    }
                });
                return;
            }
            ChatWallpaperCardContent chatWallpaperCardContent4 = this.S4;
            if (chatWallpaperCardContent4 != null) {
                encryptUrlModel2 = chatWallpaperCardContent4.getEncryptUrlModel();
            } else {
                encryptUrlModel2 = null;
            }
            UrlModel urlModelConvert = EncryptUrlModel.convert(encryptUrlModel2, "medium");
            ChatWallpaperCardContent chatWallpaperCardContent5 = this.S4;
            if (chatWallpaperCardContent5 != null) {
                picturePath = chatWallpaperCardContent5.getPicturePath(message);
            } else {
                picturePath = null;
            }
            o4(C0MGX.LJ(urlModelConvert, picturePath), null, message);
            return;
        }
        p4(null);
    }
}
