package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* renamed from: X.0ker, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332020ker extends DetailAwemeListFragment {

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ int f3218X = 0;

    /* renamed from: O, reason: collision with root package name */
    public String f3219O;
    public String P;
    public String Q;
    public String R;
    public UrlModel S;
    public Integer T;
    public boolean U;
    public Boolean V;
    public String W;

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.AbstractC1330810kcu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/movie/view/MovieDetailAwemeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.AbstractC1330810kcu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MovieDetailAwemeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.InterfaceC869940Xxl
    public final /* bridge */ /* synthetic */ void LJFF(RecyclerView.ViewHolder viewHolder) throws JSONException {
        LJFF((AbstractC1331410kds) viewHolder);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onEvent(C1332030kes event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        if (str != null && str.equals(this.Q)) {
            this.U = event.LIZIZ;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    /* renamed from: KV */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(X.AbstractC1331410kds<?> r6) throws org.json.JSONException {
        /*
            r5 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            super.LJFF(r6)
            T r4 = r6.a
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = (com.ss.android.ugc.aweme.feed.model.Aweme) r4
            java.lang.Boolean r3 = r5.V
            java.lang.Integer r2 = r5.T
            if (r2 == 0) goto L3c
            int r0 = r2.intValue()
            if (r0 == 0) goto L3c
            int r1 = r2.intValue()
            r0 = 1
            if (r1 != r0) goto L28
            java.lang.String r2 = "jianying_mv"
        L21:
            java.lang.String r1 = "jianying_mv_page"
            r0 = 0
            X.C1339010kq8.LJ(r1, r0, r4, r3, r2)
            return
        L28:
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto L32
            java.lang.String r2 = "ai_upload"
            goto L21
        L32:
            int r1 = r2.intValue()
            r0 = 3
            if (r1 != r0) goto L3c
            java.lang.String r2 = "smart_mv"
            goto L21
        L3c:
            java.lang.String r2 = "mv"
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1332020ker.LJFF(X.0kds):void");
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final SmartRoute wV(C1331750keQ c1331750keQ, Aweme aweme) {
        String stringExtra;
        Intent intent;
        SmartRoute smartRouteWV = super.wV(c1331750keQ, aweme);
        String str = this.f3219O;
        if (str != null) {
            smartRouteWV.withParam("feed_data_movie_group_id", str);
            smartRouteWV.withParam("from_group_id", this.f3219O);
        }
        smartRouteWV.withParam("mv_id", this.Q);
        smartRouteWV.withParam("mv_type", this.T);
        smartRouteWV.withParam("mv_name", this.P);
        smartRouteWV.withParam("mv_icon", (Serializable) this.S);
        smartRouteWV.withParam("mv_collect", this.U);
        smartRouteWV.withParam("mv_loki_id", this.R);
        smartRouteWV.withParam("extra_is_note", Boolean.valueOf(AwemeUtilKt.isFromNotes(aweme)));
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            stringExtra = intent.getStringExtra("shoot_enter_mv_detail_method");
        } else {
            stringExtra = null;
        }
        if (!TextUtils.isEmpty(stringExtra)) {
            smartRouteWV.withParam("shoot_enter_mv_detail_method", stringExtra);
        }
        smartRouteWV.withParam("extra_features_json", this.W);
        Intrinsics.checkNotNull(smartRouteWV);
        return smartRouteWV;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.InterfaceC1477705jg
    public final void onClick(View view, Aweme aweme, String str) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (!NetworkUtils.isNetworkAvailable(contextRequireContext) && Intrinsics.areEqual(this.V, Boolean.TRUE)) {
            DmtToast.makeNeutralToast(requireContext(), R.string.__res_0x7f116154).show();
        } else {
            super.onClick(view, aweme, str);
        }
    }
}
