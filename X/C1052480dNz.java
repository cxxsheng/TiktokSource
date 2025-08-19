package X;

import android.app.Activity;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.ClickPublishParams;
import com.ss.android.ugc.aweme.comment.param.CommentPublishParameters;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.aweme.social.at.utils.MentionHintSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0dNz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052480dNz {
    public final CommentInputManager LIZ;
    public C1053260dPF LIZIZ;
    public InputContent LIZJ;
    public Function2<? super String, ? super CommentPublishParameters, Unit> LIZLLL;
    public Activity LJ;
    public Fragment LJFF;
    public final AbstractC1055390dSg LJI;
    public final CommentPublishScene LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public final C1052520dO3 LJIIJ;
    public C1052560dO7 LJIIJJI;
    public C1052550dO6 LJIIL;

    public final Activity LIZ() {
        Fragment fragment;
        Activity activity = this.LJ;
        if (activity == null && (fragment = this.LJFF) != null) {
            return fragment.getActivity();
        }
        return activity;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0dO3] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0dO7] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0dO6] */
    public C1052480dNz(FragmentActivity activity, C1052500dO1 service, CommentPublishScene publishScene) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(publishScene, "publishScene");
        this.LJII = CommentPublishScene.UNKNOWN;
        this.LJIIIIZZ = "";
        this.LJIIIZ = "";
        this.LJIIJ = new InterfaceC1061150dby() { // from class: X.0dO3
            @Override // X.InterfaceC1061150dby
            public final void LIZ(String str, CharSequence charSequence, String str2, int i, LogPbBean logPbBean) {
            }

            @Override // X.InterfaceC1061150dby
            public final void LIZJ(String str, CharSequence charSequence, String str2, int i, LogPbBean logPbBean) {
            }

            @Override // X.InterfaceC1061150dby
            public final void LIZIZ(Long l, String str) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ.LJIIIIZZ);
                eventMapBuilderNewBuilder.appendParam("tab_name", str);
                eventMapBuilderNewBuilder.appendParam("emoji_set_id", l);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_emoji_board", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.commentinputmanager.LuckySocialSquareCommentManager", "com.ss.android.ugc.aweme.comment.commentinputmanager.LuckySocialSquareCommentManager$mEmojiActionListener$1", "onShowEmojiPanel", "(Ljava/lang/String;Ljava/lang/Long;)V", "0");
            }
        };
        this.LJIIJJI = new InterfaceC1058700dY1() { // from class: X.0dO7
            @Override // X.InterfaceC1058700dY1
            public final void LIZLLL(boolean z) {
            }

            @Override // X.InterfaceC1058700dY1
            public final void LIZ(int[] location) {
                Intrinsics.checkNotNullParameter(location, "location");
            }

            @Override // X.InterfaceC1058700dY1
            public final void LIZIZ(CommentMobParameters commentMobParameters) {
                String str = this.LIZ.LJIIIIZZ;
                Aweme aweme = new Aweme();
                aweme.setAid(this.LIZ.LJIIIZ);
                C1048920dIF.LJIIL(str, C1050820dLJ.LIZ(aweme), "original", "list", null, commentMobParameters);
            }

            @Override // X.InterfaceC1058700dY1
            public final void LIZJ(InputContent inputContent, CommentMobParameters commentMobParameters) {
                String strLJ;
                Editable editable;
                String str;
                String str2;
                EditText editText;
                ArrayList<TextExtraStruct> textExtraStructList;
                MentionEditText mentionEditText;
                C1055130dSG c1055130dSG;
                InterfaceC1055490dSq interfaceC1055490dSq;
                Editable editable2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("V2 onKeyboardDialogDismiss: cacheInputContent=");
                Object obj = this.LIZ.LIZJ;
                String str3 = "";
                if (obj == null) {
                    obj = "";
                }
                sb.append(obj);
                ALog.w("SocialSquareCommentV2", StringBuilderCache.release(sb));
                C1052480dNz c1052480dNz = this.LIZ;
                if (c1052480dNz.LIZJ == null) {
                    return;
                }
                AbstractC1055390dSg abstractC1055390dSg = c1052480dNz.LJI;
                if (abstractC1055390dSg == null || (strLJ = abstractC1055390dSg.LJ()) == null) {
                    strLJ = "";
                }
                int iLIZ = C16EP.LIZ(strLJ);
                InputContent inputContent2 = this.LIZ.LIZJ;
                InputContent inputContentNa = null;
                if (inputContent2 != null) {
                    editable = inputContent2.LIZ;
                } else {
                    editable = null;
                }
                String strValueOf = String.valueOf(editable);
                InputContent inputContent3 = this.LIZ.LIZJ;
                if (inputContent3 != null && inputContent3.LIZ != null) {
                    Editable.Factory factory = Editable.Factory.getInstance();
                    InputContent inputContent4 = this.LIZ.LIZJ;
                    if (inputContent4 != null) {
                        editable2 = inputContent4.LIZ;
                    } else {
                        editable2 = null;
                    }
                    Editable editableNewEditable = factory.newEditable(editable2);
                    MentionHintSpan[] mentionHintSpanArr = (MentionHintSpan[]) editableNewEditable.getSpans(0, editableNewEditable.length(), MentionHintSpan.class);
                    if (mentionHintSpanArr != null && mentionHintSpanArr.length != 0) {
                        editableNewEditable.delete(editableNewEditable.getSpanStart(mentionHintSpanArr[0]), editableNewEditable.getSpanEnd(mentionHintSpanArr[0]));
                        strValueOf = editableNewEditable.toString();
                    }
                }
                C1049900dJp c1049900dJp = new C1049900dJp();
                C1053260dPF c1053260dPF = this.LIZ.LIZIZ;
                if (c1053260dPF != null) {
                    str = c1053260dPF.LIZ;
                } else {
                    str = null;
                }
                c1049900dJp.LIZ = str;
                if (c1053260dPF != null) {
                    str2 = c1053260dPF.LIZIZ;
                } else {
                    str2 = null;
                }
                c1049900dJp.LIZLLL(str2);
                c1049900dJp.LJFF(strValueOf);
                C1049900dJp c1049900dJp2 = c1049900dJp;
                CommentInputManager commentInputManager = this.LIZ.LIZ;
                if (commentInputManager != null && (c1055130dSG = commentInputManager.LIZIZ) != null && (interfaceC1055490dSq = c1055130dSG.x) != null) {
                    editText = interfaceC1055490dSq.getEditText();
                } else {
                    editText = null;
                }
                if ((editText instanceof MentionEditText) && (mentionEditText = (MentionEditText) editText) != null) {
                    textExtraStructList = mentionEditText.getTextExtraStructList();
                } else {
                    textExtraStructList = null;
                }
                c1049900dJp2.LIZLLL = textExtraStructList;
                CommentInputManager commentInputManager2 = this.LIZ.LIZ;
                if (commentInputManager2 != null) {
                    inputContentNa = commentInputManager2.Na();
                }
                c1049900dJp2.LJII(inputContentNa);
                c1049900dJp2.LIZIZ(iLIZ);
                c1049900dJp2.LIZJ(C1006140cBF.LJI());
                C1049900dJp c1049900dJp3 = c1049900dJp2;
                String str4 = this.LIZ.LJIIIIZZ;
                c1049900dJp3.getClass();
                if (str4 != null) {
                    str3 = str4;
                }
                c1049900dJp3.LJIILL = str3;
                String value = C1052570dO8.LIZ(this.LIZ.LJII);
                Intrinsics.checkNotNullParameter(value, "value");
                c1049900dJp3.LJIJ = value;
                CommentPublishParameters commentPublishParametersLJI = c1049900dJp3.LJI();
                Function2<? super String, ? super CommentPublishParameters, Unit> function2 = this.LIZ.LIZLLL;
                if (function2 != null) {
                    function2.invoke("draft", commentPublishParametersLJI);
                }
            }
        };
        this.LJIIL = new InterfaceC1055700dTB() { // from class: X.0dO6
            @Override // X.InterfaceC1055700dTB
            public final int LIZ() {
                return 0;
            }

            @Override // X.InterfaceC1055700dTB
            public final void LIZJ(String str) {
            }

            @Override // X.InterfaceC1055700dTB
            public final void LJ() {
            }

            @Override // X.InterfaceC1055700dTB
            public final void LJFF(CommentMobParameters commentMobParameters) {
            }

            @Override // X.InterfaceC1055700dTB
            public final void LJI(C1055020dS5 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.InterfaceC1055700dTB
            public final void LJII(int i, String str) {
            }

            @Override // X.InterfaceC1055700dTB
            public final void Oa(boolean z) {
            }

            @Override // X.InterfaceC1055700dTB
            public final void LIZIZ(String str) {
                String str2;
                C1053310dPK c1053310dPK = new C1053310dPK();
                if (Intrinsics.areEqual(str, "box")) {
                    str2 = "click_text_bar_above_emoji_board";
                } else if (Intrinsics.areEqual(str, "icon")) {
                    str2 = "click_keyboard_icon";
                } else {
                    str2 = "";
                }
                c1053310dPK.LIZ = str2;
                String str3 = this.LIZ.LJIIIIZZ;
                Aweme aweme = new Aweme();
                aweme.setAid(this.LIZ.LJIIIZ);
                C1048920dIF.LJIIL(str3, C1050820dLJ.LIZ(aweme), "original", "list", null, new CommentMobParameters(c1053310dPK));
            }

            @Override // X.InterfaceC1055700dTB
            public final void LIZLLL(ClickPublishParams params) {
                Object[] array;
                String strLJ;
                String str;
                InputContent inputContent;
                Intrinsics.checkNotNullParameter(params, "params");
                C1052480dNz c1052480dNz = this.LIZ;
                CommentInputManager commentInputManager = c1052480dNz.LIZ;
                if (commentInputManager != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("V2 onClickPublish: s=");
                    sb.append((Object) params.getTextContent());
                    sb.append(", extraStructList=");
                    List<TextExtraStruct> listLIZJ = params.LIZJ();
                    String str2 = null;
                    if (listLIZJ != null) {
                        array = listLIZJ.toArray(new TextExtraStruct[0]);
                    } else {
                        array = null;
                    }
                    sb.append(Arrays.toString(array));
                    sb.append(", inputContent=");
                    sb.append(params.getInputContent());
                    sb.append(", sendMethod=");
                    sb.append(params.LJI());
                    sb.append(", emojiOrder=");
                    sb.append(params.LIZIZ());
                    ALog.w("SocialSquareCommentV2", StringBuilderCache.release(sb));
                    if (!TextUtils.isEmpty(StringsKt__StringsKt.trim((CharSequence) String.valueOf(params.getTextContent())).toString()) || ((inputContent = params.getInputContent()) != null && inputContent.LIZIZ())) {
                        AbstractC1055390dSg abstractC1055390dSg = c1052480dNz.LJI;
                        String str3 = "";
                        if (abstractC1055390dSg == null || (strLJ = abstractC1055390dSg.LJ()) == null) {
                            strLJ = "";
                        }
                        int iLIZ = C16EP.LIZ(strLJ);
                        C1049900dJp c1049900dJp = new C1049900dJp();
                        C1053260dPF c1053260dPF = c1052480dNz.LIZIZ;
                        if (c1053260dPF != null) {
                            str = c1053260dPF.LIZ;
                        } else {
                            str = null;
                        }
                        c1049900dJp.LIZ = str;
                        if (c1053260dPF != null) {
                            str2 = c1053260dPF.LIZIZ;
                        }
                        c1049900dJp.LIZLLL(str2);
                        c1049900dJp.LJFF(String.valueOf(params.getTextContent()));
                        C1049900dJp c1049900dJp2 = c1049900dJp;
                        c1049900dJp2.LIZLLL = params.LIZJ();
                        c1049900dJp2.LJII(params.getInputContent());
                        c1049900dJp2.LIZIZ(iLIZ);
                        c1049900dJp2.LIZJ(C1006140cBF.LJI());
                        C1049900dJp c1049900dJp3 = c1049900dJp2;
                        String str4 = c1052480dNz.LJIIIIZZ;
                        c1049900dJp3.getClass();
                        if (str4 != null) {
                            str3 = str4;
                        }
                        c1049900dJp3.LJIILL = str3;
                        String value = C1052570dO8.LIZ(c1052480dNz.LJII);
                        Intrinsics.checkNotNullParameter(value, "value");
                        c1049900dJp3.LJIJ = value;
                        CommentPublishParameters commentPublishParametersLJI = c1049900dJp3.LJI();
                        Function2<? super String, ? super CommentPublishParameters, Unit> function2 = c1052480dNz.LIZLLL;
                        if (function2 != null) {
                            function2.invoke("publish", commentPublishParametersLJI);
                        }
                        commentInputManager.K7(new CommentMobParameters(new C1053310dPK()));
                        return;
                    }
                    DmtToast.makeNeutralToast(commentInputManager.getContext(), R.string.__res_0x7f1115f5).show();
                }
            }
        };
        this.LJ = activity;
        this.LJFF = null;
        this.LJI = service;
        this.LJII = publishScene;
        CommentInputManager commentInputManagerLIZ = C1054540dRJ.LIZ(activity, null, service, publishScene, null);
        this.LIZ = commentInputManagerLIZ;
        commentInputManagerLIZ.LJIILJJIL();
        commentInputManagerLIZ.LIZJ(new AbstractC1055540dSv() { // from class: X.0dO2
            @Override // X.AbstractC1055540dSv
            public final void LIZJ(InputContent inputContent) {
                this.LIZ.LIZJ = inputContent;
            }
        });
        commentInputManagerLIZ.build();
    }
}
