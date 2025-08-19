package X;

import android.text.SpannableStringBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.lang.reflect.Array;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.1ESi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2285811ESi extends SpannableStringBuilder {
    public final Class<?> a;
    public final ArrayList<C2285821ESj> b;

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final /* bridge */ int length() {
        return super.length();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final void clearSpans() {
        super.clearSpans();
        this.b.clear();
    }

    public final void LIZ() {
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            this.b.get(i).b.decrementAndGet();
        }
        int size2 = this.b.size();
        for (int i2 = 0; i2 < size2; i2++) {
            this.b.get(i2).onTextChanged(this, 0, super.length(), super.length());
        }
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final /* bridge */ char charAt(int i) {
        return super.charAt(i);
    }

    public final C2285821ESj LIZIZ(Object obj) {
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            C2285821ESj c2285821ESj = this.b.get(i);
            Intrinsics.checkNotNullExpressionValue(c2285821ESj, "get(...)");
            C2285821ESj c2285821ESj2 = c2285821ESj;
            if (c2285821ESj2.a == obj) {
                return c2285821ESj2;
            }
        }
        return null;
    }

    public final boolean LIZJ(Object obj) {
        Class<?> cls;
        if (obj != null && (cls = obj.getClass()) != null && Intrinsics.areEqual(this.a, cls)) {
            return true;
        }
        return false;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanEnd(Object obj) {
        C2285821ESj c2285821ESjLIZIZ;
        if (LIZJ(obj) && (c2285821ESjLIZIZ = LIZIZ(obj)) != null) {
            obj = c2285821ESjLIZIZ;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanFlags(Object obj) {
        C2285821ESj c2285821ESjLIZIZ;
        if (obj == null) {
            return super.getSpanFlags(obj);
        }
        if (LIZJ(obj) && (c2285821ESjLIZIZ = LIZIZ(obj)) != null) {
            obj = c2285821ESjLIZIZ;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanStart(Object obj) {
        C2285821ESj c2285821ESjLIZIZ;
        if (LIZJ(obj) && (c2285821ESjLIZIZ = LIZIZ(obj)) != null) {
            obj = c2285821ESjLIZIZ;
        }
        return super.getSpanStart(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void removeSpan(Object obj) {
        Object objLIZIZ;
        if (obj != null && LIZJ(obj)) {
            objLIZIZ = LIZIZ(obj);
        } else {
            objLIZIZ = obj;
        }
        super.removeSpan(objLIZIZ);
        if (LIZJ(obj)) {
            TypeIntrinsics.asMutableCollection(this.b).remove(objLIZIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2285811ESi(Class<?> watcherClass, CharSequence charSequence) {
        super(charSequence);
        Intrinsics.checkNotNullParameter(watcherClass, "watcherClass");
        this.a = watcherClass;
        this.b = new ArrayList<>();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class<?> cls) {
        if (cls == null) {
            return super.nextSpanTransition(i, i2, cls);
        }
        if (Intrinsics.areEqual(this.a, cls)) {
            cls = C2285821ESj.class;
        }
        return super.nextSpanTransition(i, i2, cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final <T> T[] getSpans(int i, int i2, Class<T> cls) throws NegativeArraySizeException {
        if (cls != null) {
            try {
                if (Intrinsics.areEqual(this.a, cls)) {
                    C2285821ESj[] c2285821ESjArr = (C2285821ESj[]) super.getSpans(i, i2, C2285821ESj.class);
                    Object objNewInstance = Array.newInstance((Class<?>) cls, c2285821ESjArr.length);
                    Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of com.ss.android.ugc.aweme.emoji.utils.EmojiSpannableStringBuilder.getSpans>");
                    T[] tArr = (T[]) ((Object[]) objNewInstance);
                    int length = c2285821ESjArr.length;
                    for (int i3 = 0; i3 < length; i3++) {
                        tArr[i3] = c2285821ESjArr[i3].a;
                    }
                    return tArr;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.ut.emo24", "gspa8", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.LIZJ("emoji span获取错误！请联系@wangyuhan.1103");
            }
        }
        T[] tArr2 = (T[]) super.getSpans(i, i2, cls);
        Intrinsics.checkNotNullExpressionValue(tArr2, "getSpans(...)");
        return tArr2;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        if (obj != null && LIZJ(obj)) {
            C2285821ESj c2285821ESj = new C2285821ESj(obj);
            this.b.add(c2285821ESj);
            obj = c2285821ESj;
        }
        super.setSpan(obj, i, i2, i3);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i, int i2, CharSequence charSequence, int i3, int i4) {
        int size = this.b.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.b.get(i5).b.incrementAndGet();
        }
        SpannableStringBuilder spannableStringBuilderReplace = super.replace(i, i2, charSequence, i3, i4);
        int size2 = this.b.size();
        for (int i6 = 0; i6 < size2; i6++) {
            this.b.get(i6).b.decrementAndGet();
        }
        Intrinsics.checkNotNull(spannableStringBuilderReplace);
        return spannableStringBuilderReplace;
    }
}
