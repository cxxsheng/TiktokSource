package X;

import android.R;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.imagepipeline.common.Priority;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.emoji.utils.TouchAnimationUtils;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vIv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1741260vIv extends RecyclerView.ViewHolder {
    public final EmojiChooseParams a;
    public final RemoteImageView b;
    public final ImageView c;
    public final ImageView d;

    public final Drawable j2() {
        Integer num = this.a.customIndicatorColor;
        if (num != null) {
            int iIntValue = num.intValue();
            StateListDrawable stateListDrawable = new StateListDrawable();
            int[] iArr = {R.attr.state_selected};
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(iIntValue);
            gradientDrawable.setCornerRadius(UnitUtils.dp2px(19.0d));
            stateListDrawable.addState(iArr, gradientDrawable);
            return stateListDrawable;
        }
        return null;
    }

    public final void i2(C1741720vJf c1741720vJf) {
        String str = c1741720vJf.LIZJ;
        boolean z = true;
        if (!TextUtils.isEmpty(str)) {
            Object tag = this.b.getTag();
            if (tag != null && (tag instanceof String) && Intrinsics.areEqual(tag, str)) {
                return;
            }
            IIMInternalService.Companion.getClass();
            IIMMainProxy imMainProxy = C1844710xzm.LIZ().getImMainProxy();
            LoadParams.Builder builder = new LoadParams.Builder(this.b);
            builder.LIZIZ.LIZJ = str;
            Integer numValueOf = Integer.valueOf(com.ss.android.ugc.aweme.R.drawable.im_ic_img_signin_defaultavatar);
            LoadParams loadParams = builder.LIZIZ;
            loadParams.LJIIIZ = numValueOf;
            loadParams.LJIILIIL = Priority.HIGH;
            if (imMainProxy == null || !imMainProxy.userFrescoImCache().LIZ) {
                z = false;
            }
            builder.LIZIZ(z);
            C1883590z0U.LIZIZ(builder.LIZ());
            this.b.setTag(str);
            return;
        }
        int i = c1741720vJf.LIZIZ;
        if (i <= 0) {
            return;
        }
        this.b.setImageResource(i);
        this.b.setTag(Integer.valueOf(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h2(X.InterfaceC1741420vJB r10, boolean r11) {
        /*
            r9 = this;
            java.lang.String r0 = "indicatorPage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            X.0vJf r4 = r10.LJI()
            com.ss.android.ugc.aweme.emoji.bean.AnimateIcon r0 = r4.LIZLLL
            r8 = 0
            if (r0 == 0) goto Lf1
            java.lang.String r0 = r0.getUrl()
        L12:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            r3 = 0
            r7 = 1
            if (r0 == 0) goto Lec
            X.0vGl r1 = X.C1739920vGl.LIZ()
            com.ss.android.ugc.aweme.emoji.bean.AnimateIcon r0 = r4.LIZLLL
            if (r0 == 0) goto L28
            java.lang.String r5 = r0.getName()
            if (r5 != 0) goto L2a
        L28:
            java.lang.String r5 = ""
        L2a:
            android.content.SharedPreferences r2 = r1.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "interactive_tab_guide_showed"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r0 = r2.getBoolean(r0, r3)
            if (r0 != 0) goto Lec
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r9.b
            r2 = 2131379892(0x7f0a46b4, float:1.8380058E38)
            java.lang.Object r1 = r0.getTag(r2)
            if (r1 == 0) goto L98
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L98
            com.ss.android.ugc.aweme.emoji.bean.AnimateIcon r0 = r4.LIZLLL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L98
        L59:
            android.widget.ImageView r0 = r9.c
            r0.setSelected(r11)
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r9.b
            r0.setSelected(r11)
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r2 = r9.b
            Y.ACListenerS6S0110000_2 r1 = new Y.ACListenerS6S0110000_2
            r0 = 17
            r1.<init>(r10, r11, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            android.widget.ImageView r0 = r9.d
            r10.LJFF(r11, r0)
            java.lang.String r0 = r4.LIZ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L97
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r9.b
            boolean r0 = r0.isSelected()
            if (r0 != 0) goto L8c
            android.widget.ImageView r0 = r9.c
            boolean r0 = r0.isSelected()
            if (r0 == 0) goto L8d
        L8c:
            r3 = 1
        L8d:
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r1 = r9.b
            X.0vIx r0 = new X.0vIx
            r0.<init>()
            X.C0HHR.LJ(r1, r0)
        L97:
            return
        L98:
            X.0xzm r0 = com.ss.android.ugc.aweme.im.service.IIMInternalService.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.service.IIMInternalService r0 = X.C1844710xzm.LIZ()
            com.ss.android.ugc.aweme.im.service.IIMMainProxy r6 = r0.getImMainProxy()
            com.ss.android.ugc.aweme.emoji.utils.LoadParams$Builder r5 = new com.ss.android.ugc.aweme.emoji.utils.LoadParams$Builder
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r9.b
            r5.<init>(r0)
            com.ss.android.ugc.aweme.im.service.IIMInternalService r0 = com.ss.android.ugc.aweme.im.IMInternalProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IImEmojiService r1 = r0.getEmojiService()
            com.ss.android.ugc.aweme.emoji.bean.AnimateIcon r0 = r4.LIZLLL
            if (r0 == 0) goto Lbc
            java.lang.String r8 = r0.getUrl()
        Lbc:
            java.lang.String r0 = r1.LJIIZILJ(r8)
            com.ss.android.ugc.aweme.emoji.utils.LoadParams r1 = r5.LIZIZ
            r1.LIZJ = r0
            com.facebook.imagepipeline.common.Priority r0 = com.facebook.imagepipeline.common.Priority.HIGH
            r1.LJIILIIL = r0
            r1.LJI = r7
            X.0vIw r1 = new X.0vIw
            r1.<init>()
            com.ss.android.ugc.aweme.emoji.utils.LoadParams r0 = r5.LIZIZ
            r0.LJIIL = r1
            X.0vQm r0 = r6.userFrescoImCache()
            boolean r0 = r0.LIZ
            r5.LIZIZ(r0)
            com.ss.android.ugc.aweme.emoji.utils.LoadParams r0 = r5.LIZ()
            X.C1883590z0U.LIZIZ(r0)
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r1 = r9.b
            com.ss.android.ugc.aweme.emoji.bean.AnimateIcon r0 = r4.LIZLLL
            r1.setTag(r2, r0)
            goto L59
        Lec:
            r9.i2(r4)
            goto L59
        Lf1:
            r0 = r8
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1741260vIv.h2(X.0vJB, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1741260vIv(View view, boolean z, EmojiChooseParams params) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.zux);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.zti);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.c = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.nfe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (params.lightDarkMode && TiktokSkinHelper.isNightMode()) {
            imageView.setBackgroundResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f081c47);
        } else if (params.customIndicatorColor != null && !z) {
            imageView.setBackground(j2());
        }
        TouchAnimationUtils.alphaAnimation(this.itemView);
    }
}
