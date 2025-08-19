package X;

import Y.ACListenerS14S0300000_13;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Bji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2217391Bji extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public C2217191BjO a;
    public final Function1<? super C2217181BjN, Unit> b;
    public int c;
    public String d = "";
    public int e = -1;
    public int f;
    public boolean g;
    public final String h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        C2217211BjQ c2217211BjQLIZJ;
        List<C2217181BjN> listLJ;
        C2217191BjO c2217191BjO = this.a;
        if (c2217191BjO != null && (c2217211BjQLIZJ = c2217191BjO.LIZJ()) != null && (listLJ = c2217211BjQLIZJ.LJ()) != null) {
            return listLJ.size() + (this.g ? 1 : 0);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int size;
        C2217211BjQ c2217211BjQLIZJ;
        List<C2217181BjN> listLJ;
        C2217191BjO c2217191BjO = this.a;
        if (c2217191BjO != null && (c2217211BjQLIZJ = c2217191BjO.LIZJ()) != null && (listLJ = c2217211BjQLIZJ.LJ()) != null) {
            size = listLJ.size();
        } else {
            size = 0;
        }
        if (i < size) {
            return 1;
        }
        return 2;
    }

    public C2217391Bji(C2217191BjO c2217191BjO, Function1<? super C2217181BjN, Unit> function1) {
        this.a = c2217191BjO;
        this.b = function1;
        boolean z = true;
        this.g = true;
        this.h = "unknown";
        if (c2217191BjO != null) {
            this.h = C2217291BjY.LIZ(c2217191BjO);
        }
        if (!Intrinsics.areEqual(this.h, "first_selector") && !Intrinsics.areEqual(this.h, "second_selector")) {
            z = false;
        }
        this.g = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003f A[PHI: r2
      0x003f: PHI (r2v2 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:19:0x003d, B:17:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLIL(int r9, java.lang.String r10) {
        /*
            r8 = this;
            java.lang.String r0 = "currentChapterName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r8.d = r10
            r8.e = r9
            X.1BjO r0 = r8.a
            if (r0 == 0) goto L5e
            X.1BjQ r0 = r0.LIZJ()
            if (r0 == 0) goto L5e
            java.util.List r0 = r0.LJ()
            if (r0 == 0) goto L5e
            java.util.Iterator r7 = r0.iterator()
            r6 = 0
            r5 = 0
        L1f:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L5e
            java.lang.Object r0 = r7.next()
            int r4 = r5 + 1
            if (r5 >= 0) goto L30
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L30:
            X.1BjN r0 = (X.C2217181BjN) r0
            java.lang.String r3 = ""
            if (r0 == 0) goto L3c
            java.lang.String r2 = r0.LIZ()
            if (r2 != 0) goto L3f
        L3c:
            r2 = r3
            if (r0 == 0) goto L46
        L3f:
            java.lang.Integer r0 = r0.LIZIZ()
            if (r0 == 0) goto L46
            r3 = r0
        L46:
            r1 = 2
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r10, r2, r6, r1, r0)
            if (r0 == 0) goto L5c
            boolean r0 = r3 instanceof java.lang.Integer
            if (r0 == 0) goto L5c
            java.lang.Number r3 = (java.lang.Number) r3
            int r0 = r3.intValue()
            if (r9 != r0) goto L5c
            r8.f = r5
        L5c:
            r5 = r4
            goto L1f
        L5e:
            r8.notifyDataSetChanged()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2217391Bji.LLLLIL(int, java.lang.String):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d05b2, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C2217431Bjm(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3191, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new C2217441Bjn(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d05b2, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
        return new C2217431Bjm(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C2217191BjO c2217191BjO;
        C2217431Bjm c2217431Bjm;
        int size;
        String strLIZ;
        List<C2217181BjN> listLJ;
        C2217181BjN c2217181BjN;
        Object objLIZIZ;
        List<C2217181BjN> listLJ2;
        C2217181BjN c2217181BjN2;
        List<C2217181BjN> listLJ3;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof C2217431Bjm) && (c2217191BjO = this.a) != null && (c2217431Bjm = (C2217431Bjm) holder) != null) {
            int i2 = this.c;
            int i3 = this.e;
            String currentChapterName = this.d;
            Function1<? super C2217181BjN, Unit> function1 = this.b;
            Intrinsics.checkNotNullParameter(currentChapterName, "currentChapterName");
            int adapterPosition = c2217431Bjm.getAdapterPosition();
            C2217211BjQ c2217211BjQLIZJ = c2217191BjO.LIZJ();
            if (c2217211BjQLIZJ != null && (listLJ3 = c2217211BjQLIZJ.LJ()) != null) {
                size = listLJ3.size();
            } else {
                size = 0;
            }
            if (adapterPosition < size) {
                C2217211BjQ c2217211BjQLIZJ2 = c2217191BjO.LIZJ();
                Object obj = "";
                if (c2217211BjQLIZJ2 == null || (listLJ2 = c2217211BjQLIZJ2.LJ()) == null || (c2217181BjN2 = listLJ2.get(c2217431Bjm.getAdapterPosition())) == null || (strLIZ = c2217181BjN2.LIZ()) == null) {
                    strLIZ = "";
                }
                C2217211BjQ c2217211BjQLIZJ3 = c2217191BjO.LIZJ();
                if (c2217211BjQLIZJ3 != null && (listLJ = c2217211BjQLIZJ3.LJ()) != null && (c2217181BjN = listLJ.get(c2217431Bjm.getAdapterPosition())) != null && (objLIZIZ = c2217181BjN.LIZIZ()) != null) {
                    obj = objLIZIZ;
                }
                c2217431Bjm.b.setText(strLIZ);
                c2217431Bjm.b.setTextColor(C2217421Bjl.LIZJ(i2, 3));
                if (StringsKt__StringsKt.contains$default((CharSequence) currentChapterName, (CharSequence) strLIZ, false, 2, (Object) null) && (obj instanceof Integer) && i3 == ((Number) obj).intValue()) {
                    c2217431Bjm.b.setTextColor(C2217421Bjl.LIZJ(i2, 5));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2217431Bjm.a, new ACListenerS14S0300000_13(c2217431Bjm, c2217191BjO, function1, 1));
            }
        }
    }
}
