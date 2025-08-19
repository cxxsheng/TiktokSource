package X;

import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0U51, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U51 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final InterfaceC2221108gI a;
    public List<C0U52> b;
    public final int c;
    public boolean d;
    public final LiveData<Pair<Integer, Integer>> e;
    public final InterfaceC770670U4w f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C0U52> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        C0U52 c0u52;
        List<C0U52> list = this.b;
        if (list != null && (c0u52 = list.get(i)) != null) {
            return c0u52.LJIJI;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c1  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r10, int r11) {
        /*
            r9 = this;
            r7 = r10
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r7 instanceof X.C2221008gH
            if (r0 == 0) goto Lc3
            X.08gH r7 = (X.C2221008gH) r7
            r6 = r9
            java.util.List<X.0U52> r0 = r6.b
            if (r0 == 0) goto Lb6
            X.08gI r5 = r6.a
            r4 = r11
            if (r5 == 0) goto L22
            android.view.View r0 = r7.itemView
            Y.ACListenerS2S0301000_4 r3 = new Y.ACListenerS2S0301000_4
            r8 = 19
            r3.<init>(r4, r5, r6, r7, r8)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r0, r3)
        L22:
            com.facebook.drawee.view.SimpleDraweeView r1 = r7.a
            r0 = 0
            r1.setVisibility(r0)
            com.facebook.drawee.view.SimpleDraweeView r0 = r7.a
            com.facebook.drawee.interfaces.DraweeHierarchy r1 = r0.getHierarchy()
            com.facebook.drawee.generic.GenericDraweeHierarchy r1 = (com.facebook.drawee.generic.GenericDraweeHierarchy) r1
            com.facebook.drawee.drawable.ScalingUtils$ScaleType r0 = com.facebook.drawee.drawable.ScalingUtils.ScaleType.FIT_CENTER
            r1.setActualImageScaleType(r0)
            java.util.List<X.0U52> r0 = r6.b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r0.get(r4)
            X.0U52 r0 = (X.C0U52) r0
            X.0U5i r1 = r0.LIZ()
            r3 = 0
            if (r1 == 0) goto Lc1
            java.lang.String r0 = r1.LIZJ()
            if (r0 == 0) goto Lba
            int r0 = r0.length()
            if (r0 == 0) goto Lba
            if (r1 == 0) goto Lc1
            java.lang.String r1 = r1.LIZJ()
        L59:
            com.facebook.drawee.view.SimpleDraweeView r0 = r7.a
            com.ss.android.ugc.tools.image.AVFrescoHelper.bindImage(r0, r1)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0RSX r2 = r0.LJJLIIIJLJLI()
            android.view.View r1 = r7.itemView
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L6f
            r3 = r1
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
        L6f:
            java.lang.String r0 = "NO_ZOOM_ALL"
            r2.LJFF(r3, r0)
            androidx.lifecycle.LiveData<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r3 = r6.e
            android.view.View r0 = r7.itemView
            android.content.Context r1 = r0.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.app.Activity r2 = X.C703150RbK.LIZJ(r1)
            java.lang.String r0 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            androidx.core.app.ComponentActivity r2 = (androidx.core.app.ComponentActivity) r2
            kotlin.jvm.internal.ALambdaS59S0201000_4 r1 = new kotlin.jvm.internal.ALambdaS59S0201000_4
            r0 = 0
            r1.<init>(r6, r4, r7, r0)
            X.08rN r0 = new X.08rN
            r0.<init>(r1)
            r3.observe(r2, r0)
            X.0U4w r3 = r6.f
            java.util.List<X.0U52> r0 = r6.b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r0.get(r4)
            X.0U52 r0 = (X.C0U52) r0
            java.lang.Long r0 = r0.LJFF()
            if (r0 == 0) goto Lb7
            long r1 = r0.longValue()
        Lb1:
            int r0 = r6.c
            r3.LIZ(r0, r1)
        Lb6:
            return
        Lb7:
            r1 = -1
            goto Lb1
        Lba:
            if (r1 == 0) goto Lc1
            java.lang.String r1 = r1.LIZIZ()
            goto L59
        Lc1:
            r1 = r3
            goto L59
        Lc3:
            boolean r0 = r7 instanceof X.C0U54
            if (r0 == 0) goto Lb6
            android.view.View r1 = r7.itemView
            r0 = 2131383945(0x7f0a5689, float:1.8388278E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            java.lang.String r0 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIIIZZ(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0U51.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1 && i != 2) {
            if (i != 3) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0ab5, parent, false);
                if (this.d) {
                    i2 = 4;
                } else {
                    i2 = 3;
                }
                int i3 = C675280QTz.LIZ;
                int iLIZ = (parent.getResources().getDisplayMetrics().widthPixels - (C675280QTz.LIZ() * (i2 + 1))) / i2;
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
                layoutParams.width = iLIZ;
                if (this.d) {
                    f = iLIZ * 4;
                    f2 = 3.0f;
                } else {
                    f = iLIZ * 3;
                    f2 = 4.0f;
                }
                layoutParams.height = (int) (f / f2);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C2221008gH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0ab6, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0U54
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "view");
                }
            };
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0ab3, parent, false);
        if (i != 1) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.z___res_0x7f0aab46)).setText(parent.getContext().getString(R.string.__res_0x7f111fcb));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.z___res_0x7f0aab46)).setText(parent.getContext().getString(R.string.__res_0x7f111fca));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.oou);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.v_z);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3) { // from class: X.0U53
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "view");
            }
        };
    }

    public C0U51(InterfaceC2221108gI interfaceC2221108gI, List list, int i, boolean z, MutableLiveData selectPosition, InterfaceC770670U4w coverTemplateShow) {
        Intrinsics.checkNotNullParameter(selectPosition, "selectPosition");
        Intrinsics.checkNotNullParameter(coverTemplateShow, "coverTemplateShow");
        this.a = interfaceC2221108gI;
        this.b = list;
        this.c = i;
        this.d = z;
        this.e = selectPosition;
        this.f = coverTemplateShow;
    }
}
