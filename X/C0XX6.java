package X;

import Y.ACListenerS40S0100000_2;
import Y.AObjectS158S0100000_20;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XX6, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XX6 extends C0XX3 implements C0XXG<C0XX8> {
    public Map<Integer, View> f;
    public C0XX8 g;
    public View h;
    public View.OnClickListener i;
    public final AObjectS158S0100000_20 j;

    public final View getCardLayout() {
        return this.h;
    }

    public final View.OnClickListener getItemClickListener() {
        return this.i;
    }

    @Override // X.C0XX3
    public final void LIZJ() {
        this.h = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d157e, this);
    }

    @Override // X.C0XX3, X.InterfaceC854330XWq
    public final void onOpen() {
        String strLJIIJ;
        String strLJIIJ2;
        C0XX9 c0xx9LIZJ;
        String strLIZIZ;
        C0XXA c0xxaLIZ;
        String strLIZIZ2;
        C0XX9 c0xx9LIZJ2;
        String strLIZ;
        C0XXA c0xxaLIZ2;
        String strLIZ2;
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        String strCurrentSelectTab;
        String strLJIIJ3;
        C0XXC c0xxc;
        C0XX8 c0xx8LJIILIIL;
        C0XX9 c0xx9LIZJ3;
        String strLIZIZ3;
        C0XXC c0xxc2;
        C0XX8 c0xx8LJIILIIL2;
        C0XXA c0xxaLIZ3;
        String strLIZIZ4;
        C0XXC c0xxc3;
        C0XX8 c0xx8LJIILIIL3;
        C0XX9 c0xx9LIZJ4;
        String strLIZ3;
        C0XXC c0xxc4;
        C0XX8 c0xx8LJIILIIL4;
        C0XXA c0xxaLIZ4;
        String strLIZ4;
        C0XXC c0xxc5;
        C0XX8 c0xx8LJIILIIL5;
        C0XXC c0xxc6;
        C0XX8 c0xx8LJIILIIL6;
        String strLJIIJ4;
        C0XXC c0xxc7;
        C0XX8 c0xx8LJIIL;
        C0XX9 c0xx9LIZJ5;
        String strLIZIZ5;
        C0XXC c0xxc8;
        C0XX8 c0xx8LJIIL2;
        C0XXA c0xxaLIZ5;
        String strLIZIZ6;
        C0XXC c0xxc9;
        C0XX8 c0xx8LJIIL3;
        C0XX9 c0xx9LIZJ6;
        String strLIZ5;
        C0XXC c0xxc10;
        C0XX8 c0xx8LJIIL4;
        C0XXA c0xxaLIZ6;
        String strLIZ6;
        C0XXC c0xxc11;
        C0XX8 c0xx8LJIIL5;
        C0XXC c0xxc12;
        C0XX8 c0xx8LJIIL6;
        super.onOpen();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("card onOpen ");
        C0XX8 c0xx8 = this.g;
        String strLJIIIIZZ = null;
        if (c0xx8 != null) {
            strLJIIJ = c0xx8.LJIIJ();
        } else {
            strLJIIJ = null;
        }
        sb.append(strLJIIJ);
        StringBuilderCache.release(sb);
        C0XX8 c0xx82 = this.g;
        if (c0xx82 instanceof C0XXC) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentSelectTab = topTabAbility.currentSelectTab(true);
            } else {
                strCurrentSelectTab = null;
            }
            if (Intrinsics.areEqual(strCurrentSelectTab, "homepage_square")) {
                TextView textView = (TextView) LJFF(R.id.j85);
                C0XX8 c0xx83 = this.g;
                if ((c0xx83 instanceof C0XXC) && (c0xxc12 = (C0XXC) c0xx83) != null && (c0xx8LJIIL6 = c0xxc12.LJIIL()) != null) {
                    strLJIIJ4 = c0xx8LJIIL6.LJIIJ();
                } else {
                    strLJIIJ4 = null;
                }
                textView.setText(strLJIIJ4);
                TextView textView2 = (TextView) LJFF(R.id.j84);
                C0XX8 c0xx84 = this.g;
                if ((c0xx84 instanceof C0XXC) && (c0xxc11 = (C0XXC) c0xx84) != null && (c0xx8LJIIL5 = c0xxc11.LJIIL()) != null) {
                    strLJIIIIZZ = c0xx8LJIIL5.LJIIIIZZ();
                }
                textView2.setText(strLJIIIIZZ);
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null && bottomTabAbility.jg0()) {
                    ((TextView) LJFF(R.id.j85)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
                    ((TextView) LJFF(R.id.j84)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
                    C0XX8 c0xx85 = this.g;
                    if ((c0xx85 instanceof C0XXC) && (c0xxc10 = (C0XXC) c0xx85) != null && (c0xx8LJIIL4 = c0xxc10.LJIIL()) != null && (c0xxaLIZ6 = c0xx8LJIIL4.LIZ()) != null && (strLIZ6 = c0xxaLIZ6.LIZ()) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZ6);
                        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad.into((ISmartImageView) LJFF(R.id.j8w));
                        lightenImageRequestBuilderLoad.display();
                    }
                    C0XX8 c0xx86 = this.g;
                    if ((c0xx86 instanceof C0XXC) && (c0xxc9 = (C0XXC) c0xx86) != null && (c0xx8LJIIL3 = c0xxc9.LJIIL()) != null && (c0xx9LIZJ6 = c0xx8LJIIL3.LIZJ()) != null && (strLIZ5 = c0xx9LIZJ6.LIZ()) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(strLIZ5);
                        lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad2.into((ISmartImageView) LJFF(R.id.j8t));
                        lightenImageRequestBuilderLoad2.display();
                    }
                } else {
                    ((TextView) LJFF(R.id.j85)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
                    ((TextView) LJFF(R.id.j84)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
                    C0XX8 c0xx87 = this.g;
                    if ((c0xx87 instanceof C0XXC) && (c0xxc8 = (C0XXC) c0xx87) != null && (c0xx8LJIIL2 = c0xxc8.LJIIL()) != null && (c0xxaLIZ5 = c0xx8LJIIL2.LIZ()) != null && (strLIZIZ6 = c0xxaLIZ5.LIZIZ()) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(strLIZIZ6);
                        lightenImageRequestBuilderLoad3.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad3.into((ISmartImageView) LJFF(R.id.j8w));
                        lightenImageRequestBuilderLoad3.display();
                    }
                    C0XX8 c0xx88 = this.g;
                    if ((c0xx88 instanceof C0XXC) && (c0xxc7 = (C0XXC) c0xx88) != null && (c0xx8LJIIL = c0xxc7.LJIIL()) != null && (c0xx9LIZJ5 = c0xx8LJIIL.LIZJ()) != null && (strLIZIZ5 = c0xx9LIZJ5.LIZIZ()) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad4 = Lighten.load(strLIZIZ5);
                        lightenImageRequestBuilderLoad4.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad4.into((ISmartImageView) LJFF(R.id.j8t));
                        lightenImageRequestBuilderLoad4.display();
                    }
                }
            } else {
                TextView textView3 = (TextView) LJFF(R.id.j85);
                C0XX8 c0xx89 = this.g;
                if ((c0xx89 instanceof C0XXC) && (c0xxc6 = (C0XXC) c0xx89) != null && (c0xx8LJIILIIL6 = c0xxc6.LJIILIIL()) != null) {
                    strLJIIJ3 = c0xx8LJIILIIL6.LJIIJ();
                } else {
                    strLJIIJ3 = null;
                }
                textView3.setText(strLJIIJ3);
                TextView textView4 = (TextView) LJFF(R.id.j84);
                C0XX8 c0xx810 = this.g;
                if ((c0xx810 instanceof C0XXC) && (c0xxc5 = (C0XXC) c0xx810) != null && (c0xx8LJIILIIL5 = c0xxc5.LJIILIIL()) != null) {
                    strLJIIIIZZ = c0xx8LJIILIIL5.LJIIIIZZ();
                }
                textView4.setText(strLJIIIIZZ);
                IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility2 != null && bottomTabAbility2.jg0()) {
                    ((TextView) LJFF(R.id.j85)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
                    ((TextView) LJFF(R.id.j84)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
                    C0XX8 c0xx811 = this.g;
                    if ((c0xx811 instanceof C0XXC) && (c0xxc4 = (C0XXC) c0xx811) != null && (c0xx8LJIILIIL4 = c0xxc4.LJIILIIL()) != null && (c0xxaLIZ4 = c0xx8LJIILIIL4.LIZ()) != null && (strLIZ4 = c0xxaLIZ4.LIZ()) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad5 = Lighten.load(strLIZ4);
                        lightenImageRequestBuilderLoad5.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad5.into((ISmartImageView) LJFF(R.id.j8w));
                        lightenImageRequestBuilderLoad5.display();
                    }
                    C0XX8 c0xx812 = this.g;
                    if ((c0xx812 instanceof C0XXC) && (c0xxc3 = (C0XXC) c0xx812) != null && (c0xx8LJIILIIL3 = c0xxc3.LJIILIIL()) != null && (c0xx9LIZJ4 = c0xx8LJIILIIL3.LIZJ()) != null && (strLIZ3 = c0xx9LIZJ4.LIZ()) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad6 = Lighten.load(strLIZ3);
                        lightenImageRequestBuilderLoad6.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad6.into((ISmartImageView) LJFF(R.id.j8t));
                        lightenImageRequestBuilderLoad6.display();
                    }
                } else {
                    ((TextView) LJFF(R.id.j85)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
                    ((TextView) LJFF(R.id.j84)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
                    C0XX8 c0xx813 = this.g;
                    if ((c0xx813 instanceof C0XXC) && (c0xxc2 = (C0XXC) c0xx813) != null && (c0xx8LJIILIIL2 = c0xxc2.LJIILIIL()) != null && (c0xxaLIZ3 = c0xx8LJIILIIL2.LIZ()) != null && (strLIZIZ4 = c0xxaLIZ3.LIZIZ()) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad7 = Lighten.load(strLIZIZ4);
                        lightenImageRequestBuilderLoad7.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad7.into((ISmartImageView) LJFF(R.id.j8w));
                        lightenImageRequestBuilderLoad7.display();
                    }
                    C0XX8 c0xx814 = this.g;
                    if ((c0xx814 instanceof C0XXC) && (c0xxc = (C0XXC) c0xx814) != null && (c0xx8LJIILIIL = c0xxc.LJIILIIL()) != null && (c0xx9LIZJ3 = c0xx8LJIILIIL.LIZJ()) != null && (strLIZIZ3 = c0xx9LIZJ3.LIZIZ()) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad8 = Lighten.load(strLIZIZ3);
                        lightenImageRequestBuilderLoad8.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad8.into((ISmartImageView) LJFF(R.id.j8t));
                        lightenImageRequestBuilderLoad8.display();
                    }
                }
            }
        } else if (c0xx82 != null) {
            TextView textView5 = (TextView) LJFF(R.id.j85);
            C0XX8 c0xx815 = this.g;
            if (c0xx815 != null) {
                strLJIIJ2 = c0xx815.LJIIJ();
            } else {
                strLJIIJ2 = null;
            }
            textView5.setText(strLJIIJ2);
            TextView textView6 = (TextView) LJFF(R.id.j84);
            C0XX8 c0xx816 = this.g;
            if (c0xx816 != null) {
                strLJIIIIZZ = c0xx816.LJIIIIZZ();
            }
            textView6.setText(strLJIIIIZZ);
            IHomeBottomTabAbility bottomTabAbility3 = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility3 != null && bottomTabAbility3.jg0()) {
                ((TextView) LJFF(R.id.j85)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
                ((TextView) LJFF(R.id.j84)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
                C0XX8 c0xx817 = this.g;
                if (c0xx817 != null && (c0xxaLIZ2 = c0xx817.LIZ()) != null && (strLIZ2 = c0xxaLIZ2.LIZ()) != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad9 = Lighten.load(strLIZ2);
                    lightenImageRequestBuilderLoad9.actualImageScaleType(ScaleType.CENTER_CROP);
                    lightenImageRequestBuilderLoad9.into((ISmartImageView) LJFF(R.id.j8w));
                    lightenImageRequestBuilderLoad9.display();
                }
                C0XX8 c0xx818 = this.g;
                if (c0xx818 != null && (c0xx9LIZJ2 = c0xx818.LIZJ()) != null && (strLIZ = c0xx9LIZJ2.LIZ()) != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad10 = Lighten.load(strLIZ);
                    lightenImageRequestBuilderLoad10.actualImageScaleType(ScaleType.CENTER_CROP);
                    lightenImageRequestBuilderLoad10.into((ISmartImageView) LJFF(R.id.j8t));
                    lightenImageRequestBuilderLoad10.display();
                }
            } else {
                ((TextView) LJFF(R.id.j85)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
                ((TextView) LJFF(R.id.j84)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
                C0XX8 c0xx819 = this.g;
                if (c0xx819 != null && (c0xxaLIZ = c0xx819.LIZ()) != null && (strLIZIZ2 = c0xxaLIZ.LIZIZ()) != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad11 = Lighten.load(strLIZIZ2);
                    lightenImageRequestBuilderLoad11.actualImageScaleType(ScaleType.CENTER_CROP);
                    lightenImageRequestBuilderLoad11.into((ISmartImageView) LJFF(R.id.j8w));
                    lightenImageRequestBuilderLoad11.display();
                }
                C0XX8 c0xx820 = this.g;
                if (c0xx820 != null && (c0xx9LIZJ = c0xx820.LIZJ()) != null && (strLIZIZ = c0xx9LIZJ.LIZIZ()) != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad12 = Lighten.load(strLIZIZ);
                    lightenImageRequestBuilderLoad12.actualImageScaleType(ScaleType.CENTER_CROP);
                    lightenImageRequestBuilderLoad12.into((ISmartImageView) LJFF(R.id.j8t));
                    lightenImageRequestBuilderLoad12.display();
                }
            }
        }
        IHomeBottomTabAbility bottomTabAbility4 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility4 != null && (viewModel = bottomTabAbility4.getViewModel()) != null && (mutableLiveData = viewModel.a) != null) {
            mutableLiveData.observe(getCContext().LIZ.requireActivity(), this.j);
        }
    }

    public final void setCardLayout(View view) {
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

    @Override // X.C0XX3, X.InterfaceC854330XWq
    public final void onClose(String enterMethod) {
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        super.onClose(enterMethod);
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.a) != null) {
            mutableLiveData.removeObserver(this.j);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0XX6(C0XX2 cContext) {
        Intrinsics.checkNotNullParameter(cContext, "cContext");
        Context contextRequireContext = cContext.LIZ.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        super(cContext, contextRequireContext);
        this.f = new LinkedHashMap();
        this.j = new AObjectS158S0100000_20(this, 140);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.con2.tem2.GridCardView", "com_ss_android_ugc_aweme_homepage_controller_templateui_GridCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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

    @Override // X.C0XXG
    public final void LIZIZ(C0XX8 data, Function0 function0) {
        String strLJIIJ;
        String strLJIIJ2;
        C0XX9 c0xx9LIZJ;
        String strLIZIZ;
        C0XXA c0xxaLIZ;
        String strLIZIZ2;
        C0XX9 c0xx9LIZJ2;
        String strLIZ;
        C0XXA c0xxaLIZ2;
        String strLIZ2;
        String strCurrentSelectTab;
        String strLJIIJ3;
        C0XXC c0xxc;
        C0XX8 c0xx8LJIILIIL;
        C0XX9 c0xx9LIZJ3;
        String strLIZIZ3;
        C0XXC c0xxc2;
        C0XX8 c0xx8LJIILIIL2;
        C0XXA c0xxaLIZ3;
        String strLIZIZ4;
        C0XXC c0xxc3;
        C0XX8 c0xx8LJIILIIL3;
        C0XX9 c0xx9LIZJ4;
        String strLIZ3;
        C0XXC c0xxc4;
        C0XX8 c0xx8LJIILIIL4;
        C0XXA c0xxaLIZ4;
        String strLIZ4;
        C0XXC c0xxc5;
        C0XX8 c0xx8LJIILIIL5;
        C0XXC c0xxc6;
        C0XX8 c0xx8LJIILIIL6;
        String strLJIIJ4;
        C0XXC c0xxc7;
        C0XX8 c0xx8LJIIL;
        C0XX9 c0xx9LIZJ5;
        String strLIZIZ5;
        C0XXC c0xxc8;
        C0XX8 c0xx8LJIIL2;
        C0XXA c0xxaLIZ5;
        String strLIZIZ6;
        C0XXC c0xxc9;
        C0XX8 c0xx8LJIIL3;
        C0XX9 c0xx9LIZJ6;
        String strLIZ5;
        C0XXC c0xxc10;
        C0XX8 c0xx8LJIIL4;
        C0XXA c0xxaLIZ6;
        String strLIZ6;
        C0XXC c0xxc11;
        C0XX8 c0xx8LJIIL5;
        C0XXC c0xxc12;
        C0XX8 c0xx8LJIIL6;
        Intrinsics.checkNotNullParameter(data, "data");
        this.g = data;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("card updateData data ");
        C0XX8 c0xx8 = this.g;
        String strLJIIIIZZ = null;
        if (c0xx8 != null) {
            strLJIIJ = c0xx8.LJIIJ();
        } else {
            strLJIIJ = null;
        }
        sb.append(strLJIIJ);
        StringBuilderCache.release(sb);
        C0XX8 c0xx82 = this.g;
        if (c0xx82 instanceof C0XXC) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentSelectTab = topTabAbility.currentSelectTab(true);
            } else {
                strCurrentSelectTab = null;
            }
            if (Intrinsics.areEqual(strCurrentSelectTab, "homepage_square")) {
                TextView textView = (TextView) LJFF(R.id.j85);
                C0XX8 c0xx83 = this.g;
                if ((c0xx83 instanceof C0XXC) && (c0xxc12 = (C0XXC) c0xx83) != null && (c0xx8LJIIL6 = c0xxc12.LJIIL()) != null) {
                    strLJIIJ4 = c0xx8LJIIL6.LJIIJ();
                } else {
                    strLJIIJ4 = null;
                }
                textView.setText(strLJIIJ4);
                TextView textView2 = (TextView) LJFF(R.id.j84);
                C0XX8 c0xx84 = this.g;
                if ((c0xx84 instanceof C0XXC) && (c0xxc11 = (C0XXC) c0xx84) != null && (c0xx8LJIIL5 = c0xxc11.LJIIL()) != null) {
                    strLJIIIIZZ = c0xx8LJIIL5.LJIIIIZZ();
                }
                textView2.setText(strLJIIIIZZ);
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null && bottomTabAbility.jg0()) {
                    ((TextView) LJFF(R.id.j85)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
                    ((TextView) LJFF(R.id.j84)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
                    C0XX8 c0xx85 = this.g;
                    if ((c0xx85 instanceof C0XXC) && (c0xxc10 = (C0XXC) c0xx85) != null && (c0xx8LJIIL4 = c0xxc10.LJIIL()) != null && (c0xxaLIZ6 = c0xx8LJIIL4.LIZ()) != null && (strLIZ6 = c0xxaLIZ6.LIZ()) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZ6);
                        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad.into((ISmartImageView) LJFF(R.id.j8w));
                        lightenImageRequestBuilderLoad.display();
                    }
                    C0XX8 c0xx86 = this.g;
                    if ((c0xx86 instanceof C0XXC) && (c0xxc9 = (C0XXC) c0xx86) != null && (c0xx8LJIIL3 = c0xxc9.LJIIL()) != null && (c0xx9LIZJ6 = c0xx8LJIIL3.LIZJ()) != null && (strLIZ5 = c0xx9LIZJ6.LIZ()) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(strLIZ5);
                        lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad2.into((ISmartImageView) LJFF(R.id.j8t));
                        lightenImageRequestBuilderLoad2.display();
                    }
                } else {
                    ((TextView) LJFF(R.id.j85)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
                    ((TextView) LJFF(R.id.j84)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
                    C0XX8 c0xx87 = this.g;
                    if ((c0xx87 instanceof C0XXC) && (c0xxc8 = (C0XXC) c0xx87) != null && (c0xx8LJIIL2 = c0xxc8.LJIIL()) != null && (c0xxaLIZ5 = c0xx8LJIIL2.LIZ()) != null && (strLIZIZ6 = c0xxaLIZ5.LIZIZ()) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(strLIZIZ6);
                        lightenImageRequestBuilderLoad3.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad3.into((ISmartImageView) LJFF(R.id.j8w));
                        lightenImageRequestBuilderLoad3.display();
                    }
                    C0XX8 c0xx88 = this.g;
                    if ((c0xx88 instanceof C0XXC) && (c0xxc7 = (C0XXC) c0xx88) != null && (c0xx8LJIIL = c0xxc7.LJIIL()) != null && (c0xx9LIZJ5 = c0xx8LJIIL.LIZJ()) != null && (strLIZIZ5 = c0xx9LIZJ5.LIZIZ()) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad4 = Lighten.load(strLIZIZ5);
                        lightenImageRequestBuilderLoad4.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad4.into((ISmartImageView) LJFF(R.id.j8t));
                        lightenImageRequestBuilderLoad4.display();
                    }
                }
            } else {
                TextView textView3 = (TextView) LJFF(R.id.j85);
                C0XX8 c0xx89 = this.g;
                if ((c0xx89 instanceof C0XXC) && (c0xxc6 = (C0XXC) c0xx89) != null && (c0xx8LJIILIIL6 = c0xxc6.LJIILIIL()) != null) {
                    strLJIIJ3 = c0xx8LJIILIIL6.LJIIJ();
                } else {
                    strLJIIJ3 = null;
                }
                textView3.setText(strLJIIJ3);
                TextView textView4 = (TextView) LJFF(R.id.j84);
                C0XX8 c0xx810 = this.g;
                if ((c0xx810 instanceof C0XXC) && (c0xxc5 = (C0XXC) c0xx810) != null && (c0xx8LJIILIIL5 = c0xxc5.LJIILIIL()) != null) {
                    strLJIIIIZZ = c0xx8LJIILIIL5.LJIIIIZZ();
                }
                textView4.setText(strLJIIIIZZ);
                IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility2 != null && bottomTabAbility2.jg0()) {
                    ((TextView) LJFF(R.id.j85)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
                    ((TextView) LJFF(R.id.j84)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
                    C0XX8 c0xx811 = this.g;
                    if ((c0xx811 instanceof C0XXC) && (c0xxc4 = (C0XXC) c0xx811) != null && (c0xx8LJIILIIL4 = c0xxc4.LJIILIIL()) != null && (c0xxaLIZ4 = c0xx8LJIILIIL4.LIZ()) != null && (strLIZ4 = c0xxaLIZ4.LIZ()) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad5 = Lighten.load(strLIZ4);
                        lightenImageRequestBuilderLoad5.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad5.into((ISmartImageView) LJFF(R.id.j8w));
                        lightenImageRequestBuilderLoad5.display();
                    }
                    C0XX8 c0xx812 = this.g;
                    if ((c0xx812 instanceof C0XXC) && (c0xxc3 = (C0XXC) c0xx812) != null && (c0xx8LJIILIIL3 = c0xxc3.LJIILIIL()) != null && (c0xx9LIZJ4 = c0xx8LJIILIIL3.LIZJ()) != null && (strLIZ3 = c0xx9LIZJ4.LIZ()) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad6 = Lighten.load(strLIZ3);
                        lightenImageRequestBuilderLoad6.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad6.into((ISmartImageView) LJFF(R.id.j8t));
                        lightenImageRequestBuilderLoad6.display();
                    }
                } else {
                    ((TextView) LJFF(R.id.j85)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
                    ((TextView) LJFF(R.id.j84)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
                    C0XX8 c0xx813 = this.g;
                    if ((c0xx813 instanceof C0XXC) && (c0xxc2 = (C0XXC) c0xx813) != null && (c0xx8LJIILIIL2 = c0xxc2.LJIILIIL()) != null && (c0xxaLIZ3 = c0xx8LJIILIIL2.LIZ()) != null && (strLIZIZ4 = c0xxaLIZ3.LIZIZ()) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad7 = Lighten.load(strLIZIZ4);
                        lightenImageRequestBuilderLoad7.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad7.into((ISmartImageView) LJFF(R.id.j8w));
                        lightenImageRequestBuilderLoad7.display();
                    }
                    C0XX8 c0xx814 = this.g;
                    if ((c0xx814 instanceof C0XXC) && (c0xxc = (C0XXC) c0xx814) != null && (c0xx8LJIILIIL = c0xxc.LJIILIIL()) != null && (c0xx9LIZJ3 = c0xx8LJIILIIL.LIZJ()) != null && (strLIZIZ3 = c0xx9LIZJ3.LIZIZ()) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad8 = Lighten.load(strLIZIZ3);
                        lightenImageRequestBuilderLoad8.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad8.into((ISmartImageView) LJFF(R.id.j8t));
                        lightenImageRequestBuilderLoad8.display();
                    }
                }
            }
        } else if (c0xx82 != null) {
            TextView textView5 = (TextView) LJFF(R.id.j85);
            C0XX8 c0xx815 = this.g;
            if (c0xx815 != null) {
                strLJIIJ2 = c0xx815.LJIIJ();
            } else {
                strLJIIJ2 = null;
            }
            textView5.setText(strLJIIJ2);
            TextView textView6 = (TextView) LJFF(R.id.j84);
            C0XX8 c0xx816 = this.g;
            if (c0xx816 != null) {
                strLJIIIIZZ = c0xx816.LJIIIIZZ();
            }
            textView6.setText(strLJIIIIZZ);
            IHomeBottomTabAbility bottomTabAbility3 = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility3 != null && bottomTabAbility3.jg0()) {
                ((TextView) LJFF(R.id.j85)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
                ((TextView) LJFF(R.id.j84)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
                C0XX8 c0xx817 = this.g;
                if (c0xx817 != null && (c0xxaLIZ2 = c0xx817.LIZ()) != null && (strLIZ2 = c0xxaLIZ2.LIZ()) != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad9 = Lighten.load(strLIZ2);
                    lightenImageRequestBuilderLoad9.actualImageScaleType(ScaleType.CENTER_CROP);
                    lightenImageRequestBuilderLoad9.into((ISmartImageView) LJFF(R.id.j8w));
                    lightenImageRequestBuilderLoad9.display();
                }
                C0XX8 c0xx818 = this.g;
                if (c0xx818 != null && (c0xx9LIZJ2 = c0xx818.LIZJ()) != null && (strLIZ = c0xx9LIZJ2.LIZ()) != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad10 = Lighten.load(strLIZ);
                    lightenImageRequestBuilderLoad10.actualImageScaleType(ScaleType.CENTER_CROP);
                    lightenImageRequestBuilderLoad10.into((ISmartImageView) LJFF(R.id.j8t));
                    lightenImageRequestBuilderLoad10.display();
                }
            } else {
                ((TextView) LJFF(R.id.j85)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
                ((TextView) LJFF(R.id.j84)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
                C0XX8 c0xx819 = this.g;
                if (c0xx819 != null && (c0xxaLIZ = c0xx819.LIZ()) != null && (strLIZIZ2 = c0xxaLIZ.LIZIZ()) != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad11 = Lighten.load(strLIZIZ2);
                    lightenImageRequestBuilderLoad11.actualImageScaleType(ScaleType.CENTER_CROP);
                    lightenImageRequestBuilderLoad11.into((ISmartImageView) LJFF(R.id.j8w));
                    lightenImageRequestBuilderLoad11.display();
                }
                C0XX8 c0xx820 = this.g;
                if (c0xx820 != null && (c0xx9LIZJ = c0xx820.LIZJ()) != null && (strLIZIZ = c0xx9LIZJ.LIZIZ()) != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad12 = Lighten.load(strLIZIZ);
                    lightenImageRequestBuilderLoad12.actualImageScaleType(ScaleType.CENTER_CROP);
                    lightenImageRequestBuilderLoad12.into((ISmartImageView) LJFF(R.id.j8t));
                    lightenImageRequestBuilderLoad12.display();
                }
            }
        }
        setClickable(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(this, 4525));
        if (function0 != null) {
            function0.invoke();
        }
    }
}
