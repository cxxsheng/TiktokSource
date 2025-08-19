package X;

import Y.ACListenerS40S0100000_2;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.minigame.merge.miniapp.game.health.AntiAddictionMgr;
import com.minigame.merge.miniapp.game.health.GameHealthService;
import com.minigame.merge.miniapp.game.health.ui.dialog.verifyinput.VerifyInputDialog;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0wmA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1797830wmA {
    public final CheckBox LIZ;
    public final VerifyInputDialog LIZIZ;
    public final int LIZJ;

    public final boolean LIZ() {
        int i;
        if (this.LIZ.isChecked() || C1797640wlr.LIZ(this.LIZJ) || 5 == (i = this.LIZJ) || 4 == i) {
            return true;
        }
        return false;
    }

    public C1797830wmA(VerifyInputDialog verifyInputDialog, View view, int i) {
        boolean z;
        this.LIZJ = 1;
        this.LIZIZ = verifyInputDialog;
        this.LIZJ = i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q2f);
        CheckBox checkBox = (CheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q6d);
        this.LIZ = checkBox;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(BdpCustomUiConfig.getMglPositiveColor()));
        Drawable drawable = view.getContext().getDrawable(R.drawable.__res_0x7f0847fe);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, gradientDrawable);
        stateListDrawable.addState(new int[]{-16842912}, drawable);
        checkBox.setBackground(stateListDrawable);
        checkBox.setChecked(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1224));
        final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q6e);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(checkBox, new CompoundButton.OnCheckedChangeListener() { // from class: X.0wm9
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                if (z2) {
                    imageView.setVisibility(0);
                } else {
                    imageView.setVisibility(4);
                }
                this.b.LIZIZ.onValidStateChanged();
            }
        });
        if (3 == i) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q1a);
            String strLJIIJJI = C496360JRv.LJIIJJI(R.string.__res_0x7f115865);
            String string = ResUtils.getString(R.string.__res_0x7f115b72, strLJIIJJI);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
            ClickableSpan clickableSpan = new ClickableSpan() { // from class: X.0wnV
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    textPaint.setUnderlineText(false);
                    textPaint.setColor(ViewCompat.MEASURED_STATE_MASK);
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View view2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(Uri.encode("https://lf9-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/micro_game_face_info/children-privacy-protection-policy.html"));
                    sb.append("&title=");
                    sb.append(Uri.encode(this.a.LIZIZ.getString(R.string.__res_0x7f11589f)));
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(HostAppInfoUtil.getInstance().getHostString(1008, "sslocal"));
                    sb2.append("://webview?url=");
                    sb2.append(strRelease);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    FragmentActivity currentActivity = ((AntiAddictionMgr) this.a.LIZIZ.baseAppContext.getService(GameHealthService.class)).getCurrentActivity();
                    if (currentActivity != null) {
                        C491450J8y.LJIIIZ(this.a.LIZIZ.baseAppContext, currentActivity, strRelease2, null);
                    }
                }
            };
            int iIndexOf = string.indexOf(strLJIIJJI);
            spannableStringBuilder.setSpan(clickableSpan, iIndexOf, strLJIIJJI.length() + iIndexOf, 33);
            textView.setHighlightColor(0);
            textView.setText(spannableStringBuilder);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            return;
        }
        String strLJIIJJI2 = C496360JRv.LJIIJJI(R.string.__res_0x7f115867);
        String strLJIIJJI3 = C496360JRv.LJIIJJI(R.string.__res_0x7f115868);
        String strLJIIJJI4 = C496360JRv.LJIIJJI(R.string.__res_0x7f115866);
        String string2 = ResUtils.getString(R.string.__res_0x7f115b74, strLJIIJJI2, strLJIIJJI3, strLJIIJJI4);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q1a);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(string2);
        ClickableSpan clickableSpan2 = new ClickableSpan() { // from class: X.0wnW
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setColor(ViewCompat.MEASURED_STATE_MASK);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View view2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(Uri.encode("https://lf26-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/micro_game_face_info/auth-service-protocol.html"));
                sb.append("&title=");
                sb.append(Uri.encode(this.a.LIZIZ.getString(R.string.__res_0x7f11589f)));
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(HostAppInfoUtil.getInstance().getHostString(1008, "sslocal"));
                sb2.append("://webview?url=");
                sb2.append(strRelease);
                String strRelease2 = StringBuilderCache.release(sb2);
                FragmentActivity currentActivity = ((AntiAddictionMgr) this.a.LIZIZ.baseAppContext.getService(GameHealthService.class)).getCurrentActivity();
                if (currentActivity != null) {
                    C491450J8y.LJIIIZ(this.a.LIZIZ.baseAppContext, currentActivity, strRelease2, null);
                }
            }
        };
        ClickableSpan clickableSpan3 = new ClickableSpan() { // from class: X.0wnU
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setColor(ViewCompat.MEASURED_STATE_MASK);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View view2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(HostAppInfoUtil.getInstance().getHostString(1008, "sslocal"));
                sb.append("://webview?url=");
                sb.append("https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/micro_game_face_info/platofrm-user-service-protocol.html");
                String strRelease = StringBuilderCache.release(sb);
                if (((AntiAddictionMgr) this.a.LIZIZ.baseAppContext.getService(GameHealthService.class)).getCurrentActivity() != null) {
                    BdpAppContext bdpAppContext = this.a.LIZIZ.baseAppContext;
                    C491450J8y.LJIIIZ(bdpAppContext, ((AntiAddictionMgr) bdpAppContext.getService(GameHealthService.class)).getCurrentActivity(), strRelease, null);
                }
            }
        };
        ClickableSpan clickableSpan4 = new ClickableSpan() { // from class: X.0wnX
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setColor(ViewCompat.MEASURED_STATE_MASK);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View view2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(HostAppInfoUtil.getInstance().getHostString(1008, "sslocal"));
                sb.append("://webview?url=");
                sb.append("https://lf26-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/micro_game_face_info/platofrm-privacy-policy.html");
                String strRelease = StringBuilderCache.release(sb);
                if (((AntiAddictionMgr) this.a.LIZIZ.baseAppContext.getService(GameHealthService.class)).getCurrentActivity() != null) {
                    BdpAppContext bdpAppContext = this.a.LIZIZ.baseAppContext;
                    C491450J8y.LJIIIZ(bdpAppContext, ((AntiAddictionMgr) bdpAppContext.getService(GameHealthService.class)).getCurrentActivity(), strRelease, null);
                }
            }
        };
        int iIndexOf2 = string2.indexOf(strLJIIJJI2);
        int length = strLJIIJJI2.length() + iIndexOf2;
        int iIndexOf3 = string2.indexOf(strLJIIJJI3);
        int length2 = strLJIIJJI3.length() + iIndexOf3;
        int iIndexOf4 = string2.indexOf(strLJIIJJI4);
        int length3 = strLJIIJJI3.length() + iIndexOf4;
        spannableStringBuilder2.setSpan(clickableSpan2, iIndexOf2, length, 33);
        spannableStringBuilder2.setSpan(clickableSpan3, iIndexOf3, length2, 33);
        spannableStringBuilder2.setSpan(clickableSpan4, iIndexOf4, length3, 33);
        textView2.setHighlightColor(0);
        textView2.setText(spannableStringBuilder2);
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
