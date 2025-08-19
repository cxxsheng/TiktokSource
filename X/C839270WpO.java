package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.selection.DuxSelectionPanelItemView;
import com.bytedance.dux.selection.DuxSelectionPanelView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WpO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C839270WpO implements C0FWI<C839350WpW> {
    @Override // X.C0FWI
    public final void LIZ(ViewGroup parent, DuxSelectionPanelItemView view, DuxSelectionPanelView.SelectionItemData selectionItemData) {
        C839350WpW data = (C839350WpW) selectionItemData;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(data, "data");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y1f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tgh);
        if (Intrinsics.areEqual(data.LJII, Boolean.TRUE)) {
            ViewExtensionsKt.makeGone(view.getRadioView());
            ViewExtensionsKt.makeGone(view.getCheckBox());
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y1f);
            textView.setText("开启权限");
            Intrinsics.checkNotNull(textView);
            ViewExtensionsKt.LJIIIIZZ(textView);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            C1111104Gc.LIZJ(textView, 14.0f);
        } else {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            view.setSelectMode(view.a);
            view.setDisableRadio(false);
            view.setItemSelected(false);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc);
        String str = data.LJI;
        if (str != null && str.length() != 0) {
            Intrinsics.checkNotNull(textView2);
            ViewExtensionsKt.LJIIIIZZ(textView2);
            textView2.setText(data.LJI);
        } else {
            Intrinsics.checkNotNull(textView2);
            ViewExtensionsKt.makeGone(textView2);
        }
        parent.setPadding((int) C1327280kXD.LIZ(16), 0, (int) C1327280kXD.LIZ(16), 0);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.08LM] */
    public final C08LM LIZIZ(Context context, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new DuxSelectionPanelItemView(context, z, Boolean.valueOf(z2), z3) { // from class: X.08LM
            public boolean l;

            /* renamed from: m, reason: collision with root package name */
            public boolean f1283m;

            public final void setMulti(boolean z4) {
            }

            public final boolean getAllShowDivider() {
                return this.l;
            }

            public final boolean getLargeFontScale() {
                return this.f1283m;
            }

            @Override // com.bytedance.dux.selection.DuxSelectionPanelItemView
            public int getLayoutId() {
                if (getAdaptLargeFont()) {
                    return R.layout.__res_0x7f0d0c1d;
                }
                return R.layout.__res_0x7f0d0c1e;
            }

            public final void setAllShowDivider(boolean z4) {
                this.l = z4;
            }

            public final void setLargeFontScale(boolean z4) {
                this.f1283m = z4;
            }

            @Override // com.bytedance.dux.selection.DuxSelectionPanelItemView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pay.v.PaymentTypeDuxSelectionPanelItemView", "com_ss_android_ugc_aweme_shortvideo_payment_view_PaymentTypeDuxSelectionPanelItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, false, z, bool, z3);
                Intrinsics.checkNotNullParameter(context, "context");
                this.l = z;
                this.f1283m = z3;
                Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_desc), "findViewById(...)");
            }
        };
    }
}
