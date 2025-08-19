package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongAvatarMicSeatView;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0PvQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664650PvQ extends AbstractC663910PuE<C664550PvG> {
    public final C664680PvT e;
    public final CompositeDisposable f;
    public C664550PvG g;
    public LinkMicQuickInteractView h;
    public RequestSongAvatarMicSeatView i;
    public Context j;

    @Override // X.AbstractC663290PtE
    public final int LJIILIIL() {
        return R.layout.__res_0x7f0d37e8;
    }

    @Override // X.AbstractC663290PtE
    public final String LJIILL() {
        return "MultiLinkRequestSongAvatarMicSeatLayer";
    }

    @Override // X.AbstractC663910PuE
    public final IVoiceLiveTheme LJIJI() {
        C664550PvG c664550PvG = this.g;
        if (c664550PvG != null) {
            return c664550PvG.LIZJ;
        }
        return null;
    }

    public final void LJJ() throws Throwable {
        if (this.j == null) {
            return;
        }
        RequestSongAvatarMicSeatView requestSongAvatarMicSeatView = this.i;
        if (requestSongAvatarMicSeatView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestSongAvatarMicSeatView");
            requestSongAvatarMicSeatView = null;
        }
        Context context = this.j;
        Intrinsics.checkNotNull(context);
        requestSongAvatarMicSeatView.LIZJ(context, this.h);
        LinkMicQuickInteractView linkMicQuickInteractView = this.h;
        if (linkMicQuickInteractView != null) {
            TimonTransmit.android_view_View_post(linkMicQuickInteractView, new Runnable() { // from class: X.0PvR
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:41:0x009d  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r7 = this;
                        X.0PvQ r3 = r7.a
                        com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView r4 = r3.h
                        if (r4 == 0) goto L9a
                        X.0CID r0 = com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext.x
                        r0.getClass()
                        com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext r0 = X.C0CID.LIZIZ()
                        r5 = 0
                        if (r0 == 0) goto L9d
                        X.04Zt r0 = r0.jl1()
                        if (r0 == 0) goto L9d
                        java.lang.Object r0 = r0.getValue()
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r1 = r0.booleanValue()
                        r0 = 1
                        if (r1 != r0) goto L9d
                    L25:
                        r2 = 0
                        if (r0 == 0) goto L9f
                        r0 = 4
                        r4.LJIIJJI(r0, r2)
                        android.view.ViewGroup r0 = r4.getExtraContainer()
                        r0.setVisibility(r5)
                        com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongAvatarMicSeatView r6 = r3.i
                        java.lang.String r5 = "requestSongAvatarMicSeatView"
                        if (r6 != 0) goto L3d
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                        r6 = r2
                    L3d:
                        android.view.ViewGroup$LayoutParams r1 = new android.view.ViewGroup$LayoutParams
                        r0 = -1
                        r1.<init>(r0, r0)
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r6, r1)
                        com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongAvatarMicSeatView r0 = r3.i
                        if (r0 != 0) goto L4e
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                        r0 = r2
                    L4e:
                        android.view.ViewParent r1 = r0.getParent()
                        boolean r0 = r1 instanceof android.view.ViewGroup
                        if (r0 == 0) goto L65
                        android.view.ViewGroup r1 = (android.view.ViewGroup) r1
                        if (r1 == 0) goto L65
                        com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongAvatarMicSeatView r0 = r3.i
                        if (r0 != 0) goto L62
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                        r0 = r2
                    L62:
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r1, r0)
                    L65:
                        android.view.ViewGroup r0 = r4.getExtraContainer()
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r0)
                        android.view.ViewGroup r1 = r4.getExtraContainer()
                        com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongAvatarMicSeatView r0 = r3.i
                        if (r0 != 0) goto L78
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                        r0 = r2
                    L78:
                        r1.addView(r0)
                        android.widget.ImageView r1 = r4.getStaticBg()
                        r0 = 8
                        r1.setVisibility(r0)
                        X.0PvG r0 = r3.g
                        if (r0 == 0) goto L9a
                        X.0CI6 r0 = r0.LJIIJ
                        if (r0 == 0) goto L9a
                        com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r1 = r0.LIZ
                        if (r1 == 0) goto L9a
                        com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongAvatarMicSeatView r0 = r3.i
                        if (r0 != 0) goto L9b
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                    L97:
                        r2.LIZIZ(r1)
                    L9a:
                        return
                    L9b:
                        r2 = r0
                        goto L97
                    L9d:
                        r0 = 0
                        goto L25
                    L9f:
                        r4.LJIIJJI(r5, r2)
                        java.lang.String r0 = "#FFFFFF"
                        r4.setTextColor(r0)
                        android.view.ViewGroup r0 = r4.getExtraContainer()
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r0)
                        android.view.ViewGroup r0 = r4.getMainContainer()
                        r0.setBackground(r2)
                        android.view.ViewGroup r0 = r4.getExtraContainer()
                        r0.setBackground(r2)
                        android.widget.ImageView r0 = r4.getStaticBg()
                        r0.setVisibility(r5)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC664660PvR.run():void");
                }
            });
        }
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void onDetach() {
        super.onDetach();
        RequestSongAvatarMicSeatView requestSongAvatarMicSeatView = this.i;
        RequestSongAvatarMicSeatView requestSongAvatarMicSeatView2 = null;
        if (requestSongAvatarMicSeatView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestSongAvatarMicSeatView");
            requestSongAvatarMicSeatView = null;
        }
        requestSongAvatarMicSeatView.LJ(0);
        requestSongAvatarMicSeatView.LIZLLL();
        LinkMicQuickInteractView linkMicQuickInteractView = this.h;
        if (linkMicQuickInteractView != null) {
            linkMicQuickInteractView.LJIIJJI(0, null);
            ViewGroup extraContainer = linkMicQuickInteractView.getExtraContainer();
            RequestSongAvatarMicSeatView requestSongAvatarMicSeatView3 = this.i;
            if (requestSongAvatarMicSeatView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("requestSongAvatarMicSeatView");
            } else {
                requestSongAvatarMicSeatView2 = requestSongAvatarMicSeatView3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(extraContainer, requestSongAvatarMicSeatView2);
        }
        this.f.dispose();
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZ(Context context) {
        LinkMicQuickInteractView linkMicQuickInteractView;
        float f;
        float f2;
        boolean z;
        ViewGroup.LayoutParams layoutParams;
        TextView textView;
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        this.i = new RequestSongAvatarMicSeatView(context);
        View viewLJIIJJI = this.e.LJIIJJI(R.id._0_7_res_0x7f0ab177);
        if (viewLJIIJJI instanceof LinkMicQuickInteractView) {
            linkMicQuickInteractView = (LinkMicQuickInteractView) viewLJIIJJI;
        } else {
            linkMicQuickInteractView = null;
        }
        this.h = linkMicQuickInteractView;
        this.j = context;
        MicSeatScene micSeatSceneLJIIZILJ = LJIIZILJ();
        MicSeatScene micSeatScene = MicSeatScene.AUDIO_LINK_STAGE_ENLARGE_MAIN;
        if (micSeatSceneLJIIZILJ == micSeatScene) {
            f = 13.0f;
        } else {
            f = 10.0f;
        }
        View viewLJIIJJI2 = this.e.LJIIJJI(R.id._0_c_res_0x7f0ab180);
        if ((viewLJIIJJI2 instanceof TextView) && (textView = (TextView) viewLJIIJJI2) != null) {
            textView.setTextSize(2, f);
        }
        if (LJIIZILJ() != MicSeatScene.AUDIO_LINK_STAGE_ENLARGE && LJIIZILJ() != micSeatScene) {
            f2 = 8.0f;
        } else {
            f2 = 12.0f;
        }
        View viewLJIIJJI3 = this.e.LJIIJJI(R.id._0___res_0x7f0ab17b);
        if (viewLJIIJJI3 != null && (layoutParams = viewLJIIJJI3.getLayoutParams()) != null) {
            layoutParams.width = C1621630sBy.LIZJ(f2);
            layoutParams.height = C1621630sBy.LIZJ(f2);
        }
        if (LJIIL() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && !C666900Pz3.LIZ(LJIIL())) {
            View viewLJIIJJI4 = this.e.LJIIJJI(R.id._0_e_res_0x7f0ab182);
            if (viewLJIIJJI4 != null) {
                LayoutParamExtensionsKt.LJIILJJIL(C1621630sBy.LIZJ(1.0f), viewLJIIJJI4);
                return;
            }
            return;
        }
        View viewLJIIJJI5 = this.e.LJIIJJI(R.id._0_e_res_0x7f0ab182);
        if (viewLJIIJJI5 == null) {
            return;
        }
        LayoutParamExtensionsKt.LJIILJJIL(C1621630sBy.LIZJ(3.0f), viewLJIIJJI5);
    }

    @Override // X.InterfaceC663840Pu7
    /* renamed from: LJJI, reason: merged with bridge method [inline-methods] */
    public final void LIZIZ(int i, C664550PvG itemData) throws Throwable {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJl1;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null && (interfaceC1162204ZtJl1 = interactiveSongContextLIZIZ.jl1()) != null && interfaceC1162204ZtJl1.getValue().booleanValue()) {
            LJJ();
        }
        this.g = itemData;
        RequestSongAvatarMicSeatView requestSongAvatarMicSeatView = this.i;
        if (requestSongAvatarMicSeatView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestSongAvatarMicSeatView");
            requestSongAvatarMicSeatView = null;
        }
        requestSongAvatarMicSeatView.LIZIZ(itemData.LJIIJ.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C664650PvQ(MicSeatScene scene, C664690PvU basicLayer, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(basicLayer, "basicLayer");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        this.e = basicLayer;
        this.f = new CompositeDisposable();
    }

    @Override // X.InterfaceC663840Pu7
    public final void LJIIIZ(Object obj, int i, Bundle payload) throws Throwable {
        Boolean bool;
        String idString;
        C664550PvG itemData = (C664550PvG) obj;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.g = itemData;
        for (String str : payload.keySet()) {
            if (str != null) {
                int iHashCode = str.hashCode();
                RequestSongAvatarMicSeatView requestSongAvatarMicSeatView = null;
                String anchorId = null;
                if (iHashCode != -2054590407) {
                    if (iHashCode != -1236292194) {
                        if (iHashCode == 618131157 && str.equals("payload_key_request_song_open_update")) {
                            Object obj2 = itemData.LJIIJ.LIZLLL.get("EXT_KEY_UPDATE_REQUEST_SONG_OPEN");
                            if ((obj2 instanceof Boolean) && (bool = (Boolean) obj2) != null) {
                                bool.booleanValue();
                                LJJ();
                            }
                        }
                    } else if (str.equals("payload_key_interact_song_golden_mic_info_update")) {
                        Object obj3 = itemData.LJIIJ.LIZLLL.get("EXT_KEY_UPDATE_INTERACT_SONG_GOLDEN_MIC_INFO");
                        if ((obj3 instanceof C0CIO) && obj3 != null) {
                            RequestSongAvatarMicSeatView requestSongAvatarMicSeatView2 = this.i;
                            if (requestSongAvatarMicSeatView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("requestSongAvatarMicSeatView");
                            } else {
                                requestSongAvatarMicSeatView = requestSongAvatarMicSeatView2;
                            }
                            requestSongAvatarMicSeatView.LIZLLL();
                        }
                    }
                } else if (str.equals("payload_key_play_mode_state_update")) {
                    IBaseUser user = itemData.LJIIJ.LIZ.getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    IRoom iRoom = itemData.LJII;
                    if (iRoom != null) {
                        anchorId = iRoom.getAnchorId();
                    }
                    if (Intrinsics.areEqual(idString, anchorId)) {
                        LIZIZ(i, itemData);
                    }
                }
            }
        }
    }
}
