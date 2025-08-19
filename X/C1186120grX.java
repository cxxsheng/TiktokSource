package X;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.tab.header.AiTabStyleConfig;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.keyword.SearchEditTextViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatButtonClickEvent;
import com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchResultTabClickMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0grX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1186120grX extends AbstractC1175840gax {
    public final int LIZLLL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public View LJ;
    public C1186100grV LJFF;
    public final C1186130grY LJI;
    public TextView LJII;

    @Override // X.AbstractC1175840gax
    public final InterfaceC1176180gbV LIZJ() {
        TextView textView = this.LJII;
        if (textView != null) {
            return new C1178360gf1(textView);
        }
        return null;
    }

    public C1186120grX() {
        C1186130grY c1186130grY = AiTabStyleConfig.LIZ;
        this.LJI = (C1186130grY) AiTabStyleConfig.LIZIZ.getValue();
    }

    @Override // X.AbstractC1175840gax
    public final void LJ() {
        FragmentActivity fragmentActivity;
        C1186100grV c1186100grV;
        C1175860gaz c1175860gaz = this.LIZJ;
        if (c1175860gaz != null && (fragmentActivity = c1175860gaz.LIZ) != null) {
            if (fragmentActivity.isFinishing()) {
                c1186100grV = null;
            } else {
                c1186100grV = (C1186100grV) ViewModelProviders.of(fragmentActivity).get(Reflection.getOrCreateKotlinClass(C1186100grV.class));
            }
            this.LJFF = c1186100grV;
        }
    }

    @Override // X.AbstractC1175840gax
    public final void LJFF() {
        DmtTabLayout dmtTabLayout;
        DmtTabLayout.Tab tabAt;
        int i;
        int measuredWidth;
        View view;
        ViewGroup.LayoutParams layoutParams;
        C1175860gaz c1175860gaz = this.LIZJ;
        if (c1175860gaz != null && (dmtTabLayout = c1175860gaz.LIZJ) != null && (tabAt = dmtTabLayout.getTabAt(0)) != null) {
            C2235411CUm c2235411CUm = tabAt.LJII;
            if (c2235411CUm != null && (layoutParams = c2235411CUm.getLayoutParams()) != null) {
                i = layoutParams.width;
            } else {
                i = 0;
            }
            View customView = tabAt.getCustomView();
            if (customView != null) {
                measuredWidth = customView.getMeasuredWidth();
            } else {
                measuredWidth = 0;
            }
            int i2 = (i - measuredWidth) / 2;
            if (i2 > 0 && (view = this.LJ) != null) {
                view.setPadding(this.LIZLLL, 0, i2, 0);
            }
        }
    }

    @Override // X.AbstractC1175840gax
    public final void LJI() {
        String str;
        C1186100grV c1186100grV = this.LJFF;
        FragmentActivity fragmentActivity = null;
        if (c1186100grV != null) {
            str = c1186100grV.a;
        } else {
            str = null;
        }
        if (ILiveSplitEnterRoomUtils.Utils.INSTANCE.isNotNullOrEmpty(str)) {
            C1175860gaz c1175860gaz = this.LIZJ;
            if (c1175860gaz != null) {
                fragmentActivity = c1175860gaz.LIZ;
            }
            SmartRouter.buildRoute(fragmentActivity, str).open();
            return;
        }
        super.LJI();
    }

    @Override // X.AbstractC1175840gax
    public final View LIZIZ() throws Throwable {
        FragmentActivity fragmentActivity;
        String strLIZIZ;
        TextView textView;
        C1175860gaz c1175860gaz = this.LIZJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = null;
        if (c1175860gaz != null && (fragmentActivity = c1175860gaz.LIZ) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragmentActivity), R.layout.__res_0x7f0d0216, null, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(-2, -1));
            this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            this.LJII = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.acj);
            String strLIZJ = this.LJI.LIZJ();
            if (strLIZJ != null && (textView = this.LJII) != null) {
                textView.setText(strLIZJ);
                textView.setContentDescription(strLIZJ);
            }
            final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.aci);
            if (imageView != null) {
                if (C0Z8X.LIZ(imageView.getContext())) {
                    strLIZIZ = this.LJI.LIZ();
                } else {
                    strLIZIZ = this.LJI.LIZIZ();
                }
                if (strLIZIZ != null) {
                    Lighten.load(strLIZIZ).loadBitmap(new C1190740gyz() { // from class: X.0gj5
                        @Override // X.C1190740gyz, com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(Bitmap bitmap) {
                            if (bitmap != null) {
                                imageView.setImageBitmap(bitmap);
                            }
                        }
                    });
                }
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.AbstractC1175840gax
    public final void LIZLLL() {
        FragmentActivity fragmentActivity;
        String enterSearchFrom;
        String groupId;
        String str;
        FragmentActivity fragmentActivity2;
        SearchEditTextViewModel searchEditTextViewModel;
        NextLiveData<String> nextLiveDataYk1;
        FragmentActivity fragmentActivity3;
        C1175860gaz c1175860gaz = this.LIZJ;
        String value = null;
        if (c1175860gaz != null) {
            fragmentActivity = c1175860gaz.LIZ;
        } else {
            fragmentActivity = null;
        }
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(fragmentActivity).a;
        AiChatButtonClickEvent aiChatButtonClickEvent = new AiChatButtonClickEvent();
        if (searchEnterParam != null) {
            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
        } else {
            enterSearchFrom = null;
        }
        aiChatButtonClickEvent.LJJIJIIJI(enterSearchFrom);
        if (searchEnterParam != null) {
            groupId = searchEnterParam.getGroupId();
        } else {
            groupId = null;
        }
        aiChatButtonClickEvent.LJJIJIL(groupId);
        aiChatButtonClickEvent.LJLJL("search_result_page");
        aiChatButtonClickEvent.post();
        C1175860gaz c1175860gaz2 = this.LIZJ;
        if (c1175860gaz2 != null && (fragmentActivity3 = c1175860gaz2.LIZ) != null) {
            str = C888640Ymp.LIZ(fragmentActivity3).b;
        } else {
            str = null;
        }
        C1175860gaz c1175860gaz3 = this.LIZJ;
        if (c1175860gaz3 != null && (fragmentActivity2 = c1175860gaz3.LIZ) != null && (searchEditTextViewModel = (SearchEditTextViewModel) ViewModelProviders.of(fragmentActivity2).get(SearchEditTextViewModel.class)) != null && (nextLiveDataYk1 = searchEditTextViewModel.Yk1()) != null) {
            value = nextLiveDataYk1.getValue();
        }
        SearchResultTabClickMobEvent searchResultTabClickMobEvent = new SearchResultTabClickMobEvent();
        searchResultTabClickMobEvent.LJJI("click_search_subtab", "ai");
        searchResultTabClickMobEvent.LJJZ(value);
        searchResultTabClickMobEvent.LJJI("from_search_subtab", str);
        searchResultTabClickMobEvent.post();
    }

    @Override // X.AbstractC1175840gax
    public final Bundle LIZ() {
        String value;
        String str;
        FragmentActivity fragmentActivity;
        String groupId;
        String string;
        String str2;
        C1175860gaz c1175860gaz;
        FragmentActivity fragmentActivity2;
        List<TabFeedModel> listM9;
        TabFeedModel tabFeedModel;
        String str3;
        FragmentActivity fragmentActivity3;
        C888790Yn4 c888790Yn4;
        JsonArray jsonArrayYk1;
        FragmentActivity fragmentActivity4;
        SearchEditTextViewModel searchEditTextViewModel;
        NextLiveData<String> nextLiveDataYk1;
        Bundle bundle = new Bundle();
        C1175860gaz c1175860gaz2 = this.LIZJ;
        C1189230gwY c1189230gwY = null;
        if (c1175860gaz2 != null && (fragmentActivity4 = c1175860gaz2.LIZ) != null && (searchEditTextViewModel = (SearchEditTextViewModel) ViewModelProviders.of(fragmentActivity4).get(SearchEditTextViewModel.class)) != null && (nextLiveDataYk1 = searchEditTextViewModel.Yk1()) != null && (value = nextLiveDataYk1.getValue()) != null) {
            bundle.putString("search_keyword", value);
            str = "click_ai_button";
            bundle.putString("enter_method", "click_ai_button");
        } else {
            value = null;
            str = null;
        }
        C1175860gaz c1175860gaz3 = this.LIZJ;
        if (c1175860gaz3 != null) {
            fragmentActivity = c1175860gaz3.LIZ;
        } else {
            fragmentActivity = null;
        }
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(fragmentActivity).a;
        if (searchEnterParam != null) {
            groupId = searchEnterParam.getGroupId();
        } else {
            groupId = null;
        }
        bundle.putString("group_id", groupId);
        bundle.putString("enter_from", "ai_tab_icon");
        C1175860gaz c1175860gaz4 = this.LIZJ;
        if (c1175860gaz4 != null && (fragmentActivity3 = c1175860gaz4.LIZ) != null && (c888790Yn4 = (C888790Yn4) ViewModelProviders.of(fragmentActivity3).get(C888790Yn4.class)) != null && (jsonArrayYk1 = c888790Yn4.Yk1("general")) != null && jsonArrayYk1.size() > 0) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("impression_log", jsonArrayYk1.toString());
            string = jsonObject.toString();
            bundle.putString("client_server_extra", string);
        } else {
            string = null;
        }
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        String str4 = "";
        if (iSearchCommonMobParamProviderLIZ == null || (c1175860gaz = this.LIZJ) == null || (fragmentActivity2 = c1175860gaz.LIZ) == null || (listM9 = C1163990gHq.LIZ(fragmentActivity2).m9()) == null || (tabFeedModel = (TabFeedModel) CollectionsKt___CollectionsKt.firstOrNull((List) listM9)) == null || (str3 = tabFeedModel.tabType) == null) {
            str2 = "";
        } else {
            str2 = iSearchCommonMobParamProviderLIZ.getMobParamByTabType(str3).LIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(value);
        sb.append(str);
        sb.append(str2);
        bundle.putString("search_dedup_key", StringBuilderCache.release(sb));
        if (C3269018m.LIZ) {
            if (value == null) {
                SearchTool.LIZJ("search_keyword is null");
                value = "";
            }
            if (C099T.LIZ()) {
                C1201850hGu.a.getClass();
                boolean zBl1 = C1201850hGu.bl1();
                SearchAiDeepThinkConfigSettings.LIZ.getClass();
                String strLJI = SearchAiDeepThinkConfigSettings.LIZ().LJI();
                if (strLJI != null) {
                    str4 = strLJI;
                }
                c1189230gwY = new C1189230gwY(zBl1, str4, C1201850hGu.al1());
            }
            bundle.putInt("pre_request_token", C1196940h8z.LIZ(new C1189250gwa(0, value, str, "ai_tab_icon", string, null, false, null, null, null, c1189230gwY, null, 3041), false));
        }
        return bundle;
    }
}
