package X;

import Y.ACListenerS40S0100000_2;
import Y.AObjectS142S0100000_2;
import Y.AObjectS158S0100000_20;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XX7, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XX7 extends C0XX3 implements C0XXG<C0XX8> {
    public Map<Integer, View> f;
    public C0XX8 g;
    public View h;
    public View.OnClickListener i;
    public final MutableLiveData<Pair<Boolean, Boolean>> j;
    public final AObjectS142S0100000_2 k;
    public final AObjectS158S0100000_20 l;

    public final View getBtnLayout() {
        return this.h;
    }

    public final View.OnClickListener getItemClickListener() {
        return this.i;
    }

    @Override // X.C0XX3
    public final void LIZJ() {
        this.h = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d157d, this);
    }

    @Override // X.C0XX3, X.InterfaceC854330XWq
    public final void onOpen() {
        String strLJIIJ;
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        super.onOpen();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("btn onOpen ");
        C0XX8 c0xx8 = this.g;
        if (c0xx8 != null) {
            strLJIIJ = c0xx8.LJIIJ();
        } else {
            strLJIIJ = null;
        }
        sb.append(strLJIIJ);
        StringBuilderCache.release(sb);
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.a) != null) {
            mutableLiveData.observe(getCContext().LIZ.requireActivity(), this.k);
        }
        this.j.observe(getCContext().LIZ.requireActivity(), this.l);
    }

    public final void setBtnLayout(View view) {
        this.h = view;
    }

    public final void setItemClickListener(View.OnClickListener onClickListener) {
        this.i = onClickListener;
    }

    @Override // X.C0XXG
    public void setItemOnClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i = listener;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0XX7(C0XX2 cContext) {
        Intrinsics.checkNotNullParameter(cContext, "cContext");
        Context contextRequireContext = cContext.LIZ.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        super(cContext, contextRequireContext);
        this.f = new LinkedHashMap();
        this.j = new MutableLiveData<>();
        this.k = new AObjectS142S0100000_2(this, 108);
        this.l = new AObjectS158S0100000_20(this, 139);
    }

    public final View LJFF(int i) {
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.f.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.f.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C0XX3, X.InterfaceC854330XWq
    public final void onClose(String enterMethod) {
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        super.onClose(enterMethod);
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.a) != null) {
            mutableLiveData.removeObserver(this.k);
        }
        this.j.removeObserver(this.l);
    }

    @Override // X.C0XX3, com.ss.android.ugc.aweme.views.RoundedLinearLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.con2.tem2.GridBtnView", "com_ss_android_ugc_aweme_homepage_controller_templateui_GridBtnView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0XXG
    public final void LIZ(View.OnClickListener listenerLeft, View.OnClickListener listenerRight) {
        Intrinsics.checkNotNullParameter(listenerLeft, "listenerLeft");
        Intrinsics.checkNotNullParameter(listenerRight, "listenerRight");
    }

    @Override // X.C0XXG
    public final void LJJLIIIJJIZ(Bundle bundle, String schema) {
        List<String> list;
        Intrinsics.checkNotNullParameter(schema, "schema");
        FragmentActivity activity = getCContext().LIZ.getActivity();
        if (activity != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            Object obj = getCContext().LJ.get("dependent_plugins");
            if (obj instanceof List) {
                list = (List) obj;
            } else {
                list = null;
            }
            LIZLLL(schema, activity, bundle, list);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(boolean r6, boolean r7) {
        /*
            r5 = this;
            if (r7 == 0) goto L8f
            if (r6 == 0) goto L80
            X.0XX8 r0 = r5.g
            if (r0 == 0) goto Lb1
            X.0XXB r0 = r0.LJFF()
            if (r0 == 0) goto Lb1
            java.lang.String r4 = r0.LIZ()
        L12:
            r2 = 1
            if (r4 == 0) goto Lb1
            int r0 = r4.length()
            if (r0 == 0) goto Lb1
            X.0XX8 r0 = r5.g
            if (r0 == 0) goto L76
            int r0 = r0.LIZIZ()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            if (r1 == 0) goto L76
            int r0 = r1.intValue()
            if (r0 != 0) goto L55
            r0 = 2131379531(0x7f0a454b, float:1.8379325E38)
            android.view.View r3 = r5.LJFF(r0)
            com.bytedance.lighten.core.ISmartImageView r3 = (com.bytedance.lighten.core.ISmartImageView) r3
        L38:
            r2 = 2131240087(0x7f082497, float:1.80965E38)
            if (r6 == 0) goto L42
            if (r7 != 0) goto L42
            r2 = 2131240086(0x7f082496, float:1.8096497E38)
        L42:
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r4)
            com.bytedance.lighten.core.ScaleType r0 = com.bytedance.lighten.core.ScaleType.CENTER_CROP
            r1.actualImageScaleType(r0)
            r1.into(r3)
            r1.placeholder(r2)
            r1.display()
            return
        L55:
            int r0 = r1.intValue()
            if (r0 != r2) goto L65
            r0 = 2131379535(0x7f0a454f, float:1.8379333E38)
            android.view.View r3 = r5.LJFF(r0)
            com.bytedance.lighten.core.ISmartImageView r3 = (com.bytedance.lighten.core.ISmartImageView) r3
            goto L38
        L65:
            int r1 = r1.intValue()
            r0 = 2
            if (r1 != r0) goto L76
            r0 = 2131379538(0x7f0a4552, float:1.837934E38)
            android.view.View r3 = r5.LJFF(r0)
            com.bytedance.lighten.core.ISmartImageView r3 = (com.bytedance.lighten.core.ISmartImageView) r3
            goto L38
        L76:
            r0 = 2131379523(0x7f0a4543, float:1.837931E38)
            android.view.View r3 = r5.LJFF(r0)
            com.bytedance.lighten.core.ISmartImageView r3 = (com.bytedance.lighten.core.ISmartImageView) r3
            goto L38
        L80:
            X.0XX8 r0 = r5.g
            if (r0 == 0) goto Lb1
            X.0XXB r0 = r0.LJFF()
            if (r0 == 0) goto Lb1
            java.lang.String r4 = r0.LIZIZ()
            goto L12
        L8f:
            if (r6 == 0) goto La1
            X.0XX8 r0 = r5.g
            if (r0 == 0) goto Lb1
            X.0XX9 r0 = r0.LIZJ()
            if (r0 == 0) goto Lb1
            java.lang.String r4 = r0.LIZ()
            goto L12
        La1:
            X.0XX8 r0 = r5.g
            if (r0 == 0) goto Lb1
            X.0XX9 r0 = r0.LIZJ()
            if (r0 == 0) goto Lb1
            java.lang.String r4 = r0.LIZIZ()
            goto L12
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0XX7.LJI(boolean, boolean):void");
    }

    @Override // X.C0XXG
    public final void LIZIZ(C0XX8 data, Function0 function0) {
        String strLJIIJ;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String strLJI;
        Intrinsics.checkNotNullParameter(data, "data");
        this.g = data;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("btn updateData data ");
        C0XX8 c0xx8 = this.g;
        String strLJIIJ2 = null;
        if (c0xx8 != null) {
            strLJIIJ = c0xx8.LJIIJ();
        } else {
            strLJIIJ = null;
        }
        sb.append(strLJIIJ);
        StringBuilderCache.release(sb);
        C0XX8 c0xx82 = this.g;
        if (c0xx82 != null && c0xx82.LIZIZ() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((ImageView) LJFF(R.id.j8z)).setVisibility(0);
            ((ImageView) LJFF(R.id.j83)).setVisibility(8);
            ((ImageView) LJFF(R.id.j86)).setVisibility(8);
            ((ImageView) LJFF(R.id.j8r)).setVisibility(8);
        } else {
            C0XX8 c0xx83 = this.g;
            if (c0xx83 != null && c0xx83.LIZIZ() == 1) {
                ((ImageView) LJFF(R.id.j8z)).setVisibility(8);
                ((ImageView) LJFF(R.id.j83)).setVisibility(0);
                ((ImageView) LJFF(R.id.j86)).setVisibility(8);
                ((ImageView) LJFF(R.id.j8r)).setVisibility(8);
            } else {
                C0XX8 c0xx84 = this.g;
                if (c0xx84 != null && c0xx84.LIZIZ() == 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    ((ImageView) LJFF(R.id.j8z)).setVisibility(8);
                    ((ImageView) LJFF(R.id.j83)).setVisibility(8);
                    ((ImageView) LJFF(R.id.j86)).setVisibility(0);
                    ((ImageView) LJFF(R.id.j8r)).setVisibility(8);
                    ((AppCompatTextView) LJFF(R.id.j85)).setTextSize(2, 12.0f);
                    View viewLJFF = LJFF(R.id.j8o);
                    C1072340du1.LJ(viewLJFF, DuxUnitExtensionKt.dp2px(16));
                    C1072340du1.LIZ(viewLJFF, DuxUnitExtensionKt.dp2px(16));
                } else {
                    ((ImageView) LJFF(R.id.j8z)).setVisibility(8);
                    ((ImageView) LJFF(R.id.j83)).setVisibility(8);
                    ((ImageView) LJFF(R.id.j86)).setVisibility(8);
                    ((ImageView) LJFF(R.id.j8r)).setVisibility(0);
                    ((AppCompatTextView) LJFF(R.id.j85)).setTextSize(2, 12.0f);
                    View viewLJFF2 = LJFF(R.id.j8o);
                    C1072340du1.LJ(viewLJFF2, DuxUnitExtensionKt.dp2px(16));
                    C1072340du1.LIZ(viewLJFF2, DuxUnitExtensionKt.dp2px(16));
                }
            }
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && bottomTabAbility.jg0()) {
            z3 = true;
        } else {
            z3 = false;
        }
        Pair<Boolean, Boolean> value = this.j.getValue();
        if (value != null && value.getFirst().booleanValue()) {
            z4 = true;
        } else {
            z4 = false;
        }
        LJI(z3, z4);
        setClickable(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(this, 4524));
        C0XX8 c0xx85 = this.g;
        if (c0xx85 != null) {
            strLJI = c0xx85.LJI();
        } else {
            strLJI = null;
        }
        if (StringExtKt.isNotNullOrEmpty(strLJI)) {
            Pair<Boolean, Boolean> value2 = this.j.getValue();
            if (value2 != null && value2.getFirst().booleanValue()) {
                TextView textView = (TextView) LJFF(R.id.j85);
                C0XX8 c0xx86 = this.g;
                if (c0xx86 != null) {
                    strLJIIJ2 = c0xx86.LJI();
                }
                textView.setText(C1345890l1E.LIZ(10, strLJIIJ2, "..."));
            } else {
                TextView textView2 = (TextView) LJFF(R.id.j85);
                C0XX8 c0xx87 = this.g;
                if (c0xx87 != null) {
                    strLJIIJ2 = c0xx87.LJIIJ();
                }
                textView2.setText(C1345890l1E.LIZ(10, strLJIIJ2, "..."));
            }
        } else {
            TextView textView3 = (TextView) LJFF(R.id.j85);
            C0XX8 c0xx88 = this.g;
            if (c0xx88 != null) {
                strLJIIJ2 = c0xx88.LJIIJ();
            }
            textView3.setText(C1345890l1E.LIZ(10, strLJIIJ2, "..."));
        }
        if (function0 != null) {
            function0.invoke();
        }
    }
}
