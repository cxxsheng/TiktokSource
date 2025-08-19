package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.view.EasyReflectKt;
import com.bytedance.commerce.base.view.ILayoutParamsEnv;
import com.bytedance.commerce.base.view.MarginLayoutParamsEnv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SecType;
import com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.142u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC202437142u extends RecyclerView.ViewHolder {
    public final SecType a;
    public final Context b;
    public C141Y c;
    public int d;
    public C143K e;
    public long f;
    public final TextView g;
    public final TextView h;
    public final View i;
    public final ViewGroup j;
    public boolean k;

    public void LLJLL() {
    }

    public void h2() {
    }

    public void onViewRecycled() {
    }

    public C142A i2() {
        C142A c142a = new C142A();
        c142a.LIZ = this.d;
        return c142a;
    }

    public final int j2() {
        Integer numValueOf;
        C143K c143k = this.e;
        if (c143k != null && (numValueOf = Integer.valueOf(c143k.LJLJL(this.d, this.a))) != null && numValueOf.intValue() >= 0) {
            return numValueOf.intValue();
        }
        int i = this.d;
        if (i < 0) {
            return getAdapterPosition();
        }
        return i;
    }

    public void l2() {
        List arrayList;
        this.f = System.currentTimeMillis();
        C142A c142aI2 = i2();
        int i = c142aI2.LIZ;
        int i2 = c142aI2.LIZIZ;
        String str = c142aI2.LIZJ;
        long j = c142aI2.LIZLLL;
        String str2 = c142aI2.LJ;
        Boolean bool = c142aI2.LJFF;
        boolean z = c142aI2.LJI;
        String str3 = c142aI2.LJII;
        String str4 = c142aI2.LJIIIIZZ;
        Map<String, Object> map = c142aI2.LJIIJ;
        Context context = this.b;
        if (context instanceof FragmentActivity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            arrayList = C2255108lm.LIZ((FragmentActivity) context).o;
        } else {
            arrayList = new ArrayList();
        }
        SkyLightLogger.LIZJ(i, i2, str, j, str2, bool, z, str3, str4, map, arrayList.size(), c142aI2.LJIIIZ);
    }

    public final void k2() throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        TextView textView = this.g;
        try {
            Constructor constructor = MarginLayoutParamsEnv.class.getConstructor(ViewGroup.LayoutParams.class);
            Object[] objArr = new Object[1];
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = EasyReflectKt.__generateDefaultLayoutParams(textView);
            }
            objArr[0] = layoutParams;
            Object objNewInstance = constructor.newInstance(objArr);
            Intrinsics.checkExpressionValueIsNotNull(objNewInstance, "constructor.newInstance(…tLayoutParams()\n        )");
            ILayoutParamsEnv iLayoutParamsEnv = (ILayoutParamsEnv) objNewInstance;
            ((MarginLayoutParamsEnv) iLayoutParamsEnv).setMarginTop(DimensUtilKt.getDp(4));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, iLayoutParamsEnv.getTarget());
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sky.con.ada.hol.ba.abs14", "intittecom", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ViewGroup viewGroup = this.j;
        try {
            Constructor constructor2 = MarginLayoutParamsEnv.class.getConstructor(ViewGroup.LayoutParams.class);
            Object[] objArr2 = new Object[1];
            ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = EasyReflectKt.__generateDefaultLayoutParams(viewGroup);
            }
            objArr2[0] = layoutParams2;
            Object objNewInstance2 = constructor2.newInstance(objArr2);
            Intrinsics.checkExpressionValueIsNotNull(objNewInstance2, "constructor.newInstance(…tLayoutParams()\n        )");
            ILayoutParamsEnv iLayoutParamsEnv2 = (ILayoutParamsEnv) objNewInstance2;
            ((MarginLayoutParamsEnv) iLayoutParamsEnv2).setMarginTop(DimensUtilKt.getDp(9));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, iLayoutParamsEnv2.getTarget());
        } catch (NoSuchMethodException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.sky.con.ada.hol.ba.abs14", "intittecom", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        this.g.setVisibility(8);
    }

    public final void m2() throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int dp;
        if (8 != this.i.getVisibility()) {
            this.i.setVisibility(8);
            this.itemView.requestLayout();
        }
        View view = this.i;
        try {
            Constructor constructor = MarginLayoutParamsEnv.class.getConstructor(ViewGroup.LayoutParams.class);
            Object[] objArr = new Object[1];
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = EasyReflectKt.__generateDefaultLayoutParams(view);
            }
            objArr[0] = layoutParams;
            Object objNewInstance = constructor.newInstance(objArr);
            Intrinsics.checkExpressionValueIsNotNull(objNewInstance, "constructor.newInstance(…tLayoutParams()\n        )");
            ILayoutParamsEnv iLayoutParamsEnv = (ILayoutParamsEnv) objNewInstance;
            MarginLayoutParamsEnv marginLayoutParamsEnv = (MarginLayoutParamsEnv) iLayoutParamsEnv;
            marginLayoutParamsEnv.setHeight(DimensUtilKt.getDp(27));
            marginLayoutParamsEnv.setWidth(DimensUtilKt.getDp(1));
            marginLayoutParamsEnv.setMarginStart(DimensUtilKt.getDp(6));
            marginLayoutParamsEnv.setMarginEnd(DimensUtilKt.getDp(6));
            if (C018V.LIZ) {
                dp = DimensUtilKt.getDp(20);
            } else {
                dp = DimensUtilKt.getDp(40);
            }
            marginLayoutParamsEnv.setMarginBottom(dp);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, iLayoutParamsEnv.getTarget());
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sky.con.ada.hol.ba.abs14", "set3div3lin1com", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC202437142u(View itemView, SecType mSecType) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mSecType, "mSecType");
        this.a = mSecType;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.b = context;
        this.d = -1;
        this.f = -1L;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xow);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.divide_line);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1s2_res_0x7f0ab4bf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ma3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.j = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS16S0200000_2(itemView, this, 544));
        itemView.setPadding(itemView.getPaddingLeft(), itemView.getPaddingTop(), itemView.getPaddingRight(), UnitUtils.dp2px(16.0d));
        if (C018V.LIZ) {
            C1214150hak.LJIIIIZZ(textView, UnitUtils.dp2px(52.0d));
            textView.setTextSize(11.0f);
            textView.setMinHeight(UnitUtils.dp2px(19.0d));
            textView.getLayoutParams().height = -2;
            textView.setPadding(UnitUtils.dp2px(5.0d), UnitUtils.dp2px(1.0d), UnitUtils.dp2px(5.0d), UnitUtils.dp2px(1.0d));
        }
    }
}
