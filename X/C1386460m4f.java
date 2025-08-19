package X;

import X.C1386320m4R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0m4f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1386460m4f extends UIScene<C1386320m4R, C1386330m4S> {
    public View a;
    public View b;
    public TextView c;

    public final void LLJJJ(int i) throws Resources.NotFoundException {
        Context context;
        TextView textView = this.c;
        if (textView != null && (context = textView.getContext()) != null) {
            Drawable drawable = context.getResources().getDrawable(i);
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            TextView textView2 = this.c;
            if (textView2 != null) {
                textView2.setCompoundDrawables(drawable, null, null, null);
            }
            TextView textView3 = this.c;
            if (textView3 != null) {
                textView3.setCompoundDrawablePadding((int) UIUtils.dip2Px(context, 4.0f));
            }
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.t_z_res_0x7f0a84e2);
        this.b = viewRequireViewById;
        C05U6.LIZ(viewRequireViewById);
        View view = this.b;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0m4T
                {
                    super(1000L);
                }

                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View view2) {
                    this.d.getUiActions().LIZ.invoke();
                }
            });
        }
        this.c = (TextView) requireViewById(R.id.u7a);
        LLJJIJIIJIL(getUiStates().getState().LIZ);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.group.child.PublishChildScene$initViews$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1386320m4R) obj).LIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 545), 2, null);
    }

    public final void LLJJIJIIJIL(C1386470m4g c1386470m4g) {
        Context context;
        TextView textView;
        String string;
        TextView textView2;
        if (c1386470m4g == null) {
            return;
        }
        if (!c1386470m4g.LJI) {
            View view = this.b;
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = this.a;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        View view3 = this.b;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        View view4 = this.a;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        String string2 = null;
        if (c1386470m4g.LJ) {
            if (c1386470m4g.LJII) {
                LLJJJ(c1386470m4g.LIZIZ);
                Integer num = c1386470m4g.LJIIIIZZ;
                if (num != null) {
                    int iIntValue = num.intValue();
                    View view5 = this.b;
                    if (view5 != null) {
                        view5.setBackgroundResource(iIntValue);
                    }
                }
                Integer num2 = c1386470m4g.LJIIJ;
                if (num2 != null) {
                    int iIntValue2 = num2.intValue();
                    TextView textView3 = this.c;
                    if (textView3 != null) {
                        textView3.setTextColor(iIntValue2);
                    }
                }
            } else {
                LLJJJ(R.drawable.__res_0x7f082a1c);
            }
            TextView textView4 = this.c;
            if (textView4 != null) {
                textView4.setText("发作品");
            }
            LLJJIJIL(c1386470m4g.LIZ, "发作品");
            if (c1386470m4g.LJIIIZ || c1386470m4g.LJIIJJI) {
                TextView textView5 = this.c;
                if (textView5 != null) {
                    Context context2 = textView5.getContext();
                    if (context2 != null) {
                        string = context2.getString(c1386470m4g.LIZ);
                    } else {
                        string = null;
                    }
                    textView5.setText(string);
                }
                LLJJIJIL(c1386470m4g.LIZ, "");
            }
            if (c1386470m4g.LJFF && (textView2 = this.c) != null) {
                textView2.setCompoundDrawables(null, null, null, null);
                return;
            }
            return;
        }
        if (c1386470m4g.LIZJ) {
            boolean z = c1386470m4g.LIZLLL;
            int i = c1386470m4g.LIZ;
            View view6 = this.b;
            if (view6 == null || (context = view6.getContext()) == null) {
                return;
            }
            if (z) {
                LLJJJ(R.drawable.__res_0x7f08278d);
                TextView textView6 = this.c;
                if (textView6 != null) {
                    textView6.setText(context.getString(R.string.__res_0x7f1171f5));
                }
                TextView textView7 = this.c;
                if (textView7 == null) {
                    return;
                }
                textView7.setContentDescription(context.getString(R.string.__res_0x7f1171f5));
                return;
            }
            LLJJJ(R.drawable.__res_0x7f082a1c);
            if (i == 0 || (textView = this.c) == null) {
                return;
            }
            textView.setText(context.getString(i));
            return;
        }
        if (c1386470m4g.LJII) {
            LLJJJ(c1386470m4g.LIZIZ);
            Integer num3 = c1386470m4g.LJIIIIZZ;
            if (num3 != null) {
                int iIntValue3 = num3.intValue();
                View view7 = this.b;
                if (view7 != null) {
                    view7.setBackgroundResource(iIntValue3);
                }
            }
            Integer num4 = c1386470m4g.LJIIJ;
            if (num4 != null) {
                int iIntValue4 = num4.intValue();
                TextView textView8 = this.c;
                if (textView8 != null) {
                    textView8.setTextColor(iIntValue4);
                }
            }
        } else {
            LLJJJ(R.drawable.__res_0x7f082a1c);
        }
        TextView textView9 = this.c;
        if (textView9 != null) {
            Context context3 = textView9.getContext();
            if (context3 != null) {
                string2 = context3.getString(c1386470m4g.LIZ);
            }
            textView9.setText(string2);
        }
        LLJJIJIL(c1386470m4g.LIZ, "");
    }

    public final void LLJJIJIL(int i, String str) {
        Context context;
        View view;
        View view2 = this.b;
        if (view2 != null && (context = view2.getContext()) != null) {
            View view3 = this.b;
            if (view3 != null) {
                view3.setContentDescription(context.getString(i));
            }
            if ((!StringsKt__StringsKt.isBlank(str)) && (view = this.b) != null) {
                view.setContentDescription(str);
            }
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        container.setVisibility(0);
        this.a = container;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d44b5, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
