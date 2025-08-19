package X;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment;
import com.ss.android.ugc.aweme.shortvideo.TitleModule;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import com.ss.android.ugc.aweme.shortvideo.view.TouchWatcherDmtEditText;
import com.ss.android.ugc.aweme.shortvideo.widget.ExpandableLinearLayout;
import com.ss.android.ugc.aweme.video.hashtag.FakeHorizontalHashTagListModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Tjg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C759290Tjg {
    public final ViewGroup LIZ;
    public final VideoPublishEditModel LIZIZ;
    public final TouchWatcherDmtEditText LIZJ;
    public final DuxTextView LIZLLL;
    public final DuxTextView LJ;
    public final HashTagMentionEditText LJFF;
    public final TextView LJI;
    public final LinearLayout LJII;
    public final ExpandableLinearLayout LJIIIIZZ;
    public final ViewGroup LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public final C759310Tji LJIIL;
    public final C759320Tjj LJIILIIL;

    public final String LIZIZ() {
        Editable text;
        TouchWatcherDmtEditText touchWatcherDmtEditText = this.LIZJ;
        if (touchWatcherDmtEditText != null && (text = touchWatcherDmtEditText.getText()) != null) {
            return text.toString();
        }
        return null;
    }

    public final String LIZJ() {
        Editable text;
        Editable text2;
        TouchWatcherDmtEditText touchWatcherDmtEditText = this.LIZJ;
        if (touchWatcherDmtEditText != null && (text = touchWatcherDmtEditText.getText()) != null) {
            String string = text.toString();
            int length = string.length();
            int i = 0;
            while (i < length && Intrinsics.compare((int) string.charAt(i), 32) <= 0) {
                i++;
            }
            int i2 = length;
            while (i2 > i && Intrinsics.compare((int) string.charAt(i2 - 1), 32) <= 0) {
                i2--;
            }
            if (i < i2) {
                int i3 = i2 + 1;
                if (i3 < length) {
                    text.delete(i3, length);
                }
                text.delete(0, i);
            } else {
                TouchWatcherDmtEditText touchWatcherDmtEditText2 = this.LIZJ;
                if (touchWatcherDmtEditText2 != null) {
                    touchWatcherDmtEditText2.setText("");
                }
            }
            TouchWatcherDmtEditText touchWatcherDmtEditText3 = this.LIZJ;
            if (touchWatcherDmtEditText3 != null && (text2 = touchWatcherDmtEditText3.getText()) != null) {
                return text2.toString();
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZ() {
        /*
            r4 = this;
            android.view.ViewGroup r0 = r4.LJIIIZ
            if (r0 == 0) goto Ldf
            int r0 = r0.getMeasuredWidth()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        Lc:
            r2 = 1
            if (r0 == 0) goto L28
            int r3 = r0.intValue()
        L13:
            r0 = 10
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            int r3 = r3 + r0
            return r3
        L28:
            boolean r0 = com.ss.android.ugc.aweme.settings.PublishSelectedCoverOptExperiment.LIZIZ()
            r3 = 0
            if (r0 == 0) goto L90
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.LIZIZ
            com.ss.ugc.aweme.creative.PublishModel r0 = r0.getPublishModel()
            boolean r0 = r0.isCoverImageEdited()
            if (r0 != 0) goto L69
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.LIZIZ
            int r1 = r0.videoWidth()
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.LIZIZ
            int r0 = r0.videoHeight()
            if (r1 <= r0) goto L4a
        L49:
            r3 = 1
        L4a:
            boolean r0 = com.ss.android.ugc.aweme.settings.PublishSelectedCoverOptExperiment.LIZJ()
            if (r0 == 0) goto Lca
            int r3 = X.C0TEI.LIZLLL(r3)
            r0 = 8
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            int r3 = r3 + r0
            goto L13
        L69:
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.LIZIZ
            com.ss.ugc.aweme.creative.NleCoverEditDraftModel r0 = r0.getNleCoverEditDraftModel()
            com.ss.ugc.aweme.creative.CoverClipParams r0 = r0.getCoverClipParams()
            if (r0 == 0) goto L8e
            int r1 = r0.getDraftCoverWidth()
        L79:
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.LIZIZ
            com.ss.ugc.aweme.creative.NleCoverEditDraftModel r0 = r0.getNleCoverEditDraftModel()
            com.ss.ugc.aweme.creative.CoverClipParams r0 = r0.getCoverClipParams()
            if (r0 == 0) goto L8c
            int r0 = r0.getDraftCoverHeight()
        L89:
            if (r1 <= r0) goto L4a
            goto L49
        L8c:
            r0 = 0
            goto L89
        L8e:
            r1 = 0
            goto L79
        L90:
            int r1 = com.ss.android.ugc.aweme.settings.PublishSelectedCoverOptExperiment.LIZ()
            r0 = 2
            if (r0 != r1) goto L4a
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.LIZIZ
            com.ss.ugc.aweme.creative.NleCoverEditDraftModel r0 = r0.getNleCoverEditDraftModel()
            com.ss.ugc.aweme.creative.CoverClipParams r0 = r0.getCoverClipParams()
            if (r0 == 0) goto L4a
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.LIZIZ
            com.ss.ugc.aweme.creative.NleCoverEditDraftModel r0 = r0.getNleCoverEditDraftModel()
            com.ss.ugc.aweme.creative.CoverClipParams r0 = r0.getCoverClipParams()
            if (r0 == 0) goto Lc8
            int r1 = r0.getDraftCoverWidth()
        Lb3:
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.LIZIZ
            com.ss.ugc.aweme.creative.NleCoverEditDraftModel r0 = r0.getNleCoverEditDraftModel()
            com.ss.ugc.aweme.creative.CoverClipParams r0 = r0.getCoverClipParams()
            if (r0 == 0) goto Lc6
            int r0 = r0.getDraftCoverHeight()
        Lc3:
            if (r1 <= r0) goto L4a
            goto L49
        Lc6:
            r0 = 0
            goto Lc3
        Lc8:
            r1 = 0
            goto Lb3
        Lca:
            r0 = 100
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r3 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L13
        Ldf:
            r0 = 0
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C759290Tjg.LIZ():int");
    }

    public final void LJ(final boolean z) {
        if (PublishVideoTitleExperiment.INSTANCE.isOpen()) {
            ExpandableLinearLayout expandableLinearLayout = this.LJIIIIZZ;
            if (expandableLinearLayout != null) {
                C679090Qdc.LIZJ(expandableLinearLayout, null, null, 0, null);
            }
            TimonTransmit.android_view_View_post(this.LIZ, new Runnable() { // from class: X.0Tjk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Editable text;
                    if (z) {
                        TouchWatcherDmtEditText touchWatcherDmtEditText = this.LIZJ;
                        if (touchWatcherDmtEditText != null) {
                            touchWatcherDmtEditText.setVisibility(0);
                        }
                        TouchWatcherDmtEditText touchWatcherDmtEditText2 = this.LIZJ;
                        if (touchWatcherDmtEditText2 != null) {
                            C679090Qdc.LIZJ(touchWatcherDmtEditText2, null, null, 0, null);
                        }
                        HashTagMentionEditText hashTagMentionEditText = this.LJFF;
                        if (hashTagMentionEditText != null) {
                            C679090Qdc.LIZJ(hashTagMentionEditText, null, null, 0, null);
                        }
                        LinearLayout linearLayout = this.LJII;
                        if (linearLayout != null) {
                            C679090Qdc.LIZJ(linearLayout, null, null, 0, null);
                        }
                        DuxTextView duxTextView = this.LIZLLL;
                        if (duxTextView != null) {
                            duxTextView.setVisibility(0);
                        }
                        DuxTextView duxTextView2 = this.LJ;
                        if (duxTextView2 != null) {
                            duxTextView2.setVisibility(0);
                        }
                        C759290Tjg c759290Tjg = this;
                        c759290Tjg.LJFF(c759290Tjg.LJIIJ, c759290Tjg.LJIIJJI);
                        return;
                    }
                    C759290Tjg c759290Tjg2 = this;
                    TouchWatcherDmtEditText touchWatcherDmtEditText3 = c759290Tjg2.LIZJ;
                    if (touchWatcherDmtEditText3 != null) {
                        C679090Qdc.LIZJ(touchWatcherDmtEditText3, null, null, Integer.valueOf(c759290Tjg2.LIZ()), null);
                    }
                    C759290Tjg c759290Tjg3 = this;
                    HashTagMentionEditText hashTagMentionEditText2 = c759290Tjg3.LJFF;
                    if (hashTagMentionEditText2 != null) {
                        C679090Qdc.LIZJ(hashTagMentionEditText2, null, null, Integer.valueOf(c759290Tjg3.LIZ()), null);
                    }
                    DuxTextView duxTextView3 = this.LIZLLL;
                    if (duxTextView3 != null) {
                        duxTextView3.setVisibility(8);
                    }
                    DuxTextView duxTextView4 = this.LJ;
                    if (duxTextView4 != null) {
                        duxTextView4.setVisibility(8);
                    }
                    this.LJFF(false, false);
                    TouchWatcherDmtEditText touchWatcherDmtEditText4 = this.LIZJ;
                    if (touchWatcherDmtEditText4 != null && (text = touchWatcherDmtEditText4.getText()) != null && text.length() != 0) {
                        TouchWatcherDmtEditText touchWatcherDmtEditText5 = this.LIZJ;
                        if (touchWatcherDmtEditText5 != null) {
                            touchWatcherDmtEditText5.setVisibility(0);
                        }
                        LinearLayout linearLayout2 = this.LJII;
                        if (linearLayout2 == null) {
                            return;
                        }
                        C679090Qdc.LIZJ(linearLayout2, null, null, 0, null);
                        return;
                    }
                    TouchWatcherDmtEditText touchWatcherDmtEditText6 = this.LIZJ;
                    if (touchWatcherDmtEditText6 != null) {
                        touchWatcherDmtEditText6.setVisibility(8);
                    }
                    C759290Tjg c759290Tjg4 = this;
                    LinearLayout linearLayout3 = c759290Tjg4.LJII;
                    if (linearLayout3 == null) {
                        return;
                    }
                    C679090Qdc.LIZJ(linearLayout3, null, null, Integer.valueOf(c759290Tjg4.LIZ()), null);
                }
            });
        }
    }

    public final void LIZLLL(boolean z) {
        if (z) {
            TextView textView = this.LJI;
            if (textView != null) {
                textView.setContentDescription(this.LIZ.getContext().getString(R.string.__res_0x7f116371));
            }
            LJ(true);
            return;
        }
        TextView textView2 = this.LJI;
        if (textView2 != null) {
            textView2.setContentDescription(this.LIZ.getContext().getString(R.string.__res_0x7f118bfd));
        }
        LJ(false);
    }

    public final void LJFF(boolean z, boolean z2) {
        this.LJIIJ = z;
        this.LJIIJJI = z2;
        if (z) {
            TouchWatcherDmtEditText touchWatcherDmtEditText = this.LIZJ;
            if (touchWatcherDmtEditText != null) {
                touchWatcherDmtEditText.setCursorVisible(true);
            }
            TouchWatcherDmtEditText touchWatcherDmtEditText2 = this.LIZJ;
            if (touchWatcherDmtEditText2 != null) {
                touchWatcherDmtEditText2.requestFocus();
            }
        }
        if (z2) {
            HashTagMentionEditText hashTagMentionEditText = this.LJFF;
            if (hashTagMentionEditText != null) {
                hashTagMentionEditText.setCursorVisible(true);
            }
            HashTagMentionEditText hashTagMentionEditText2 = this.LJFF;
            if (hashTagMentionEditText2 != null) {
                hashTagMentionEditText2.requestFocus();
            }
        }
    }

    public C759290Tjg(ViewGroup rootView, TitleModule titleModule, C769960U2d c769960U2d, VideoPublishEditModel model) {
        TextView textView;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(titleModule, "titleModule");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = rootView;
        this.LIZIZ = model;
        TouchWatcherDmtEditText touchWatcherDmtEditText = (TouchWatcherDmtEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.hxf);
        this.LIZJ = touchWatcherDmtEditText;
        if (touchWatcherDmtEditText != null) {
            touchWatcherDmtEditText.setMaxLines(2);
        }
        HashTagMentionEditText hashTagMentionEditText = (HashTagMentionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.hi9);
        this.LJFF = hashTagMentionEditText;
        this.LIZLLL = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._3fl_res_0x7f0abf39);
        this.LJ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._100_res_0x7f0ab5ff);
        if (touchWatcherDmtEditText != null) {
            touchWatcherDmtEditText.setText(model.getPublishModel().getTitle());
        }
        ExpandableLinearLayout expandableLinearLayout = (ExpandableLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.hhx);
        this.LJIIIIZZ = expandableLinearLayout;
        if (hashTagMentionEditText != null) {
            hashTagMentionEditText.setVerticalScrollBarEnabled(true);
        }
        if (c769960U2d != null) {
            FakeHorizontalHashTagListModule fakeHorizontalHashTagListModule = c769960U2d.f2316t;
            if (fakeHorizontalHashTagListModule instanceof FakeHorizontalHashTagListModule) {
                fakeHorizontalHashTagListModule.getClass();
            }
        }
        if (expandableLinearLayout != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(expandableLinearLayout, R.id.h2g);
        } else {
            textView = null;
        }
        this.LJI = textView;
        this.LJII = expandableLinearLayout != null ? (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(expandableLinearLayout, R.id.n_8) : null;
        this.LJIIIZ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.djj);
        titleModule.LJIIZILJ = new TitleModule.BeforeOnClickListener() { // from class: X.0Tjf
            @Override // com.ss.android.ugc.aweme.shortvideo.TitleModule.BeforeOnClickListener
            public final boolean LIZ(TitleModule.BeforeOnClickListener.ViewType viewType) {
                int i;
                TouchWatcherDmtEditText touchWatcherDmtEditText2 = this.LIZ.LIZJ;
                if (touchWatcherDmtEditText2 != null) {
                    boolean zIsFocused = touchWatcherDmtEditText2.isFocused();
                    if (zIsFocused && viewType != null) {
                        C759290Tjg c759290Tjg = this.LIZ;
                        int i2 = C759270Tje.LIZ[viewType.ordinal()];
                        if (i2 != 1) {
                            if (i2 == 2) {
                                i = R.string.__res_0x7f112c1f;
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            i = R.string.__res_0x7f112c1e;
                        }
                        CreativeStyleToastFactory.LIZLLL(c759290Tjg.LIZ.getContext(), c759290Tjg.LIZ.getContext().getString(i), CreativeStyleToastFactory.ToastScene.PUBLISH);
                    }
                    return zIsFocused;
                }
                return false;
            }
        };
        if (touchWatcherDmtEditText != null) {
            touchWatcherDmtEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0Tjl
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                    int selectionEnd;
                    int length;
                    int selectionEnd2;
                    Editable text;
                    int selectionStart = 0;
                    if (keyEvent == null) {
                        return false;
                    }
                    boolean z = true;
                    if (keyEvent.getKeyCode() == 66) {
                        TouchWatcherDmtEditText touchWatcherDmtEditText2 = this.a.LIZJ;
                        if (touchWatcherDmtEditText2 != null && touchWatcherDmtEditText2.hasFocus()) {
                            TouchWatcherDmtEditText touchWatcherDmtEditText3 = this.a.LIZJ;
                            if (touchWatcherDmtEditText3 != null) {
                                selectionEnd = touchWatcherDmtEditText3.getSelectionEnd();
                            } else {
                                selectionEnd = 0;
                            }
                            TouchWatcherDmtEditText touchWatcherDmtEditText4 = this.a.LIZJ;
                            if (touchWatcherDmtEditText4 != null && (text = touchWatcherDmtEditText4.getText()) != null) {
                                length = text.length();
                            } else {
                                length = 0;
                            }
                            if (selectionEnd != length) {
                                z = false;
                            }
                            TouchWatcherDmtEditText touchWatcherDmtEditText5 = this.a.LIZJ;
                            if (touchWatcherDmtEditText5 != null) {
                                selectionEnd2 = touchWatcherDmtEditText5.getSelectionEnd();
                            } else {
                                selectionEnd2 = 0;
                            }
                            TouchWatcherDmtEditText touchWatcherDmtEditText6 = this.a.LIZJ;
                            if (touchWatcherDmtEditText6 != null) {
                                selectionStart = touchWatcherDmtEditText6.getSelectionStart();
                            }
                            if (selectionEnd2 == selectionStart && z) {
                                TouchWatcherDmtEditText touchWatcherDmtEditText7 = this.a.LIZJ;
                                if (touchWatcherDmtEditText7 != null) {
                                    touchWatcherDmtEditText7.clearFocus();
                                }
                                HashTagMentionEditText hashTagMentionEditText2 = this.a.LJFF;
                                if (hashTagMentionEditText2 != null) {
                                    hashTagMentionEditText2.requestFocus();
                                }
                            }
                        }
                        return true;
                    }
                    return false;
                }
            });
        }
        this.LJIIL = new C759310Tji(this);
        this.LJIILIIL = new C759320Tjj(this);
    }
}
