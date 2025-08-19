package X;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PyV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C666560PyV extends AbstractC664970Pvw<C663070Pss> {
    public final ImageView LIZIZ;
    public final TextView LIZJ;
    public final ImageView LIZLLL;
    public final boolean LJ;
    public IVoiceLiveTheme LJFF;
    public String LJI;
    public int LJII;
    public int LJIIIIZZ;
    public IImageModel LJIIIZ;
    public int LJIIJ;
    public Integer LJIIJJI;
    public final int LJIIL;

    public final boolean LIZ() {
        if (LIZIZ() == null) {
            return true;
        }
        return false;
    }

    public final String LIZJ() {
        return this.LIZJ.getText().toString();
    }

    public final C665360PwZ LIZIZ() {
        C665270PwQ c665270PwQ;
        HashMap<String, C665270PwQ> map;
        T t2 = this.LIZ;
        if (t2 != 0 && (map = t2.LJIIIIZZ) != null) {
            c665270PwQ = map.get("EMPTY_INFO");
        } else {
            c665270PwQ = null;
        }
        if (!(c665270PwQ instanceof C665360PwZ)) {
            return null;
        }
        return (C665360PwZ) c665270PwQ;
    }

    public final void LJIIIIZZ() {
        ImageView imageView;
        ImageView imageView2;
        C665360PwZ c665360PwZLIZIZ = LIZIZ();
        if (c665360PwZLIZIZ != null) {
            if (!TextUtils.isEmpty(c665360PwZLIZIZ.LJII())) {
                this.LIZJ.setText(c665360PwZLIZIZ.LJII());
            }
            if (!TextUtils.isEmpty(c665360PwZLIZIZ.LJIIIIZZ())) {
                ImageUtil.LJ(this.LIZIZ, IImageModel.CC.genBy(c665360PwZLIZIZ.LJIIIIZZ()), 0);
                if (this.LJ) {
                    LIZLLL(this.LJII / 2);
                }
            }
            if (!TextUtils.isEmpty(c665360PwZLIZIZ.LJI()) && (imageView2 = this.LIZLLL) != null) {
                imageView2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c665360PwZLIZIZ.LJI()));
            }
            if (!TextUtils.isEmpty(c665360PwZLIZIZ.LJIIIZ())) {
                this.LIZJ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c665360PwZLIZIZ.LJIIIZ()));
                return;
            }
            return;
        }
        IImageModel iImageModel = this.LJIIIZ;
        if (iImageModel != null) {
            this.LJIIIZ = iImageModel;
            if (LIZ()) {
                ImageUtil.LJ(this.LIZIZ, iImageModel, 0);
            }
        } else {
            LJ(this.LJIIIIZZ);
        }
        if (this.LJ) {
            LIZLLL(this.LJII);
        }
        LJII(this.LJI);
        Integer num = this.LJIIJJI;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            this.LJIIJJI = Integer.valueOf(iIntValue);
            ImageView imageView3 = this.LIZLLL;
            if (imageView3 != null) {
                imageView3.setBackgroundResource(iIntValue);
            }
        } else {
            int i = this.LJIIJ;
            this.LJIIJ = i;
            if (LIZ() && (imageView = this.LIZLLL) != null) {
                imageView.setBackgroundColor(i);
            }
        }
        this.LIZJ.setTextColor(this.LJIIL);
        IVoiceLiveTheme iVoiceLiveTheme = this.LJFF;
        if (iVoiceLiveTheme == null) {
            return;
        }
        LJI(iVoiceLiveTheme);
    }

    public final void LJFF(int i) {
        this.LIZIZ.setVisibility(i);
    }

    public final void LJ(int i) {
        this.LJIIIIZZ = i;
        if (LIZ()) {
            this.LIZIZ.setImageResource(i);
        }
    }

    public final void LIZLLL(int i) {
        ViewGroup.LayoutParams layoutParams = this.LIZIZ.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        layoutParams.width = i;
        layoutParams.height = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZIZ, layoutParams);
    }

    public final void LJII(String str) {
        if (str == null) {
            return;
        }
        this.LJI = str;
        if (LIZ()) {
            this.LIZJ.setText(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0058 A[Catch: Exception -> 0x006f, TryCatch #0 {Exception -> 0x006f, blocks: (B:30:0x0054, B:32:0x0058, B:33:0x005c), top: B:44:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme r7) {
        /*
            r6 = this;
            r6.LJFF = r7
            boolean r0 = r6.LIZ()
            if (r0 == 0) goto L8c
            T extends X.0Pvh r0 = r6.LIZ
            X.0Pss r0 = (X.C663070Pss) r0
            if (r0 == 0) goto L52
            int r1 = r0.LIZIZ()
        L12:
            r5 = 0
            r2 = 0
            if (r1 < 0) goto L41
            if (r7 == 0) goto L67
            java.util.List r0 = r7.getIconMicNormals()
            if (r0 == 0) goto L43
            int r0 = r0.size()
            if (r1 >= r0) goto L41
            if (r7 == 0) goto L50
            java.util.List r0 = r7.getIconMicNormals()
            if (r0 == 0) goto L50
            java.lang.Object r1 = r0.get(r1)
            com.bytedance.android.live.api.IImageModel r1 = (com.bytedance.android.live.api.IImageModel) r1
        L32:
            com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme$Companion r0 = com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme.Companion
            boolean r0 = r0.isImageModelValid(r1)
            if (r0 == 0) goto L41
            if (r1 == 0) goto L41
            android.widget.ImageView r0 = r6.LIZIZ
            com.bytedance.android.live.core.utils.ImageUtil.LJ(r0, r1, r2)
        L41:
            if (r7 == 0) goto L67
        L43:
            java.lang.String r0 = r7.getColorMicText()
            if (r0 == 0) goto L67
            int r0 = r0.length()
            if (r0 <= 0) goto L67
            goto L54
        L50:
            r1 = r5
            goto L32
        L52:
            r1 = -1
            goto L12
        L54:
            android.widget.TextView r1 = r6.LIZJ     // Catch: java.lang.Exception -> L6f
            if (r7 == 0) goto L64
            java.lang.String r0 = r7.getColorMicText()     // Catch: java.lang.Exception -> L6f
        L5c:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)     // Catch: java.lang.Exception -> L6f
            r1.setTextColor(r0)     // Catch: java.lang.Exception -> L6f
            goto L66
        L64:
            r0 = r5
            goto L5c
        L66:
            return
        L67:
            android.widget.TextView r1 = r6.LIZJ
            int r0 = r6.LJIIL
            r1.setTextColor(r0)
            return
        L6f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.liv1.pla4.com29.lay1.dyn37.mul94"
            java.lang.String r0 = "uempelwlivthe"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r0 = "set color mic failed, color is "
            if (r7 == 0) goto L83
            java.lang.String r5 = r7.getColorMicText()
        L83:
            java.lang.String r1 = O.O.C(r0, r5)
            java.lang.String r0 = "LinkSeatEmptyElement"
            com.bytedance.android.live.core.log.ALogger.e(r0, r1)
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C666560PyV.LJI(com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme):void");
    }

    public C666560PyV(ImageView emptyAvatarIv, TextView emptyTipsTv, ImageView imageView, int i, boolean z) {
        Intrinsics.checkNotNullParameter(emptyAvatarIv, "emptyAvatarIv");
        Intrinsics.checkNotNullParameter(emptyTipsTv, "emptyTipsTv");
        this.LIZIZ = emptyAvatarIv;
        this.LIZJ = emptyTipsTv;
        this.LIZLLL = imageView;
        this.LJ = z;
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a425);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        this.LJI = strLJJIII;
        this.LJII = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070dfd);
        this.LJIIIIZZ = i;
        this.LJIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1AFFFFFF");
        this.LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#87FFFFFF");
    }
}
