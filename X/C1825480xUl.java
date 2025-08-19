package X;

import Y.ACListenerS40S0100000_2;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Optional;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Required;
import com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericCategoryView;
import com.ss.android.ugc.aweme.sticker.generic.view.page.fragment.GenericEffectCategoryFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0xUl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1825480xUl implements IGenericCategoryView<C1369710lde, Fragment> {
    public static void LIZJ(GenericEffectCategoryModel model, C1369710lde styleTabItemView) {
        boolean zOptBoolean;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(styleTabItemView, "styleTabItemView");
        String str = model.LJ;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            zOptBoolean = new JSONObject(str).optBoolean("is_show_icon_only");
        } else {
            zOptBoolean = false;
        }
        String str2 = model.LIZLLL;
        if (str2 != null) {
            if (str2.length() == 0) {
                styleTabItemView.setImageVisibility(false);
            } else {
                styleTabItemView.setImage(str2);
            }
        }
        if (zOptBoolean) {
            styleTabItemView.setTextVisibility(false);
        } else {
            styleTabItemView.setText(model.getName());
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericCategoryView
    public InterfaceC1826720xWl<Fragment> LIZIZ(int i, GenericEffectDependency$Required requiredDependency, GenericEffectDependency$Optional optionalDependency, RecyclerView.RecycledViewPool viewPool) {
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        Intrinsics.checkNotNullParameter(viewPool, "viewPool");
        GenericEffectCategoryFragment genericEffectCategoryFragment = new GenericEffectCategoryFragment();
        genericEffectCategoryFragment.EV(i, requiredDependency, optionalDependency, viewPool);
        return genericEffectCategoryFragment;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericCategoryView
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public C1369710lde LIZ(FragmentActivity activity, GenericEffectCategoryModel model, TabLayout tabLayout, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        C1369710lde c1369710ldeLIZ = C1369720ldf.LIZ(activity);
        LIZJ(model, c1369710ldeLIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1369710ldeLIZ, new ACListenerS40S0100000_2(onClick, 4046));
        return c1369710ldeLIZ;
    }
}
