package com.bytedance.android.livesdk.interactivity.publicscreen.plugin;

import X.AbstractC1588240rK7;
import X.AnonymousClass0671;
import X.C04Y5;
import X.C1303410jui;
import X.C1586560rHP;
import X.C1586680rHb;
import X.C1586890rHw;
import X.C1587040rIB;
import X.C1587530rIy;
import X.C1587540rIz;
import X.C1588480rKV;
import X.C1590890rOO;
import X.C1596180rWv;
import X.C1596190rWw;
import X.C1596210rWy;
import X.InterfaceC1585630rFu;
import X.InterfaceC1588880rL9;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IEmojiChatMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_SUFFIX_CAN_SHOW_ALL_MESSAGE;
import com.bytedance.android.livesdk.interactivity.api.entity.PublicScreenRichTextUtilsKt;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.MessageIdentity;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class EmojiChatPublicScreenPluginV2 extends AbstractC1588240rK7 implements OnMessageListener {
    public static final /* synthetic */ int d = 0;
    public final DataCenter b;
    public final InterfaceC1591810rPs c;

    @Override // X.AbstractC1588240rK7
    public final void LJIILLIIL() {
    }

    @Override // X.AbstractC1588240rK7
    public final void LJIILL(InterfaceC1585630rFu publicScreenContext) {
        Intrinsics.checkNotNullParameter(publicScreenContext, "publicScreenContext");
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL = this.c.LJIIL();
        if (interfaceC1702406epLJIIL != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS916S0100000_32(this, 828));
        }
        LJIILIIL(C1587040rIB.LIZIZ, C1587040rIB.LIZ);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        InterfaceC1588880rL9 interfaceC1588880rL9LLJI;
        C1588480rKV c1588480rKVLLJIJIL;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        IImageModel imageModel;
        IImageModel imageModel2;
        ITextPieceImage imageValue;
        int iLIZJ;
        IImageModel identityLabel;
        InterfaceC1585630rFu interfaceC1585630rFuLJIILJJIL = LJIILJJIL();
        if (interfaceC1585630rFuLJIILJJIL != null && (interfaceC1588880rL9LLJI = interfaceC1585630rFuLJIILJJIL.LLJI()) != null && (c1588480rKVLLJIJIL = interfaceC1588880rL9LLJI.LLJIJIL()) != null) {
            int i = c1588480rKVLLJIJIL.LIZ;
            if (iMessage instanceof IEmojiChatMessage) {
                IEmojiChatMessage iEmojiChatMessage = (IEmojiChatMessage) iMessage;
                IBaseUser userInfo = iEmojiChatMessage.getUserInfo();
                IText emojiContent = iEmojiChatMessage.getEmojiContent();
                String defaultContent = iEmojiChatMessage.getDefaultContent();
                if (userInfo != null && defaultContent != null) {
                    C1586890rHw c1586890rHw = new C1586890rHw();
                    if (Intrinsics.areEqual(C04Y5.LIZ, Boolean.TRUE)) {
                        c1586890rHw.LIZIZ(C1596190rWw.LJFF("\u200e"));
                    }
                    DataCenter dataCenter = this.b;
                    boolean z = false;
                    c1586890rHw.LIZJ(CollectionsKt___CollectionsKt.toMutableList((Collection) C1596180rWv.LJ(userInfo, false, false)));
                    boolean zIsAnchor = DataCenterMiddlewareExKt.middlewareCommon(dataCenter).isAnchor();
                    String idString = null;
                    c1586890rHw.LIZIZ(C1596190rWw.LJII(userInfo, null, false, zIsAnchor));
                    MessageIdentity messageIdentity = iEmojiChatMessage.getMessageIdentity();
                    if (messageIdentity != null && messageIdentity.getShowIdentity() == 1 && (identityLabel = messageIdentity.getIdentityLabel()) != null) {
                        c1586890rHw.LIZIZ(C1596190rWw.LIZIZ(identityLabel, ITextPieceImage.ScaleType.DEFAULT, Integer.valueOf(R.drawable.__res_0x7f080fa5)));
                    }
                    if (iEmojiChatMessage.isFromOtherIntercomRoom()) {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99ffffff");
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF8ce7ff");
                    }
                    c1586890rHw.LIZIZ(C1596190rWw.LJ(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, "："));
                    if (emojiContent == null) {
                        c1586890rHw.LIZIZ(C1596190rWw.LJFF(defaultContent));
                    } else {
                        List<ITextPiece> pieces = emojiContent.getPieces();
                        if (pieces != null) {
                            for (ITextPiece iTextPiece : pieces) {
                                if (C1586560rHP.LIZ.getValue().booleanValue() && (imageValue = iTextPiece.getImageValue()) != null) {
                                    imageValue.setExtraOpt(ITextPieceImage.ExtraOpt.OTHER);
                                }
                            }
                        }
                        AnonymousClass0671.LIZ.getClass();
                        C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
                        C1586890rHw c1586890rHwLIZIZ = C1596210rWy.LIZIZ(emojiContent, null);
                        boolean z2 = false;
                        for (RenderPiece renderPiece : c1586890rHwLIZIZ.LIZ) {
                            ITextPieceImage imageValue2 = renderPiece.getImageValue();
                            if (imageValue2 != null) {
                                if (!z2 && (imageModel2 = imageValue2.getImageModel()) != null && imageModel2.isAnimated()) {
                                    z2 = true;
                                }
                                int scalingRate = (int) (i * imageValue2.getScalingRate());
                                if (imageValue2.getScalingRate() > 0.0f) {
                                    imageValue2.setScaleType(ITextPieceImage.ScaleType.FIT_Y);
                                    imageValue2.setHeight(scalingRate);
                                }
                                if (defaultContent.length() > 0) {
                                    imageValue2.setEnableTextWhenFailed(true);
                                    renderPiece.setText(defaultContent);
                                }
                                if (C1586560rHP.LIZ.getValue().booleanValue()) {
                                    imageValue2.setExtraOpt(ITextPieceImage.ExtraOpt.OTHER);
                                }
                            }
                        }
                        Iterator<RenderPiece> it = C1596180rWv.LJ(userInfo, false, false).iterator();
                        while (it.hasNext()) {
                            ITextPieceImage imageValue3 = it.next().getImageValue();
                            if (imageValue3 != null && !z2 && (imageModel = imageValue3.getImageModel()) != null && imageModel.isAnimated()) {
                                z2 = true;
                            }
                        }
                        Iterator<RenderPiece> it2 = c1586890rHwLIZIZ.LIZ.iterator();
                        while (it2.hasNext()) {
                            c1586890rHw.LIZIZ(it2.next());
                        }
                        z = z2;
                    }
                    if (iEmojiChatMessage.isFromOtherIntercomRoom()) {
                        iLIZJ = C1303410jui.LIZIZ();
                    } else {
                        iLIZJ = C1303410jui.LIZJ();
                    }
                    c1586890rHw.LIZIZ = new C1587530rIy(iLIZJ, C1303410jui.LIZ());
                    if (LiveConfigSettingKeysCollection$LIVE_SUFFIX_CAN_SHOW_ALL_MESSAGE.INSTANCE.getValue().booleanValue()) {
                        C1587540rIz c1587540rIzLIZ = C1590890rOO.LIZ();
                        IPublicAreaCommon orInitPublicAreaCommon = iEmojiChatMessage.getOrInitPublicAreaCommon();
                        Intrinsics.checkNotNull(c1587540rIzLIZ);
                        c1586890rHw.LIZ(PublicScreenRichTextUtilsKt.LIZJ(orInitPublicAreaCommon, c1587540rIzLIZ));
                    }
                    String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                    IBaseUser userInfo2 = iEmojiChatMessage.getUserInfo();
                    if (userInfo2 != null) {
                        idString = userInfo2.getIdString();
                    }
                    C1586680rHb c1586680rHb = new C1586680rHb(iEmojiChatMessage, c1586890rHw, Intrinsics.areEqual(currentUserIdStr, idString), z);
                    InterfaceC1585630rFu interfaceC1585630rFuLJIILJJIL2 = LJIILJJIL();
                    if (interfaceC1585630rFuLJIILJJIL2 != null) {
                        interfaceC1585630rFuLJIILJJIL2.Y8(c1586680rHb);
                    }
                }
            }
        }
    }

    public EmojiChatPublicScreenPluginV2(InterfaceC1591810rPs roomContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.b = dataCenter;
        this.c = roomContext;
    }
}
