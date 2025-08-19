package X;

import android.content.Context;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.182Y, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C182Y extends BaseAdapter {
    public final Context a;
    public final ArrayList<C182Z> b;
    public final List<String> c = CollectionsKt__CollectionsKt.mutableListOf("每周一", "每周二", "每周三", "每周四", "每周五", "每周六", "每周日");
    public final List<Boolean> d;

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.c.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        if (i >= 0 && i < getCount()) {
            return this.c.get(i);
        }
        return null;
    }

    public C182Y(Context context, ArrayList arrayList) {
        this.a = context;
        this.b = arrayList;
        Boolean bool = Boolean.FALSE;
        this.d = CollectionsKt__CollectionsKt.mutableListOf(bool, bool, bool, bool, bool, bool, bool);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0082  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View getView(int r8, android.view.View r9, android.view.ViewGroup r10) throws java.lang.Throwable {
        /*
            r7 = this;
            android.content.Context r0 = r7.a
            r6 = 0
            if (r0 != 0) goto L6
            return r6
        L6:
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r0)
            r1 = 0
            if (r2 == 0) goto L98
            r0 = 2131572672(0x7f0d37c0, float:1.8771062E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r2, r0, r10, r1)
            if (r3 == 0) goto L99
            r0 = 2131402656(0x7f0a9fa0, float:1.8426228E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r0 = 2131400499(0x7f0a9733, float:1.8421853E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
        L28:
            java.util.List<java.lang.String> r0 = r7.c
            java.lang.Object r5 = r0.get(r8)
            java.lang.String r5 = (java.lang.String) r5
            if (r1 == 0) goto L35
            r1.setText(r5)
        L35:
            java.util.ArrayList<X.182Z> r1 = r7.b
            if (r1 == 0) goto L82
            java.lang.String r0 = "dayStr"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.Iterator r4 = r1.iterator()
        L42:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L58
            java.lang.Object r1 = r4.next()
            r0 = r1
            X.182Z r0 = (X.C182Z) r0
            java.lang.String r0 = r0.LIZ
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L42
            r6 = r1
        L58:
            X.182Z r6 = (X.C182Z) r6
            r1 = 1
            if (r6 == 0) goto L82
            boolean r0 = r6.LIZIZ
            if (r0 != r1) goto L82
            if (r2 == 0) goto L6f
            r1 = 2131231882(0x7f08048a, float:1.8079858E38)
            android.content.Context r0 = r7.a
            android.graphics.drawable.Drawable r0 = X.C1539540q3Z.LIZJ(r1, r0)
            r2.setImageDrawable(r0)
        L6f:
            java.util.List<java.lang.Boolean> r1 = r7.d
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.set(r8, r0)
        L76:
            if (r3 == 0) goto L81
            Y.ACListenerS2S0201000_3 r1 = new Y.ACListenerS2S0201000_3
            r0 = 0
            r1.<init>(r7, r8, r2, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r3, r1)
        L81:
            return r3
        L82:
            if (r2 == 0) goto L90
            r1 = 2131231883(0x7f08048b, float:1.807986E38)
            android.content.Context r0 = r7.a
            android.graphics.drawable.Drawable r0 = X.C1539540q3Z.LIZJ(r1, r0)
            r2.setImageDrawable(r0)
        L90:
            java.util.List<java.lang.Boolean> r1 = r7.d
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.set(r8, r0)
            goto L76
        L98:
            r3 = r6
        L99:
            r1 = r6
            r2 = r6
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C182Y.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }
}
