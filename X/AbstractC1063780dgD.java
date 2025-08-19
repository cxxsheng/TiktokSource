package X;

import Y.ACListenerS42S0100000_4;
import Y.AComparatorS72S0000000_19;
import android.content.Context;
import android.os.Build;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.style.CharacterStyle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentComponentCommunicateNewSettings;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.BaseInputBarEditViewModel;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText;
import com.ss.android.ugc.aweme.experiment.TimeCommentExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.aweme.social.at.utils.MentionHintHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0dgD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1063780dgD extends BaseCmtInputModule<C1063740dg9, BaseInputBarEditViewModel> implements TextWatcher, InterfaceC1058480dXf {

    /* renamed from: m, reason: collision with root package name */
    public CommentMentionEditText f2883m;
    public ViewGroup n;
    public InterfaceC1063930dgS o;
    public C1063830dgI p;

    @Override // X.InterfaceC1058480dXf
    @Deprecated(message = "短期内兼容使用，不支持新增调用，待组件化全部完成后下线")
    public final CommentMentionEditText getEditText() {
        return this.f2883m;
    }

    @Override // X.InterfaceC1058480dXf
    public final ArrayList<TextExtraStruct> Gj() {
        CommentMentionEditText commentMentionEditText = this.f2883m;
        if (commentMentionEditText != null) {
            return commentMentionEditText.getTextExtraStructList();
        }
        return null;
    }

    @Override // X.InterfaceC1058480dXf
    public final int Hu0() {
        CommentMentionEditText commentMentionEditText = this.f2883m;
        if (commentMentionEditText != null) {
            return commentMentionEditText.getLineCount();
        }
        return 0;
    }

    @Override // X.InterfaceC1058480dXf
    public final Layout Ki0() {
        CommentMentionEditText commentMentionEditText = this.f2883m;
        if (commentMentionEditText != null) {
            return commentMentionEditText.getLayout();
        }
        return null;
    }

    @Override // X.InterfaceC1058480dXf
    public final int Wm() {
        CommentMentionEditText commentMentionEditText = this.f2883m;
        if (commentMentionEditText != null) {
            return C1214150hak.LIZ(commentMentionEditText);
        }
        return 0;
    }

    @Override // X.InterfaceC1058480dXf
    public final CharSequence eR() {
        CommentMentionEditText commentMentionEditText = this.f2883m;
        if (commentMentionEditText != null) {
            return commentMentionEditText.getHint();
        }
        return null;
    }

    @Override // X.InterfaceC1058480dXf
    public final int hU() {
        CommentMentionEditText commentMentionEditText = this.f2883m;
        if (commentMentionEditText != null) {
            return commentMentionEditText.getHeight();
        }
        return 0;
    }

    @Override // X.InterfaceC1058480dXf
    public final int kn0() {
        ViewGroup viewGroup = this.n;
        if (viewGroup != null) {
            return viewGroup.getHeight();
        }
        return 0;
    }

    @Override // X.InterfaceC1058480dXf
    public final Editable mV0() {
        CommentMentionEditText commentMentionEditText = this.f2883m;
        if (commentMentionEditText != null) {
            return commentMentionEditText.getText();
        }
        return null;
    }

    @Override // X.InterfaceC1058480dXf
    public final ArrayList<TextExtraStruct> ue1() {
        Editable text;
        C1063830dgI c1063830dgI = this.p;
        if (c1063830dgI != null) {
            ArrayList<TextExtraStruct> arrayList = new ArrayList<>();
            CommentMentionEditText commentMentionEditText = c1063830dgI.LIZ;
            if (commentMentionEditText != null && (text = commentMentionEditText.getText()) != null) {
                Iterator it = ((ArrayList) c1063830dgI.LJ).iterator();
                while (it.hasNext()) {
                    AbstractC1063810dgG abstractC1063810dgG = (AbstractC1063810dgG) it.next();
                    Iterator it2 = ArrayIteratorKt.iterator(text.getSpans(0, text.length(), abstractC1063810dgG.LIZIZ));
                    while (it2.hasNext()) {
                        CharacterStyle characterStyle = (CharacterStyle) it2.next();
                        Intrinsics.checkNotNull(characterStyle);
                        arrayList.add(abstractC1063810dgG.LIZJ(characterStyle, text));
                    }
                }
                return arrayList;
            }
            return arrayList;
        }
        return null;
    }

    public void LJJIJ() {
        int i;
        CommentMentionEditText commentMentionEditText;
        CommentMentionEditText commentMentionEditText2 = this.f2883m;
        if (commentMentionEditText2 != null) {
            commentMentionEditText2.setFocusable(true);
        }
        CommentMentionEditText commentMentionEditText3 = this.f2883m;
        if (commentMentionEditText3 != null) {
            commentMentionEditText3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0QVM
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("BaseKeyboardPanel: editText focus changed: ");
                    sb.append(z);
                    C1053000dOp.LJI(StringBuilderCache.release(sb));
                }
            });
        }
        if (Build.VERSION.SDK_INT >= 29 && (commentMentionEditText = this.f2883m) != null) {
            commentMentionEditText.setImportantForAutofill(2);
        }
        CommentMentionEditText commentMentionEditText4 = this.f2883m;
        if (commentMentionEditText4 != null) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            C1055690dTA c1055690dTA = this.e;
            if (!c1055690dTA.f && !C1041280d5v.LIZLLL(c1055690dTA.g)) {
                i = R.color.__res_0x7f0601f4;
            } else {
                i = R.color.Secondary;
            }
            commentMentionEditText4.setMentionTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(applicationContext, i));
        }
        CommentMentionEditText commentMentionEditText5 = this.f2883m;
        if (commentMentionEditText5 != null) {
            commentMentionEditText5.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.08uX
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                    if (i2 == 4) {
                        this.a.v6(new C2309308uW(textView, Integer.valueOf(i2), keyEvent));
                        return true;
                    }
                    if (i2 == 0) {
                        this.a.v6(new C2309308uW(textView, Integer.valueOf(i2), keyEvent));
                        return false;
                    }
                    return false;
                }
            });
        }
        CommentMentionEditText commentMentionEditText6 = this.f2883m;
        if (commentMentionEditText6 != null) {
            commentMentionEditText6.setOnPasteListener(new InterfaceC1064030dgc() { // from class: X.0dgR
                @Override // X.InterfaceC1064030dgc
                public final void LIZ() {
                    InterfaceC1049520dJD interfaceC1049520dJD = this.LIZ.e.B;
                    if (interfaceC1049520dJD != null) {
                        interfaceC1049520dJD.Hd();
                    }
                }
            });
        }
        CommentMentionEditText commentMentionEditText7 = this.f2883m;
        if (commentMentionEditText7 != null) {
            commentMentionEditText7.setOnMentionInputListener(new InterfaceC1064270dh0() { // from class: X.0dgW
                @Override // X.InterfaceC1064270dh0
                public final void LIZ() {
                }
            });
        }
        CommentMentionEditText commentMentionEditText8 = this.f2883m;
        if (commentMentionEditText8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commentMentionEditText8, new ACListenerS42S0100000_4(this, 185));
        }
        CommentMentionEditText commentMentionEditText9 = this.f2883m;
        if (commentMentionEditText9 != null) {
            commentMentionEditText9.addTextChangedListener(this);
        }
        CommentMentionEditText commentMentionEditText10 = this.f2883m;
        if (commentMentionEditText10 != null) {
            commentMentionEditText10.setOnSelectionChangedListener(new InterfaceC1064040dgd() { // from class: X.0dgQ
                @Override // X.InterfaceC1064040dgd
                public final void onSelectionChanged(int i2, int i3) {
                    MentionHintHelper mentionHintHelperVR0;
                    InterfaceC1058400dXX interfaceC1058400dXXLJJIIJ = this.LIZ.LJJIIJ();
                    if (interfaceC1058400dXXLJJIIJ != null && (mentionHintHelperVR0 = interfaceC1058400dXXLJJIIJ.VR0()) != null) {
                        mentionHintHelperVR0.handleOnSelectionChanged(i2, i3);
                    }
                }
            });
        }
        CommentMentionEditText commentMentionEditText11 = this.f2883m;
        if (commentMentionEditText11 != null) {
            commentMentionEditText11.setHighlightColor(C1043930dAC.LIZ(R.color.__res_0x7f06001f));
        }
        if (C1038510d1S.LIZJ()) {
            CommentMentionEditText commentMentionEditText12 = this.f2883m;
            if (commentMentionEditText12 != null) {
                commentMentionEditText12.setTextSize(2, 15.0f);
                return;
            }
            return;
        }
        CommentMentionEditText commentMentionEditText13 = this.f2883m;
        if (commentMentionEditText13 == null) {
            return;
        }
        commentMentionEditText13.setTextSize(1, 15.0f);
    }

    @Override // X.InterfaceC1058480dXf
    public final void getLocationOnScreen(int[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        ViewGroup viewGroup = this.n;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewGroup, array);
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        View view = this.d;
        CommentMentionEditText commentMentionEditText = null;
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fnr);
        } else {
            viewGroup = null;
        }
        this.n = viewGroup;
        View view2 = this.d;
        if (view2 != null) {
            commentMentionEditText = (CommentMentionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.d_r);
        }
        this.f2883m = commentMentionEditText;
        C1063830dgI c1063830dgI = new C1063830dgI(this.e, commentMentionEditText);
        this.p = c1063830dgI;
        final C1055690dTA c1055690dTA = this.e;
        final CommentMentionEditText commentMentionEditText2 = this.f2883m;
        ((ArrayList) c1063830dgI.LJ).add(new AbstractC1063840dgJ<C1042130d7I>(c1055690dTA, commentMentionEditText2) { // from class: X.0dcb
            public final C1055690dTA LJ;
            public final EditText LJFF;
            public final Lazy LJI;

            @Override // X.AbstractC1063810dgG
            public final boolean LIZ(String str) {
                Integer num;
                Intrinsics.checkNotNullParameter(str, "str");
                Set<Integer> set = C1042120d7H.LIZ;
                Aweme awemeLIZIZ = C1052020dNF.LIZIZ(this.LJ.d);
                if (awemeLIZIZ != null) {
                    num = awemeLIZIZ.duration;
                } else {
                    num = null;
                }
                return C1042120d7H.LIZ(num, str, "");
            }

            @Override // X.AbstractC1063810dgG
            public final void LJFF(SpannableStringBuilder spannableString) {
                Intrinsics.checkNotNullParameter(spannableString, "spannableString");
                Iterator it = ArrayIteratorKt.iterator(spannableString.getSpans(0, spannableString.length(), C1042130d7I.class));
                while (it.hasNext()) {
                    spannableString.removeSpan(it.next());
                }
            }

            @Override // X.AbstractC1063810dgG
            public final boolean LJ(CharSequence text) {
                Boolean boolValueOf;
                Object[] spans;
                C1055130dSG c1055130dSGYd;
                CommentInputParam commentInputParam;
                Intrinsics.checkNotNullParameter(text, "text");
                Set<Integer> set = C1042120d7H.LIZ;
                InterfaceC1049520dJD interfaceC1049520dJD = this.LJ.B;
                String str = null;
                if (interfaceC1049520dJD != null && (c1055130dSGYd = interfaceC1049520dJD.yd()) != null && (commentInputParam = c1055130dSGYd.h) != null) {
                    boolValueOf = Boolean.valueOf(commentInputParam.LJIIL);
                } else {
                    boolValueOf = null;
                }
                Aweme awemeLIZIZ = C1052020dNF.LIZIZ(this.LJ.d);
                if (TimeCommentExp.LIZ() && Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && awemeLIZIZ != null && C1042120d7H.LIZ.contains(Integer.valueOf(awemeLIZIZ.getAwemeType())) && !C1068710doA.LIZIZ() && !C1044620dBJ.LJJJ(awemeLIZIZ) && !awemeLIZIZ.isStory()) {
                    CommentRoot<?> commentRoot = this.LJ.d;
                    if (commentRoot != null) {
                        str = commentRoot.LIZIZ;
                    }
                    if ((!Intrinsics.areEqual(str, "8478")) && ((Regex) this.LJI.getValue()).containsMatchIn(text)) {
                        if (!(text instanceof Spanned) || (spans = ((Spanned) text).getSpans(0, text.length(), Object.class)) == null) {
                            return true;
                        }
                        for (Object obj : spans) {
                            if ((((Spanned) text).getSpanFlags(obj) & 256) == 0) {
                            }
                        }
                        return true;
                    }
                }
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(C1042130d7I.class);
                Intrinsics.checkNotNullParameter(c1055690dTA, "inputContext");
                this.LJ = c1055690dTA;
                this.LJFF = commentMentionEditText2;
                this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(177));
            }

            @Override // X.AbstractC1063810dgG
            public final TextExtraStruct LIZJ(CharacterStyle span, Editable spannedText) {
                C1055130dSG c1055130dSGYd;
                Intrinsics.checkNotNullParameter(span, "span");
                Intrinsics.checkNotNullParameter(spannedText, "spannedText");
                InterfaceC1049520dJD interfaceC1049520dJD = this.LJ.B;
                if (interfaceC1049520dJD != null && (c1055130dSGYd = interfaceC1049520dJD.yd()) != null) {
                    c1055130dSGYd.N++;
                }
                TextExtraStruct textExtraStruct = new TextExtraStruct();
                textExtraStruct.setStart(spannedText.getSpanStart(span));
                textExtraStruct.setEnd(spannedText.getSpanEnd(span));
                textExtraStruct.setType(18);
                textExtraStruct.setClickable(true);
                return textExtraStruct;
            }

            @Override // X.AbstractC1063810dgG
            public final void LIZLLL(SpannableStringBuilder spannableString, int i, int i2) {
                boolean z;
                int selectionStart;
                EditText editText;
                Intrinsics.checkNotNullParameter(spannableString, "spannableString");
                spannableString.replace(i, i2, (CharSequence) StringsKt__StringsJVMKt.replace$default(spannableString.subSequence(i, i2).toString(), "：", Constants.COLON_SEPARATOR, false, 4, (Object) null));
                Integer numValueOf = Integer.valueOf(CommentColorUtil.LIZ(UGFileUtilsKt.getContext(), R.color.__res_0x7f0601f2, this.LJ.g));
                if (((Number) TimeCommentExp.LIZ.getValue()).intValue() == 2) {
                    z = true;
                } else {
                    z = false;
                }
                spannableString.setSpan(new C1042130d7I(numValueOf, z), i, i2, 33);
                EditText editText2 = this.LJFF;
                if (editText2 != null) {
                    selectionStart = editText2.getSelectionStart();
                } else {
                    selectionStart = -1;
                }
                if (i + 1 <= selectionStart && selectionStart < i2 && (editText = this.LJFF) != null) {
                    editText.setSelection(i2);
                }
            }
        });
        LJJIJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void afterTextChanged(Editable editable) {
        InterfaceC1063930dgS interfaceC1063930dgS;
        Fragment fragment;
        CommentColorMode commentColorMode;
        MentionHintHelper mentionHintHelperVR0;
        C1063830dgI c1063830dgI;
        C1063830dgI c1063830dgI2 = this.p;
        int i = 0;
        if (c1063830dgI2 != null && c1063830dgI2.LIZIZ) {
            return;
        }
        if (TimeCommentExp.LIZ() && (c1063830dgI = this.p) != null && editable != null) {
            Iterator it = ((ArrayList) c1063830dgI.LJ).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((AbstractC1063810dgG) it.next()).LJ(editable)) {
                    CommentMentionEditText commentMentionEditText = c1063830dgI.LIZ;
                    if (commentMentionEditText == null || !commentMentionEditText.getHandlingMentionHint()) {
                        ((ArrayList) c1063830dgI.LIZJ).clear();
                        for (C781730Uem<?> c781730Uem : c1063830dgI.LIZLLL) {
                            Iterator it2 = ArrayIteratorKt.iterator(editable.getSpans(i, editable.length(), c781730Uem.LIZIZ));
                            while (it2.hasNext()) {
                                CharacterStyle characterStyle = (CharacterStyle) it2.next();
                                if (!(characterStyle instanceof MentionEditText.MentionSpan) || ((MentionEditText.MentionSpan) characterStyle).c == c781730Uem.LIZJ) {
                                    List<C1063860dgL> list = c1063830dgI.LIZJ;
                                    int i2 = c781730Uem.LIZ;
                                    int spanStart = editable.getSpanStart(characterStyle);
                                    int spanEnd = editable.getSpanEnd(characterStyle) - 1;
                                    Intrinsics.checkNotNull(characterStyle);
                                    ((ArrayList) list).add(new C1063860dgL(i2, spanStart, spanEnd, characterStyle));
                                    i = 0;
                                }
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(editable);
                        Iterator it3 = ((ArrayList) c1063830dgI.LJ).iterator();
                        while (it3.hasNext()) {
                            AbstractC1063810dgG abstractC1063810dgG = (AbstractC1063810dgG) it3.next();
                            if (abstractC1063810dgG.LJ(spannableStringBuilder)) {
                                abstractC1063810dgG.LJFF(spannableStringBuilder);
                                List<C1063860dgL> spanItems = c1063830dgI.LIZJ;
                                int i3 = abstractC1063810dgG.LIZ;
                                int length = editable.length();
                                Intrinsics.checkNotNullParameter(spanItems, "spanItems");
                                ArrayList arrayList = new ArrayList();
                                Iterator it4 = ((ArrayList) spanItems).iterator();
                                while (it4.hasNext()) {
                                    Object next = it4.next();
                                    if (((C1063860dgL) next).LIZ > i3) {
                                        arrayList.add(next);
                                    }
                                }
                                List<C1063860dgL> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS72S0000000_19(30));
                                ArrayList arrayList2 = new ArrayList();
                                int iMax = -1;
                                for (C1063860dgL c1063860dgL : listSortedWith) {
                                    int i4 = c1063860dgL.LIZIZ;
                                    int i5 = iMax + 1;
                                    if (i4 > i5) {
                                        arrayList2.add(new C1063950dgU(i5, i4 - 1));
                                    }
                                    iMax = Math.max(iMax, c1063860dgL.LIZJ);
                                }
                                int i6 = length - 1;
                                if (iMax < i6) {
                                    arrayList2.add(new C1063950dgU(iMax + 1, i6));
                                }
                                Iterator it5 = arrayList2.iterator();
                                while (it5.hasNext()) {
                                    C1063950dgU c1063950dgU = (C1063950dgU) it5.next();
                                    for (MatchResult matchResult : abstractC1063810dgG.LIZIZ(editable.subSequence(c1063950dgU.LIZ, c1063950dgU.LIZIZ + 1))) {
                                        if (abstractC1063810dgG.LIZ(matchResult.getValue())) {
                                            int first = c1063950dgU.LIZ + matchResult.getRange().getFirst();
                                            int last = c1063950dgU.LIZ + matchResult.getRange().getLast();
                                            List<C1063860dgL> list2 = c1063830dgI.LIZJ;
                                            ArrayList arrayList3 = new ArrayList();
                                            Iterator it6 = ((ArrayList) list2).iterator();
                                            while (it6.hasNext()) {
                                                Object next2 = it6.next();
                                                if (((C1063860dgL) next2).LIZ < abstractC1063810dgG.LIZ) {
                                                    arrayList3.add(next2);
                                                }
                                            }
                                            Iterator it7 = arrayList3.iterator();
                                            while (it7.hasNext()) {
                                                C1063860dgL c1063860dgL2 = (C1063860dgL) it7.next();
                                                if (c1063860dgL2.LIZJ >= first && c1063860dgL2.LIZIZ <= last) {
                                                    editable.removeSpan(c1063860dgL2.LIZLLL);
                                                }
                                            }
                                            if (first < last && last < editable.length() && first >= 0) {
                                                abstractC1063810dgG.LIZLLL(spannableStringBuilder, first, last + 1);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        c1063830dgI.LIZIZ = true;
                        editable.replace(0, editable.length(), spannableStringBuilder);
                        c1063830dgI.LIZIZ = false;
                    }
                }
            }
        }
        Editable text = null;
        try {
            InterfaceC1058400dXX interfaceC1058400dXXLJJIIJ = LJJIIJ();
            if (interfaceC1058400dXXLJJIIJ == null || (mentionHintHelperVR0 = interfaceC1058400dXXLJJIIJ.VR0()) == null || !mentionHintHelperVR0.LJI()) {
                CommentMentionEditText commentMentionEditText2 = this.f2883m;
                if (this.e.f) {
                    commentColorMode = CommentColorMode.MODE_DARK;
                } else {
                    commentColorMode = CommentColorMode.MODE_LIGHT;
                }
                C846490X2m.LIZIZ(commentMentionEditText2, commentColorMode, null);
            }
        } catch (ArrayStoreException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.re.inp5.edi.abs45", "aftecha1", "java/lang/ArrayStoreException", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        } catch (IndexOutOfBoundsException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com4.ke.re.inp5.edi.abs45", "aftecha1", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e2);
        }
        if (!CommentComponentCommunicateNewSettings.LIZ()) {
            if (this.o == null) {
                C1063960dgV c1063960dgV = InterfaceC1063930dgS.l0;
                C1055690dTA c1055690dTA = this.e;
                c1063960dgV.getClass();
                if (c1055690dTA != null && (fragment = c1055690dTA.e) != null) {
                    Intrinsics.checkNotNull(fragment);
                    interfaceC1063930dgS = (InterfaceC1063930dgS) C1056400dUJ.LIZ(InterfaceC1063930dgS.class, fragment);
                } else {
                    interfaceC1063930dgS = null;
                }
                this.o = interfaceC1063930dgS;
            }
            InterfaceC1063930dgS interfaceC1063930dgS2 = this.o;
            if (interfaceC1063930dgS2 != null) {
                interfaceC1063930dgS2.GF0(false);
            }
        } else {
            InterfaceC1063930dgS interfaceC1063930dgS3 = (InterfaceC1063930dgS) this.a.al1(InterfaceC1063930dgS.class);
            if (interfaceC1063930dgS3 != null) {
                interfaceC1063930dgS3.GF0(false);
            }
        }
        InterfaceC1058400dXX interfaceC1058400dXXLJJIIJ2 = LJJIIJ();
        if (interfaceC1058400dXXLJJIIJ2 != null) {
            interfaceC1058400dXXLJJIIJ2.kD();
        }
        InputContent inputContentLJI = this.e.LJI();
        if (inputContentLJI != null) {
            CommentMentionEditText commentMentionEditText3 = this.f2883m;
            if (commentMentionEditText3 != null) {
                text = commentMentionEditText3.getText();
            }
            inputContentLJI.setText(text);
        }
        C1055690dTA c1055690dTA2 = this.e;
        InterfaceC1049520dJD interfaceC1049520dJD = c1055690dTA2.B;
        if (interfaceC1049520dJD != null) {
            interfaceC1049520dJD.Kd(c1055690dTA2.LJI());
        }
        C1036380cy1 c1036380cy1 = InterfaceC1036390cy2.k0;
        C1055690dTA c1055690dTA3 = this.e;
        c1036380cy1.getClass();
        InterfaceC1036390cy2 interfaceC1036390cy2LIZ = C1036380cy1.LIZ(c1055690dTA3);
        if (interfaceC1036390cy2LIZ != null) {
            interfaceC1036390cy2LIZ.Ru0(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1063780dgD(C1055690dTA inputContext, BaseInputBarEditViewModel viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Fragment fragment = inputContext.e;
        if (fragment != null) {
            StateViewModel.jl1(InterfaceC1058480dXf.class, this, fragment);
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        v6(new C2309508uY(i, i2, i3, charSequence));
    }
}
