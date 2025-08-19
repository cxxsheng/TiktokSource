package X;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.FixCameraPerformanceStatistic;
import com.ss.android.ugc.aweme.shortvideo.TitleModule;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import com.ss.android.ugc.aweme.social.at.utils.IMentionHintHelper;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0U2S, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U2S implements InterfaceC759510Tk2 {
    public final VideoPublishEditModel LIZ;
    public final InterfaceC769940U2b LIZIZ;
    public final ViewGroup LIZJ;
    public final ViewGroup LIZLLL;
    public final C0U2R LJ;
    public final HashTagMentionEditText LJFF;
    public final Lazy LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public final StringBuilder LJIIIZ;

    @Override // X.InterfaceC759510Tk2
    public final void keyBoardModify(int i) {
    }

    public final void LIZ() {
        ViewGroup viewGroup = this.LIZJ;
        if (viewGroup != null && viewGroup.getVisibility() == 8) {
            return;
        }
        C0U2R c0u2r = this.LJ;
        if (c0u2r != null) {
            c0u2r.LIZJ();
        }
        ViewGroup viewGroup2 = this.LIZJ;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        InterfaceC769940U2b interfaceC769940U2b = this.LIZIZ;
        if (interfaceC769940U2b == null) {
            return;
        }
        interfaceC769940U2b.gone();
    }

    public final void LIZJ() {
        Object obj = this.LJ;
        if (obj != null && this.LIZJ != null && (obj instanceof View)) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.View");
            View view = (View) obj;
            ViewGroup viewGroup = this.LIZJ;
            Intrinsics.checkNotNull(viewGroup);
            if (viewGroup.indexOfChild(view) < 0) {
                ViewGroup viewGroup2 = this.LIZJ;
                Intrinsics.checkNotNull(viewGroup2);
                viewGroup2.addView(view);
            }
            ViewGroup viewGroup3 = this.LIZLLL;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(8);
            }
            ViewGroup viewGroup4 = this.LIZJ;
            if (viewGroup4 != null && viewGroup4.getVisibility() == 0) {
                return;
            }
            ViewGroup viewGroup5 = this.LIZJ;
            if (viewGroup5 != null) {
                viewGroup5.setVisibility(0);
            }
            InterfaceC769940U2b interfaceC769940U2b = this.LIZIZ;
            if (interfaceC769940U2b == null) {
                return;
            }
            interfaceC769940U2b.LIZ();
        }
    }

    @Override // X.InterfaceC759510Tk2
    public final void keyBoardHide(int i) {
        IMentionHintHelper iMentionHintHelper = (IMentionHintHelper) this.LJI.getValue();
        if (iMentionHintHelper != null) {
            iMentionHintHelper.hideMentionHint();
        }
    }

    @Override // X.InterfaceC759510Tk2
    public final void keyBoardShow(int i) {
        this.LJIIIIZZ = true;
        IMentionHintHelper iMentionHintHelper = (IMentionHintHelper) this.LJI.getValue();
        if (iMentionHintHelper != null) {
            iMentionHintHelper.handleOnSelectionChanged(this.LJFF.getSelectionStart(), this.LJFF.getSelectionEnd());
        }
    }

    public static boolean LIZIZ(String str, String str2) {
        if (str != null && str.equals(str2)) {
            return true;
        }
        return false;
    }

    public C0U2S(Fragment parent, VideoPublishEditModel editModel, TitleModule titleModule, View rootLayout, C759390Tjq c759390Tjq, C759380Tjp c759380Tjp) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(titleModule, "titleModule");
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        this.LIZ = editModel;
        this.LIZIZ = c759380Tjp;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.hi9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        HashTagMentionEditText hashTagMentionEditText = (HashTagMentionEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJFF = hashTagMentionEditText;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 84));
        this.LJI = lazy;
        this.LIZJ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id._47_res_0x7f0a0532);
        this.LIZLLL = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.kim);
        C0U2R c0u2rLIZ = ((C20844016ah) C2317371Fga.LJIILLIIL).LIZ(parent.getContext(), c759390Tjq);
        c0u2rLIZ.setMobParamsGetter(new InterfaceC677750QbS() { // from class: X.0QbR
            @Override // X.InterfaceC677750QbS
            public final HashMap<String, String> LIZ() {
                Pair[] pairArr = new Pair[5];
                pairArr[0] = TuplesKt.to("enter_from", "video_post_page");
                String shootWay = this.LIZ.LIZ.getEditReportModel().getShootWay();
                String str = "";
                if (shootWay == null) {
                    shootWay = "";
                }
                pairArr[1] = TuplesKt.to("shoot_way", shootWay);
                pairArr[2] = TuplesKt.to("content_type", VideoPublishEditModelExtKt.LJIL(this.LIZ.LIZ));
                pairArr[3] = TuplesKt.to("content_source", VideoPublishEditModelExtKt.LJIJJ(this.LIZ.LIZ));
                String creationId = this.LIZ.LIZ.getEditContextModel().getCreationId();
                if (creationId != null) {
                    str = creationId;
                }
                pairArr[4] = TuplesKt.to("creation_id", str);
                return MapsKt__MapsKt.hashMapOf(pairArr);
            }

            @Override // X.InterfaceC677750QbS
            public final HashMap<String, String> LIZIZ() {
                Pair[] pairArr = new Pair[5];
                pairArr[0] = TuplesKt.to("enter_from", "video_post_page");
                String shootWay = this.LIZ.LIZ.getEditReportModel().getShootWay();
                String str = "";
                if (shootWay == null) {
                    shootWay = "";
                }
                pairArr[1] = TuplesKt.to("shoot_way", shootWay);
                pairArr[2] = TuplesKt.to("content_type", VideoPublishEditModelExtKt.LJIL(this.LIZ.LIZ));
                pairArr[3] = TuplesKt.to("content_source", VideoPublishEditModelExtKt.LJIJJ(this.LIZ.LIZ));
                String creationId = this.LIZ.LIZ.getEditContextModel().getCreationId();
                if (creationId != null) {
                    str = creationId;
                }
                pairArr[4] = TuplesKt.to("creation_id", str);
                return MapsKt__MapsKt.hashMapOf(pairArr);
            }
        });
        if (FixCameraPerformanceStatistic.LIZ()) {
            ((C2244241Clv) c0u2rLIZ).LIZLLL(C2311141FRt.LIZIZ("publish_at_friend", "scroll-changed", "scroll_stop", new ALambdaS847S0100000_16(this, 468), null));
        }
        this.LJ = c0u2rLIZ;
        hashTagMentionEditText.addTextChangedListener(new TextWatcher() { // from class: X.0U2V
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
                if (!C2317371Fga.LJIJI.isChildrenMode()) {
                    C0U2S c0u2s = this.a;
                    if (c0u2s.LJII) {
                        IMentionHintHelper iMentionHintHelper = (IMentionHintHelper) c0u2s.LJI.getValue();
                        if (iMentionHintHelper != null && iMentionHintHelper.checkIsHandlingMentionHint()) {
                            return;
                        }
                        if (StringsKt__StringsKt.contains$default((CharSequence) s, (CharSequence) "@#", false, 2, (Object) null) && StringsKt__StringsKt.lastIndexOf$default((CharSequence) s, "@", 0, false, 6, (Object) null) == StringsKt__StringsKt.lastIndexOf$default((CharSequence) s, "@#", 0, false, 6, (Object) null)) {
                            return;
                        }
                        C0U2S c0u2s2 = this.a;
                        if (c0u2s2.LJII) {
                            if (c0u2s2.LJIIIZ.length() == 0) {
                                C0U2R c0u2r = this.a.LJ;
                                if (c0u2r != null) {
                                    c0u2r.LIZIZ();
                                }
                                C0U2S c0u2s3 = this.a;
                                C0U2R c0u2r2 = c0u2s3.LJ;
                                if (c0u2r2 != null && c0u2r2.LJ() > 0) {
                                    c0u2s3.LIZJ();
                                    return;
                                } else {
                                    c0u2s3.LIZ();
                                    return;
                                }
                            }
                            C0U2S c0u2s4 = this.a;
                            C0U2R c0u2r3 = c0u2s4.LJ;
                            if (c0u2r3 != null) {
                                c0u2r3.LIZ(c0u2s4.LJIIIZ.toString());
                            }
                            this.a.LIZJ();
                            return;
                        }
                        c0u2s2.LIZ();
                        return;
                    }
                }
                this.a.LIZ();
            }

            /* JADX WARN: Removed duplicated region for block: B:31:0x0081  */
            @Override // android.text.TextWatcher
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onTextChanged(java.lang.CharSequence r14, int r15, int r16, int r17) {
                /*
                    Method dump skipped, instructions count: 258
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0U2V.onTextChanged(java.lang.CharSequence, int, int, int):void");
            }
        });
        final IMentionHintHelper iMentionHintHelper = (IMentionHintHelper) lazy.getValue();
        if (iMentionHintHelper != null && iMentionHintHelper.isEnabled() && !C2317371Fga.LJIJI.isChildrenMode()) {
            hashTagMentionEditText.setMentionHintSelectCallback(new InterfaceC763410TqK() { // from class: X.0U2Y
                @Override // X.InterfaceC763410TqK
                public final void LIZ(int i, int i2) {
                    if (this.LIZ.LJIIIIZZ) {
                        iMentionHintHelper.handleOnSelectionChanged(i, i2);
                    }
                }
            });
            hashTagMentionEditText.setOnGetTextCallback(new InterfaceC763420TqL() { // from class: X.0U2Z
                @Override // X.InterfaceC763420TqL
                public final void LIZ() {
                    iMentionHintHelper.hideMentionHint();
                }
            });
        }
        this.LJIIIZ = new StringBuilder();
    }
}
