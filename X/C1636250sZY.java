package X;

import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.StyleSpan;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.MentionEditText;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0sZY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1636250sZY {
    public final HashTagMentionEditText LIZ;
    public final InterfaceC1636270sZa LIZIZ;
    public C0T21 LIZJ;
    public int LIZLLL;
    public int LJ;
    public boolean LJFF;
    public String LJI;
    public boolean LJII;

    public final boolean LIZ(boolean z) {
        int i;
        if (!this.LJII || C2268221DjV.LIZ().getAccountService().isChildrenMode()) {
            return false;
        }
        List<TextExtraStruct> textExtraStructListWithHashTag = this.LIZ.getTextExtraStructListWithHashTag();
        if (textExtraStructListWithHashTag == null || ((textExtraStructListWithHashTag instanceof Collection) && textExtraStructListWithHashTag.isEmpty())) {
            i = 0;
        } else {
            Iterator<T> it = textExtraStructListWithHashTag.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((TextExtraStruct) it.next()).getType() == 0 && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
            if (i >= 10) {
                return false;
            }
        }
        if (this.LIZIZ.LJIILJJIL() + i >= 30) {
            if (z) {
                CreativeStyleToastFactory.LIZJ(C765500Tth.LIZIZ(), this.LIZ.getContext().getResources().getString(R.string.__res_0x7f112a52, 30));
            }
            return false;
        }
        if (!this.LIZIZ.LJIIL()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final void LIZIZ(User user) {
        if (user != null) {
            Editable text = this.LIZ.getText();
            int selectionStart = this.LIZ.getSelectionStart();
            boolean z = 0;
            z = 0;
            boolean z2 = false;
            if (text != null) {
                try {
                    if (this.LIZLLL < 0 || this.LJ < 0) {
                        z2 = false;
                        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) text.toString(), "@", 0, false, 6, (Object) null) + 1;
                        z = z2;
                        z = z2;
                        if (iLastIndexOf$default >= 0 && iLastIndexOf$default < selectionStart) {
                            text.delete(iLastIndexOf$default, selectionStart);
                            z = z2;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.int3.ani.men2.men16", "rec1sum1fri1res", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Delete Failed: ");
                    sb.append(this.LIZLLL);
                    sb.append(" - ");
                    sb.append(this.LJ);
                    C737430SpW.LIZIZ(StringBuilderCache.release(sb));
                    z = z2;
                }
            }
            String nickname = user.getNickname();
            String uid = user.getUid();
            String secUid = user.getSecUid();
            int followStatus = user.getFollowStatus();
            new C763470TqQ(z, nickname, uid, followStatus, z, secUid, "");
            HashTagMentionEditText hashTagMentionEditText = this.LIZ;
            Intrinsics.checkNotNullParameter(hashTagMentionEditText, "<this>");
            int selectionStart2 = hashTagMentionEditText.getSelectionStart();
            Editable text2 = hashTagMentionEditText.getText();
            if (text2 != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("@");
                sb2.append(nickname);
                SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb2));
                MentionEditText.MentionSpan mentionSpan = new MentionEditText.MentionSpan(new C1611820rw9(hashTagMentionEditText.B, z, followStatus, spannableString.toString(), uid, "", secUid));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, mentionSpan, z, spannableString.length(), 33);
                if (hashTagMentionEditText.getMentionTextTypeface() != 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(hashTagMentionEditText.getMentionTextTypeface()), z, spannableString.length(), 33);
                }
                mentionSpan.d.setStarAtlasTag(z);
                if (TextUtils.isEmpty(text2)) {
                    text2.insert(z, spannableString);
                    text2.append((CharSequence) " ");
                    return;
                }
                int length = text2.length();
                if (selectionStart2 < 0 || selectionStart2 > length) {
                    return;
                }
                if (selectionStart2 > 0) {
                    int i = selectionStart2 - 1;
                    if (TextUtils.equals(text2.subSequence(i, selectionStart2), "@")) {
                        text2.delete(i, selectionStart2);
                        length--;
                        selectionStart2 = i;
                    }
                }
                int iMin = Math.min(length, Math.max((int) z, selectionStart2));
                text2.insert(iMin, spannableString);
                text2.insert(Math.min(iMin + spannableString.length(), text2.length()), " ");
            }
        }
    }

    public C1636250sZY(HashTagMentionEditText widget, InterfaceC1636270sZa mentionListener) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(mentionListener, "mentionListener");
        this.LIZ = widget;
        this.LIZIZ = mentionListener;
        widget.setOnMentionInputListener(new InterfaceC1611780rw5() { // from class: X.0sZb
            @Override // X.InterfaceC1611780rw5
            public final void LIZ() {
                if (!this.LIZ.LIZ(true)) {
                    return;
                }
                this.LIZ.LIZIZ.LJIIJJI(true);
            }
        });
        widget.addTextChangedListener(new TextWatcher() { // from class: X.0sZZ
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable s) {
                int i;
                Intrinsics.checkNotNullParameter(s, "s");
                C1636250sZY c1636250sZY = this.a;
                if (c1636250sZY.LJFF) {
                    if (!c1636250sZY.LIZ(true)) {
                        C1636250sZY c1636250sZY2 = this.a;
                        c1636250sZY2.LIZLLL = -1;
                        c1636250sZY2.LJ = -1;
                        return;
                    }
                    if (StringsKt__StringsJVMKt.endsWith$default(this.a.LJI, "@", false, 2, null)) {
                        this.a.LIZIZ.LJIIJJI(true);
                        this.a.LIZIZ.LIZIZ();
                        if (this.a.LIZIZ.LJIILIIL()) {
                            this.a.LIZIZ.LJJIIZ();
                            C0T21 c0t21 = this.a.LIZJ;
                            if (c0t21 != null) {
                                c0t21.LJIILJJIL("button");
                                return;
                            }
                            return;
                        }
                        C0T21 c0t212 = this.a.LIZJ;
                        if (c0t212 == null) {
                            return;
                        }
                        c0t212.LJIILJJIL("input");
                        return;
                    }
                    int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) this.a.LJI, '@', 0, false, 6, (Object) null);
                    C1636250sZY c1636250sZY3 = this.a;
                    if (c1636250sZY3.LIZLLL >= 0 && (i = c1636250sZY3.LJ) >= 0 && i + 1 < c1636250sZY3.LJI.length()) {
                        C1636250sZY c1636250sZY4 = this.a;
                        InterfaceC1636270sZa interfaceC1636270sZa = c1636250sZY4.LIZIZ;
                        String strSubstring = c1636250sZY4.LJI.substring(c1636250sZY4.LIZLLL + 1, c1636250sZY4.LJ + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        interfaceC1636270sZa.LIZ(strSubstring);
                    } else {
                        C1636250sZY c1636250sZY5 = this.a;
                        InterfaceC1636270sZa interfaceC1636270sZa2 = c1636250sZY5.LIZIZ;
                        String str = c1636250sZY5.LJI;
                        String strSubstring2 = str.substring(iLastIndexOf$default + 1, str.length());
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        interfaceC1636270sZa2.LIZ(strSubstring2);
                    }
                    this.a.LIZIZ.LJIIJJI(true);
                    return;
                }
                c1636250sZY.LIZIZ.LJIIJJI(false);
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                C1636250sZY c1636250sZY = this.a;
                c1636250sZY.LIZLLL = -1;
                c1636250sZY.LJ = -1;
            }

            /* JADX WARN: Code restructure failed: missing block: B:73:0x0169, code lost:
            
                if (r2 == null) goto L74;
             */
            /* JADX WARN: Removed duplicated region for block: B:42:0x00d9  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x0109 A[LOOP:2: B:51:0x0109->B:56:0x0120, LOOP_START, PHI: r3
              0x0109: PHI (r3v6 int) = (r3v3 int), (r3v7 int) binds: [B:50:0x0107, B:56:0x0120] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:57:0x0122 A[EDGE_INSN: B:90:0x0122->B:57:0x0122 BREAK  A[LOOP:2: B:51:0x0109->B:56:0x0120]] */
            /* JADX WARN: Removed duplicated region for block: B:58:0x0124  */
            @Override // android.text.TextWatcher
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onTextChanged(java.lang.CharSequence r14, int r15, int r16, int r17) {
                /*
                    Method dump skipped, instructions count: 370
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1636260sZZ.onTextChanged(java.lang.CharSequence, int, int, int):void");
            }
        });
        this.LIZLLL = -1;
        this.LJ = -1;
        this.LJI = "";
        this.LJII = true;
    }
}
