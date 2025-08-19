package X;

import Y.ACListenerS65S0100000_28;
import Y.AObjectS165S0100000_28;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.im.platform.aweme.profile.wrapper.AwemeListCategoryStub;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kVL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1326120kVL extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int f = 0;
    public final Fragment a;
    public Aweme b;
    public final Lazy c;
    public final AObjectS165S0100000_28 d;
    public AwemeListCategoryStub e;

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2() {
        /*
            r7 = this;
            kotlin.Lazy r0 = r7.c
            java.lang.Object r0 = r0.getValue()
            X.0kVP r0 = (X.C1326160kVP) r0
            if (r0 == 0) goto Lef
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r7.b
            androidx.lifecycle.MutableLiveData<java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>> r0 = r0.a
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto Lef
            int r6 = kotlin.collections.CollectionsKt.indexOf(r0, r1)
        L1a:
            r4 = 1
            r3 = 0
            if (r6 < 0) goto Ldc
            android.view.View r0 = r7.itemView
            android.content.Context r0 = r0.getContext()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131836310(0x7f113d96, float:1.9305783E38)
            java.lang.String r5 = r1.getString(r0)
        L2f:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            android.view.View r2 = r7.itemView
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "视频，"
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.b
            if (r0 == 0) goto Ld9
            java.lang.String r0 = r0.getDesc()
        L45:
            r1.append(r0)
            r0 = 44
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1435805cv.LIZIZ(r2, r0)
            android.view.View r1 = r7.itemView
            r0 = 2131385018(0x7f0a5aba, float:1.8390454E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            android.view.View r1 = r7.itemView
            r0 = 2131414769(0x7f0acef1, float:1.8450796E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            int r0 = r6 + 1
            if (r0 <= 0) goto Lc8
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r1.setText(r0)
            if (r2 == 0) goto L83
            r2.setSelected(r4)
            r0 = 2131246403(0x7f083d43, float:1.810931E38)
            r2.setImageResource(r0)
        L83:
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r7.b
            if (r5 == 0) goto Lc5
            kotlin.Lazy r0 = r7.c
            java.lang.Object r1 = r0.getValue()
            X.0kVP r1 = (X.C1326160kVP) r1
            r1.getClass()
            boolean r0 = X.C1326160kVP.Yk1(r5)
            if (r0 == 0) goto Lb0
            androidx.lifecycle.MutableLiveData<java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>> r0 = r1.a
            java.lang.Object r2 = r0.getValue()
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto Lc6
            int r1 = r2.size()
            r0 = 9
            if (r1 < r0) goto Lc6
            boolean r0 = r2.contains(r5)
            if (r0 != 0) goto Lc6
        Lb0:
            android.view.View r1 = r7.itemView
            r0 = 2131389200(0x7f0a6b10, float:1.8398936E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.ss.android.ugc.exview.ImImageView r1 = (com.ss.android.ugc.exview.ImImageView) r1
            if (r4 == 0) goto Lf2
            r1.setVisibility(r3)
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.setAlpha(r0)
        Lc5:
            return
        Lc6:
            r4 = 0
            goto Lb0
        Lc8:
            java.lang.String r0 = ""
            r1.setText(r0)
            if (r2 == 0) goto L83
            r2.setSelected(r3)
            r0 = 2131246406(0x7f083d46, float:1.8109316E38)
            r2.setImageResource(r0)
            goto L83
        Ld9:
            r0 = 0
            goto L45
        Ldc:
            android.view.View r0 = r7.itemView
            android.content.Context r0 = r0.getContext()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131836311(0x7f113d97, float:1.9305785E38)
            java.lang.String r5 = r1.getString(r0)
            goto L2f
        Lef:
            r6 = -1
            goto L1a
        Lf2:
            r0 = 8
            r1.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1326120kVL.i2():void");
    }

    public final boolean h2(UrlModel urlModel) {
        String str;
        if (urlModel == null || CollectionUtils.isEmpty(urlModel.getUrlList())) {
            return false;
        }
        List<String> urlList = urlModel.getUrlList();
        if (urlList != null) {
            str = urlList.get(0);
        } else {
            str = null;
        }
        return !TextUtils.isEmpty(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1326120kVL(Fragment fragment, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 347));
        this.d = new AObjectS165S0100000_28(this, 80);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS65S0100000_28(this, 43));
    }
}
