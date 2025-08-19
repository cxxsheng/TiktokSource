package X;

import Y.ACListenerS66S0100000_29;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.aweme.tools.beauty.env.BeautyContext;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mFd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1393260mFd implements InterfaceC1393150mFS {
    public final Context LIZ;
    public final View LIZIZ;
    public final C1393100mFN LIZJ;
    public final C1393250mFc LIZLLL;
    public final RelativeLayout LJ;
    public final StyleTextView LJFF;
    public final ImageView LJI;

    @Override // X.InterfaceC1393150mFS
    public boolean LIZ(ComposerBeauty beautyMode) {
        Intrinsics.checkNotNullParameter(beautyMode, "beautyMode");
        return false;
    }

    @Override // X.InterfaceC1393150mFS
    public void LJFF(ComposerBeauty beautyMode) {
        Intrinsics.checkNotNullParameter(beautyMode, "beautyMode");
    }

    @Override // X.InterfaceC1393150mFS
    public final void LIZLLL() {
        if (this.LIZLLL.LJII()) {
            this.LJ.setAlpha(0.5f);
            RelativeLayout rlClearContainer = this.LJ;
            Intrinsics.checkNotNullExpressionValue(rlClearContainer, "rlClearContainer");
            rlClearContainer.setContentDescription(rlClearContainer.getContext().getResources().getString(R.string.__res_0x7f110129));
            return;
        }
        this.LJ.setAlpha(1.0f);
        this.LJ.setContentDescription(this.LIZ.getString(R.string.__res_0x7f11078a));
    }

    public void LJII() {
        this.LJFF.setTextSize(2, this.LIZJ.LJII.LIZIZ);
        this.LJI.setImageResource(this.LIZJ.LJII.LIZJ);
        this.LIZJ.getClass();
        this.LJ.setVisibility(0);
    }

    public void LJIIIIZZ() {
        this.LIZLLL.LJIL();
        this.LIZLLL.LJIJJLI();
        this.LIZLLL.LJIIZILJ();
        this.LIZLLL.LJIILJJIL();
        LIZLLL();
        InterfaceC1394040mGt interfaceC1394040mGt = (InterfaceC1394040mGt) this.LIZLLL.LJ.LIZ(InterfaceC1394040mGt.class);
        if (interfaceC1394040mGt != null) {
            interfaceC1394040mGt.LIZ();
        }
    }

    @Override // X.InterfaceC1393150mFS
    public final void LIZIZ() {
        ViewGroup.LayoutParams layoutParams = this.LJ.getLayoutParams();
        if (BeautyContext.INSTANCE.supportSeekClear()) {
            this.LJFF.setVisibility(0);
            layoutParams.width = (int) UIUtils.dip2Px(this.LIZ, 76.0f);
        } else {
            this.LJFF.setVisibility(8);
            layoutParams.width = (int) UIUtils.dip2Px(this.LIZ, 52.0f);
        }
        LJII();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJ, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJ, new ACListenerS66S0100000_29(this, 53));
        LIZLLL();
        RelativeLayout rlClearContainer = this.LJ;
        Intrinsics.checkNotNullExpressionValue(rlClearContainer, "rlClearContainer");
        C1473905j4.LIZIZ(rlClearContainer);
    }

    @Override // X.InterfaceC1393150mFS
    public final void LIZJ(boolean z) {
        Object next;
        C1369810ldo c1369810ldoLJIIJ;
        C1393250mFc c1393250mFc = this.LIZLLL;
        Iterator<T> it = c1393250mFc.LIZ.LJJIIJZLJL().iterator();
        while (it.hasNext()) {
            for (ComposerBeauty composerBeauty : ((BeautyCategory) it.next()).getBeautyList()) {
                boolean zIsCollectionType = composerBeauty.isCollectionType();
                if (zIsCollectionType) {
                    List<ComposerBeauty> childList = composerBeauty.getChildList();
                    if (childList != null) {
                        Iterator<T> it2 = childList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (((ComposerBeauty) next).getSelected()) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        ComposerBeauty composerBeauty2 = (ComposerBeauty) next;
                        if (composerBeauty2 != null) {
                            c1393250mFc.LIZ.LJJJJLI(composerBeauty2, z);
                        }
                    }
                } else if (!zIsCollectionType) {
                    c1393250mFc.LIZ.LJJJJLI(composerBeauty, z);
                    InterfaceC1393460mFx interfaceC1393460mFx = (InterfaceC1393460mFx) c1393250mFc.LJ.LIZ(InterfaceC1393460mFx.class);
                    if (interfaceC1393460mFx != null && (c1369810ldoLJIIJ = interfaceC1393460mFx.LJIIJ()) != null) {
                        c1369810ldoLJIIJ.notifyDataSetChanged();
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
    }

    @Override // X.InterfaceC1393150mFS
    public final void LJ(Map<ComposerBeauty, Float> valueMap) {
        Intrinsics.checkNotNullParameter(valueMap, "valueMap");
        C1393250mFc c1393250mFc = this.LIZLLL;
        c1393250mFc.getClass();
        for (Map.Entry entry : ((LinkedHashMap) valueMap).entrySet()) {
            ComposerBeauty composerBeauty = (ComposerBeauty) entry.getKey();
            ALambdaS502S0200000_29 aLambdaS502S0200000_29 = new ALambdaS502S0200000_29(c1393250mFc, (C1393250mFc) entry, (Map.Entry<ComposerBeauty, Float>) 91);
            if (composerBeauty.isCollectionType()) {
                List<ComposerBeauty> childList = composerBeauty.getChildList();
                if (childList != null) {
                    Iterator<T> it = childList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (((ComposerBeauty) next).getSelected()) {
                                if (next != null) {
                                    aLambdaS502S0200000_29.invoke(next);
                                }
                            }
                        }
                    }
                }
            } else {
                aLambdaS502S0200000_29.invoke(composerBeauty);
            }
        }
    }

    @Override // X.InterfaceC1393150mFS
    public final void LJI(List<ComposerBeauty> beautyList) {
        Intrinsics.checkNotNullParameter(beautyList, "beautyList");
        C1393250mFc c1393250mFc = this.LIZLLL;
        c1393250mFc.getClass();
        Iterator<ComposerBeauty> it = beautyList.iterator();
        while (it.hasNext()) {
            C1393250mFc.LJIJI(it.next(), new ALambdaS913S0100000_29(c1393250mFc, 580));
        }
        Iterator<ComposerBeauty> it2 = beautyList.iterator();
        while (it2.hasNext()) {
            C1393250mFc.LJIJI(it2.next(), new ALambdaS913S0100000_29(c1393250mFc, 581));
        }
        Iterator<ComposerBeauty> it3 = beautyList.iterator();
        while (it3.hasNext()) {
            C1393250mFc.LJIJI(it3.next(), new ALambdaS913S0100000_29(c1393250mFc, 582));
        }
    }

    public void LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1393800mGV c1393800mGV = new C1393800mGV();
        c1393800mGV.LIZ = context;
        String string = context.getString(R.string.__res_0x7f110cfa);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c1393800mGV.LIZIZ = string;
        String string2 = context.getString(R.string.__res_0x7f110cf7);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        c1393800mGV.LIZJ = string2;
        String string3 = context.getString(R.string.__res_0x7f110cf8);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        c1393800mGV.LIZLLL = string3;
        String string4 = context.getString(R.string.__res_0x7f110cf9);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        c1393800mGV.LJ = string4;
        c1393800mGV.LJFF = new InterfaceC290640BKp() { // from class: X.0mGh
            @Override // X.InterfaceC290640BKp
            public final void LIZIZ() {
                this.LIZ.LIZLLL.LJIIJ();
            }

            @Override // X.InterfaceC290640BKp
            public final void LIZ() {
                this.LIZ.LIZLLL.LJIIJJI();
                this.LIZ.LJIIIIZZ();
            }
        };
        C1393360mFn.LIZ(c1393800mGV);
    }

    public C1393260mFd(Context context, View parent, C1393100mFN viewConfig, C1393250mFc business) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        Intrinsics.checkNotNullParameter(business, "business");
        this.LIZ = context;
        this.LIZIZ = parent;
        this.LIZJ = viewConfig;
        this.LIZLLL = business;
        this.LJ = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.wa_);
        this.LJFF = (StyleTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._1yz_res_0x7f0ab5ae);
        this.LJI = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.mr3);
    }
}
