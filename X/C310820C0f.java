package X;

import Y.ACListenerS43S0100000_6;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C0f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310820C0f extends AbstractC311080C1f {
    public C0C1L a;

    @Override // X.AbstractC311080C1f
    public final void i2(AbstractC311080C1f holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C310820C0f(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.a7b), new ACListenerS43S0100000_6(this, 180));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4a3_res_0x7f0ac4d3), new ACListenerS43S0100000_6(this, 181));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bcp), new ACListenerS43S0100000_6(this, 182));
    }

    @Override // X.AbstractC311080C1f
    public final void h2(C0C1L panelItem) {
        Intrinsics.checkNotNullParameter(panelItem, "panelItem");
        this.a = panelItem;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.a7c);
        UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        boolean z = false;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setSelected(false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4a4_res_0x7f0ac4d4);
        UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setSelected(false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bcq);
        UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setSelected(false);
        Object objLIZJ = panelItem.LIZJ();
        Intrinsics.checkNotNull(objLIZJ, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.voicechat.emoji.panel.DigitShowModeData");
        C311060C1d c311060C1d = (C311060C1d) objLIZJ;
        for (VideoShowMode videoShowMode : c311060C1d.LIZ) {
            int i = C310870C0k.LIZ[videoShowMode.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        UtilityKotlinExtentionsKt.LJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bcq));
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    UtilityKotlinExtentionsKt.LJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4a4_res_0x7f0ac4d4));
                }
            } else {
                UtilityKotlinExtentionsKt.LJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.a7c));
            }
        }
        int i2 = C310870C0k.LIZ[c311060C1d.LIZIZ.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bcq).setSelected(true);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4a4_res_0x7f0ac4d4).setSelected(true);
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.a7c).setSelected(true);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bcq), R.id.bcr);
        if (textView.getVisibility() == 0) {
            if (c311060C1d.LIZIZ == VideoShowMode.DIGIT_AVATAR) {
                z = true;
            }
            if (z) {
                int i3 = C310870C0k.LIZIZ[c311060C1d.LIZJ.ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 == 3) {
                            textView.setTextColor(Color.argb(255, 77, 77, 77));
                            textView.setText(R.string.__res_0x7f119d75);
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    textView.setTextColor(Color.argb(255, 77, 77, 77));
                    textView.setText(R.string.__res_0x7f119544);
                    return;
                }
                textView.setTextColor(Color.argb(255, 254, 56, 36));
                textView.setText(R.string.__res_0x7f119d77);
                return;
            }
            textView.setTextColor(Color.argb(255, 148, 148, 148));
            textView.setText(R.string.__res_0x7f119544);
        }
    }
}
