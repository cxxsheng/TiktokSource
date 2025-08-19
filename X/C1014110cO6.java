package X;

import Y.AObjectS157S0100000_19;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiDCardService;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cO6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1014110cO6 extends FeedBottomBtnTemplatePresenter {
    public Fragment A;
    public int B;

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1014110cO6(IFeedBottomBtnAbility ability) {
        super(ability);
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.B = 1;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.LJJJI(fragment);
        this.A = fragment;
        ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).Y4.observe(fragment, new AObjectS157S0100000_19(this, 118));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0076 A[PHI: r5
      0x0076: PHI (r5v3 java.lang.String) = (r5v0 java.lang.String), (r5v4 java.lang.String) binds: [B:37:0x0074, B:35:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086 A[PHI: r5
      0x0086: PHI (r5v1 java.lang.String) = 
      (r5v0 java.lang.String)
      (r5v3 java.lang.String)
      (r5v3 java.lang.String)
      (r5v3 java.lang.String)
      (r5v3 java.lang.String)
     binds: [B:37:0x0074, B:39:0x0078, B:41:0x007c, B:43:0x0080, B:45:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJZ(com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.TriggerStrategy r8) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1014110cO6.LJJJZ(com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.TriggerStrategy):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter
    public final void LJJJJLI(View view, C20273214Ed config) {
        String str;
        Fragment fragment;
        String aid;
        String str2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        String string = config.LIZ.schema;
        String str3 = "";
        if (C1012560cLb.LIZJ(LJJIJLIJ())) {
            str = "click_location_detail";
        } else if (C1012560cLb.LIZIZ(LJJIJLIJ())) {
            str = "click_groupbuy_detail";
        } else {
            str = "";
        }
        String str4 = this.h;
        if (!TextUtils.isEmpty(string)) {
            try {
                Uri uri = Uri.parse(string);
                HashMap<String, String> map = new HashMap<>();
                if (C1012560cLb.LIZIZ(LJJIJLIJ())) {
                    if (str4 == null) {
                        str2 = "";
                    } else {
                        str2 = str4;
                    }
                    map.put("detail_enter_page", str2);
                    map.put("detail_enter_method", "click_groupbuy_detail");
                }
                String strLJJLJLI = PoiServiceImpl.LLJJJJLIIL().LJJLJLI(map);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("trace_session_id", strLJJLJLI);
                if (str4 == null) {
                    str4 = "";
                }
                linkedHashMap.put("enter_from", str4);
                linkedHashMap.put("enter_method", str);
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null && (aid = awemeLJJIJLIJ.getAid()) != null) {
                    str3 = aid;
                }
                linkedHashMap.put("group_id", str3);
                Intrinsics.checkNotNull(uri);
                string = C5798027t.LIZ(uri, linkedHashMap).toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.dc.hor.bot41.poi235", "opsc", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (!TextUtils.isEmpty(string) && (fragment = this.A) != null) {
                SmartRouter.buildRoute(fragment.getContext(), string).open();
            }
        }
        IPoiDCardService iPoiDCardServiceLJIJ = DCardServiceImpl.LJIJ();
        if (iPoiDCardServiceLJIJ != null) {
            iPoiDCardServiceLJIJ.LJIIIZ(LJJIJLIJ(), Integer.valueOf(this.B), this.h, "detail_button", null);
        }
    }
}
