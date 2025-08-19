package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.onecard.card.BdpCard;
import com.bytedance.bdp.app.onecard.card.BdpCardLoadCallback;
import com.bytedance.bdp.app.onecard.card.OneCard;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.onecard.model.ImOneCardViewContent;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageMenu;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.im.widget.OneCardRoundedFrameLayout;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0v1s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1730690v1s extends BasicViewHolder<C573310MTu> {
    public BdpCard M4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean H3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean K2() {
        return super.K2();
    }

    public final FrameLayout o4() {
        View view = this.y;
        if (view != null) {
            Intrinsics.checkNotNull(view);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.si9);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            return (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.si9);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        return (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        FrameLayout.LayoutParams layoutParams;
        super.s3();
        ViewGroup.LayoutParams layoutParams2 = o4().getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.gravity = 1;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1730690v1s(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void L3(ChatRoomState chatRoomState) {
        OneCardRoundedFrameLayout oneCardRoundedFrameLayout;
        boolean z;
        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
        super.L3(chatRoomState);
        FrameLayout frameLayoutO4 = o4();
        if ((frameLayoutO4 instanceof OneCardRoundedFrameLayout) && (oneCardRoundedFrameLayout = (OneCardRoundedFrameLayout) frameLayoutO4) != null) {
            if (chatRoomState != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            oneCardRoundedFrameLayout.setIntercept(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(msg.isSelf());
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MhB
            public final /* synthetic */ Message LJIIIZ;
            public final /* synthetic */ BaseContent LJIIJ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                Integer numValueOf;
                int msgType = this.LJIIIZ.getMsgType();
                BaseContent baseContent2 = this.LJIIJ;
                if (baseContent2 != null) {
                    numValueOf = Integer.valueOf(baseContent2.getType());
                } else {
                    numValueOf = null;
                }
                return MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.Like);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILJJIL() {
                Integer numValueOf;
                int msgType = this.LJIIIZ.getMsgType();
                BaseContent baseContent2 = this.LJIIJ;
                if (baseContent2 != null) {
                    numValueOf = Integer.valueOf(baseContent2.getType());
                } else {
                    numValueOf = null;
                }
                return MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.Delete);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILLIIL() {
                Integer numValueOf;
                if (!this.LJIIIZ.isSelf()) {
                    int msgType = this.LJIIIZ.getMsgType();
                    BaseContent baseContent2 = this.LJIIJ;
                    if (baseContent2 != null) {
                        numValueOf = Integer.valueOf(baseContent2.getType());
                    } else {
                        numValueOf = null;
                    }
                    if (MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.Report)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                Integer numValueOf;
                if (this.LJIIIZ.isSelf()) {
                    int msgType = this.LJIIIZ.getMsgType();
                    BaseContent baseContent2 = this.LJIIJ;
                    if (baseContent2 != null) {
                        numValueOf = Integer.valueOf(baseContent2.getType());
                    } else {
                        numValueOf = null;
                    }
                    if (MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.Recall)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                this.LJIIIZ = message;
                this.LJIIJ = baseContent;
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        int iIntValue;
        ViewGroup viewGroup;
        Integer intOrNull;
        Integer intOrNull2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        final Message message = item.LIZ;
        ImOneCardViewContent imOneCardViewContent = (ImOneCardViewContent) item.LIZIZ;
        if (imOneCardViewContent != null) {
            final FrameLayout frameLayoutO4 = o4();
            final String schema = imOneCardViewContent.getSchema();
            if (schema == null) {
                schema = "";
            }
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String width = imOneCardViewContent.getWidth();
            int iIntValue2 = 0;
            if (width != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(width)) != null) {
                iIntValue = intOrNull2.intValue();
            } else {
                iIntValue = 0;
            }
            int iLJ = ZoomUtils.LJ(context, iIntValue);
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            String height = imOneCardViewContent.getHeight();
            if (height != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(height)) != null) {
                iIntValue2 = intOrNull.intValue();
            }
            IMViewExtKt.LIZIZ(frameLayoutO4, ZoomUtils.LJ(context2, iIntValue2));
            IMViewExtKt.LJIIIZ(frameLayoutO4, iLJ);
            View viewLIZIZ = C1730700v1t.LIZIZ(message, schema);
            if (viewLIZIZ != null) {
                ViewParent parent = viewLIZIZ.getParent();
                if ((parent instanceof FrameLayout) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewLIZIZ);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayoutO4);
                frameLayoutO4.addView(viewLIZIZ);
                return;
            }
            OneCard oneCard = OneCard.INSTANCE;
            Context context3 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            BdpCard bdpCardCreateCard = oneCard.createCard(context3);
            bdpCardCreateCard.setCallHostMethodHandler(C1730700v1t.LIZ(message, this.n4, schema));
            bdpCardCreateCard.load(schema, new BdpCardLoadCallback() { // from class: X.0v21
                @Override // com.bytedance.bdp.app.onecard.card.BdpCardLoadCallback
                public final void onStageInfo(String stage, Map<String, String> map) {
                    Intrinsics.checkNotNullParameter(stage, "stage");
                    IMLog.i("OneCardBannerViewHolder", "bdpOneCard.onStageInfo()");
                }

                @Override // com.bytedance.bdp.app.onecard.card.BdpCardLoadCallback
                public final void onSuccess(BdpCard bdpCard, String str) {
                    Intrinsics.checkNotNullParameter(bdpCard, "bdpCard");
                    IMLog.i("OneCardBannerViewHolder", "bdpOneCard.onSuccess()");
                    this.LIZ.M4 = bdpCard;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayoutO4);
                    frameLayoutO4.addView(this.LIZ.M4);
                    String str2 = schema;
                    Message message2 = message;
                    BdpCard bdpCard2 = this.LIZ.M4;
                    Intrinsics.checkNotNull(bdpCard2, "null cannot be cast to non-null type android.view.View");
                    C1730700v1t.LIZJ(bdpCard2, str2, message2);
                }

                @Override // com.bytedance.bdp.app.onecard.card.BdpCardLoadCallback
                public final void onFail(int i2, String str, Exception exc) {
                    String message2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bdpOneCard.load() fail: code: ");
                    sb.append(i2);
                    sb.append(", msg: ");
                    sb.append(str);
                    sb.append(", e: ");
                    if (exc != null) {
                        message2 = exc.getMessage();
                    } else {
                        message2 = null;
                    }
                    sb.append(message2);
                    IMLog.e("OneCardBannerViewHolder", StringBuilderCache.release(sb));
                }
            });
        }
    }
}
