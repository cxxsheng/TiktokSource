package X;

import X.AbstractC664820Pvh;
import android.content.Context;
import android.graphics.PointF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.AvatarType;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.dynamicelement.MultiLinkMicSeatGiftIconElement;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.theme.MultiLinkThemedCompetitionBusinessLayer;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.preonline.MultiLinkPreOnlineMicSeatBasicLayer;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.ThemedCompetitionQuickInteractView;
import com.bytedance.android.live.liveinteract.voicechat.view.VoiceChatRoomAnchorView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pu6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C663830Pu6<T extends AbstractC664820Pvh> implements InterfaceC663840Pu7<T> {
    public final ViewGroup a;
    public final List<InterfaceC663840Pu7<T>> b;
    public ViewGroup c;

    @Override // X.InterfaceC663840Pu7
    public final void onDetach() {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC663840Pu7) it.next()).onDetach();
        }
    }

    public final C666550PyU LJIIIIZZ() {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC663840Pu7 interfaceC663840Pu7 = (InterfaceC663840Pu7) it.next();
            if (interfaceC663840Pu7 instanceof C663830Pu6) {
                return ((C663830Pu6) interfaceC663840Pu7).LJIIIIZZ();
            }
            if (interfaceC663840Pu7 instanceof C666550PyU) {
                return (C666550PyU) interfaceC663840Pu7;
            }
        }
        return null;
    }

    public final C664680PvT LJIIJJI() {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC663840Pu7 interfaceC663840Pu7 = (InterfaceC663840Pu7) it.next();
            if (interfaceC663840Pu7 instanceof C663830Pu6) {
                return ((C663830Pu6) interfaceC663840Pu7).LJIIJJI();
            }
            if ((interfaceC663840Pu7 instanceof C664680PvT) && ((InterfaceC663300PtF) interfaceC663840Pu7).LJFF()) {
                return (C664680PvT) interfaceC663840Pu7;
            }
        }
        return null;
    }

    public final C663160Pt1 LJIILIIL() {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC663840Pu7 interfaceC663840Pu7 = (InterfaceC663840Pu7) it.next();
            if (interfaceC663840Pu7 instanceof C663830Pu6) {
                return ((C663830Pu6) interfaceC663840Pu7).LJIILIIL();
            }
            if (interfaceC663840Pu7 instanceof C663160Pt1) {
                return (C663160Pt1) interfaceC663840Pu7;
            }
        }
        return null;
    }

    public final MultiLinkPreOnlineMicSeatBasicLayer LJIILJJIL() {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC663840Pu7 interfaceC663840Pu7 = (InterfaceC663840Pu7) it.next();
            if (interfaceC663840Pu7 instanceof C663830Pu6) {
                return ((C663830Pu6) interfaceC663840Pu7).LJIILJJIL();
            }
            if (interfaceC663840Pu7 instanceof MultiLinkPreOnlineMicSeatBasicLayer) {
                return (MultiLinkPreOnlineMicSeatBasicLayer) interfaceC663840Pu7;
            }
        }
        return null;
    }

    public final View LJIILL() {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC663840Pu7 interfaceC663840Pu7 = (InterfaceC663840Pu7) it.next();
            if (interfaceC663840Pu7 instanceof C663830Pu6) {
                return ((C663830Pu6) interfaceC663840Pu7).LJIILL();
            }
            if (interfaceC663840Pu7 instanceof C664680PvT) {
                ((InterfaceC663300PtF) interfaceC663840Pu7).LIZLLL();
                return ((C664680PvT) interfaceC663840Pu7).LJJIIJZLJL();
            }
        }
        return null;
    }

    public final Integer LJIILLIIL() {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC663840Pu7 interfaceC663840Pu7 = (InterfaceC663840Pu7) it.next();
            if (interfaceC663840Pu7 instanceof C663830Pu6) {
                return ((C663830Pu6) interfaceC663840Pu7).LJIILLIIL();
            }
            if (interfaceC663840Pu7 instanceof C664680PvT) {
                ((InterfaceC663300PtF) interfaceC663840Pu7).LIZLLL();
                return ((C664680PvT) interfaceC663840Pu7).LJJIIZ();
            }
        }
        return null;
    }

    public final C663430PtS LJIIZILJ() {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC663840Pu7 interfaceC663840Pu7 = (InterfaceC663840Pu7) it.next();
            if (interfaceC663840Pu7 instanceof C663830Pu6) {
                return ((C663830Pu6) interfaceC663840Pu7).LJIIZILJ();
            }
            if (interfaceC663840Pu7 instanceof C663430PtS) {
                return (C663430PtS) interfaceC663840Pu7;
            }
        }
        return null;
    }

    public final C664490PvA LJIJ() {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC663840Pu7 interfaceC663840Pu7 = (InterfaceC663840Pu7) it.next();
            if (interfaceC663840Pu7 instanceof C663830Pu6) {
                return ((C663830Pu6) interfaceC663840Pu7).LJIJ();
            }
            if (interfaceC663840Pu7 instanceof C664490PvA) {
                return (C664490PvA) interfaceC663840Pu7;
            }
        }
        return null;
    }

    public final MultiLinkThemedCompetitionBusinessLayer LJIJJ() {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC663840Pu7 interfaceC663840Pu7 = (InterfaceC663840Pu7) it.next();
            if (interfaceC663840Pu7 instanceof C663830Pu6) {
                return ((C663830Pu6) interfaceC663840Pu7).LJIJJ();
            }
            if (interfaceC663840Pu7 instanceof MultiLinkThemedCompetitionBusinessLayer) {
                return (MultiLinkThemedCompetitionBusinessLayer) interfaceC663840Pu7;
            }
        }
        return null;
    }

    @Override // X.InterfaceC663840Pu7
    public final View LJJJJJL() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.getContext()), R.layout.__res_0x7f0d3ce8, this.a, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.c = viewGroup;
        Intrinsics.checkNotNull(viewGroup);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            View viewLJJJJJL = ((InterfaceC663840Pu7) it.next()).LJJJJJL();
            if (viewLJJJJJL != null) {
                ViewGroup viewGroup2 = this.c;
                Intrinsics.checkNotNull(viewGroup2);
                viewGroup2.addView(viewLJJJJJL);
            }
        }
        ViewGroup viewGroup3 = this.c;
        Intrinsics.checkNotNull(viewGroup3);
        viewGroup3.setClipChildren(false);
        this.a.setClipChildren(false);
        ViewGroup viewGroup4 = this.c;
        Intrinsics.checkNotNull(viewGroup4);
        return viewGroup4;
    }

    public final C659260Pmj LJI() {
        InterfaceC663840Pu7 interfaceC663840Pu7;
        View viewLIZ;
        String idString;
        String str;
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        IBaseUser user;
        IImageModel iImageModelLJIIIZ;
        List<String> urls;
        C0CI6 c0ci62;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2;
        IBaseUser user2;
        Iterator it = ((ArrayList) this.b).iterator();
        do {
            ImageView imageView = null;
            str = null;
            str = null;
            str = null;
            str = null;
            str = null;
            str = null;
            if (!it.hasNext()) {
                return null;
            }
            interfaceC663840Pu7 = (InterfaceC663840Pu7) it.next();
            if (interfaceC663840Pu7 instanceof C663830Pu6) {
                return ((C663830Pu6) interfaceC663840Pu7).LJI();
            }
            if (interfaceC663840Pu7 instanceof C666550PyU) {
                C666550PyU c666550PyU = (C666550PyU) interfaceC663840Pu7;
                c666550PyU.getClass();
                C666560PyV c666560PyV = c666550PyU.i;
                if (c666560PyV != null) {
                    imageView = c666560PyV.LIZIZ;
                }
                return new C659260Pmj(imageView, null, null, false, 0.0f, 0.0f, null, false, null, null, null, 2040);
            }
            if (interfaceC663840Pu7 instanceof C664680PvT) {
                ((InterfaceC663300PtF) interfaceC663840Pu7).LIZLLL();
                return ((C664680PvT) interfaceC663840Pu7).LJI();
            }
            if (interfaceC663840Pu7 instanceof MultiLinkPreOnlineMicSeatBasicLayer) {
                MultiLinkPreOnlineMicSeatBasicLayer multiLinkPreOnlineMicSeatBasicLayer = (MultiLinkPreOnlineMicSeatBasicLayer) interfaceC663840Pu7;
                multiLinkPreOnlineMicSeatBasicLayer.getClass();
                return new C659260Pmj(multiLinkPreOnlineMicSeatBasicLayer.d, null, null, false, 0.0f, 0.0f, null, false, null, null, null, 2040);
            }
            if (interfaceC663840Pu7 instanceof InterfaceC663300PtF) {
                InterfaceC663300PtF interfaceC663300PtF = (InterfaceC663300PtF) interfaceC663840Pu7;
                interfaceC663300PtF.LIZLLL();
                return interfaceC663300PtF.LJI();
            }
        } while (!(interfaceC663840Pu7 instanceof C663310PtG));
        C663310PtG c663310PtG = (C663310PtG) interfaceC663840Pu7;
        c663310PtG.getClass();
        VoiceChatRoomAnchorView voiceChatRoomAnchorView = c663310PtG.e;
        if (voiceChatRoomAnchorView != null) {
            viewLIZ = voiceChatRoomAnchorView.LIZ(R.id._08__res_0x7f0ab104);
        } else {
            viewLIZ = null;
        }
        C664550PvG c664550PvG = c663310PtG.d;
        if (c664550PvG != null && (c0ci62 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge2 = c0ci62.LIZ) != null && (user2 = iLinkPlayerInfoBridge2.getUser()) != null) {
            idString = user2.getIdString();
        } else {
            idString = null;
        }
        C664550PvG c664550PvG2 = c663310PtG.d;
        if (c664550PvG2 != null && (c0ci6 = c664550PvG2.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null && (user = iLinkPlayerInfoBridge.getUser()) != null && (iImageModelLJIIIZ = C309430Bxq.LJIIIZ(AvatarType.AVATAR_THUMB.getValue(), user)) != null && (urls = iImageModelLJIIIZ.getUrls()) != null) {
            str = urls.get(0);
        }
        return new C659260Pmj(viewLIZ, null, idString, false, 0.0f, 0.0f, str, false, null, null, null, 1976);
    }

    public final PointF LJII() {
        LinkMicQuickInteractView linkMicQuickInteractView;
        LinkMicQuickInteractView linkMicQuickInteractView2;
        Pair pair;
        TextView textView;
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC663840Pu7 interfaceC663840Pu7 = (InterfaceC663840Pu7) it.next();
            if (interfaceC663840Pu7 instanceof C663830Pu6) {
                return ((C663830Pu6) interfaceC663840Pu7).LJII();
            }
            if (interfaceC663840Pu7 instanceof C664680PvT) {
                MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement = ((C664680PvT) interfaceC663840Pu7).f1981m;
                if (multiLinkMicSeatGiftIconElement == null || (linkMicQuickInteractView = multiLinkMicSeatGiftIconElement.LIZIZ) == null || linkMicQuickInteractView.getVisibility() != 0 || (linkMicQuickInteractView2 = multiLinkMicSeatGiftIconElement.LIZIZ) == null) {
                    return null;
                }
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(linkMicQuickInteractView2.f, iArr);
                C665240PwN c665240PwN = linkMicQuickInteractView2.n;
                View currentView = c665240PwN.LJI.LIZ.getCurrentView();
                if ((currentView instanceof TextView) && (textView = (TextView) currentView) != null) {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                    int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                    CharSequence text = textView.getText();
                    textView.setText(linkMicQuickInteractView2.x);
                    textView.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    c665240PwN.LJI.LIZ.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    int measuredWidth = c665240PwN.LJI.LIZ.getMeasuredWidth();
                    int measuredWidth2 = textView.getMeasuredWidth();
                    textView.setText(text);
                    pair = new Pair(Integer.valueOf(measuredWidth2), Integer.valueOf(measuredWidth));
                } else {
                    pair = new Pair(Integer.valueOf(c665240PwN.LJI.LIZ.getCurrentView().getWidth()), Integer.valueOf(c665240PwN.LJI.LIZ.getWidth()));
                }
                int iIntValue = ((Number) pair.getFirst()).intValue();
                if (iIntValue > ((Number) pair.getSecond()).intValue()) {
                    iArr[0] = iArr[0] - (iIntValue - linkMicQuickInteractView2.n.LJI.LIZ.getWidth());
                }
                return new PointF(iArr[0], iArr[1]);
            }
        }
        return null;
    }

    public final PointF LJIJI() {
        int width;
        TextView textView;
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC663840Pu7 interfaceC663840Pu7 = (InterfaceC663840Pu7) it.next();
            if (interfaceC663840Pu7 instanceof C663830Pu6) {
                return ((C663830Pu6) interfaceC663840Pu7).LJIJI();
            }
            if (interfaceC663840Pu7 instanceof MultiLinkThemedCompetitionBusinessLayer) {
                MultiLinkThemedCompetitionBusinessLayer multiLinkThemedCompetitionBusinessLayer = (MultiLinkThemedCompetitionBusinessLayer) interfaceC663840Pu7;
                if (multiLinkThemedCompetitionBusinessLayer.LJIIJJI().getVisibility() != 0) {
                    return null;
                }
                ThemedCompetitionQuickInteractView themedCompetitionQuickInteractViewLJIIJJI = multiLinkThemedCompetitionBusinessLayer.LJIIJJI();
                int i = multiLinkThemedCompetitionBusinessLayer.e;
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(themedCompetitionQuickInteractViewLJIIJJI.d, iArr);
                if (i == 5 || i == 12) {
                    C665240PwN c665240PwN = themedCompetitionQuickInteractViewLJIIJJI.i;
                    View currentView = c665240PwN.LJI.LIZ.getCurrentView();
                    if ((currentView instanceof TextView) && (textView = (TextView) currentView) != null) {
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                        CharSequence text = textView.getText();
                        textView.setText(themedCompetitionQuickInteractViewLJIIJJI.j);
                        textView.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        width = textView.getMeasuredWidth();
                        textView.setText(text);
                    } else {
                        width = c665240PwN.LJI.LIZ.getCurrentView().getWidth();
                    }
                    if (width > themedCompetitionQuickInteractViewLJIIJJI.i.LJI.LIZ.getWidth()) {
                        if (i != 5) {
                            if (i == 12) {
                                iArr[0] = iArr[0] - (width - themedCompetitionQuickInteractViewLJIIJJI.i.LJI.LIZ.getWidth());
                            }
                        } else {
                            iArr[0] = iArr[0] - ((width - themedCompetitionQuickInteractViewLJIIJJI.i.LJI.LIZ.getWidth()) / 2);
                        }
                    }
                }
                return new PointF(iArr[0], iArr[1]);
            }
        }
        return null;
    }

    public final void LJ(InterfaceC663840Pu7 layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        ((ArrayList) this.b).add(layer);
    }

    public C663830Pu6(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = parent;
        this.b = new ArrayList();
    }

    @Override // X.InterfaceC663840Pu7
    public void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC663840Pu7) it.next()).LIZ(context);
        }
    }

    @Override // X.InterfaceC663840Pu7
    public final void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC663840Pu7) it.next()).LIZJ(context);
        }
    }

    public final View LJIIL(int i) {
        View viewLJIIJJI;
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC663840Pu7 interfaceC663840Pu7 = (InterfaceC663840Pu7) it.next();
            if (interfaceC663840Pu7 instanceof C663830Pu6) {
                return ((C663830Pu6) interfaceC663840Pu7).LJIIL(i);
            }
            if ((interfaceC663840Pu7 instanceof AbstractC663910PuE) && (viewLJIIJJI = ((AbstractC663290PtE) interfaceC663840Pu7).LJIIJJI(i)) != null) {
                return viewLJIIJJI;
            }
        }
        return null;
    }

    public final void LJJ(int i) {
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            viewGroup.setVisibility(i);
        }
        List<InterfaceC663840Pu7<T>> list = this.b;
        if (list != null) {
            Iterator<InterfaceC663840Pu7<T>> it = list.iterator();
            while (it.hasNext()) {
                View viewLJJJJJL = it.next().LJJJJJL();
                if (viewLJJJJJL != null) {
                    viewLJJJJJL.setVisibility(i);
                }
            }
        }
    }

    @Override // X.InterfaceC663840Pu7
    /* renamed from: LJIJJLI, reason: merged with bridge method [inline-methods] */
    public void LIZIZ(int i, AbstractC664820Pvh itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC663840Pu7) it.next()).LIZIZ(itemData, i);
        }
    }

    public final void LJIIJ(int i, C0CAT action, Object obj) {
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC663840Pu7 interfaceC663840Pu7 = (InterfaceC663840Pu7) it.next();
            if (interfaceC663840Pu7 instanceof C663830Pu6) {
                ((C663830Pu6) interfaceC663840Pu7).LJIIJ(i, action, obj);
                return;
            } else if (interfaceC663840Pu7 instanceof InterfaceC662920Psd) {
                ((InterfaceC662920Psd) interfaceC663840Pu7).LJIIJ(i, action, obj);
            }
        }
    }

    @Override // X.InterfaceC663840Pu7
    /* renamed from: LJIL, reason: merged with bridge method [inline-methods] */
    public void LJIIIZ(T itemData, int i, Bundle payload) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        try {
            Iterator it = ((ArrayList) this.b).iterator();
            while (it.hasNext()) {
                ((InterfaceC663840Pu7) it.next()).LJIIIZ(itemData, i, payload);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.com29.lay1.ba.mul109", "obi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
