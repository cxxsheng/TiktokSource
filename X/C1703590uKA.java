package X;

import android.content.Context;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ImRefMsgUIOptExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.sharelive.ShareLiveContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveAnchorInfoCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveAnchorInfoState;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveAnchorInfoUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LivePendantInfoCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LivePendantInfoState;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LivePendantInfoUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveStatusCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveStatusCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveStatusState;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveStreamCoverCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveStreamCoverCellViewUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveStreamCoverState;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.test.ShareLivePendantShowConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.test.ShareLivePendantShowSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GetShopGuideInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uKA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703590uKA extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C0MXR<? extends BaseContent> f3669O;
    public final C1704980uMP<C0MXR<? extends BaseContent>> P;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MXR<? extends BaseContent>> LJIJ() {
        return this.P;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.1Cu3
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                LiveStreamCoverCellLogic liveStreamCoverCellLogic = new LiveStreamCoverCellLogic(this.LIZJ.P);
                liveStreamCoverCellLogic.setClass(LiveStreamCoverState.class, LiveStreamCoverCellViewUI.class);
                ((ArrayList) this.LIZ).add(liveStreamCoverCellLogic);
                LiveStatusCellLogic liveStatusCellLogic = new LiveStatusCellLogic(this.LIZJ.P);
                liveStatusCellLogic.setClass(LiveStatusState.class, LiveStatusCellUI.class);
                ((ArrayList) this.LIZ).add(liveStatusCellLogic);
                LiveAnchorInfoCellLogic liveAnchorInfoCellLogic = new LiveAnchorInfoCellLogic(this.LIZJ.P);
                liveAnchorInfoCellLogic.setClass(LiveAnchorInfoState.class, LiveAnchorInfoUI.class);
                ((ArrayList) this.LIZ).add(liveAnchorInfoCellLogic);
                ShareLivePendantShowSettings.LIZ.getClass();
                if (((ShareLivePendantShowConfig) ShareLivePendantShowSettings.LIZJ.getValue()).getShow() == 1) {
                    LivePendantInfoCellLogic livePendantInfoCellLogic = new LivePendantInfoCellLogic(this.LIZJ.P);
                    livePendantInfoCellLogic.setClass(LivePendantInfoState.class, LivePendantInfoUI.class);
                    ((ArrayList) this.LIZ).add(livePendantInfoCellLogic);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1715820udt().LIZJ(new AbstractC1705730uNc() { // from class: X.0uNe
            @Override // X.AbstractC1705730uNc
            public final void LIZ() {
                AbstractC1710600uVT<ShareLiveContainerUI> abstractC1710600uVT = new AbstractC1710600uVT<ShareLiveContainerUI>() { // from class: X.0uNi
                };
                abstractC1710600uVT.LIZ(ShareLiveContainerUI.class);
                ((ArrayList) this.LIZ).add(abstractC1710600uVT);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        return new DefaultLongClickHandler(baseContent, this, contextLJIILLIIL) { // from class: X.0uKB
            public final /* synthetic */ C1703590uKA LJIIJ;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIJ(final View v) {
                final ShareLiveContent shareLiveContent;
                Intrinsics.checkNotNullParameter(v, "v");
                final C1703590uKA c1703590uKA = this.LJIIJ;
                final Message message2 = this.LJIIIZ;
                T t2 = c1703590uKA.f3669O.LIZIZ;
                if ((t2 instanceof ShareLiveContent) && (shareLiveContent = (ShareLiveContent) t2) != null) {
                    shareLiveContent.requestShopGuideId(new InterfaceC1745800vQF() { // from class: X.0yFn
                        @Override // X.InterfaceC1745800vQF
                        public final void LIZ(GetShopGuideInfoResponse getShopGuideInfoResponse, Integer num, Throwable th) {
                            String str;
                            String message3;
                            if (getShopGuideInfoResponse == null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("shopGuideInfoResponse is null!statusCode:");
                                sb.append(num);
                                sb.append(", throwable: ");
                                if (th != null) {
                                    message3 = th.getMessage();
                                } else {
                                    message3 = null;
                                }
                                sb.append(message3);
                                IMLog.LIZJ(StringBuilderCache.release(sb));
                                return;
                            }
                            HashMap map = new HashMap();
                            ShareLiveContent shareLiveContent2 = shareLiveContent;
                            Message message4 = message2;
                            C1703590uKA c1703590uKA2 = c1703590uKA;
                            String roomOwnerId = shareLiveContent2.getRoomOwnerId();
                            String str2 = "";
                            if (roomOwnerId == null) {
                                roomOwnerId = "";
                            }
                            map.put("author_id", roomOwnerId);
                            String conversationId = message4.getConversationId();
                            if (conversationId == null) {
                                conversationId = "";
                            }
                            map.put("conversation_id", conversationId);
                            map.put("to_user_id", String.valueOf(C1754620veT.LJ(message4.getConversationId())));
                            map.put("chat_type", C1854550yFe.LJJ(c1703590uKA2.x));
                            map.put("group_type", C1854550yFe.LJJIII(c1703590uKA2.x));
                            Boolean boolIsShopGuide = getShopGuideInfoResponse.isShopGuide();
                            Boolean bool = Boolean.TRUE;
                            if (Intrinsics.areEqual(boolIsShopGuide, bool)) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            map.put("is_from_shopping_guide", str);
                            String shopGuideId = getShopGuideInfoResponse.getShopGuideId();
                            if (shopGuideId != null) {
                                str2 = shopGuideId;
                            }
                            map.put("shopping_guide_id", str2);
                            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                            c1849320y7D.LJIIZILJ(map);
                            C1866710yZG.LJFF("chat_share_live", c1849320y7D.builder());
                            if (!Intrinsics.areEqual(getShopGuideInfoResponse.isShopGuide(), bool)) {
                                return;
                            }
                            DmtToast.makeNeutralToast(v.getContext(), "你是导购员，分享将被记录").show();
                        }
                    });
                }
                super.LJIIJ(v);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextLJIILLIIL, this.LJIIIZ, baseContent);
                this.LJIIJ = this;
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1703590uKA(InjectionAware injectionAware, C0MXR<? extends BaseContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f3669O = data;
        this.P = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(message, baseContent, contextLJIILLIIL, zLJJJJJL) { // from class: X.0uIu
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                if (ImRefMsgUIOptExp.LIZ()) {
                    return true;
                }
                return this instanceof C0MFT;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                BaseContent baseContent2 = (BaseContent) this.f3669O.LIZIZ;
                boolean z = false;
                if (baseContent2 != null && baseContent2.getType() == 2104) {
                    z = true;
                }
                return !z;
            }
        };
    }
}
