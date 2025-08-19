package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingFont;
import com.bytedance.android.livesdk.interactivity.barrage.view.StrokeColorTextView;
import com.bytedance.android.livesdk.interactivity.barrage.widget.BarrageWidgetContext;
import com.bytedance.android.livesdk.interactivity.utils.DanmakuCacheProviders;
import com.bytedance.android.livesdk.interactivity.zdanmaku.attributes.DanmakuType;
import com.bytedance.android.livesdk.interactivity.zdanmaku.attributes.PrivilegeDanmakuType;
import com.bytedance.live.artist.render.RenderEntity;
import com.bytedance.live.zdanmaku.render.canvas.template.SnapType;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rd6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600010rd6 extends AbstractC1601670rfm<C1598160ra7> {
    public final View LIZ;
    public final View LIZIZ;
    public final InterfaceC1144304Sw<C1600270rdW> LIZJ;
    public final BarrageWidgetContext LIZLLL;
    public final C1600020rd7 LJ;
    public final C1600030rd8 LJFF;
    public final C1600040rd9 LJI;
    public final C1600050rdA LJII;

    @Override // X.AbstractC1601670rfm
    public final List LIZIZ(C1598160ra7 c1598160ra7) {
        InterfaceC1162704Zy<View> interfaceC1162704ZyDl1;
        InterfaceC1162704Zy<View> interfaceC1162704ZyDl12;
        InterfaceC1162704Zy<View> interfaceC1162704ZyDl13;
        final C1598160ra7 data = c1598160ra7;
        Intrinsics.checkNotNullParameter(data, "data");
        long style = data.LIZ.getStyle();
        View value = null;
        if (style == 3) {
            final C1600020rd7 c1600020rd7 = this.LJ;
            C1601640rfj c1601640rfj = new C1601640rfj<T>(data, c1600020rd7) { // from class: X.0rff
                public float LJI;

                /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
                @Override // X.C1601650rfk, X.AbstractC1601660rfl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJ() {
                    /*
                        r5 = this;
                        super.LJ()
                        r4 = 0
                        r5.LJI = r4
                        com.bytedance.live.artist.render.RenderEntity r3 = r5.LIZJ()
                        X.0rft r0 = r5.LIZJ
                        if (r0 == 0) goto L1b
                        com.bytedance.live.artist.render.RenderEntity r1 = r0.LIZ
                        if (r1 != 0) goto L17
                        java.lang.String r0 = "entity"
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                    L17:
                        X.0rfy r2 = r1.LIZJ
                        if (r2 != 0) goto L20
                    L1b:
                        X.0rfy r2 = new X.0rfy
                        r2.<init>(r4, r4)
                    L20:
                        X.0rfy r1 = r3.LIZJ
                        float r0 = r2.a
                        r1.a = r0
                        float r0 = r2.b
                        r1.b = r0
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1601600rff.LJ():void");
                }

                @Override // X.C1601650rfk, X.AbstractC1601660rfl
                public final void LJFF() {
                    float f;
                    C1601370rfI c1601370rfI = (C1601370rfI) LIZJ().LJ(C1601370rfI.class);
                    if (c1601370rfI != null) {
                        f = c1601370rfI.a;
                    } else {
                        f = 0.0f;
                    }
                    Canvas canvas = this.LJFF;
                    if (canvas != null) {
                        canvas.save();
                    }
                    Canvas canvas2 = this.LJFF;
                    if (canvas2 != null) {
                        canvas2.translate(this.LJI, 0.0f);
                    }
                    this.LJI += f * 0.2f;
                    super.LJFF();
                    Canvas canvas3 = this.LJFF;
                    if (canvas3 != null) {
                        canvas3.restore();
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(c1600020rd7, "template");
                }
            };
            C1601760rfv c1601760rfv = new C1601760rfv(data, this.LJFF, true);
            BarrageWidgetContext barrageWidgetContext = this.LIZLLL;
            if (barrageWidgetContext != null && (interfaceC1162704ZyDl13 = barrageWidgetContext.dl1()) != null) {
                value = interfaceC1162704ZyDl13.getValue();
            }
            c1601760rfv.LJIIL = value;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new C1601640rfj[]{c1601640rfj, c1601760rfv});
        }
        if (style == 2) {
            C1601760rfv c1601760rfv2 = new C1601760rfv(data, this.LJI, false);
            BarrageWidgetContext barrageWidgetContext2 = this.LIZLLL;
            if (barrageWidgetContext2 != null && (interfaceC1162704ZyDl12 = barrageWidgetContext2.dl1()) != null) {
                value = interfaceC1162704ZyDl12.getValue();
            }
            c1601760rfv2.LJIIL = value;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new C1601640rfj[]{new C1601640rfj(data, this.LJI), c1601760rfv2});
        }
        if (style == 1) {
            C1601760rfv c1601760rfv3 = new C1601760rfv(data, this.LJI, false);
            BarrageWidgetContext barrageWidgetContext3 = this.LIZLLL;
            if (barrageWidgetContext3 != null && (interfaceC1162704ZyDl1 = barrageWidgetContext3.dl1()) != null) {
                value = interfaceC1162704ZyDl1.getValue();
            }
            c1601760rfv3.LJIIL = value;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new C1601640rfj[]{new C1601640rfj(data, this.LJII), c1601760rfv3});
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.AbstractC1601670rfm
    public final void LIZ(RenderEntity entity, C1598160ra7 c1598160ra7) {
        C1599510rcI value;
        C1598160ra7 data = c1598160ra7;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(data, "data");
        entity.LIZIZ(DanmakuType.Privilege);
        entity.LIZ(C1598830rbC.class, new C1598830rbC(data.LIZ.getMessageId()));
        if (data.LIZ.getStyle() == 3) {
            entity.LIZ(C1600570re0.class, new C1600570re0(this.LIZJ.get().LJFF));
            entity.LIZIZ(PrivilegeDanmakuType.MultiLine);
        } else {
            entity.LIZ(C1600570re0.class, new C1600570re0(this.LIZJ.get().LJI));
            entity.LIZIZ(PrivilegeDanmakuType.SingleLine);
        }
        BarrageWidgetContext barrageWidgetContext = this.LIZLLL;
        if (barrageWidgetContext != null && !barrageWidgetContext.isPortrait() && (value = this.LIZLLL.al1().getValue()) != null) {
            entity.LIZ(C1599510rcI.class, value);
        }
        IPrivilegeScreenChatMessage iPrivilegeScreenChatMessage = data.LIZ;
        if (iPrivilegeScreenChatMessage.isInsert() && iPrivilegeScreenChatMessage.getHttpSendTime() > 0 && iPrivilegeScreenChatMessage.getReceiveTime() > iPrivilegeScreenChatMessage.getHttpSendTime()) {
            String strLIZ = C1578240r3z.LIZ(iPrivilegeScreenChatMessage);
            long httpSendTime = iPrivilegeScreenChatMessage.getHttpSendTime();
            long receiveTime = iPrivilegeScreenChatMessage.getReceiveTime();
            long startSendTime = iPrivilegeScreenChatMessage.getStartSendTime();
            long apiSuccessTime = iPrivilegeScreenChatMessage.getApiSuccessTime();
            String messageMethod = iPrivilegeScreenChatMessage.getMessageMethod();
            if (messageMethod == null) {
                messageMethod = "--default--";
            }
            entity.LIZ(C1594010rTQ.class, new C1594010rTQ(strLIZ, httpSendTime, receiveTime, startSendTime, apiSuccessTime, messageMethod, 64));
        }
        entity.LIZ(C1598680rax.class, new C1598680rax(iPrivilegeScreenChatMessage.getReceiveTime(), iPrivilegeScreenChatMessage.getConsumeTime(), iPrivilegeScreenChatMessage.getDanmakuReceiveTime()));
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0rdA] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0rd7] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0rd8] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0rd9] */
    public C1600010rd6(final View atmosphereView, final View normalView, final InterfaceC1144304Sw<C1600270rdW> danmakuSettingConfigSupplier, BarrageWidgetContext barrageWidgetContext) {
        final boolean zIsAnchor;
        final boolean zIsAnchor2;
        TextView textView;
        Intrinsics.checkNotNullParameter(atmosphereView, "atmosphereView");
        Intrinsics.checkNotNullParameter(normalView, "normalView");
        Intrinsics.checkNotNullParameter(danmakuSettingConfigSupplier, "danmakuSettingConfigSupplier");
        this.LIZ = atmosphereView;
        this.LIZIZ = normalView;
        this.LIZJ = danmakuSettingConfigSupplier;
        this.LIZLLL = barrageWidgetContext;
        if (C1414410mnk.LIZ.getValue().booleanValue() && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(normalView, R.id._8v_res_0x7f0a05c6)) != null) {
            textView.setIncludeFontPadding(true);
            textView.setSingleLine(false);
        }
        this.LJ = new AbstractC1601810rg0<C1598160ra7, View>(atmosphereView, danmakuSettingConfigSupplier) { // from class: X.0rd7
            public final InterfaceC1144304Sw<C1600270rdW> LJ;
            public final StrokeColorTextView LJFF;
            public final StrokeColorTextView LJI;
            public final StrokeColorTextView LJII;
            public final StrokeColorTextView LJIIIIZZ;
            public final StrokeColorTextView LJIIIZ;
            public final LinearLayout LJIIJ;
            public final LinearLayout LJIIJJI;
            public final LinearLayout LJIIL;
            public final StrokeColorTextView[] LJIILIIL;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(atmosphereView, DanmakuCacheProviders.LIZ, SnapType.Bitmap, 8);
                Intrinsics.checkNotNullParameter(atmosphereView, "itemView");
                Intrinsics.checkNotNullParameter(danmakuSettingConfigSupplier, "danmakuSettingConfigSupplier");
                this.LJ = danmakuSettingConfigSupplier;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(atmosphereView, R.id.zji);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(atmosphereView, R.id.zjj);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(atmosphereView, R.id.zjk);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                StrokeColorTextView strokeColorTextView = (StrokeColorTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                this.LJFF = strokeColorTextView;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(atmosphereView, R.id.zjl);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                StrokeColorTextView strokeColorTextView2 = (StrokeColorTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                this.LJI = strokeColorTextView2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(atmosphereView, R.id.zjm);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(atmosphereView, R.id.zjn);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(atmosphereView, R.id.zjo);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
                StrokeColorTextView strokeColorTextView3 = (StrokeColorTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
                this.LJII = strokeColorTextView3;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(atmosphereView, R.id.zjp);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(atmosphereView, R.id.zjq);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(atmosphereView, R.id.zjr);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
                StrokeColorTextView strokeColorTextView4 = (StrokeColorTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
                this.LJIIIIZZ = strokeColorTextView4;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(atmosphereView, R.id.zjs);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
                StrokeColorTextView strokeColorTextView5 = (StrokeColorTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
                this.LJIIIZ = strokeColorTextView5;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(atmosphereView, R.id.qd0);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
                this.LJIIJ = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(atmosphereView, R.id.zjt);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
                this.LJIIJJI = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(atmosphereView, R.id.zju);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
                this.LJIIL = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
                this.LJIILIIL = new StrokeColorTextView[]{viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, strokeColorTextView, strokeColorTextView2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, strokeColorTextView3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, strokeColorTextView4, strokeColorTextView5};
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.7f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(1.0f);
                strokeColorTextView.setAlpha(0.7f);
                strokeColorTextView2.setAlpha(1.0f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setAlpha(1.0f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setAlpha(0.7f);
                strokeColorTextView3.setAlpha(1.0f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setAlpha(1.0f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.setAlpha(0.8f);
                strokeColorTextView4.setAlpha(0.7f);
                strokeColorTextView5.setAlpha(1.0f);
            }

            @Override // X.InterfaceC1601690rfo
            public final void LIZIZ(RenderEntity entity, Object obj) {
                C1598160ra7 data = (C1598160ra7) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(entity, "entity");
                C1600270rdW c1600270rdW = this.LJ.get();
                for (StrokeColorTextView strokeColorTextView : this.LJIILIIL) {
                    strokeColorTextView.setTextSize(0, c1600270rdW.LIZLLL.LIZJ);
                    strokeColorTextView.setText(data.LIZ.getContent());
                    strokeColorTextView.setVisibility(0);
                }
                Boolean bool = C1593980rTN.LIZ;
                IPrivilegeScreenChatMessage privilegeScreenChatMessage = data.LIZ;
                float f = c1600270rdW.LIZLLL.LIZJ;
                Intrinsics.checkNotNullParameter(privilegeScreenChatMessage, "privilegeScreenChatMessage");
                CharSequence content = privilegeScreenChatMessage.getContent();
                CharSequence charSequence = "";
                if (content == null) {
                    content = "";
                }
                if (privilegeScreenChatMessage.getRenderSpan() != null) {
                    if (new SettingKey<Boolean>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PRIVILEGE_DANMAKU_SHOW_IMAGE
                        {
                            Boolean bool2 = Boolean.TRUE;
                        }
                    }.getValue().booleanValue()) {
                        content = new SpannableString(privilegeScreenChatMessage.getRenderSpan());
                    } else {
                        content = new SpannableString(String.valueOf(privilegeScreenChatMessage.getRenderSpan()));
                    }
                }
                CharSequence charSequenceLJI = C1585130rF6.LJI(content, f);
                if (charSequenceLJI != null) {
                    charSequence = charSequenceLJI;
                }
                for (StrokeColorTextView strokeColorTextView2 : this.LJIILIIL) {
                    strokeColorTextView2.setText(charSequence);
                }
                String string = charSequence.toString();
                ArrayList arrayList = (ArrayList) C1585130rF6.LJ(string);
                Iterator it = arrayList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    C1585140rF7 c1585140rF7 = (C1585140rF7) it.next();
                    i += c1585140rF7.LIZJ - c1585140rF7.LIZIZ;
                }
                int size = arrayList.size() + (string.length() - i);
                if (size > 5) {
                    this.LJI.setVisibility(8);
                    this.LJIIIZ.setVisibility(8);
                    if (size > 10) {
                        this.LJFF.setVisibility(8);
                        this.LJII.setVisibility(8);
                        this.LJIIIIZZ.setVisibility(8);
                    }
                }
                if (c1600270rdW.LIZIZ == BarrageSettingFont.SMALL) {
                    ViewGroup.LayoutParams layoutParams = this.LJIIJ.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.setMargins(0, C1621630sBy.LIZJ(4.0f), 0, C1621630sBy.LIZJ(5.0f));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIIJ, marginLayoutParams);
                } else {
                    ViewGroup.LayoutParams layoutParams2 = this.LJIIJ.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams2.setMargins(0, C1621630sBy.LIZJ(3.0f), 0, C1621630sBy.LIZJ(7.0f));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIIJ, marginLayoutParams2);
                }
                C1600260rdV c1600260rdV = c1600270rdW.LIZLLL;
                int i2 = c1600260rdV.LJFF;
                int i3 = c1600260rdV.LJI;
                ViewGroup.LayoutParams layoutParams3 = this.LJIIJJI.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                marginLayoutParams3.setMargins(i2, 0, 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIIJJI, marginLayoutParams3);
                ViewGroup.LayoutParams layoutParams4 = this.LJIIL.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                marginLayoutParams4.setMargins(i3, 0, 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIIL, marginLayoutParams4);
                for (StrokeColorTextView strokeColorTextView3 : this.LJIILIIL) {
                    strokeColorTextView3.LJIJJ(C1621630sBy.LIZJ(0.5f), c1600270rdW.LIZLLL.LJIIIIZZ);
                    strokeColorTextView3.setTextColor(c1600270rdW.LIZLLL.LJII);
                }
            }
        };
        if (barrageWidgetContext != null) {
            zIsAnchor = barrageWidgetContext.isAnchor();
        } else {
            zIsAnchor = false;
        }
        this.LJFF = new AbstractC1601810rg0<C1598160ra7, View>(normalView, zIsAnchor, danmakuSettingConfigSupplier) { // from class: X.0rd8
            public final boolean LJ;
            public final InterfaceC1144304Sw<C1600270rdW> LJFF;
            public final ImageView LJI;
            public final StrokeColorTextView LJII;
            public final LinearLayout LJIIIIZZ;

            @Override // X.InterfaceC1601690rfo
            public final void LIZIZ(RenderEntity entity, Object obj) {
                C1598160ra7 message = (C1598160ra7) obj;
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(entity, "entity");
                C1600270rdW c1600270rdW = this.LJFF.get();
                Drawable badgeDrawable = message.LIZ.getBadgeDrawable();
                ImageView imageView = this.LJI;
                if (badgeDrawable != null && message.LIZ.getBadgeHeight() > 0 && imageView != null) {
                    imageView.setVisibility(0);
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    int i = c1600270rdW.LIZLLL.LJIIIZ;
                    layoutParams.height = i;
                    layoutParams.width = (message.LIZ.getBadgeWidth() * i) / message.LIZ.getBadgeHeight();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                } else {
                    this.LJI.setVisibility(8);
                }
                StrokeColorTextView strokeColorTextView = this.LJII;
                Boolean bool = C1593980rTN.LIZ;
                IPrivilegeScreenChatMessage iPrivilegeScreenChatMessage = message.LIZ;
                strokeColorTextView.setText(C1593980rTN.LIZ(iPrivilegeScreenChatMessage, iPrivilegeScreenChatMessage.isLocalInsertMsg(), this.LJ, c1600270rdW.LIZLLL.LIZ));
                StrokeColorTextView strokeColorTextView2 = this.LJII;
                strokeColorTextView2.setTextSize(0, c1600270rdW.LIZLLL.LIZ);
                strokeColorTextView2.setTextColor(c1600270rdW.LIZLLL.LJII);
                strokeColorTextView2.LJIJJ(C1621630sBy.LIZJ(0.5f), c1600270rdW.LIZLLL.LJIIIIZZ);
                LinearLayout linearLayout = this.LJIIIIZZ;
                Context context = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Pair<Drawable, Rect> pairLIZ = C1600190rdO.LIZ(context, message.LIZ, c1600270rdW.LIZLLL.LIZIZ);
                if (pairLIZ == null) {
                    pairLIZ = C1600190rdO.LIZIZ(message.LIZ);
                }
                Drawable first = pairLIZ.getFirst();
                Rect second = pairLIZ.getSecond();
                linearLayout.setBackground(first);
                linearLayout.setPadding(second.left, second.top, second.right, second.bottom);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(normalView, DanmakuCacheProviders.LIZ, SnapType.Bitmap, true);
                Intrinsics.checkNotNullParameter(normalView, "itemView");
                Intrinsics.checkNotNullParameter(danmakuSettingConfigSupplier, "danmakuSettingConfigSupplier");
                this.LJ = zIsAnchor;
                this.LJFF = danmakuSettingConfigSupplier;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(normalView, R.id.bpg);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.LJI = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(normalView, R.id._8v_res_0x7f0a05c6);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                this.LJII = (StrokeColorTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(normalView, R.id.container);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                this.LJIIIIZZ = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            }
        };
        if (barrageWidgetContext != null) {
            zIsAnchor2 = barrageWidgetContext.isAnchor();
        } else {
            zIsAnchor2 = false;
        }
        this.LJI = new AbstractC1601810rg0<C1598160ra7, View>(normalView, zIsAnchor2, danmakuSettingConfigSupplier) { // from class: X.0rd9
            public final boolean LJ;
            public final InterfaceC1144304Sw<C1600270rdW> LJFF;
            public final ImageView LJI;
            public final StrokeColorTextView LJII;
            public final LinearLayout LJIIIIZZ;

            @Override // X.InterfaceC1601690rfo
            public final void LIZIZ(RenderEntity entity, Object obj) {
                C1598160ra7 data = (C1598160ra7) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(entity, "entity");
                C1600270rdW c1600270rdW = this.LJFF.get();
                Drawable badgeDrawable = data.LIZ.getBadgeDrawable();
                ImageView imageView = this.LJI;
                if (badgeDrawable != null && data.LIZ.getBadgeHeight() > 0 && imageView != null) {
                    imageView.setVisibility(0);
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    int i = c1600270rdW.LIZLLL.LJIIIZ;
                    layoutParams.height = i;
                    layoutParams.width = (data.LIZ.getBadgeWidth() * i) / data.LIZ.getBadgeHeight();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                } else {
                    this.LJI.setVisibility(8);
                }
                StrokeColorTextView strokeColorTextView = this.LJII;
                Boolean bool = C1593980rTN.LIZ;
                IPrivilegeScreenChatMessage iPrivilegeScreenChatMessage = data.LIZ;
                strokeColorTextView.setText(C1593980rTN.LIZ(iPrivilegeScreenChatMessage, iPrivilegeScreenChatMessage.isLocalInsertMsg(), this.LJ, c1600270rdW.LIZLLL.LIZ));
                StrokeColorTextView strokeColorTextView2 = this.LJII;
                strokeColorTextView2.setTextColor(c1600270rdW.LIZLLL.LJIIJ);
                strokeColorTextView2.setTextSize(0, c1600270rdW.LIZLLL.LIZLLL);
                strokeColorTextView2.LJIJJ(C1621630sBy.LIZJ(0.5f), -1);
                strokeColorTextView2.setStrokeColor(c1600270rdW.LIZLLL.LJIIJJI);
                strokeColorTextView2.setAlpha(c1600270rdW.LIZJ / 100.0f);
                LinearLayout linearLayout = this.LJIIIIZZ;
                Context context = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Pair<Drawable, Rect> pairLIZ = C1600190rdO.LIZ(context, data.LIZ, c1600270rdW.LIZLLL.LJ);
                if (pairLIZ == null) {
                    pairLIZ = C1600190rdO.LIZIZ(data.LIZ);
                }
                Drawable first = pairLIZ.getFirst();
                Rect second = pairLIZ.getSecond();
                linearLayout.setBackground(first);
                linearLayout.setPadding(second.left, second.top, second.right, second.bottom);
                linearLayout.getBackground().setAlpha((int) ((c1600270rdW.LIZJ / 100.0f) * 255));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(normalView, DanmakuCacheProviders.LIZ, SnapType.Bitmap, 8);
                Intrinsics.checkNotNullParameter(normalView, "itemView");
                Intrinsics.checkNotNullParameter(danmakuSettingConfigSupplier, "danmakuSettingConfigSupplier");
                this.LJ = zIsAnchor2;
                this.LJFF = danmakuSettingConfigSupplier;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(normalView, R.id.bpg);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.LJI = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(normalView, R.id._8v_res_0x7f0a05c6);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                this.LJII = (StrokeColorTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(normalView, R.id.container);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                this.LJIIIIZZ = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            }
        };
        final boolean zIsAnchor3 = barrageWidgetContext != null ? barrageWidgetContext.isAnchor() : false;
        this.LJII = new AbstractC1601810rg0<C1598160ra7, View>(normalView, zIsAnchor3, danmakuSettingConfigSupplier) { // from class: X.0rdA
            public final boolean LJ;
            public final InterfaceC1144304Sw<C1600270rdW> LJFF;
            public final ImageView LJI;
            public final StrokeColorTextView LJII;
            public final LinearLayout LJIIIIZZ;

            @Override // X.InterfaceC1601690rfo
            public final void LIZIZ(RenderEntity entity, Object obj) {
                C1598160ra7 data = (C1598160ra7) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(entity, "entity");
                C1600270rdW c1600270rdW = this.LJFF.get();
                Drawable badgeDrawable = data.LIZ.getBadgeDrawable();
                ImageView imageView = this.LJI;
                if (badgeDrawable != null && data.LIZ.getBadgeHeight() > 0 && imageView != null) {
                    imageView.setVisibility(0);
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    int i = c1600270rdW.LIZLLL.LJIIIZ;
                    layoutParams.height = i;
                    layoutParams.width = (data.LIZ.getBadgeWidth() * i) / data.LIZ.getBadgeHeight();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                } else {
                    this.LJI.setVisibility(8);
                }
                StrokeColorTextView strokeColorTextView = this.LJII;
                Boolean bool = C1593980rTN.LIZ;
                IPrivilegeScreenChatMessage iPrivilegeScreenChatMessage = data.LIZ;
                strokeColorTextView.setText(C1593980rTN.LIZ(iPrivilegeScreenChatMessage, iPrivilegeScreenChatMessage.isLocalInsertMsg(), this.LJ, c1600270rdW.LIZLLL.LIZ));
                StrokeColorTextView strokeColorTextView2 = this.LJII;
                strokeColorTextView2.setTextColor(c1600270rdW.LIZLLL.LJIIL);
                strokeColorTextView2.setTextSize(0, c1600270rdW.LIZLLL.LIZLLL);
                strokeColorTextView2.LJIJJ(C1621630sBy.LIZJ(0.5f), -1);
                strokeColorTextView2.setStrokeColor(c1600270rdW.LIZLLL.LJIILIIL);
                strokeColorTextView2.setAlpha(c1600270rdW.LIZJ / 100.0f);
                LinearLayout linearLayout = this.LJIIIIZZ;
                Context context = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Pair<Drawable, Rect> pairLIZ = C1600190rdO.LIZ(context, data.LIZ, c1600270rdW.LIZLLL.LJ);
                if (pairLIZ == null) {
                    pairLIZ = C1600190rdO.LIZIZ(data.LIZ);
                }
                Drawable first = pairLIZ.getFirst();
                Rect second = pairLIZ.getSecond();
                linearLayout.setBackground(first);
                linearLayout.setPadding(second.left, second.top, second.right, second.bottom);
                linearLayout.getBackground().setAlpha((int) ((c1600270rdW.LIZJ / 100.0f) * 255));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(normalView, DanmakuCacheProviders.LIZ, SnapType.Bitmap, 8);
                Intrinsics.checkNotNullParameter(normalView, "itemView");
                Intrinsics.checkNotNullParameter(danmakuSettingConfigSupplier, "danmakuSettingConfigSupplier");
                this.LJ = zIsAnchor3;
                this.LJFF = danmakuSettingConfigSupplier;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(normalView, R.id.bpg);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.LJI = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(normalView, R.id._8v_res_0x7f0a05c6);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                this.LJII = (StrokeColorTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(normalView, R.id.container);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                this.LJIIIIZZ = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            }
        };
    }
}
