package X;

import Y.ACallableS2S1000000_9;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.sticker.model.CommerceSticker;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerListBean;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0ROM, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0ROM {
    public final InterfaceC684860Qmv LIZ;
    public LinearLayout LIZIZ;
    public SimpleDraweeView LIZJ;
    public TextView LIZLLL;
    public TextView LJ;
    public final Map<String, CommerceSticker> LJFF = new HashMap();
    public SimpleDraweeView LJI;
    public LinearLayout LJII;
    public StyleTextView LJIIIIZZ;

    public final void LIZ(Effect effect) {
        String str;
        LinearLayout linearLayout = this.LJII;
        if (linearLayout != null && effect != null) {
            linearLayout.setVisibility(0);
            StyleTextView styleTextView = this.LJIIIIZZ;
            if (styleTextView != null) {
                styleTextView.setText(effect.getName());
            }
            if (this.LJI != null) {
                try {
                    str = effect.getIconUrl().getUrlList().get(0);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.com2.com182", "hstina", "java/lang/Exception", ProfileManager.VERSION);
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    AVFrescoHelper.bindImage(this.LJI, str);
                }
            }
        }
    }

    public C0ROM(LinearLayout linearLayout, InterfaceC684860Qmv interfaceC684860Qmv) {
        this.LIZ = interfaceC684860Qmv;
        this.LIZIZ = linearLayout;
        this.LIZJ = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.ehw);
        this.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.eht);
        this.LJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.ehy);
    }

    public final void LIZIZ(CommerceSticker commerceSticker, Effect effect) {
        if (commerceSticker == null) {
            this.LIZIZ.setVisibility(8);
            LIZ(effect);
            return;
        }
        LinearLayout linearLayout = this.LJII;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        this.LIZ.LIZIZ(commerceSticker.getId());
        this.LIZIZ.setVisibility(0);
        UrlModel screenIcon = commerceSticker.getScreenIcon();
        if (screenIcon != null) {
            this.LIZJ.setVisibility(0);
            AVFrescoHelper.bindImageAutoWidth(this.LIZJ, screenIcon);
        } else {
            this.LIZJ.setVisibility(8);
        }
        this.LIZLLL.setText(commerceSticker.getScreenDesc());
        this.LJ.setVisibility(8);
    }

    public final boolean LIZJ(int i, final Effect effect) {
        if (C2317371Fga.LJIJI.isChildrenMode()) {
            this.LIZIZ.setVisibility(8);
            return false;
        }
        if (effect != null && i != 0 && effect.isBusiness()) {
            if (((HashMap) this.LJFF).containsKey(effect.getEffectId())) {
                LIZIZ((CommerceSticker) ((HashMap) this.LJFF).get(effect.getEffectId()), effect);
                return true;
            }
            final String effectId = effect.getEffectId();
            Task.callInBackground(new ACallableS2S1000000_9(effectId, 9)).continueWith(new Continuation() { // from class: X.0RON
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    C0ROM c0rom = this.a;
                    Effect effect2 = effect;
                    String str = effectId;
                    c0rom.getClass();
                    if (TextUtils.equals(effect2.getEffectId(), str)) {
                        if (!task.isCancelled() && !task.isFaulted()) {
                            try {
                                CommerceSticker commerceSticker = ((NewFaceStickerListBean) task.getResult()).mStickers.get(0).commerceSticker;
                                ((HashMap) c0rom.LJFF).put(str, commerceSticker);
                                c0rom.LIZIZ(commerceSticker, effect2);
                                return null;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.com2.com182", "lam14com7lay5", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                return null;
                            }
                        }
                        c0rom.LIZIZ((CommerceSticker) ((HashMap) c0rom.LJFF).get(str), effect2);
                        return null;
                    }
                    return null;
                }
            }, Task.UI_THREAD_EXECUTOR);
            return true;
        }
        this.LIZIZ.setVisibility(8);
        LIZ(effect);
        return false;
    }
}
