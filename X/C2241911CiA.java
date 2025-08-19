package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CiA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2241911CiA extends BaseAdapter<C2241861Ci5> {
    public InterfaceC550140Lb7 x;
    public int y = NoticeConstantsHelper.LJII();

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0539, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C2241921CiB(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00c3  */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r8, int r9) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof X.C2241921CiB
            if (r0 == 0) goto L8b
            X.1CiB r8 = (X.C2241921CiB) r8
            java.util.List<T> r0 = r7.mItems
            java.lang.Object r2 = r0.get(r9)
            java.lang.String r0 = "get(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            X.1Ci5 r2 = (X.C2241861Ci5) r2
            int r6 = r7.y
            r8.getClass()
            java.lang.String r0 = "groupFilterStruct"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r1 = r2.LIZIZ
            if (r1 == 0) goto L26
            android.widget.ImageView r0 = r8.b
            r0.setImageResource(r1)
        L26:
            android.widget.TextView r1 = r8.c
            java.lang.String r0 = r2.LIZJ
            r1.setText(r0)
            android.view.View r4 = r8.f
            com.ss.android.ugc.aweme.setting.SkinResourceManager r3 = com.ss.android.ugc.aweme.setting.SkinResourceManager.INSTANCE
            android.view.View r0 = r8.itemView
            android.content.Context r1 = r0.getContext()
            r0 = 2131233043(0x7f080913, float:1.8082212E38)
            android.graphics.drawable.Drawable r0 = r3.getDotBackground(r1, r0)
            r4.setBackground(r0)
            android.view.View r1 = r8.f
            boolean r0 = r2.LIZLLL
            com.ss.android.ugc.aweme.utils.ViewExtentionKt.LIZIZ(r1, r0)
            int r0 = r2.LIZ
            r5 = 8
            r4 = 0
            if (r0 != r6) goto L8c
            android.widget.ImageView r0 = r8.b
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.setAlpha(r1)
            android.widget.TextView r0 = r8.c
            r0.setAlpha(r1)
            android.widget.ImageView r0 = r8.d
            r0.setVisibility(r4)
            android.widget.ImageView r0 = r8.e
            r0.setVisibility(r5)
            android.view.View r2 = r8.a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "已选中，"
            r1.append(r0)
            android.widget.TextView r0 = r8.c
            java.lang.CharSequence r0 = r0.getText()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.setContentDescription(r0)
        L80:
            android.view.View r2 = r8.itemView
            Y.ACListenerS11S0101000_13 r1 = new Y.ACListenerS11S0101000_13
            r0 = 3
            r1.<init>(r9, r7, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L8b:
            return
        L8c:
            android.widget.ImageView r0 = r8.d
            r0.setVisibility(r5)
            android.view.View r1 = r8.a
            android.widget.TextView r0 = r8.c
            java.lang.CharSequence r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            r1.setContentDescription(r0)
            r3 = 36
            if (r6 == r3) goto Lc3
            int r0 = r2.LIZ
            if (r0 != r3) goto Lc3
            r2 = 1
            int[] r0 = new int[r2]
            r0[r4] = r6
            int r1 = com.ss.android.ugc.aweme.notice.api.NoticeManager.LJII(r0)
            int[] r0 = new int[r2]
            r0[r4] = r3
            int r0 = com.ss.android.ugc.aweme.notice.api.NoticeManager.LJII(r0)
            if (r0 <= 0) goto Lc3
            if (r0 <= r1) goto Lc3
            android.widget.ImageView r0 = r8.e
            r0.setVisibility(r4)
            goto L80
        Lc3:
            android.widget.ImageView r0 = r8.e
            r0.setVisibility(r5)
            goto L80
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2241911CiA.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
