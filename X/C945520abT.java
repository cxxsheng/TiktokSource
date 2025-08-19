package X;

import Y.ACListenerS35S0200000_22;
import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0abT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945520abT extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int j = 0;
    public final InterfaceC945500abR a;
    public final ImageView b;
    public final DmtTextView c;
    public final DmtTextView d;
    public final DmtTextView e;
    public final LinearLayout f;
    public final ImageView g;
    public final ImageView h;
    public HotSearchItem i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C945520abT(View itemView, InterfaceC945500abR mListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.a = mListener;
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mqt);
        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2_8_res_0x7f0abe60);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2_9_res_0x7f0abe61);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2_7_res_0x7f0abe5f);
        this.f = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yu8);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m8n);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m8m);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS35S0200000_22(this, itemView, 36));
        Activity activity = ViewUtils.getActivity(itemView.getContext());
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        C1319970kLQ.LIZ(fragmentActivity, fragmentActivity, new ALambdaS495S0200000_22(fragmentActivity, this, 106));
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0051, code lost:
    
        if (android.text.TextUtils.isEmpty(r7) != false) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.discover.model.HotSearchItem r0 = r5.i
            r1 = 0
            if (r0 == 0) goto L8a
            java.lang.String r0 = r0.getWord()
        L9:
            boolean r0 = android.text.TextUtils.equals(r0, r6)
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L2b
            com.ss.android.ugc.aweme.discover.model.HotSearchItem r0 = r5.i
            if (r0 == 0) goto L88
            com.ss.android.ugc.aweme.discover.model.HotSearchItem r0 = r0.getParentWord()
            if (r0 == 0) goto L88
            java.lang.String r0 = r0.getWord()
        L1f:
            boolean r0 = android.text.TextUtils.equals(r0, r7)
            if (r0 == 0) goto L2b
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 == 0) goto L53
        L2b:
            com.ss.android.ugc.aweme.discover.model.HotSearchItem r0 = r5.i
            if (r0 == 0) goto L86
            java.lang.String r0 = r0.getWord()
        L33:
            boolean r0 = android.text.TextUtils.equals(r0, r6)
            if (r0 == 0) goto L8d
            com.ss.android.ugc.aweme.discover.model.HotSearchItem r0 = r5.i
            if (r0 == 0) goto L47
            com.ss.android.ugc.aweme.discover.model.HotSearchItem r0 = r0.getParentWord()
            if (r0 == 0) goto L47
            java.lang.String r1 = r0.getWord()
        L47:
            boolean r0 = android.text.TextUtils.equals(r1, r6)
            if (r0 == 0) goto L8d
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 == 0) goto L8d
        L53:
            android.widget.LinearLayout r1 = r5.f
            r0 = 2131240174(0x7f0824ee, float:1.8096676E38)
            r1.setBackgroundResource(r0)
            android.widget.ImageView r1 = r5.b
            r0 = 2131240243(0x7f082533, float:1.8096816E38)
            r1.setImageResource(r0)
            android.widget.ImageView r1 = r5.b
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.setAlpha(r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r5.c
            android.view.View r0 = r5.itemView
            android.content.Context r1 = r0.getContext()
            r0 = 2131099797(0x7f060095, float:1.7811957E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r2.setTextColor(r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r5.c
            android.text.TextPaint r0 = r0.getPaint()
            r0.setFakeBoldText(r4)
            return
        L86:
            r0 = r1
            goto L33
        L88:
            r0 = r1
            goto L1f
        L8a:
            r0 = r1
            goto L9
        L8d:
            android.widget.LinearLayout r0 = r5.f
            r0.setBackgroundColor(r3)
            android.widget.ImageView r1 = r5.b
            r0 = 2131240246(0x7f082536, float:1.8096822E38)
            r1.setImageResource(r0)
            android.widget.ImageView r1 = r5.b
            r0 = 1063675494(0x3f666666, float:0.9)
            r1.setAlpha(r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r5.c
            android.view.View r0 = r5.itemView
            android.content.Context r1 = r0.getContext()
            r0 = 2131099800(0x7f060098, float:1.7811963E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r2.setTextColor(r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r5.c
            android.text.TextPaint r0 = r0.getPaint()
            r0.setFakeBoldText(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C945520abT.h2(java.lang.String, java.lang.String):void");
    }
}
