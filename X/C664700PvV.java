package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.dynamicelement.MultiLinkMicSeatGiftIconElement;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.livesdk.chatroom.bl.IMessageConstructHelper;
import com.bytedance.android.livesdk.common.AnchorPauseTipsView;
import com.bytedance.android.livesdk.interact.VolumeAnimUtils;
import com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PvV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C664700PvV extends C664680PvT {
    public C665230PwM s;

    /* renamed from: t, reason: collision with root package name */
    public C664710PvW f1983t;

    @Override // X.AbstractC663290PtE
    public int LJIILIIL() {
        return R.layout.__res_0x7f0d3df5;
    }

    @Override // X.AbstractC663290PtE
    public String LJIILL() {
        return "MultiLinkCommonGuestMicSeatBasicLayer";
    }

    @Override // X.C664680PvT
    public final C665230PwM LJJIIJ() {
        return this.s;
    }

    public void LJJIZ() {
        HSImageView hSImageView = this.f;
        if (hSImageView != null) {
            hSImageView.setVisibility(0);
        }
        ConstraintLayout constraintLayout = this.g;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
    }

    public void LJJJ() {
        AnchorPauseTipsView anchorPauseTipsView = this.j;
        if (anchorPauseTipsView != null) {
            anchorPauseTipsView.setVisibility(0);
        }
        TextView textView = this.k;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119f4c));
        }
        MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement = this.f1981m;
        if (multiLinkMicSeatGiftIconElement != null) {
            multiLinkMicSeatGiftIconElement.LJ(4);
        }
        HSImageView hSImageView = this.f;
        if (hSImageView != null) {
            hSImageView.setVisibility(0);
        }
        ConstraintLayout constraintLayout = this.g;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
    }

    public void LJJJJ() {
        float f;
        AnchorPauseTipsView anchorPauseTipsView = this.j;
        if (anchorPauseTipsView != null) {
            anchorPauseTipsView.E1();
            Integer numLJI = C309430Bxq.LJI();
            if (numLJI != null && (numLJI.intValue() == 109 || numLJI.intValue() == 111 || numLJI.intValue() == 109)) {
                f = 5.0f;
            } else {
                f = 10.0f;
            }
            anchorPauseTipsView.H1(f, R.drawable.__res_0x7f086ce8, true);
            AnchorPauseTipsView.updateNeedRadiusAdjust$default(anchorPauseTipsView, true, 0, 2, null);
        }
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void onDetach() {
        String idString;
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        IBaseUser user;
        super.onDetach();
        C665230PwM c665230PwM = this.s;
        if (c665230PwM != null) {
            C664550PvG c664550PvG = this.e;
            if (c664550PvG != null && (c0ci6 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            c665230PwM.LIZIZ(idString);
        }
    }

    @Override // X.C664680PvT
    public final void LJJIJIIJI() {
        C0CI6 c0ci6;
        InterfaceC664060PuT interfaceC664060PuTLJIILJJIL;
        C0CI6 c0ci62;
        InterfaceC664060PuT interfaceC664060PuTLJIILJJIL2;
        C315230CHe c315230CHe = C0C3A.LIZ;
        C664550PvG c664550PvG = this.e;
        C0CI6 c0ci63 = null;
        if (c664550PvG != null) {
            c0ci6 = c664550PvG.LJIIJ;
        } else {
            c0ci6 = null;
        }
        boolean z = true;
        if (C0C3A.LIZ(c0ci6, null)) {
            HSImageView hSImageView = this.f;
            if (hSImageView != null) {
                hSImageView.setVisibility(8);
            }
            ConstraintLayout constraintLayout = this.g;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
            }
            C664550PvG c664550PvG2 = this.e;
            if (c664550PvG2 != null && (interfaceC664060PuTLJIILJJIL2 = LJIILJJIL()) != null) {
                interfaceC664060PuTLJIILJJIL2.t0(c664550PvG2, true);
            }
            LJJIJL();
        } else {
            HSImageView hSImageView2 = this.f;
            if (hSImageView2 != null) {
                hSImageView2.setVisibility(0);
            }
            ConstraintLayout constraintLayout2 = this.g;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(0);
            }
            C664550PvG c664550PvG3 = this.e;
            if (c664550PvG3 != null && (interfaceC664060PuTLJIILJJIL = LJIILJJIL()) != null) {
                interfaceC664060PuTLJIILJJIL.t0(c664550PvG3, false);
            }
        }
        C664550PvG c664550PvG4 = this.e;
        if (c664550PvG4 == null || (c0ci62 = c664550PvG4.LJIIJ) == null || !C0CI5.LIZIZ(c0ci62)) {
            z = false;
        }
        C665230PwM c665230PwM = this.s;
        if (c665230PwM != null) {
            C664550PvG c664550PvG5 = this.e;
            if (c664550PvG5 != null) {
                c0ci63 = c664550PvG5.LJIIJ;
            }
            c665230PwM.LIZLLL(z, c0ci63);
        }
    }

    public void LJJJI() {
        C0CI6 c0ci6;
        C0CI6 c0ci62;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement;
        InterfaceC308290Bw0 interfaceC308290Bw0LIZJ;
        String realNickName;
        C0CI6 c0ci63;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2;
        IBaseUser user;
        TextView textView = this.k;
        if (textView != null) {
            C664550PvG c664550PvG = this.e;
            if (c664550PvG != null && (c0ci63 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge2 = c0ci63.LIZ) != null && (user = iLinkPlayerInfoBridge2.getUser()) != null) {
                realNickName = user.getRealNickName();
            } else {
                realNickName = null;
            }
            textView.setText(realNickName);
        }
        AnchorPauseTipsView anchorPauseTipsView = this.j;
        if (anchorPauseTipsView != null) {
            anchorPauseTipsView.setVisibility(8);
        }
        C664550PvG c664550PvG2 = this.e;
        if (c664550PvG2 != null && (c0ci62 = c664550PvG2.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci62.LIZ) != null && iLinkPlayerInfoBridge.isOpenSendGift()) {
            C306580BtF.k.getClass();
            if (!C306570BtE.LJ()) {
                SelfDisciplineContext.i.getClass();
                if (!C311330C2e.LJI()) {
                    C307130Bu8.e.getClass();
                    if (!C307120Bu7.LJII()) {
                        C306480Bt5.h.getClass();
                        InterfaceC308290Bw0 interfaceC308290Bw0LIZJ2 = C306470Bt4.LIZJ();
                        if ((interfaceC308290Bw0LIZJ2 == null || !interfaceC308290Bw0LIZJ2.LLLLIL() || ((interfaceC308290Bw0LIZJ = C306470Bt4.LIZJ()) != null && interfaceC308290Bw0LIZJ.n())) && (multiLinkMicSeatGiftIconElement = this.f1981m) != null) {
                            multiLinkMicSeatGiftIconElement.LJ(0);
                        }
                    }
                }
            }
        }
        C315230CHe c315230CHe = C0C3A.LIZ;
        C664550PvG c664550PvG3 = this.e;
        if (c664550PvG3 != null) {
            c0ci6 = c664550PvG3.LJIIJ;
        } else {
            c0ci6 = null;
        }
        if (C0C3A.LIZ(c0ci6, null)) {
            HSImageView hSImageView = this.f;
            if (hSImageView != null) {
                hSImageView.setVisibility(8);
            }
            ConstraintLayout constraintLayout = this.g;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
                return;
            }
            return;
        }
        HSImageView hSImageView2 = this.f;
        if (hSImageView2 != null) {
            hSImageView2.setVisibility(0);
        }
        ConstraintLayout constraintLayout2 = this.g;
        if (constraintLayout2 == null) {
            return;
        }
        constraintLayout2.setVisibility(0);
    }

    @Override // X.C664680PvT, X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LJJJJ();
    }

    public final void LJJJIL(boolean z) {
        Object obj;
        boolean z2;
        C0CI6 c0ci6;
        HashMap<String, C665270PwQ> map;
        C664550PvG c664550PvG = this.e;
        C665260PwP c665260PwP = null;
        if (c664550PvG != null && (map = c664550PvG.LJIIIIZZ) != null) {
            obj = (C665270PwQ) map.get("SEAT_WIDGET");
        } else {
            obj = null;
        }
        if (obj instanceof C665260PwP) {
            c665260PwP = (C665260PwP) obj;
        }
        C664550PvG c664550PvG2 = this.e;
        if (c664550PvG2 != null && (c0ci6 = c664550PvG2.LJIIJ) != null && C0CI5.LIZIZ(c0ci6)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            C665230PwM c665230PwM = this.s;
            if (c665230PwM != null) {
                c665230PwM.LIZJ(c665260PwP, z2, true);
                return;
            }
            return;
        }
        C665230PwM c665230PwM2 = this.s;
        if (c665230PwM2 == null) {
            return;
        }
        c665230PwM2.LIZJ(c665260PwP, z2, false);
    }

    @Override // X.C664680PvT, X.InterfaceC663270PtC
    public void onEmojiAnimEvent(AbstractC659210Pme event) {
        C659190Pmc c659190Pmc;
        DynamicEmojiCoreInfo dynamicEmojiCoreInfo;
        TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji;
        InterfaceC664060PuT interfaceC664060PuTLJIILJJIL;
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event instanceof C659190Pmc) && (dynamicEmojiCoreInfo = (c659190Pmc = (C659190Pmc) event).LIZ) != null && (talkRoomBaseDynamicEmoji = dynamicEmojiCoreInfo.LIZIZ) != null && talkRoomBaseDynamicEmoji.isRandomEmoji && (interfaceC664060PuTLJIILJJIL = LJIILJJIL()) != null) {
            ILinkMicDynamicEmojiMessage linkMicDynamicEmojiMessage = IMessageConstructHelper.getLinkMicDynamicEmojiMessage(c659190Pmc.LIZ);
            Intrinsics.checkNotNullExpressionValue(linkMicDynamicEmojiMessage, "getLinkMicDynamicEmojiMessage(...)");
            interfaceC664060PuTLJIILJJIL.LJJLIIIJLLLLLLLZ(linkMicDynamicEmojiMessage);
        }
    }

    @Override // X.C664680PvT, X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZ(Context context) {
        C663160Pt1 c663160Pt1D;
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        new VolumeAnimUtils(this.i);
        C664550PvG c664550PvG = this.e;
        LinkMicQuickInteractView linkMicQuickInteractView = null;
        if (c664550PvG != null) {
            int i = c664550PvG.LIZ;
            InterfaceC664060PuT interfaceC664060PuTLJIILJJIL = LJIILJJIL();
            if (interfaceC664060PuTLJIILJJIL != null) {
                c663160Pt1D = interfaceC664060PuTLJIILJJIL.d(i);
            } else {
                c663160Pt1D = null;
            }
        } else {
            c663160Pt1D = null;
        }
        C665230PwM c665230PwM = new C665230PwM(LJIILLIIL(), c663160Pt1D, C309430Bxq.LJIIL(), LJIILJJIL());
        this.s = c665230PwM;
        MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement = this.f1981m;
        if (multiLinkMicSeatGiftIconElement != null) {
            linkMicQuickInteractView = multiLinkMicSeatGiftIconElement.LIZIZ;
        }
        c665230PwM.LJII = linkMicQuickInteractView;
        c665230PwM.LJIIIIZZ = multiLinkMicSeatGiftIconElement;
        boolean z = C668340Q3h.LIZ;
        if (C668340Q3h.LJIIJJI()) {
            this.f1983t = new C664710PvW(LJIIZILJ(), LJIILLIIL(), c663160Pt1D, C309430Bxq.LJIIL(), false, LJIILJJIL(), 48);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ac  */
    @Override // X.C664680PvT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIL(boolean r8) {
        /*
            r7 = this;
            X.0PvG r0 = r7.e
            if (r0 == 0) goto L78
            X.0CI6 r0 = r0.LJIIJ
            if (r0 == 0) goto L78
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r5 = r0.LIZ
            if (r5 == 0) goto L78
            int r0 = r5.getSilenceStatus()
            r3 = 1
            if (r0 == 0) goto Lb9
            r6 = 1
        L14:
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r5.getUser()
            r2 = 0
            if (r0 == 0) goto Lb6
            java.lang.String r1 = r0.getIdString()
        L1f:
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto Lb4
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto Lb4
            java.lang.String r0 = r0.getOwnerUserIdString()
        L35:
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            boolean r0 = X.C309430Bxq.LJJI()
            if (r0 != 0) goto L50
            X.0C7v r0 = X.InterfaceC309940Byf.o2
            r0.getClass()
            X.0Byf r0 = X.C312800C7v.LIZ()
            if (r0 == 0) goto L8b
            boolean r0 = r0.isEngineOn()
            if (r0 != r3) goto L8b
        L50:
            boolean r0 = r5.isSelfBackground()
            if (r0 != 0) goto L81
            com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus r0 = com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus.Normal
        L58:
            int[] r1 = X.C663410PtQ.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r3) goto L7d
            r0 = 2
            if (r1 == r0) goto L79
            r0 = 3
            if (r1 != r0) goto Lbc
            r7.LJJJ()
        L6b:
            X.0PwM r1 = r7.s
            if (r1 == 0) goto L78
            X.0PvG r0 = r7.e
            if (r0 == 0) goto L75
            X.0CI6 r2 = r0.LJIIJ
        L75:
            r1.LJI(r8, r2)
        L78:
            return
        L79:
            r7.LJJIZ()
            goto L6b
        L7d:
            r7.LJJJI()
            goto L6b
        L81:
            if (r6 != 0) goto L88
            if (r4 != 0) goto L88
            com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus r0 = com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus.Audio
            goto L58
        L88:
            com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus r0 = com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus.Leave
            goto L58
        L8b:
            if (r8 == 0) goto Lb1
            int r0 = r5.getSilenceStatus()
            if (r0 == 0) goto Lac
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r5.getUser()
            if (r0 == 0) goto Laa
            java.lang.String r1 = r0.getIdString()
        L9d:
            java.lang.String r0 = X.C309430Bxq.LJJJJZI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lac
        La7:
            com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus r0 = com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus.Leave
            goto L58
        Laa:
            r1 = r2
            goto L9d
        Lac:
            if (r4 != 0) goto La7
            com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus r0 = com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus.Audio
            goto L58
        Lb1:
            com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus r0 = com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus.Normal
            goto L58
        Lb4:
            r0 = r2
            goto L35
        Lb6:
            r1 = r2
            goto L1f
        Lb9:
            r6 = 0
            goto L14
        Lbc:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C664700PvV.LJJIJIL(boolean):void");
    }

    @Override // X.C664680PvT, X.InterfaceC663840Pu7
    public /* bridge */ /* synthetic */ void LIZIZ(C664550PvG c664550PvG, int i) {
        LIZIZ(i, c664550PvG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C664700PvV(MicSeatScene scene, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI(int r4, boolean r5) {
        /*
            r3 = this;
            if (r5 == 0) goto L14
            X.0PvW r2 = r3.f1983t
            if (r2 == 0) goto L14
            java.lang.String r1 = "RandomEmojiManager"
            java.lang.String r0 = "reset隐藏"
            com.bytedance.android.live.core.log.ALogger.w(r1, r0)
            android.widget.FrameLayout r1 = r2.LJIIZILJ
            r0 = 8
            r1.setVisibility(r0)
        L14:
            X.0PvW r2 = r3.f1983t
            if (r2 == 0) goto L3c
            X.0PvG r0 = r3.e
            if (r0 == 0) goto L5e
            X.0CI6 r0 = r0.LJIIJ
            if (r0 == 0) goto L5e
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r0.LIZ
            if (r0 == 0) goto L5e
            boolean r1 = r0.isEnlarged()
            r0 = 1
            if (r1 != r0) goto L5e
        L2b:
            r2.LJIILIIL = r0
            java.lang.String r1 = r2.LJIIL
            if (r1 == 0) goto L3c
            java.lang.String r0 = r2.LIZJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r2.LIZIZ(r0)
        L3c:
            X.0PvG r0 = r3.e
            r2 = 0
            if (r0 == 0) goto L5c
            java.util.HashMap<java.lang.String, X.0PwQ> r1 = r0.LJIIIIZZ
            if (r1 == 0) goto L5c
            java.lang.String r0 = "RANDOM_EMOJI"
            java.lang.Object r1 = r1.get(r0)
            X.0PwQ r1 = (X.C665270PwQ) r1
        L4d:
            boolean r0 = r1 instanceof X.C664810Pvg
            if (r0 == 0) goto L54
            r2 = r1
            X.0Pvg r2 = (X.C664810Pvg) r2
        L54:
            X.0PvW r0 = r3.f1983t
            if (r0 == 0) goto L5b
            r0.LIZLLL(r4, r2)
        L5b:
            return
        L5c:
            r1 = r2
            goto L4d
        L5e:
            r0 = 0
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C664700PvV.LJJJJI(int, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x012d  */
    @Override // X.C664680PvT
    /* renamed from: LJJIIZI */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZIZ(int r26, X.C664550PvG r27) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C664700PvV.LIZIZ(int, X.0PvG):void");
    }

    @Override // X.C664680PvT, X.InterfaceC663840Pu7
    public /* bridge */ /* synthetic */ void LJIIIZ(C664550PvG c664550PvG, int i, Bundle bundle) {
        LJIIIZ(c664550PvG, i, bundle);
    }

    @Override // X.C664680PvT
    /* renamed from: LJJIJ */
    public void LJIIIZ(C664550PvG itemData, int i, Bundle payload) {
        C665230PwM c665230PwM;
        C665210PwK c665210PwK;
        String str;
        C663160Pt1 c663160Pt1D;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.LJIIIZ(itemData, i, payload);
        for (String str2 : payload.keySet()) {
            if (str2 != null) {
                int iHashCode = str2.hashCode();
                if (iHashCode != -201720105) {
                    if (iHashCode != 1713471578) {
                        if (iHashCode == 2069147793 && str2.equals("payload_key_dynamic_data_update_for_seat_random_emoji_info")) {
                            LJJJJI(i, false);
                        }
                    } else if (str2.equals("payload_key_is_seat_anim_action_update")) {
                        Object objRemove = itemData.LJIIJ.LIZLLL.remove("EXT_KEY_SEAT_ANIM_ACTION");
                        if (!(objRemove instanceof Boolean)) {
                            objRemove = null;
                        }
                        Object objRemove2 = itemData.LJIIJ.LIZLLL.remove("EXT_KEY_SEAT_ANIM_ACTION_PAYLOAD");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ShowSeatAnim ");
                        sb.append(objRemove);
                        sb.append(' ');
                        sb.append(objRemove2);
                        C307660Buz.LIZ("ShowSeatAnim", StringBuilderCache.release(sb), false);
                        if (Intrinsics.areEqual(objRemove, Boolean.TRUE) && (c665230PwM = this.s) != null && (objRemove2 instanceof C665210PwK) && (c665210PwK = (C665210PwK) objRemove2) != null && (str = c665210PwK.LIZJ) != null) {
                            C665310PwU c665310PwU = new C665310PwU(str, 0, Uri.parse(c665210PwK.LIZIZ));
                            Integer num = c665230PwM.LJI;
                            if (num != null) {
                                int iIntValue = num.intValue();
                                InterfaceC664060PuT interfaceC664060PuT = c665230PwM.LIZJ;
                                if (interfaceC664060PuT != null && (c663160Pt1D = interfaceC664060PuT.d(iIntValue)) != null) {
                                    c663160Pt1D.LJ(c665310PwU);
                                }
                            }
                        }
                    }
                } else if (str2.equals("payload_key_dynamic_data_update_for_seat_widget_info")) {
                    LJJJIL(false);
                }
            }
        }
    }
}
