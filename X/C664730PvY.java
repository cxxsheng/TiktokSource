package X;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.dynamicelement.MultiLinkMicSeatGiftIconElement;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView;
import com.bytedance.android.livesdk.common.AnchorPauseTipsView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0PvY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664730PvY extends C664700PvV {
    public final LinkWindowLayoutConfig u;
    public C666690Pyi v;

    @Override // X.C664700PvV, X.AbstractC663290PtE
    public final int LJIILIIL() {
        return R.layout.__res_0x7f0d3dfb;
    }

    @Override // X.C664700PvV, X.AbstractC663290PtE
    public final String LJIILL() {
        return "MultiLinkDynamicFloatWindowFirstUserBasicLayer";
    }

    @Override // X.C664700PvV
    public final void LJJJJ() {
    }

    @Override // X.C664700PvV
    public final void LJJJI() {
        HSImageView hSImageView = this.h;
        if (hSImageView != null) {
            hSImageView.setVisibility(0);
        }
        super.LJJJI();
    }

    @Override // X.C664700PvV
    public final void LJJIZ() {
        ConstraintLayout constraintLayout = this.g;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        HSImageView hSImageView = this.h;
        if (hSImageView != null) {
            hSImageView.setVisibility(0);
        }
        HSImageView hSImageView2 = this.f;
        if (hSImageView2 != null) {
            hSImageView2.setVisibility(0);
        }
    }

    @Override // X.C664700PvV
    public final void LJJJ() {
        String idString;
        IRoom value;
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        IBaseUser user;
        TextView textView = this.k;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119f4c));
        }
        ConstraintLayout constraintLayout = this.g;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        HSImageView hSImageView = this.h;
        if (hSImageView != null) {
            hSImageView.setVisibility(8);
        }
        AnchorPauseTipsView anchorPauseTipsView = this.j;
        if (anchorPauseTipsView != null) {
            anchorPauseTipsView.setVisibility(0);
        }
        C664550PvG c664550PvG = this.e;
        String ownerUserIdString = null;
        if (c664550PvG != null && (c0ci6 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        }
        boolean zAreEqual = Intrinsics.areEqual(idString, ownerUserIdString);
        AnchorPauseTipsView anchorPauseTipsView2 = this.j;
        if (anchorPauseTipsView2 != null) {
            anchorPauseTipsView2.showTitleAndContent(zAreEqual);
        }
        MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement = this.f1981m;
        if (multiLinkMicSeatGiftIconElement != null) {
            multiLinkMicSeatGiftIconElement.LJ(4);
        }
        HSImageView hSImageView2 = this.f;
        if (hSImageView2 != null) {
            hSImageView2.setVisibility(0);
        }
    }

    public final void LJJJJIZL(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateGuestInfoVisibility, isVisible: ");
        sb.append(z);
        ALogger.i("MultiLinkDynamicFloatWindowFirstUserMicSeatBasicLayer", StringBuilderCache.release(sb));
        if (z) {
            HSImageView hSImageView = this.f;
            if (hSImageView != null) {
                hSImageView.setAlpha(1.0f);
            }
            ConstraintLayout constraintLayout = this.g;
            if (constraintLayout != null) {
                constraintLayout.setAlpha(1.0f);
                return;
            }
            return;
        }
        HSImageView hSImageView2 = this.f;
        if (hSImageView2 != null) {
            hSImageView2.setAlpha(0.0f);
        }
        ConstraintLayout constraintLayout2 = this.g;
        if (constraintLayout2 == null) {
            return;
        }
        constraintLayout2.setAlpha(0.0f);
    }

    @Override // X.C664700PvV, X.C664680PvT, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LIZIZ(C664550PvG c664550PvG, int i) {
        LIZIZ(i, c664550PvG);
    }

    @Override // X.C664700PvV, X.C664680PvT
    /* renamed from: LJJIIZI */
    public final void LIZIZ(int i, C664550PvG itemData) {
        String idString;
        String ownerUserIdString;
        String idString2;
        LinkMicQuickInteractView linkMicQuickInteractView;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        IBaseUser user = itemData.LJIIJ.LIZ.getUser();
        String ownerUserIdString2 = null;
        if (user != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if (currentRoom != null) {
            ownerUserIdString = currentRoom.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(idString, ownerUserIdString);
        LinkMicQuickInteractView linkMicQuickInteractView2 = (LinkMicQuickInteractView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_9_res_0x7f0ab179);
        LinkMicQuickInteractView linkMicQuickInteractView3 = (LinkMicQuickInteractView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_7_res_0x7f0ab177);
        if (zAreEqual) {
            MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement = this.f1981m;
            if (multiLinkMicSeatGiftIconElement != null) {
                multiLinkMicSeatGiftIconElement.LIZIZ = linkMicQuickInteractView2;
                multiLinkMicSeatGiftIconElement.LJ(8);
            }
        } else {
            MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement2 = this.f1981m;
            if (multiLinkMicSeatGiftIconElement2 != null) {
                multiLinkMicSeatGiftIconElement2.LIZIZ = linkMicQuickInteractView3;
            }
            if (linkMicQuickInteractView2 != null) {
                linkMicQuickInteractView2.setVisibility(8);
            }
        }
        C665230PwM c665230PwM = this.s;
        if (c665230PwM != null) {
            MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement3 = this.f1981m;
            if (multiLinkMicSeatGiftIconElement3 != null) {
                linkMicQuickInteractView = multiLinkMicSeatGiftIconElement3.LIZIZ;
            } else {
                linkMicQuickInteractView = null;
            }
            c665230PwM.LJII = linkMicQuickInteractView;
            c665230PwM.LJIIIIZZ = multiLinkMicSeatGiftIconElement3;
        }
        super.LIZIZ(i, itemData);
        if (i == 0) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LJIILLIIL(), new View.OnTouchListener() { // from class: X.0Pw0
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return false;
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILLIIL(), null);
            LJIILLIIL().setClickable(false);
        }
        TimonTransmit.android_view_View_post(LJIILLIIL(), new Runnable() { // from class: X.0Pvf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<Integer> list;
                C664730PvY c664730PvY = this.a;
                int width = c664730PvY.LJIILLIIL().getWidth();
                int height = this.a.LJIILLIIL().getHeight();
                this.a.LJIILLIIL().getWidth();
                this.a.LJIILLIIL().getHeight();
                c664730PvY.v = C666700Pyj.LIZ(width, height, this.a.u);
                C664730PvY c664730PvY2 = this.a;
                C664550PvG c664550PvG = c664730PvY2.e;
                if (c664550PvG != null) {
                    list = c664550PvG.LJIILJJIL;
                } else {
                    list = null;
                }
                HSImageView hSImageView = c664730PvY2.f;
                if (hSImageView != null) {
                    TimonTransmit.android_view_View_post(hSImageView, new RunnableC665110PwA(list, c664730PvY2));
                }
            }
        });
        IBaseUser user2 = itemData.LJIIJ.LIZ.getUser();
        if (user2 != null) {
            idString2 = user2.getIdString();
        } else {
            idString2 = null;
        }
        IRoom iRoom = itemData.LJII;
        if (iRoom != null) {
            ownerUserIdString2 = iRoom.getOwnerUserIdString();
        }
        if (Intrinsics.areEqual(idString2, ownerUserIdString2)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.ist).setVisibility(8);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.ist).setVisibility(0);
        }
    }

    @Override // X.C664700PvV, X.C664680PvT, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LJIIIZ(C664550PvG c664550PvG, int i, Bundle bundle) {
        LJIIIZ(c664550PvG, i, bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C664730PvY(MicSeatScene scene, LinkWindowLayoutConfig layoutConfig, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        this.u = layoutConfig;
    }

    @Override // X.C664680PvT, X.InterfaceC662920Psd
    public final void LJIIJ(int i, C0CAT action, Object obj) {
        Intrinsics.checkNotNullParameter(action, "action");
        super.LJIIJ(i, action, obj);
        if (Intrinsics.areEqual(action, C665030Pw2.LIZIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatchAction, UpdateXplayRunningState: ");
            sb.append(obj);
            ALogger.i("MultiLinkDynamicFloatWindowFirstUserMicSeatBasicLayer", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                LJJJJIZL(false);
            } else {
                LJJJJIZL(true);
            }
        }
    }

    @Override // X.C664700PvV, X.C664680PvT
    /* renamed from: LJJIJ */
    public final void LJIIIZ(C664550PvG itemData, int i, Bundle payload) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.LJIIIZ(itemData, i, payload);
        Iterator<String> it = payload.keySet().iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), "payload_key_not_audio_user_position_list")) {
                List<Integer> list = itemData.LJIILJJIL;
                HSImageView hSImageView = this.f;
                if (hSImageView != null) {
                    TimonTransmit.android_view_View_post(hSImageView, new RunnableC665110PwA(list, this));
                }
            }
        }
    }
}
