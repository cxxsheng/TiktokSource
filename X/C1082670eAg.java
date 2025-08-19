package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelGroupNameWithCountSetting;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelPlaceholderImageSetting;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0eAg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082670eAg {
    public static final C1082670eAg LIZ = new C1082670eAg();

    public static void LIZIZ(SimpleDraweeView simpleDraweeView, Boolean bool, Boolean bool2) {
        Context contextLIZJ;
        Intrinsics.checkNotNullParameter(simpleDraweeView, "simpleDraweeView");
        if (!((Boolean) ImSharePanelPlaceholderImageSetting.LIZ.getValue()).booleanValue() || (contextLIZJ = C1740710vI2.LIZJ()) == null) {
            return;
        }
        try {
            Drawable drawableLIZIZ = C847820X7p.LIZIZ(contextLIZJ, R.drawable.__res_0x7f081861);
            Drawable drawableLIZLLL = C847820X7p.LIZLLL(contextLIZJ, R.drawable.__res_0x7f081861);
            Boolean bool3 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool2, bool3) || (!Intrinsics.areEqual(bool, bool3) && TiktokSkinHelper.isNightMode())) {
                drawableLIZIZ = drawableLIZLLL;
            }
            simpleDraweeView.getHierarchy().setPlaceholderImage(drawableLIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.ut.ims32", "seshavpla10im", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.SHARE_PANEL, "setShareAvatarPlaceholderImage get drawable error", e);
        }
    }

    public final void LIZ(IMConversation imConversation, TextView nameTv, boolean z, Boolean bool, Integer num) {
        int conversationMemberCount;
        int iRoundToInt;
        boolean z2;
        Intrinsics.checkNotNullParameter(imConversation, "imConversation");
        Intrinsics.checkNotNullParameter(nameTv, "nameTv");
        String strLJIIL = C1729700v0H.LJIIL(imConversation);
        if (strLJIIL.length() == 0 && this != null) {
            nameTv.setText("");
            return;
        }
        if (((Boolean) ImSharePanelGroupNameWithCountSetting.LIZ.getValue()).booleanValue()) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(imConversation.getConversationId());
            if (conversationLJII != null) {
                conversationMemberCount = conversationLJII.getMemberCount();
            } else {
                conversationMemberCount = imConversation.getConversationMemberCount();
            }
            String string = nameTv.getContext().getString(R.string.__res_0x7f11414d, Integer.valueOf(conversationMemberCount));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJIIL);
            sb.append(string);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb));
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0eAh
                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                }
            }, strLJIIL.length(), spannableStringBuilder.length(), 34);
            int iMeasureText = (int) (nameTv.getPaint().measureText(string) + 0.5f);
            if (num != null) {
                iRoundToInt = num.intValue();
            } else if (z) {
                float bigFontScale = PlatformAbility.LIZIZ.getShare().getBigFontScale();
                if (bigFontScale == 1.15f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else if (bigFontScale == 1.3f) {
                    if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            if (nameTv.getMaxLines() == 1) {
                iRoundToInt -= 3;
            }
            TextPaint paint = nameTv.getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
            SpannableStringBuilder spannableStringBuilderLIZIZ = C21594819Wl.LIZIZ(spannableStringBuilder, paint, iRoundToInt, nameTv.getMaxLines(), string.length(), iMeasureText);
            nameTv.setBreakStrategy(0);
            CharSequence string2 = spannableStringBuilderLIZIZ.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            if (C404880FnP.LIZIZ) {
                string2 = C1743150vLy.LJFF(nameTv, string2);
                Intrinsics.checkNotNull(string2);
            }
            nameTv.setText(string2);
            return;
        }
        CharSequence charSequence = strLJIIL;
        if (C404880FnP.LIZIZ) {
            CharSequence charSequenceLJFF = C1743150vLy.LJFF(nameTv, strLJIIL);
            Intrinsics.checkNotNull(charSequenceLJFF);
            charSequence = charSequenceLJFF;
        }
        nameTv.setText(charSequence);
    }
}
