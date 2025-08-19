package X;

import android.text.Layout;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Ves, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807270Ves implements InterfaceC1230490i16 {
    public final View LIZ;
    public final TextView LIZIZ;

    @Override // X.InterfaceC1230490i16
    public final void unBind() {
    }

    public final int LIZIZ() {
        int lineCount;
        Layout layout = this.LIZIZ.getLayout();
        if (layout != null && (lineCount = layout.getLineCount()) > 0) {
            int i = lineCount - 1;
            if (layout.getEllipsisCount(i) > 0) {
                return layout.getEllipsisCount(i);
            }
            return 0;
        }
        return 0;
    }

    public final String LIZJ() {
        String string = this.LIZIZ.getText().toString();
        int iLIZIZ = LIZIZ();
        if (iLIZIZ > 0) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = string.substring(0, string.length() - iLIZIZ);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append((char) 8230);
            return StringBuilderCache.release(sb);
        }
        return string;
    }

    public C807270Ves(Fragment fragment, View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = itemView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1i0_res_0x7f0ab328);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZIZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    public static String LIZLLL(String str, List list) {
        T t2;
        T next;
        boolean z;
        int i;
        int i2;
        boolean z2;
        int i3;
        int i4;
        try {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (true ^ ((C785860UlR) obj).LIZLLL) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C785860UlR c785860UlR = (C785860UlR) it.next();
                int i5 = c785860UlR.LIZ + c785860UlR.LIZIZ;
                if (i5 >= str.length() || i5 == str.length() - 1) {
                    int length = str.length();
                    int i6 = c785860UlR.LIZJ;
                    if (i6 == 0 || i6 == 1) {
                        str = StringsKt__StringsKt.removeRange((CharSequence) str, c785860UlR.LIZ, length).toString();
                        c785860UlR.LIZLLL = true;
                    }
                }
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Iterator it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    Object next2 = it2.next();
                    C785860UlR c785860UlR2 = (C785860UlR) next2;
                    if (!c785860UlR2.LIZLLL && (((i3 = c785860UlR2.LIZ) == 0 || (i3 == 1 && str.charAt(0) == ' ')) && ((i4 = c785860UlR2.LIZJ) == 0 || i4 == 1))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        t2 = next2;
                        break;
                    }
                } else {
                    t2 = 0;
                    break;
                }
            }
            objectRef.element = t2;
            while (true) {
                T t3 = objectRef.element;
                if (t3 == 0) {
                    break;
                }
                str = StringsKt__StringsKt.removeRange((CharSequence) str, ((C785860UlR) t3).LIZ, ((C785860UlR) t3).LIZIZ).toString();
                ((C785860UlR) objectRef.element).LIZLLL = true;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    if (!((C785860UlR) obj2).LIZLLL) {
                        arrayList2.add(obj2);
                    }
                }
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    C785860UlR c785860UlR3 = (C785860UlR) it3.next();
                    int i7 = c785860UlR3.LIZ;
                    T t4 = objectRef.element;
                    Intrinsics.checkNotNull(t4);
                    c785860UlR3.LIZ = i7 - ((C785860UlR) t4).LIZIZ;
                }
                Iterator it4 = list.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next = it4.next();
                        C785860UlR c785860UlR4 = (C785860UlR) next;
                        if (!c785860UlR4.LIZLLL && (((i = c785860UlR4.LIZ) == 0 || (i == 1 && str.charAt(0) == ' ')) && ((i2 = c785860UlR4.LIZJ) == 0 || i2 == 1))) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            break;
                        }
                    } else {
                        next = 0;
                        break;
                    }
                }
                objectRef.element = next;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list) {
                if (!((C785860UlR) obj3).LIZLLL) {
                    arrayList3.add(obj3);
                }
            }
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                C785860UlR c785860UlR5 = (C785860UlR) it5.next();
                int i8 = c785860UlR5.LIZJ;
                if (i8 != 0) {
                    if (i8 != 1) {
                        int i9 = c785860UlR5.LIZ;
                        str = StringsKt__StringsKt.removeRange((CharSequence) str, i9, i9 + 1).toString();
                    } else {
                        int i10 = c785860UlR5.LIZ;
                        str = StringsKt__StringsKt.removeRange((CharSequence) str, i10, i10 + 1).toString();
                    }
                } else {
                    int i11 = c785860UlR5.LIZ;
                    str = StringsKt__StringsKt.removeRange((CharSequence) str, i11, c785860UlR5.LIZIZ + i11).toString();
                }
                c785860UlR5.LIZLLL = true;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return str;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.con6.des6.rel6.hol.rel21", "remspe9te", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010d  */
    @Override // X.InterfaceC1230490i16
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r11, java.lang.Integer r12) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C807270Ves.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Integer):void");
    }
}
