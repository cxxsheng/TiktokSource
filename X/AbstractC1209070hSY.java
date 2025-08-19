package X;

import android.app.Application;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.module.copilot.AiCopilotState;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hSY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1209070hSY implements InterfaceC1209200hSl {
    public final Function2<C1209030hSU, C1208440hRX, Unit> LIZ;
    public String LIZIZ;
    public C1208440hRX LIZJ;
    public C1209030hSU LIZLLL;

    @Override // X.InterfaceC1209200hSl
    public final C1209030hSU LIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1209200hSl
    public final C1208440hRX LIZJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        String strLIZIZ;
        String str;
        C1209030hSU c1209030hSU = this.LIZLLL;
        if (c1209030hSU != null && (str = c1209030hSU.LIZJ) != null && str.length() != 0) {
            return str;
        }
        C1209140hSf c1209140hSfLJ = LJ();
        if (c1209140hSfLJ == null || (strLIZIZ = c1209140hSfLJ.LIZIZ()) == null) {
            return "";
        }
        return strLIZIZ;
    }

    public final C1209140hSf LJ() {
        List<C1205890hNQ> listLIZIZ;
        Object next;
        C1209150hSg c1209150hSgLIZ;
        C1208440hRX c1208440hRX = this.LIZJ;
        if (c1208440hRX == null || (listLIZIZ = c1208440hRX.LIZIZ()) == null) {
            return null;
        }
        Iterator<T> it = listLIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C1209150hSg c1209150hSgLIZ2 = ((C1205890hNQ) next).LIZ();
                if (c1209150hSgLIZ2 != null && c1209150hSgLIZ2.LIZ() != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1205890hNQ c1205890hNQ = (C1205890hNQ) next;
        if (c1205890hNQ == null || (c1209150hSgLIZ = c1205890hNQ.LIZ()) == null) {
            return null;
        }
        return c1209150hSgLIZ.LIZ();
    }

    public final boolean LJII() {
        List<C1205890hNQ> listLIZIZ;
        C1208440hRX c1208440hRX = this.LIZJ;
        if (c1208440hRX == null || (listLIZIZ = c1208440hRX.LIZIZ()) == null) {
            return false;
        }
        for (Object obj : listLIZIZ) {
            C1209150hSg c1209150hSgLIZ = ((C1205890hNQ) obj).LIZ();
            if (c1209150hSgLIZ != null && Intrinsics.areEqual(c1209150hSgLIZ.LJI(), Boolean.TRUE)) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0010, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI() {
        /*
            r9 = this;
            X.0hRX r0 = r9.LIZJ
            r8 = 1
            r7 = 0
            if (r0 == 0) goto L60
            java.util.List r0 = r0.LIZIZ()
            if (r0 == 0) goto L60
            java.util.Iterator r6 = r0.iterator()
        L10:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L60
            java.lang.Object r5 = r6.next()
            r0 = r5
            X.0hNQ r0 = (X.C1205890hNQ) r0
            X.0hSg r0 = r0.LIZ()
            if (r0 == 0) goto L10
            java.util.List r0 = r0.LIZIZ()
            if (r0 == 0) goto L10
            java.util.Iterator r4 = r0.iterator()
        L2d:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L10
            java.lang.Object r3 = r4.next()
            r2 = r3
            X.0hT2 r2 = (X.C1209370hT2) r2
            if (r2 == 0) goto L2d
            java.lang.Integer r0 = r2.LJ()
            if (r0 == 0) goto L2d
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto L2d
            X.0G0g r0 = r2.LIZLLL()
            if (r0 == 0) goto L5e
            java.lang.String r0 = r0.LIZ()
        L53:
            boolean r0 = com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L2d
            if (r3 == 0) goto L10
            if (r5 == 0) goto L60
            return r8
        L5e:
            r0 = r7
            goto L53
        L60:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1209070hSY.LJI():boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1209070hSY(Function2<? super C1209030hSU, ? super C1208440hRX, Unit> copilotListener) {
        Intrinsics.checkNotNullParameter(copilotListener, "copilotListener");
        this.LIZ = copilotListener;
    }

    public final CharSequence LIZLLL(CharSequence content) {
        boolean z;
        Drawable drawable;
        Resources resources;
        Intrinsics.checkNotNullParameter(content, "content");
        C1208440hRX c1208440hRX = this.LIZJ;
        boolean z2 = true;
        if (c1208440hRX != null && c1208440hRX.LJ) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return content;
        }
        Application context = SearchTool.LJ();
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            resources = context.getResources();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ut.sea36", "gdra1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (resources != null) {
            drawable = resources.getDrawable(R.drawable.__res_0x7f0825e8);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            drawable.setBounds(0, 0, (int) C850710XIs.LIZIZ(14), (int) C850710XIs.LIZIZ(14));
            C1208440hRX c1208440hRX2 = this.LIZJ;
            if (c1208440hRX2 != null) {
                z2 = c1208440hRX2.LJFF;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
            if (z2) {
                spannableStringBuilder.append((CharSequence) " ");
            }
            spannableStringBuilder.append(" ", new C2190508bM(drawable, 2), 33);
            return spannableStringBuilder;
        }
        return content;
    }

    public final void LJIIIIZZ(C1209030hSU c1209030hSU) {
        AiCopilotState aiCopilotState;
        C1209030hSU c1209030hSU2 = this.LIZLLL;
        CharSequence charSequence = null;
        if (c1209030hSU2 != null) {
            aiCopilotState = c1209030hSU2.LIZIZ;
        } else {
            aiCopilotState = null;
        }
        if (aiCopilotState == c1209030hSU.LIZIZ) {
            if (c1209030hSU2 != null) {
                charSequence = c1209030hSU2.LIZ;
            }
            if (Intrinsics.areEqual(charSequence, c1209030hSU.LIZ)) {
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StateHolder: setCopilotContent ");
        sb.append(this.LIZIZ);
        sb.append(" old=");
        sb.append(this.LIZLLL);
        C1200500hEj.LJII("AiCopilotState", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("StateHolder: setCopilotContent ");
        sb2.append(this.LIZIZ);
        sb2.append(" new=");
        sb2.append(c1209030hSU);
        C1200500hEj.LJII("AiCopilotState", StringBuilderCache.release(sb2));
        this.LIZLLL = c1209030hSU;
        this.LIZ.invoke(c1209030hSU, this.LIZJ);
    }
}
