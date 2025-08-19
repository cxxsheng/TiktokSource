package X;

import Y.ACListenerS41S0300000_44;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.mannor_data.model.AdData;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.18zB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21505418zB implements InterfaceC877700YOn {
    public final C21505818zF LIZ;
    public final String LIZIZ;
    public View LIZJ;
    public final Context LIZLLL;

    @Override // X.InterfaceC877700YOn
    public final View realView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String title;
        InterfaceC21504618z3 interfaceC21504618z3LJ;
        String source;
        TextView textView;
        float fFloatValue;
        ViewGroup viewGroup;
        String data;
        JSONObject jSONObjectOptJSONObject;
        TextView textView2;
        InterfaceC21504618z3 interfaceC21504618z3LJ2;
        View view = this.LIZJ;
        if (view != null) {
            return view;
        }
        ViewGroup viewGroup2 = null;
        if (this.LIZLLL == null) {
            return null;
        }
        InterfaceC21506818zP interfaceC21506818zPLIZJ = this.LIZ.LIZJ(this.LIZIZ);
        if (interfaceC21506818zPLIZJ != null && (interfaceC21504618z3LJ2 = this.LIZ.LJ(this.LIZIZ)) != null) {
            interfaceC21504618z3LJ2.LJIIIIZZ(interfaceC21506818zPLIZJ);
        }
        RelativeLayout relativeLayout = new RelativeLayout(this.LIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new ViewGroup.LayoutParams(-1, -2));
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZLLL), R.layout.__res_0x7f0d23ab, relativeLayout, false);
        C21505518zC c21505518zC = new C21505518zC();
        View viewRealView = realView();
        if (viewRealView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRealView, new ACListenerS41S0300000_44(viewRealView, this, c21505518zC, 6));
        }
        View viewRealView2 = realView();
        if (viewRealView2 == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRealView2, R.id.r6y);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(LIZIZ(null, "#FFFFFF"));
        }
        int iLIZ = (int) C04BY.LIZ(this.LIZLLL, 16.0f);
        int iLIZ2 = (int) C04BY.LIZ(this.LIZLLL, 16.0f);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(iLIZ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingTop(), iLIZ2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingBottom());
        }
        AdData adData = this.LIZ.LIZIZ;
        if (adData == null) {
            title = null;
        } else {
            title = adData.getTitle();
        }
        if (title != null && !TextUtils.isEmpty(title)) {
            View viewRealView3 = realView();
            if (viewRealView3 == null) {
                textView2 = null;
            } else {
                textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRealView3, R.id.tv_title);
            }
            if (textView2 != null) {
                textView2.setTextSize(0, C04BY.LIZ(this.LIZLLL, 18.0f));
            }
            if (textView2 != null) {
                textView2.setTextColor(LIZIZ(null, "#1F2129"));
            }
            if (textView2 != null) {
                textView2.setText(title);
            }
        }
        try {
            ComponentData componentData = (ComponentData) ((LinkedHashMap) this.LIZ.LJI).get(this.LIZIZ);
            if (componentData == null || (data = componentData.getData()) == null) {
                data = "";
            }
            JSONArray jSONArrayOptJSONArray = new JSONObject(data).optJSONArray("image_list");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0 && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                LIZ(Integer.valueOf(jSONObjectOptJSONObject.optInt("width", OpenOptimizeTakePhotoMaxH.OPTION_H)), Integer.valueOf(jSONObjectOptJSONObject.optInt("height", OpenOptimizeTakePhotoMaxW.OPTION_W)), jSONObjectOptJSONObject.optString("url"), c21505518zC);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.man1.com3.largepicture.MannorLargePictureComponentView", "onViewInitializeInner", "java/lang/Exception", ProfileManager.VERSION);
            InterfaceC21506818zP interfaceC21506818zPLIZJ2 = this.LIZ.LIZJ(this.LIZIZ);
            if (interfaceC21506818zPLIZJ2 != null && (interfaceC21504618z3LJ = this.LIZ.LJ(this.LIZIZ)) != null) {
                interfaceC21504618z3LJ.LIZJ(interfaceC21506818zPLIZJ2, 143901, 1, "image display fail", new JSONObject());
            }
        }
        View view2 = c21505518zC.LIZ;
        if (view2 != null) {
            LIZJ(view2);
            View viewRealView4 = realView();
            if (viewRealView4 == null) {
                viewGroup = null;
            } else {
                viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRealView4, R.id.it8);
            }
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            if (viewGroup != null) {
                viewGroup.addView(view2);
            }
        }
        AdData adData2 = this.LIZ.LIZIZ;
        if (adData2 == null) {
            source = null;
        } else {
            source = adData2.getSource();
        }
        if (source != null && !TextUtils.isEmpty(source)) {
            View viewRealView5 = realView();
            if (viewRealView5 == null) {
                textView = null;
            } else {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRealView5, R.id._1l1_res_0x7f0ab3a3);
            }
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (textView != null) {
                textView.setText(source);
            }
            if (textView != null) {
                Float f = c21505518zC.LIZLLL;
                if (f == null) {
                    fFloatValue = C04BY.LIZ(this.LIZLLL, 12.0f);
                } else {
                    fFloatValue = f.floatValue();
                }
                textView.setTextSize(0, fFloatValue);
            }
            if (textView != null) {
                textView.setTextColor(LIZIZ(c21505518zC.LJ, "#979AA8"));
            }
        }
        View view3 = c21505518zC.LIZIZ;
        if (view3 != null) {
            LIZJ(view3);
            View viewRealView6 = realView();
            if (viewRealView6 != null) {
                viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRealView6, R.id.ix_);
            }
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            if (viewGroup2 != null) {
                viewGroup2.addView(view3);
            }
        }
        return this.LIZJ;
    }

    public static void LIZJ(View view) {
        if (view != null && (view.getParent() instanceof ViewManager)) {
            ViewParent parent = view.getParent();
            if (parent != null) {
                ((ViewManager) parent).removeView(view);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewManager");
        }
    }

    public static int LIZIZ(String str, String str2) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.man1.com3.largepicture.MannorLargePictureComponentView", "getOrDefaultColor", "java/lang/Exception", ProfileManager.VERSION);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
        }
    }

    @Override // X.InterfaceC877700YOn
    public final void sendEvent(String eventName, Object obj) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (Intrinsics.areEqual(eventName, "mannor.onViewShow")) {
            C21503518ys c21503518ys = C21503518ys.LIZ;
            C21505818zF c21505818zF = this.LIZ;
            View viewRealView = realView();
            String str = this.LIZIZ;
            JSONObject jSONObject = new JSONObject();
            c21503518ys.getClass();
            C21503518ys.LIZJ(c21505818zF, viewRealView, str, "default", "show", jSONObject);
            C21503518ys.LIZIZ(this.LIZ, "show");
        }
    }

    public C21505418zB(C21505818zF mannorContextHolder, ComponentData componentData, String type) {
        Intrinsics.checkNotNullParameter(mannorContextHolder, "mannorContextHolder");
        Intrinsics.checkNotNullParameter(componentData, "componentData");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = mannorContextHolder;
        this.LIZIZ = type;
        this.LIZLLL = mannorContextHolder.LIZ;
    }

    public final void LIZ(Integer num, Integer num2, String str, C21505518zC c21505518zC) {
        float fFloatValue;
        float fFloatValue2;
        SimpleDraweeView simpleDraweeView;
        ViewGroup.LayoutParams layoutParams;
        if (num == null) {
            return;
        }
        num.intValue();
        if (num2 == null) {
            return;
        }
        num2.intValue();
        if (str == null) {
            return;
        }
        Float f = c21505518zC.LJFF;
        if (f == null) {
            fFloatValue = C04BY.LIZ(this.LIZLLL, 16.0f);
        } else {
            fFloatValue = f.floatValue();
        }
        Float f2 = c21505518zC.LJI;
        if (f2 == null) {
            fFloatValue2 = C04BY.LIZ(this.LIZLLL, 16.0f);
        } else {
            fFloatValue2 = f2.floatValue();
        }
        View viewRealView = realView();
        ImageView imageView = null;
        if (viewRealView == null) {
            simpleDraweeView = null;
        } else {
            simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRealView, R.id.y10);
        }
        View viewRealView2 = realView();
        if (viewRealView2 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRealView2, R.id.y11);
        }
        int iLIZIZ = (C04BY.LIZIZ(this.LIZLLL) - ((int) fFloatValue)) - ((int) fFloatValue2);
        int i = (int) (iLIZIZ * 0.5625f);
        if (i > iLIZIZ) {
            i = iLIZIZ;
        }
        if (i <= 0) {
            return;
        }
        if (simpleDraweeView != null && (layoutParams = simpleDraweeView.getLayoutParams()) != null) {
            layoutParams.width = iLIZIZ;
            layoutParams.height = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams);
        }
        if ((num2.intValue() * 1.0f) / num.intValue() > 0.5625f) {
            int iIntValue = (int) (((num.intValue() * 1.0f) * i) / num2.intValue());
            if (imageView != null) {
                imageView.setVisibility(0);
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = iIntValue;
                    layoutParams2.height = i;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
                    return;
                }
                return;
            }
            return;
        }
        C677490Qb2.LIZ(simpleDraweeView, str);
    }
}
