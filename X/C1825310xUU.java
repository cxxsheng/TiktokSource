package X;

import Y.ACListenerS40S0100000_2;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0xUU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1825310xUU implements InterfaceC1825340xUX<C1369710lde, Fragment> {
    @Override // X.InterfaceC1825340xUX
    public InterfaceC1826730xWm<Fragment> LIZIZ(int i, C0RSW requiredDependency, C1825260xUP optionalDependency, RecyclerView.RecycledViewPool viewPool) {
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        Intrinsics.checkNotNullParameter(viewPool, "viewPool");
        StickerCategoryFragment stickerCategoryFragment = new StickerCategoryFragment();
        stickerCategoryFragment.setData(i, requiredDependency, optionalDependency, viewPool);
        return stickerCategoryFragment;
    }

    @Override // X.InterfaceC1825340xUX
    public final C1369710lde LIZ(FragmentActivity activity, EffectCategoryModel model, TabLayout tabLayout, Function0 onClick) {
        boolean zOptBoolean;
        List<String> url_list;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        C1369710lde c1369710ldeLIZ = C1369720ldf.LIZ(activity);
        String extra = model.getExtra();
        if (extra != null && !StringsKt__StringsKt.isBlank(extra)) {
            zOptBoolean = new JSONObject(extra).optBoolean("is_show_icon_only");
        } else {
            zOptBoolean = false;
        }
        UrlModel icon_selected = model.getIcon_selected();
        if (icon_selected != null) {
            url_list = icon_selected.getUrl_list();
        } else {
            url_list = null;
        }
        if (!C410370FwG.LIZ(url_list)) {
            com.ss.android.ugc.aweme.base.model.UrlModel urlModel = new com.ss.android.ugc.aweme.base.model.UrlModel();
            urlModel.setUrlList(url_list);
            c1369710ldeLIZ.setImage(urlModel);
        } else {
            c1369710ldeLIZ.setImageVisibility(false);
        }
        if (zOptBoolean) {
            c1369710ldeLIZ.setTextVisibility(false);
        } else {
            c1369710ldeLIZ.setText(model.getName());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1369710ldeLIZ, new ACListenerS40S0100000_2(onClick, 4071));
        return c1369710ldeLIZ;
    }
}
