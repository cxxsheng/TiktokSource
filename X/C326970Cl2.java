package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Cl2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326970Cl2 extends AbstractC333690Cvs implements InterfaceC327190ClO {
    public final Context c;
    public final AnchorV4VM d;
    public final ViewGroup e;
    public final View f;
    public final View g;
    public C326980Cl3 h;
    public IECLiveHybridComponent i;
    public String j;

    @Override // X.AbstractC333690Cvs, X.InterfaceC333860Cw9
    public final void onDestroy() {
        clearDisposable();
        IECLiveHybridComponent iECLiveHybridComponent = this.i;
        if (iECLiveHybridComponent != null) {
            iECLiveHybridComponent.release();
        }
    }

    @Override // X.InterfaceC327190ClO
    public final void LJI(String str) {
        if (this.h != null && str != null && !Intrinsics.areEqual(this.j, str)) {
            IECLiveHybridComponent iECLiveHybridComponent = this.i;
            if (iECLiveHybridComponent != null) {
                JSONObject jSONObject = new JSONObject();
                KtSafeMethodExtensionKt.safePut(jSONObject, "identifier", this.d.c);
                KtSafeMethodExtensionKt.safePut(jSONObject, "current_section", str);
                iECLiveHybridComponent.sendJsEvent("pdp_page_scroll", jSONObject);
            }
            this.j = str;
        }
    }

    @Override // X.InterfaceC327190ClO
    public final void LJJII(C326980Cl3 c326980Cl3) {
        String str;
        Lifecycle lifecycle;
        View hybridView;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Integer num;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int iIntValue;
        Integer num2;
        int iLIZIZ;
        int iLIZIZ2;
        ComponentActivity componentActivity;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        if (c326980Cl3 == null) {
            return;
        }
        if (!c326980Cl3.LIZLLL) {
            if (this.h != null) {
                ViewGroup viewGroup = this.e;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
                View view = this.f;
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams) == null) {
                        marginLayoutParams4 = new ViewGroup.MarginLayoutParams(-2, -2);
                    }
                    marginLayoutParams4.bottomMargin = C357840Dtj.LIZIZ(44) + C357840Dtj.LIZIZ(86);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams4);
                }
                View view2 = this.g;
                if (view2 != null) {
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2) == null) {
                        marginLayoutParams3 = new ViewGroup.MarginLayoutParams(-2, -2);
                    }
                    marginLayoutParams3.bottomMargin = C357840Dtj.LIZIZ(140) + C357840Dtj.LIZIZ(86);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams3);
                }
            }
            this.h = null;
            return;
        }
        this.h = c326980Cl3;
        if (this.c != null && (str = c326980Cl3.LIZ) != null) {
            IECLiveHybridComponent iECLiveHybridComponent = this.i;
            if (iECLiveHybridComponent != null) {
                iECLiveHybridComponent.renderTemplate(str, null);
                return;
            }
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.appendQueryParameter("identifier", this.d.c);
            Context context = this.c;
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ECLiveHybridUtil.HybridType hybridType = ECLiveHybridUtil.HybridType.LYNX;
            if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
                lifecycle = componentActivity.getLifecycle();
            } else {
                lifecycle = null;
            }
            IECLiveHybridComponent iECLiveHybridComponentCreateLiveHybridComponent = ECLiveHybridUtil.createLiveHybridComponent(context, string, null, null, null, hybridType, lifecycle, true, false, null, null);
            this.i = iECLiveHybridComponentCreateLiveHybridComponent;
            if (iECLiveHybridComponentCreateLiveHybridComponent != null && (hybridView = iECLiveHybridComponentCreateLiveHybridComponent.getHybridView()) != null) {
                ViewGroup viewGroup2 = this.e;
                if (viewGroup2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                }
                ViewGroup viewGroup3 = this.e;
                int iIntValue2 = 0;
                if (viewGroup3 != null) {
                    Integer num3 = c326980Cl3.LIZJ;
                    if (num3 != null) {
                        iLIZIZ = C357840Dtj.LIZIZ(num3);
                    } else {
                        iLIZIZ = 0;
                    }
                    Integer num4 = c326980Cl3.LIZIZ;
                    if (num4 != null) {
                        iLIZIZ2 = C357840Dtj.LIZIZ(num4);
                    } else {
                        iLIZIZ2 = 0;
                    }
                    viewGroup3.addView(hybridView, new LinearLayout.LayoutParams(iLIZIZ, iLIZIZ2));
                }
                if (this.h == null) {
                    return;
                }
                ViewGroup viewGroup4 = this.e;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(0);
                }
                View view3 = this.f;
                if (view3 != null) {
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    if (!(layoutParams3 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) == null) {
                        marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-2, -2);
                    }
                    int iLIZIZ3 = C357840Dtj.LIZIZ(68);
                    C326980Cl3 c326980Cl32 = this.h;
                    if (c326980Cl32 != null && (num2 = c326980Cl32.LIZIZ) != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    marginLayoutParams2.bottomMargin = iLIZIZ3 + C357840Dtj.LIZIZ(Integer.valueOf(iIntValue)) + C357840Dtj.LIZIZ(86);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams2);
                }
                View view4 = this.g;
                if (view4 == null) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                if (!(layoutParams4 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) == null) {
                    marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                }
                int iLIZIZ4 = C357840Dtj.LIZIZ(148);
                C326980Cl3 c326980Cl33 = this.h;
                if (c326980Cl33 != null && (num = c326980Cl33.LIZIZ) != null) {
                    iIntValue2 = num.intValue();
                }
                marginLayoutParams.bottomMargin = iLIZIZ4 + C357840Dtj.LIZIZ(Integer.valueOf(iIntValue2)) + C357840Dtj.LIZIZ(86);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams);
                return;
            }
            ViewGroup viewGroup5 = this.e;
            if (viewGroup5 == null) {
                return;
            }
            viewGroup5.setVisibility(8);
        }
    }

    public C326970Cl2(Context context, AnchorV4VM anchorV4VM, ViewGroup viewGroup, View view, View view2) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.c = context;
        this.d = anchorV4VM;
        this.e = viewGroup;
        this.f = view;
        this.g = view2;
    }
}
