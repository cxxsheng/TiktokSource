package X;

import X.C0XNL;
import X.C654600PfD;
import X.InterfaceC654650PfI;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PfD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C654600PfD extends AbstractC654630PfG<KtvMVInfo> {
    public final Function3<Integer, KtvMVInfo, C654600PfD, Unit> c;
    public TextView d;
    public HSImageView e;
    public final int f;
    public FrameLayout g;
    public KtvMVInfo h;
    public View i;

    public final void k2() {
        ViewGroup viewGroup;
        FrameLayout frameLayout = this.g;
        if (frameLayout != null) {
            ViewParent parent = frameLayout.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, frameLayout);
            }
        }
        this.g = null;
    }

    public final View j2() {
        ViewGroup viewGroup;
        View view = new View(this.itemView.getContext());
        this.i = view;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, -1));
        view.setBackgroundResource(R.drawable.__res_0x7f084e4f);
        View view2 = this.itemView;
        if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null) {
            viewGroup.addView(view);
        }
        return view;
    }

    @Override // X.AbstractC654630PfG
    public final void i2(HSImageView hSImageView) {
        Intrinsics.checkNotNullParameter(hSImageView, "<set-?>");
        this.e = hSImageView;
    }

    public final void l2(boolean z) {
        ViewGroup viewGroup;
        int i;
        FrameLayout frameLayout = this.g;
        FrameLayout frameLayout2 = frameLayout;
        if (frameLayout == null) {
            FrameLayout frameLayout3 = new FrameLayout(this.itemView.getContext());
            this.g = frameLayout3;
            View view = this.itemView;
            if (view instanceof ViewGroup) {
                viewGroup = (ViewGroup) view;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
                int i2 = this.f;
                marginLayoutParams.topMargin = i2;
                marginLayoutParams.leftMargin = i2;
                marginLayoutParams.bottomMargin = i2;
                marginLayoutParams.rightMargin = i2;
                viewGroup.addView(frameLayout3, marginLayoutParams);
            }
            frameLayout3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#a1000000"));
            LinearLayout linearLayout = new LinearLayout(this.itemView.getContext());
            linearLayout.setOrientation(1);
            View view2 = new View(this.itemView.getContext());
            view2.setBackgroundResource(R.drawable.__res_0x7f086e0c);
            int iLIZJ = C1621630sBy.LIZJ(32.0f);
            int iLIZJ2 = C1621630sBy.LIZJ(32.0f);
            linearLayout.setGravity(17);
            linearLayout.addView(view2, new ViewGroup.LayoutParams(iLIZJ, iLIZJ2));
            TextView textView = new TextView(this.itemView.getContext());
            textView.setTextSize(1, 15.0f);
            textView.setTextColor(-1);
            if (z) {
                i = R.string.__res_0x7f119ea9;
            } else {
                i = R.string.__res_0x7f119ea7;
            }
            textView.setText(i);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
            linearLayout.setGravity(17);
            linearLayout.addView(textView, layoutParams);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 17;
            frameLayout3.addView(linearLayout, layoutParams2);
            frameLayout2 = frameLayout3;
        }
        frameLayout2.setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C654600PfD(View itemView, Function3<? super Integer, ? super KtvMVInfo, ? super C654600PfD, Unit> onBindListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(onBindListener, "onBindListener");
        this.c = onBindListener;
        this.f = C1621630sBy.LIZJ(2.0f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3er_res_0x7f0abf17);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.d = textView;
    }

    @Override // X.AbstractC654630PfG
    public final void h2(final int i, KtvMVInfo ktvMVInfo) {
        int i2;
        final KtvMVInfo info = ktvMVInfo;
        Intrinsics.checkNotNullParameter(info, "info");
        this.h = info;
        TextView textView = this.d;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mThumbupCount");
            textView = null;
        }
        if (info.isOfficial()) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        textView.setVisibility(i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new View.OnClickListener() { // from class: com.bytedance.android.live.ktv.common.view.viewholder.OpusPreviewViewHolder$onBind$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, OpusPreviewViewHolder$onBind$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(OpusPreviewViewHolder$onBind$1 opusPreviewViewHolder$onBind$1, View view) {
                String simpleName;
                C654600PfD c654600PfD = this;
                if (c654600PfD.i == null) {
                    InterfaceC654650PfI<T> interfaceC654650PfI = c654600PfD.a;
                    if (interfaceC654650PfI != 0) {
                        interfaceC654650PfI.onMvClick(i, info, c654600PfD, new ALambdaS846S0100000_15(c654600PfD, 141));
                    }
                    C654600PfD c654600PfD2 = this;
                    c654600PfD2.i = c654600PfD2.j2();
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(opusPreviewViewHolder$onBind$1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.v.vie.OpusPreviewViewHolder$onBind$1", "com_bytedance_android_live_ktv_common_view_viewholder_OpusPreviewViewHolder$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        InterfaceC654650PfI<T> interfaceC654650PfI = this.a;
        if (interfaceC654650PfI != 0 && interfaceC654650PfI.checkVHSelected(i, info)) {
            View viewJ2 = this.i;
            if (viewJ2 == null) {
                viewJ2 = j2();
            }
            viewJ2.setVisibility(0);
        } else {
            View view = this.i;
            if (view != null) {
                view.setVisibility(8);
            }
        }
        this.c.invoke(Integer.valueOf(i), info, this);
        String coverUrl = info.getCoverUrl();
        if (coverUrl != null) {
            HSImageView hSImageView = this.e;
            if (hSImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCoverBg");
                hSImageView = null;
            }
            hSImageView.setImageURI(coverUrl);
        }
        Integer count = info.getCount();
        if (count != null) {
            int iIntValue = count.intValue();
            TextView textView3 = this.d;
            if (textView3 != null) {
                textView2 = textView3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("mThumbupCount");
            }
            textView2.setText(String.valueOf(iIntValue));
        }
    }
}
