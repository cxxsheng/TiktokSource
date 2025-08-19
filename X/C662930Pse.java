package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractTask;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pse, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C662930Pse extends AbstractC663910PuE<C662940Psf> implements InterfaceC662920Psd<C662940Psf> {
    public C662940Psf e;
    public TextView f;
    public TextView g;
    public HSImageView h;
    public View i;
    public TextView j;
    public boolean k;
    public C662940Psf l;

    @Override // X.AbstractC663290PtE
    public final int LJIILIIL() {
        return R.layout.__res_0x7f0d3e00;
    }

    @Override // X.AbstractC663290PtE
    public final String LJIILL() {
        return "MultiLinkGameFunctionLayer";
    }

    @Override // X.AbstractC663910PuE
    public final IVoiceLiveTheme LJIJI() {
        C662940Psf c662940Psf = this.e;
        if (c662940Psf != null) {
            return c662940Psf.LIZJ;
        }
        return null;
    }

    public final void LJJI() {
        List<C2579309wy> list;
        String fanTicketDisplayStr;
        C664300Pur c664300Pur;
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        String idString;
        C664300Pur c664300Pur2;
        C0CI6 c0ci62;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2;
        IBaseUser user;
        if (LJIIL() == 0) {
            C651630PaQ.f.getClass();
            C651630PaQ c651630PaQLIZ = C651620PaP.LIZ();
            Object obj = null;
            if (c651630PaQLIZ != null) {
                list = c651630PaQLIZ.c;
            } else {
                list = null;
            }
            if (C651620PaP.LJ() && list != null && (!list.isEmpty())) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    String str = ((C2579309wy) next).a;
                    C662940Psf c662940Psf = this.l;
                    if (c662940Psf != null && (c664300Pur2 = c662940Psf.LJIILLIIL) != null && (c0ci62 = c664300Pur2.LJIIJ) != null && (iLinkPlayerInfoBridge2 = c0ci62.LIZ) != null && (user = iLinkPlayerInfoBridge2.getUser()) != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    if (Intrinsics.areEqual(str, idString)) {
                        obj = next;
                        break;
                    }
                }
                C2579309wy c2579309wy = (C2579309wy) obj;
                if (c2579309wy != null && !(!c2579309wy.b)) {
                    TextView textView = this.j;
                    if (textView != null) {
                        textView.setText(c2579309wy.c);
                    }
                } else {
                    TextView textView2 = this.j;
                    if (textView2 != null) {
                        textView2.setText("观战中");
                    }
                }
                this.k = true;
            } else {
                TextView textView3 = this.j;
                if (textView3 != null) {
                    C662940Psf c662940Psf2 = this.l;
                    if (c662940Psf2 == null || (c664300Pur = c662940Psf2.LJIILLIIL) == null || (c0ci6 = c664300Pur.LJIIJ) == null || (iLinkPlayerInfoBridge = c0ci6.LIZ) == null || (fanTicketDisplayStr = iLinkPlayerInfoBridge.getFanTicketDisplayStr()) == null) {
                        fanTicketDisplayStr = "";
                    }
                    textView3.setText(fanTicketDisplayStr);
                }
                this.k = false;
            }
            TextView textView4 = this.j;
            if (textView4 != null) {
                textView4.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView5 = this.j;
        if (textView5 == null) {
            return;
        }
        textView5.setVisibility(8);
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C666900Pz3.LIZ(LJIIL()) && LJIIL() != 0) {
            TextView textView = this.f;
            if (textView != null) {
                textView.setTextSize(6.0f);
            }
            TextView textView2 = this.g;
            if (textView2 != null) {
                textView2.setTextSize(6.0f);
            }
        }
    }

    public final void LJJIFFI(int i) {
        ImageView imageView;
        if (i != 0) {
            View view = this.i;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.i;
            if ((view2 instanceof ImageView) && (imageView = (ImageView) view2) != null) {
                imageView.setImageResource(R.drawable.__res_0x7f086d17);
                return;
            }
            return;
        }
        View view3 = this.i;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(8);
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._1_w_res_0x7f0ab805);
        this.h = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_v_res_0x7f0ab16b);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0___res_0x7f0ab17b);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_g_res_0x7f0ab184);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0___res_0x7f0ab154);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(X.C662940Psf r10) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C662930Pse.LJJ(X.0Psf):void");
    }

    @Override // X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LIZIZ(Object obj, int i) {
        LJJ((C662940Psf) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C662930Pse(MicSeatScene scene, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
    }

    @Override // X.InterfaceC662920Psd
    public final void LJIIJ(int i, C0CAT action, Object obj) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.areEqual(action, C663870PuA.LIZIZ)) {
            LJJI();
        }
    }

    @Override // X.InterfaceC663840Pu7
    public final void LJIIIZ(Object obj, int i, Bundle payload) {
        int silenceStatus;
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        QuickInteractTask quickInteractTask;
        C664300Pur c664300Pur;
        C0CI6 c0ci62;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2;
        C0CI6 c0ci63;
        Map<String, Object> map;
        C662940Psf itemData = (C662940Psf) obj;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.l = itemData;
        for (String str : payload.keySet()) {
            if (Intrinsics.areEqual(str, "payload_key_silence_status_update")) {
                C664300Pur c664300Pur2 = itemData.LJIILLIIL;
                if (c664300Pur2 != null && (c0ci6 = c664300Pur2.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null) {
                    silenceStatus = iLinkPlayerInfoBridge.getSilenceStatus();
                } else {
                    silenceStatus = -1;
                }
                LJJIFFI(silenceStatus);
                return;
            }
            if (Intrinsics.areEqual(str, "payload_key_fan_ticket_str_update")) {
                C664300Pur c664300Pur3 = itemData.LJIILLIIL;
                Object objRemove = null;
                if (c664300Pur3 != null && (c0ci63 = c664300Pur3.LJIIJ) != null && (map = c0ci63.LIZLLL) != null) {
                    objRemove = map.remove("EXT_KEY_QUICK_INTERACT_MESSAGE");
                }
                if (!(objRemove instanceof QuickInteractTask) || (quickInteractTask = (QuickInteractTask) objRemove) == null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateFanTicketStr, task: ");
                sb.append(quickInteractTask);
                ALogger.d("MultiLinkGameFunctionLayer", StringBuilderCache.release(sb));
                String str2 = quickInteractTask.LIZIZ;
                if (str2 == null) {
                    return;
                }
                if (LJIIL() == 0) {
                    if (this.k) {
                        TextView textView = this.j;
                        if (textView != null) {
                            textView.setVisibility(0);
                        }
                    } else {
                        C662940Psf c662940Psf = this.l;
                        if (c662940Psf != null && (c664300Pur = c662940Psf.LJIILLIIL) != null && (c0ci62 = c664300Pur.LJIIJ) != null && (iLinkPlayerInfoBridge2 = c0ci62.LIZ) != null && iLinkPlayerInfoBridge2.isOpenSendGift()) {
                            TextView textView2 = this.j;
                            if (textView2 != null) {
                                textView2.setVisibility(0);
                            }
                        } else {
                            TextView textView3 = this.j;
                            if (textView3 != null) {
                                textView3.setVisibility(8);
                            }
                        }
                    }
                } else {
                    TextView textView4 = this.j;
                    if (textView4 != null) {
                        textView4.setVisibility(8);
                    }
                }
                TextView textView5 = this.j;
                if (textView5 == null) {
                    return;
                }
                textView5.setText(str2);
                return;
            }
        }
        LJJ(itemData);
    }
}
