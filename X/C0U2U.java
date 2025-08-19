package X;

import O.O;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.FixCameraPerformanceStatistic;
import com.ss.android.ugc.aweme.shortvideo.TitleModule;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import com.ss.android.ugc.aweme.shortvideo.view.MentionEditText;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0U2U, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U2U {
    public final InterfaceC769940U2b LIZ;
    public final ViewGroup LIZIZ;
    public final ViewGroup LIZJ;
    public final ViewGroup LIZLLL;
    public final C0U2R LJ;
    public boolean LJFF;
    public String LJI;

    public final void LIZ() {
        ViewGroup viewGroup = this.LIZIZ;
        if (viewGroup == null || viewGroup.getVisibility() != 8) {
            C0U2R c0u2r = this.LJ;
            if (c0u2r != null) {
                c0u2r.LIZJ();
            }
            ViewGroup viewGroup2 = this.LIZIZ;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            InterfaceC769940U2b interfaceC769940U2b = this.LIZ;
            if (interfaceC769940U2b != null) {
                interfaceC769940U2b.gone();
            }
        }
        ViewGroup viewGroup3 = this.LIZLLL;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(0);
        }
    }

    public final void LIZIZ() {
        Object obj = this.LJ;
        if (obj != null && this.LIZIZ != null && (obj instanceof View)) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.View");
            View view = (View) obj;
            ViewGroup viewGroup = this.LIZIZ;
            Intrinsics.checkNotNull(viewGroup);
            if (viewGroup.indexOfChild(view) < 0) {
                ViewGroup viewGroup2 = this.LIZIZ;
                Intrinsics.checkNotNull(viewGroup2);
                viewGroup2.addView(view);
            }
            ViewGroup viewGroup3 = this.LIZJ;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(8);
            }
            ViewGroup viewGroup4 = this.LIZLLL;
            if (viewGroup4 != null) {
                viewGroup4.setVisibility(8);
            }
            ViewGroup viewGroup5 = this.LIZIZ;
            if (viewGroup5 != null && viewGroup5.getVisibility() == 0) {
                return;
            }
            ViewGroup viewGroup6 = this.LIZIZ;
            if (viewGroup6 != null) {
                viewGroup6.setVisibility(0);
            }
            InterfaceC769940U2b interfaceC769940U2b = this.LIZ;
            if (interfaceC769940U2b == null) {
                return;
            }
            interfaceC769940U2b.LIZ();
        }
    }

    public C0U2U(Fragment parent, VideoPublishEditModel editModel, TitleModule titleModule, View rootLayout, C0THJ c0thj) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(titleModule, "titleModule");
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        this.LIZ = null;
        this.LIZIZ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id._47_res_0x7f0a0532);
        this.LIZJ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.kim);
        this.LIZLLL = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.a_x_res_0x7f0a0c61);
        C0U2R c0u2rLIZ = ((C20844016ah) C2317371Fga.LJIILLIIL).LIZ(parent.getContext(), c0thj);
        this.LJ = c0u2rLIZ;
        final HashTagMentionEditText hashTagMentionEditText = titleModule.LIZIZ;
        if (hashTagMentionEditText != null) {
            hashTagMentionEditText.addTextChangedListener(new TextWatcher() { // from class: X.0U2T
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable s) {
                    Intrinsics.checkNotNullParameter(s, "s");
                    if (C2317371Fga.LJIJI.isChildrenMode()) {
                        return;
                    }
                    C0U2U c0u2u = this;
                    if (c0u2u.LJFF) {
                        if (StringsKt__StringsJVMKt.endsWith$default(c0u2u.LJI, "@", false, 2, null)) {
                            C0U2R c0u2r = this.LJ;
                            if (c0u2r != null) {
                                c0u2r.LIZIZ();
                            }
                            C0U2U c0u2u2 = this;
                            C0U2R c0u2r2 = c0u2u2.LJ;
                            if (c0u2r2 != null && c0u2r2.LJ() > 0) {
                                c0u2u2.LIZIZ();
                                return;
                            } else {
                                c0u2u2.LIZ();
                                return;
                            }
                        }
                        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) this.LJI, '@', 0, false, 6, (Object) null);
                        C0U2U c0u2u3 = this;
                        C0U2R c0u2r3 = c0u2u3.LJ;
                        if (c0u2r3 != null) {
                            String str = c0u2u3.LJI;
                            String strSubstring = str.substring(iLastIndexOf$default + 1, str.length());
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            c0u2r3.LIZ(strSubstring);
                        }
                        this.LIZIZ();
                        return;
                    }
                    c0u2u.LIZ();
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    boolean zEndsWith$default;
                    String str;
                    Intrinsics.checkNotNullParameter(charSequence, "charSequence");
                    Editable text = hashTagMentionEditText.getText();
                    if (text != null) {
                        C0U2U c0u2u = this;
                        MentionEditText mentionEditText = hashTagMentionEditText;
                        String string = text.toString();
                        c0u2u.LJI = string;
                        try {
                            new StringBuilder();
                            str = "";
                            if (TextUtils.isEmpty("")) {
                                str = "@([\\u0030-\\u0039\\u0041-\\u005A\\u005F\\u0061-\\u007A\\u00C0-\\u02B8\\u0370-\\u058F\\u0600-\\u077F\\u0900-\\u1DBF\\u1E00-\\u1FFF\\u2150-\\u218F\\u2C00-\\u2DDF\\u2E80-\\u2FDF\\u3040-\\u31FF\\u3400-\\u4DBF\\u4E00-\\uA6FF\\uA720-\\uABFF\\uAC00-\\uD7A3]|(?:[\\uD83C\\uDF00-\\uD83D\\uDDFF]|[\\uD83E\\uDD00-\\uD83E\\uDDFF]|[\\uD83D\\uDE00-\\uD83D\\uDE4F]|[\\uD83D\\uDE80-\\uD83D\\uDEFF]|[\\u2600-\\u26FF]\\uFE0F?|[\\u2700-\\u27BF]\\uFE0F?|\\u24C2\\uFE0F?|[\\uD83C\\uDDE6-\\uD83C\\uDDFF]{1,2}|[\\uD83C\\uDD70\\uD83C\\uDD71\\uD83C\\uDD7E\\uD83C\\uDD7F\\uD83C\\uDD8E\\uD83C\\uDD91-\\uD83C\\uDD9A]\\uFE0F?|[\\u0023\\u002A\\u0030-\\u0039]\\uFE0F?\\u20E3|[\\u2194-\\u2199\\u21A9-\\u21AA]\\uFE0F?|[\\u2B05-\\u2B07\\u2B1B\\u2B1C\\u2B50\\u2B55]\\uFE0F?|[\\u2934\\u2935]\\uFE0F?|[\\u3030\\u303D]\\uFE0F?|[\\u3297\\u3299]\\uFE0F?|[\\uD83C\\uDE01\\uD83C\\uDE02\\uD83C\\uDE1A\\uD83C\\uDE2F\\uD83C\\uDE32-\\uD83C\\uDE3A\\uD83C\\uDE50\\uD83C\\uDE51]\\uFE0F?|[\\u203C\\u2049]\\uFE0F?|[\\u25AA\\u25AB\\u25B6\\u25C0\\u25FB-\\u25FE]\\uFE0F?|[\\u00A9\\u00AE]\\uFE0F?|[\\u2122\\u2139]\\uFE0F?|\\uD83C\\uDC04\\uFE0F?|\\uD83C\\uDCCF\\uFE0F?|[\\u231A\\u231B\\u2328\\u23CF\\u23E9-\\u23F3\\u23F8-\\u23FA]\\uFE0F?))+";
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.has", "endwhasat", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e, "creation_jdk_17_marcher");
                        }
                        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(O.C(str, "$")).matcher(string).find()) {
                            zEndsWith$default = StringsKt__StringsJVMKt.endsWith$default(c0u2u.LJI, "@", false, 2, null);
                        } else {
                            zEndsWith$default = true;
                        }
                        c0u2u.LJFF = zEndsWith$default;
                        MentionEditText.MentionSpan[] mentionText = mentionEditText.getMentionText();
                        if (mentionText != null) {
                            for (MentionEditText.MentionSpan mentionSpan : mentionText) {
                                if (i == text.getSpanStart(mentionSpan)) {
                                    c0u2u.LJFF = false;
                                    return;
                                }
                            }
                        }
                    }
                }
            });
        }
        if (FixCameraPerformanceStatistic.LIZ()) {
            ((C2244241Clv) c0u2rLIZ).LIZLLL(C2311141FRt.LIZIZ("publish_at_friend", "scroll-changed", "scroll_stop", new ALambdaS849S0100000_18(editModel, 40), null));
        }
        this.LJI = "";
    }
}
