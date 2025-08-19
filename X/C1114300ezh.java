package X;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ezh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114300ezh {
    public static WeakReference<C1114300ezh> LJI;
    public final Activity LIZ;
    public final View LIZIZ;
    public final PopupWindow LIZJ;
    public final InterfaceC1110690ets LIZLLL;
    public CountDownTimerC1114320ezj LJ;
    public final String LJFF;

    public final void LIZ() {
        if (!this.LIZJ.isShowing()) {
            return;
        }
        CountDownTimerC1114320ezj countDownTimerC1114320ezj = this.LJ;
        if (countDownTimerC1114320ezj != null) {
            countDownTimerC1114320ezj.cancel();
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(this.LIZJ);
            LJI = null;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.des.gui.ima39", "hi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1114300ezh(C1111590evK config, FragmentActivity context) {
        AbstractC1110790eu2 abstractC1110790eu2;
        Bundle bundle;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1d1c, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LIZIZ = viewInflate;
        this.LIZLLL = config.LIZJ;
        this.LJFF = "";
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.kf1(new InterfaceC1234520i7b() { // from class: X.0ezk
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    this.a.LIZ();
                    C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
                    if (mPFTabChangeAbility2 != null) {
                        mPFTabChangeAbility2.bH0(this);
                    }
                }
            });
        }
        String str = config.LIZ.LIZLLL.LIZ;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        DesktopAppManager.INSTANCE.getClass();
        AbstractC1110330etI abstractC1110330etILJII = DesktopAppManager.LJII(str);
        if (abstractC1110330etILJII instanceof AbstractC1110790eu2) {
            abstractC1110790eu2 = (AbstractC1110790eu2) abstractC1110330etILJII;
        } else {
            abstractC1110790eu2 = null;
        }
        if (abstractC1110790eu2 != null && (bundle = abstractC1110790eu2.LJI) != null) {
            Integer numValueOf = Integer.valueOf(bundle.getInt("snackbar_fallback_top_pic_res_id", 0));
            objectRef.element = Boolean.valueOf(numValueOf.intValue() != 0).booleanValue() ? numValueOf : 0;
        }
        C1110930euG c1110930euG = config.LIZIZ;
        String strLJIIIIZZ = c1110930euG.LJIIIIZZ();
        strLJIIIIZZ = strLJIIIIZZ == null ? "" : strLJIIIIZZ;
        strLJIIIIZZ = StringsKt__StringsKt.isBlank(strLJIIIIZZ) ? Intrinsics.areEqual(str, "homepage_hangout") ? "添加「抖音经验」到桌面" : "" : strLJIIIIZZ;
        String strLJII = c1110930euG.LJII();
        strLJII = strLJII == null ? "" : strLJII;
        if (StringsKt__StringsKt.isBlank(strLJII)) {
            strLJII = Intrinsics.areEqual(str, "homepage_hangout") ? "去添加" : "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJIIIIZZ);
        sb.append(' ');
        sb.append(strLJII);
        this.LJFF = StringBuilderCache.release(sb);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) c1110930euG.LJFF());
        Integer num = (Integer) objectRef.element;
        if (num != null) {
            int iIntValue = num.intValue();
            lightenImageRequestBuilderLoad.placeholder(iIntValue);
            lightenImageRequestBuilderLoad.LJIJI = iIntValue;
        }
        lightenImageRequestBuilderLoad.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.m42));
        lightenImageRequestBuilderLoad.display();
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_title)).setText(strLJIIIIZZ);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.be9);
        textView.setText(strLJII);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 957));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_close), new ACListenerS40S0100000_2(this, 958));
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -2);
        this.LIZJ = popupWindow;
        popupWindow.setOutsideTouchable(false);
        popupWindow.setFocusable(false);
        popupWindow.setAnimationStyle(R.style.__res_0x7f1204cf);
        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0ezl
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                this.a.LIZLLL.LIZIZ();
            }
        });
    }
}
