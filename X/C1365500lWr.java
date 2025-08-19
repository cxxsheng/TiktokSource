package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* renamed from: X.0lWr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365500lWr extends PopupWindow {
    public final C1402430mUQ LIZ;
    public ViewGroup LIZIZ;
    public InterfaceC1257004pB LIZJ;
    public boolean LIZLLL;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        LIZIZ(false);
        EventBusWrapper.unregister(this);
    }

    public static void LIZ(C1365500lWr c1365500lWr) {
        super.dismiss();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void dismissPopWindow(C1365510lWs event) {
        String uid;
        Aweme aweme;
        User author;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        C1402430mUQ c1402430mUQ = this.LIZ;
        if (c1402430mUQ != null && (aweme = c1402430mUQ.LIZ) != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(str, uid) && isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
        }
    }

    public final void LIZIZ(final boolean z) {
        float f;
        float f2;
        long j;
        InterpolatorC699100RNp interpolatorC699100RNp;
        EventBusWrapper.post(new C1121080fAd(z, "type_cf_more_window"));
        if (this.LIZLLL) {
            return;
        }
        this.LIZLLL = true;
        if (z) {
            f = 0.0f;
            f2 = 1.0f;
            j = 250;
        } else {
            f = 1.0f;
            f2 = 0.0f;
            j = 300;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, f2);
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f, f2, 1, 1.0f, 1, 0.0f);
        if (z) {
            interpolatorC699100RNp = new InterpolatorC699100RNp(0.3f, 1.0f, 0.7f, 1.0f);
        } else {
            interpolatorC699100RNp = new InterpolatorC699100RNp(0.25f, 0.1f, 0.25f, 1.0f);
        }
        TimonTransmit.android_view_View_postDelayed(getContentView(), new Runnable() { // from class: X.0lWp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1365500lWr c1365500lWr = this.a;
                c1365500lWr.LIZLLL = false;
                c1365500lWr.getContentView().clearAnimation();
                if (!z) {
                    C1365500lWr c1365500lWr2 = this.a;
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        C1365500lWr.LIZ(c1365500lWr2);
                        return;
                    }
                    if (C1261570ipE.LIZIZ()) {
                        C851540XLx.LIZ(c1365500lWr2);
                    }
                    C1365500lWr.LIZ(c1365500lWr2);
                }
            }
        }, j);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(alphaAnimation);
        animationSet.addAnimation(scaleAnimation);
        animationSet.setFillAfter(true);
        animationSet.setRepeatCount(0);
        animationSet.setDuration(j);
        animationSet.setInterpolator(interpolatorC699100RNp);
        getContentView().startAnimation(animationSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1365500lWr(AppCompatActivity activity, C1402430mUQ c1402430mUQ) {
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        User author;
        super(LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d1014, (ViewGroup) null), -2, -2);
        Intrinsics.checkNotNullParameter(activity, "activity");
        String strLIZJ = null;
        this.LIZ = c1402430mUQ;
        setOutsideTouchable(true);
        setFocusable(true);
        EventBusWrapper.register(this);
        View contentView = getContentView();
        if (contentView != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.rkj);
        } else {
            viewGroup = null;
        }
        this.LIZIZ = viewGroup;
        if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.pkt)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(this, 1576));
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.sa6);
            if (textView != null) {
                Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getContext();
                Object[] objArr = new Object[1];
                Aweme aweme = c1402430mUQ.LIZ;
                if (aweme != null && (author = aweme.getAuthor()) != null) {
                    strLIZJ = C19294910Tw.LIZJ(author, true, true);
                }
                objArr[0] = strLIZJ;
                textView.setText(context.getString(R.string.__res_0x7f112d6a, objArr));
            }
        }
        View contentView2 = getContentView();
        if (contentView2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView2, R.id.qt)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 1577));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        }
        ViewGroup viewGroup2 = this.LIZIZ;
        if (viewGroup2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.pkt)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ResUtilKt.getString(R.string.__res_0x7f112d6a));
            sb.append("，按钮");
            C1474405j9.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, StringBuilderCache.release(sb));
        }
    }
}
