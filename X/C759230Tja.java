package X;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.TitleModule;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import com.ss.android.ugc.aweme.shortvideo.widget.ExpandableLinearLayout;
import com.ss.android.ugc.aweme.video.hashtag.FakeHorizontalHashTagListModule;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C759230Tja {
    public final ViewGroup LIZ;
    public final EditText LIZIZ;
    public final HashTagMentionEditText LIZJ;
    public final TextView LIZLLL;
    public final ExpandableLinearLayout LJ;

    public final String LIZ() {
        Editable text;
        Editable text2;
        EditText editText = this.LIZIZ;
        if (editText != null && (text = editText.getText()) != null) {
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
                EditText editText2 = this.LIZIZ;
                if (editText2 != null) {
                    editText2.setText("");
                }
            }
            EditText editText3 = this.LIZIZ;
            if (editText3 != null && (text2 = editText3.getText()) != null) {
                return text2.toString();
            }
        }
        return null;
    }

    public final void LIZIZ(boolean z) {
        if (z) {
            TextView textView = this.LIZLLL;
            if (textView != null) {
                textView.setContentDescription(this.LIZ.getContext().getString(R.string.__res_0x7f116371));
                return;
            }
            return;
        }
        TextView textView2 = this.LIZLLL;
        if (textView2 == null) {
            return;
        }
        textView2.setContentDescription(this.LIZ.getContext().getString(R.string.__res_0x7f118bfd));
    }

    public C759230Tja(ViewGroup rootView, TitleModule titleModule, C769960U2d c769960U2d, VideoPublishEditModel model) {
        TextView textView;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(titleModule, "titleModule");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = rootView;
        if (model.isImageEditMode()) {
            EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.hxf);
            this.LIZIZ = editText;
            HashTagMentionEditText hashTagMentionEditText = (HashTagMentionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.hi9);
            this.LIZJ = hashTagMentionEditText;
            if (editText != null) {
                editText.setText(model.getPublishModel().getTitle());
            }
            ExpandableLinearLayout expandableLinearLayout = (ExpandableLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.hhx);
            this.LJ = expandableLinearLayout;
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
            this.LIZLLL = textView;
            if (expandableLinearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(expandableLinearLayout, R.id.n_8);
            }
            titleModule.LJIIZILJ = new TitleModule.BeforeOnClickListener() { // from class: X.0Tjb
                @Override // com.ss.android.ugc.aweme.shortvideo.TitleModule.BeforeOnClickListener
                public final boolean LIZ(TitleModule.BeforeOnClickListener.ViewType viewType) {
                    int i;
                    EditText editText2 = this.LIZ.LIZIZ;
                    if (editText2 != null) {
                        boolean zIsFocused = editText2.isFocused();
                        if (zIsFocused && viewType != null) {
                            C759230Tja c759230Tja = this.LIZ;
                            int i2 = C759260Tjd.LIZ[viewType.ordinal()];
                            if (i2 != 1) {
                                if (i2 == 2) {
                                    i = R.string.__res_0x7f112c1f;
                                } else {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                i = R.string.__res_0x7f112c1e;
                            }
                            CreativeStyleToastFactory.LIZLLL(c759230Tja.LIZ.getContext(), c759230Tja.LIZ.getContext().getString(i), CreativeStyleToastFactory.ToastScene.PUBLISH);
                        }
                        return zIsFocused;
                    }
                    return false;
                }
            };
            if (editText != null) {
                editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0Tjc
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
                            EditText editText2 = this.a.LIZIZ;
                            if (editText2 != null && editText2.hasFocus()) {
                                EditText editText3 = this.a.LIZIZ;
                                if (editText3 != null) {
                                    selectionEnd = editText3.getSelectionEnd();
                                } else {
                                    selectionEnd = 0;
                                }
                                EditText editText4 = this.a.LIZIZ;
                                if (editText4 != null && (text = editText4.getText()) != null) {
                                    length = text.length();
                                } else {
                                    length = 0;
                                }
                                if (selectionEnd != length) {
                                    z = false;
                                }
                                EditText editText5 = this.a.LIZIZ;
                                if (editText5 != null) {
                                    selectionEnd2 = editText5.getSelectionEnd();
                                } else {
                                    selectionEnd2 = 0;
                                }
                                EditText editText6 = this.a.LIZIZ;
                                if (editText6 != null) {
                                    selectionStart = editText6.getSelectionStart();
                                }
                                if (selectionEnd2 == selectionStart && z) {
                                    EditText editText7 = this.a.LIZIZ;
                                    if (editText7 != null) {
                                        editText7.clearFocus();
                                    }
                                    HashTagMentionEditText hashTagMentionEditText2 = this.a.LIZJ;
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
        }
    }
}
