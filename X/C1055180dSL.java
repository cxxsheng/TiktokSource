package X;

import android.text.Editable;
import androidx.collection.RenamedLruCache;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.experiment.CommentHistoryCountSetting;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.settings.CommentInputCacheOptSettings;
import com.ss.android.ugc.aweme.comment.settings.CommentInputHistoryFixSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dSL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055180dSL extends ViewModel implements InterfaceC1054410dR6 {
    public static final /* synthetic */ int f = 0;
    public final RenamedLruCache<String, InputContent> a;
    public final C1054330dQy b;
    public Comment c;
    public final List<InterfaceC1055780dTJ> d;
    public String e;

    @Override // X.InterfaceC1054410dR6
    public final void K60() {
        this.c = null;
    }

    @Override // X.InterfaceC1054410dR6
    public final Comment zF0() {
        return this.c;
    }

    public C1055180dSL() {
        Lazy lazy = CommentHistoryCountSetting.LIZ;
        this.a = new RenamedLruCache<>(((Number) CommentHistoryCountSetting.LIZ.getValue()).intValue());
        this.b = new C1054330dQy();
        this.d = new ArrayList();
    }

    @Override // X.InterfaceC1055610dT2
    public final void Jl(InterfaceC1055780dTJ onContentChangeListener) {
        Intrinsics.checkNotNullParameter(onContentChangeListener, "onContentChangeListener");
        if (((ArrayList) this.d).contains(onContentChangeListener)) {
            ((ArrayList) this.d).remove(onContentChangeListener);
        }
    }

    @Override // X.InterfaceC1055610dT2
    public final void Q41(InterfaceC1055780dTJ onContentChangeListener) {
        Intrinsics.checkNotNullParameter(onContentChangeListener, "onContentChangeListener");
        if (!((ArrayList) this.d).contains(onContentChangeListener)) {
            ((ArrayList) this.d).add(onContentChangeListener);
        }
    }

    public static String Yk1(String str, String str2) {
        boolean z = false;
        if (str2 != null && str2.length() > 0) {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            if (str == null) {
                str = "";
            }
            sb.append(str);
            sb.append(':');
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Zk1(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            if (r4 != 0) goto L3
            return
        L3:
            androidx.collection.RenamedLruCache<java.lang.String, com.ss.android.ugc.aweme.comment.input.InputContent> r2 = r3.a
            if (r5 == 0) goto L21
            java.lang.String r0 = "0"
            boolean r1 = r5.equals(r0)
            r0 = 1
            if (r1 != r0) goto L21
        L10:
            r1 = 0
            if (r0 == 0) goto L1f
            r0 = r1
        L14:
            java.lang.String r0 = Yk1(r4, r0)
            r2.remove(r0)
            r3.jG(r1, r4, r5)
            return
        L1f:
            r0 = r5
            goto L14
        L21:
            r0 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1055180dSL.Zk1(java.lang.String, java.lang.String):void");
    }

    @Override // X.InterfaceC1055610dT2
    public final void jG(InputContent inputContent, String str, String str2) {
        Iterator<InterfaceC1055780dTJ> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LIZ(inputContent, str, str2);
        }
    }

    @Override // X.InterfaceC1055610dT2
    public final void DR0(InputContent inputContent, String str, String str2) {
        Intrinsics.checkNotNullParameter(inputContent, "inputContent");
        if (str != null && str.length() != 0) {
            this.e = str;
            String strYk1 = Yk1(str, str2);
            jG(inputContent, str, str2);
            Editable editable = inputContent.LIZ;
            if ((editable != null && editable.length() > 0) || inputContent.LIZIZ()) {
                this.a.put(strYk1, inputContent);
            }
        }
    }

    @Override // X.InterfaceC1055610dT2
    public final InputContent ZN(String str, String str2, boolean z) {
        String str3;
        if (z && (str3 = this.e) != null && !str3.equals(str)) {
            if (str == null && ((Boolean) CommentInputHistoryFixSettings.LIZ.getValue()).booleanValue()) {
                this.c = null;
            } else {
                this.c = null;
                if (((Boolean) CommentInputCacheOptSettings.LIZ.getValue()).booleanValue()) {
                    this.a.evictAll();
                }
            }
            this.e = str;
        }
        return this.a.get(Yk1(str, str2));
    }
}
