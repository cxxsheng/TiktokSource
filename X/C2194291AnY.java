package X;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AnY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194291AnY extends RecyclerView.ViewHolder {
    public final C05C6 a;
    public final RemoteImageView b;
    public final DuxTextView c;
    public final DuxTextView d;
    public final DuxTextView e;

    public final void i2(MDLunaDataSource mDLunaDataSource) {
        if (!TextUtils.isEmpty(mDLunaDataSource.getCoverUrl())) {
            FrescoHelper.bindImage(this.b, mDLunaDataSource.getCoverUrl());
        } else {
            FrescoHelper.bindDrawableResource(this.b, R.drawable.__res_0x7f084508);
        }
        this.c.setText(mDLunaDataSource.LJIIJJI);
        String strLJFF = mDLunaDataSource.LJIIL;
        if (TextUtils.isEmpty(strLJFF)) {
            strLJFF = C1900440zRf.LJFF(R.string.__res_0x7f1160b0);
        }
        DuxTextView duxTextView = this.d;
        if (duxTextView != null) {
            duxTextView.setText(strLJFF);
        }
        this.e.setText(C1103804Dh.LIZLLL(mDLunaDataSource.getDuration()));
        String strLIZLLL = C1103804Dh.LIZLLL(mDLunaDataSource.getDuration());
        int i = C2193501AmH.LIZ(mDLunaDataSource.getLunaOriginData()).LIZIZ;
        if (i > 0) {
            this.e.setText(C1900440zRf.LJI(R.string.__res_0x7f11608a, strLIZLLL, C2193211Alo.LIZ(i)));
        } else {
            this.e.setText(strLIZLLL);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(X.C2194731AoG r7) {
        /*
            r6 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource r5 = r7.LIZ
            android.view.View r0 = r6.itemView
            r2 = 1065353216(0x3f800000, float:1.0)
            r0.setAlpha(r2)
            com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CopyrightStatus r0 = r5.LJIJ
            if (r0 == 0) goto L3c
            boolean r1 = r0.canPlay()
            r0 = 1
            if (r1 != r0) goto L3c
        L19:
            java.lang.String r4 = "itemView"
            if (r0 == 0) goto L3e
            r6.i2(r5)
            android.view.View r0 = r6.itemView
            r0.setAlpha(r2)
            kotlin.jvm.internal.ALambdaS571S0200000_46 r3 = new kotlin.jvm.internal.ALambdaS571S0200000_46
            r0 = 86
            r3.<init>(r6, r5, r0)
            android.view.View r2 = r6.itemView
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            Y.ACListenerS16S0200000_2 r1 = new Y.ACListenerS16S0200000_2
            r0 = 821(0x335, float:1.15E-42)
            r1.<init>(r2, r3, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            return
        L3c:
            r0 = 0
            goto L19
        L3e:
            boolean r0 = X.C2193281Alv.LIZIZ(r5)
            r1 = 1051595899(0x3eae147b, float:0.34)
            if (r0 == 0) goto L66
            r6.i2(r5)
            android.view.View r0 = r6.itemView
            r0.setAlpha(r1)
            kotlin.jvm.internal.ALambdaS877S0100000_46 r3 = new kotlin.jvm.internal.ALambdaS877S0100000_46
            r0 = 929(0x3a1, float:1.302E-42)
            r3.<init>(r6, r0)
            android.view.View r2 = r6.itemView
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            Y.ACListenerS16S0200000_2 r1 = new Y.ACListenerS16S0200000_2
            r0 = 821(0x335, float:1.15E-42)
            r1.<init>(r2, r3, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            return
        L66:
            android.view.View r0 = r6.itemView
            r0.setAlpha(r1)
            com.bytedance.dux.text.DuxTextView r0 = r6.c
            java.lang.String r2 = ""
            r0.setText(r2)
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r1 = r6.b
            r0 = 2131248404(0x7f084514, float:1.8113368E38)
            com.ss.android.ugc.aweme.base.FrescoHelper.bindDrawableResource(r1, r0)
            com.bytedance.dux.text.DuxTextView r1 = r6.d
            r0 = 2131845253(0x7f116085, float:1.9323922E38)
            java.lang.String r0 = X.C1900440zRf.LJFF(r0)
            r1.setText(r0)
            com.bytedance.dux.text.DuxTextView r0 = r6.e
            r0.setText(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2194291AnY.h2(X.1AoG):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2194291AnY(View itemView, C05C6 interaction) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.a = interaction;
        this.b = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tp0);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tp__res_0x7f0a81a7);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tp9);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tp3);
    }
}
