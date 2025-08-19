package X;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.widget.EditText;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource;
import com.bytedance.android.livesdk.interactivity.api.expression.MentionSpan;
import com.bytedance.android.livesdk.interactivity.comment.mention.MentionSectionController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.Observer;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0rBq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583110rBq extends Observable<CharSequence> implements TextWatcher {
    public Observer<? super CharSequence> a;
    public final OpenInputSource b;
    public final boolean c;
    public boolean d;
    public final /* synthetic */ MentionSectionController e;

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    public final void LIZJ() {
        this.e.j = CollectionsKt__CollectionsKt.emptyList();
        this.e.l.LIZ(false);
        this.e.b.LJJIJIIJI(false);
        Observer<? super CharSequence> observer = this.a;
        if (observer != null) {
            observer.onNext("");
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super CharSequence> observer) {
        this.a = observer;
    }

    public C1583110rBq(MentionSectionController mentionSectionController) {
        OpenInputSource openInputSource;
        C1575360qzL c1575360qzL;
        C1575360qzL c1575360qzL2;
        this.e = mentionSectionController;
        C1575450qzU c1575450qzULJJJI = mentionSectionController.b.LJJJI();
        if (c1575450qzULJJJI != null && (c1575360qzL2 = c1575450qzULJJJI.LJI) != null) {
            openInputSource = c1575360qzL2.LJIJ;
        } else {
            openInputSource = null;
        }
        this.b = openInputSource;
        C1575450qzU c1575450qzULJJJI2 = mentionSectionController.b.LJJJI();
        boolean z = false;
        if (c1575450qzULJJJI2 != null && (c1575360qzL = c1575450qzULJJJI2.LJI) != null && c1575360qzL.LJIJJ) {
            z = true;
        }
        this.c = z;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (charSequence == null || i2 == 0) {
            return;
        }
        try {
            MentionSpan[] mentionSpanArr = (MentionSpan[]) new SpannableStringBuilder(charSequence).getSpans(i + 1, (i + i2) - 1, MentionSpan.class);
            if (mentionSpanArr != null) {
                final MentionSectionController mentionSectionController = this.e;
                for (MentionSpan mentionSpan : mentionSpanArr) {
                    Iterator<C1583150rBu> it = mentionSectionController.j.iterator();
                    int i4 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            C1583150rBu next = it.next();
                            if (next.LIZ.getUserId() != null && Intrinsics.areEqual(next.LIZ.getUserId(), mentionSpan.b)) {
                                break;
                            } else {
                                i4++;
                            }
                        } else {
                            i4 = -1;
                            break;
                        }
                    }
                    Integer numValueOf = Integer.valueOf(i4);
                    int iIntValue = numValueOf.intValue();
                    if (iIntValue >= 0 && iIntValue < mentionSectionController.j.size()) {
                        final int iIntValue2 = numValueOf.intValue();
                        mentionSectionController.j.get(iIntValue2).LIZIZ = false;
                        MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0rBr
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                mentionSectionController.r.notifyItemChanged(iIntValue2);
                            }
                        });
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.int.com4.men2.men9", "betecha1", "java/lang/Throwable", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(th, "Input mention beforeTextChanged error");
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (charSequence == null) {
            return;
        }
        try {
            if (this.c && !this.d && CollectionsKt___CollectionsKt.contains(SetsKt__SetsKt.setOf((Object[]) new OpenInputSource[]{OpenInputSource.ProfileAt, OpenInputSource.AtUserEvent, OpenInputSource.LongPressMessage}), this.b)) {
                this.d = true;
                return;
            }
            this.d = true;
            int i4 = i + i3;
            int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default(charSequence, '@', i4 - 1, false, 4, (Object) null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            Object[] spans = spannableStringBuilder.getSpans(0, i4, MentionSpan.class);
            Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
            int iCoerceAtLeast = -2;
            for (Object obj : spans) {
                iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast, spannableStringBuilder.getSpanEnd((MentionSpan) obj));
            }
            EditText editText = this.e.b.LJIIIZ;
            if (editText != null && editText.getSelectionStart() == iCoerceAtLeast + 1 && Intrinsics.areEqual(charSequence.subSequence(iCoerceAtLeast, iCoerceAtLeast + 1).toString(), " ")) {
                return;
            }
            if (iLastIndexOf$default < 0) {
                LIZJ();
                return;
            }
            if (iCoerceAtLeast <= iLastIndexOf$default) {
                this.e.l.LIZ(true);
                Observer<? super CharSequence> observer = this.a;
                if (observer != null) {
                    observer.onNext(charSequence.subSequence(iLastIndexOf$default, i4));
                    return;
                }
                return;
            }
            if (i3 > 0) {
                LIZJ();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.int.com4.men2.men9", "otecha1", "java/lang/Throwable", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(th, "Input mention onTextChanged error");
        }
    }
}
