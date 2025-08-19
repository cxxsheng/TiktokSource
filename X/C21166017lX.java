package X;

import Y.ACListenerS563S0100000_43;
import Y.AObjectS332S0100000_43;
import android.content.Context;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.17lX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21166017lX {
    public static long LIZ;

    public static final C17MJ LIZ(Context context, Uri originalUri) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(originalUri, "originalUri");
        C1641610siC c1641610siC = new C1641610siC(originalUri);
        C1641610siC c1641610siCLIZLLL = c1641610siC.LIZLLL("url");
        if (c1641610siCLIZLLL.toString().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        String strLIZ = c1641610siC.LIZ("status_bar_height");
        if (strLIZ != null && strLIZ.length() != 0) {
            c1641610siCLIZLLL.LIZIZ("status_bar_height", strLIZ);
        }
        String strLIZ2 = c1641610siC.LIZ("type");
        if (Intrinsics.areEqual(strLIZ2, "popup")) {
            if (Intrinsics.areEqual(c1641610siC.LIZ("gravity"), "bottom")) {
                return ((C17AI) C1486800ogV.LIZ(C17AI.class)).W7(context, c1641610siC.LIZJ(), new AObjectS332S0100000_43(c1641610siC, 175));
            }
            return ((C17AI) C1486800ogV.LIZ(C17AI.class)).W7(context, c1641610siC.LIZJ(), new AObjectS332S0100000_43(c1641610siC, 174));
        }
        Intrinsics.areEqual(strLIZ2, "fullscreen");
        return null;
    }

    public static final int LIZJ(C1641610siC c1641610siC, String str, int i) {
        Integer intOrNull;
        String strLIZ = c1641610siC.LIZ(str);
        if (strLIZ != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLIZ)) != null) {
            return intOrNull.intValue();
        }
        return i;
    }

    public static final RoomCenterDialog LIZLLL(Context context, Function0<Unit> confirmFun, Function0<Unit> cancelFun) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(confirmFun, "confirmFun");
        Intrinsics.checkNotNullParameter(cancelFun, "cancelFun");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1192fc);
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1192ff);
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119300, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc(), C633220Olp.LIZ());
        String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f119301);
        LIZ = System.currentTimeMillis();
        C21155417jp.LJIIJJI(0L, "livesdk_recharge_safe_agreement_popup_show", false);
        C1456850nuC c1456850nuC = new C1456850nuC(context, 2);
        c1456850nuC.LIZ.LIZJ = R.layout.__res_0x7f0d3a79;
        c1456850nuC.LIZ.LJFF = C1621630sBy.LJJIIJ(R.string.__res_0x7f1192fd, C633220Olp.LIZ());
        Intrinsics.checkNotNull(strLJJIII);
        Intrinsics.checkNotNull(strLJJIII2);
        Intrinsics.checkNotNull(strLJJIIJ);
        Intrinsics.checkNotNull(strLJJIII3);
        SpannableStringBuilder spannableStringBuilderLIZIZ = LIZIZ(context, strLJJIII, strLJJIII2, strLJJIIJ, strLJJIII3);
        C1456860nuD c1456860nuD = c1456850nuC.LIZ;
        c1456860nuD.LJI = spannableStringBuilderLIZIZ;
        c1456860nuD.LJII = 17;
        c1456860nuD.LJIJJ = false;
        c1456850nuC.LJFF(C1621630sBy.LJJIIJ(R.string.__res_0x7f1192fa, C633220Olp.LIZ()), new ACListenerS563S0100000_43(confirmFun, 6));
        c1456850nuC.LIZLLL(C1621630sBy.LJJIII(R.string.__res_0x7f1192fb), new ACListenerS563S0100000_43(cancelFun, 7));
        RoomCenterDialog roomCenterDialogLIZ = c1456850nuC.LIZ();
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(roomCenterDialogLIZ.getRootView(), R.id.wfb)).setMovementMethod(LinkMovementMethod.getInstance());
        Intrinsics.checkNotNull(roomCenterDialogLIZ);
        return roomCenterDialogLIZ;
    }

    public static final SpannableStringBuilder LIZIZ(final Context context, String leftText, String rightText, String protocol, String protocolTip) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(leftText, "leftText");
        Intrinsics.checkNotNullParameter(rightText, "rightText");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(protocolTip, "protocolTip");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(leftText);
        sb.append(protocol);
        sb.append(rightText);
        sb.append(protocolTip);
        SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(StringBuilderCache.release(sb));
        int length = leftText.length();
        int length2 = protocol.length() + length;
        int length3 = rightText.length() + length2;
        int length4 = protocolTip.length() + length3;
        spannableStringBuilderValueOf.setSpan(new ForegroundColorSpan(C1621630sBy.LJ(R.color.__res_0x7f062099)), length, length2, 18);
        spannableStringBuilderValueOf.setSpan(new ClickableSpan() { // from class: X.0n9t
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                C21155417jp.LJIIJJI(0L, "livesdk_recharge_safe_agreement_popup_agreement_click", false);
                ((InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class)).S(context, (String) C21146617iP.LJII.getValue(null, C21146617iP.LIZ[6]));
            }
        }, length, length2, 18);
        spannableStringBuilderValueOf.setSpan(new ForegroundColorSpan(C1621630sBy.LJ(R.color.__res_0x7f062099)), length3, length4, 18);
        spannableStringBuilderValueOf.setSpan(new ClickableSpan() { // from class: X.0n9u
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                C21155417jp.LJIIJJI(0L, "livesdk_recharge_safe_agreement_popup_safe_click", false);
                ((InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class)).S(context, (String) C21146617iP.LJIIIIZZ.getValue(null, C21146617iP.LIZ[7]));
            }
        }, length3, length4, 18);
        Intrinsics.checkNotNull(spannableStringBuilderValueOf);
        return spannableStringBuilderValueOf;
    }
}
