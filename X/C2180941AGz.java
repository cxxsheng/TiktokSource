package X;

import Y.ACListenerS16S0200000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.fluent2.net.FluentRepository;
import com.bytedance.ies.fluent2.net.RequestType;
import com.bytedance.ies.fluent2.util.FluentExecutors;
import com.bytedance.ies.ugc.aweme.interest.album.list.repo.BaseRequestParam;
import com.bytedance.ies.ugc.aweme.interest.api.AlbumInfo;
import com.bytedance.ies.ugc.aweme.interest.api.GetAlbumListResponse;
import com.bytedance.ies.ugc.aweme.interest.api.InterestAlbumApi;
import com.bytedance.ies.ugc.aweme.interest.base.InterestBaseFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AGz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2180941AGz extends InterestBaseFragment {
    public RecyclerView g;
    public TextView h;
    public C2180391AEw<AlbumInfo, ?, ?> j;

    @Override // com.bytedance.ies.ugc.aweme.interest.base.InterestBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/interest/action/MultiActionAlbumFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.interest.base.InterestBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MultiActionAlbumFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        DmtTextView dmtTextView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Map params = (Map) this.f.getValue();
        Intrinsics.checkNotNullParameter(params, "params");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_enter_activity_album_group_page", (Map<String, String>) params, "com.bytedance.ies.ugc.aweme.interest.mob.InterestMobUtils", "com.bytedance.ies.ugc.aweme.interest.mob.InterestMobUtils", "mobEnterMultiAlbumPage", "(Ljava/util/Map;)V", "0");
        this.g = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l4y);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1k8_res_0x7f0ab381);
        View view2 = getView();
        String string = null;
        if (view2 != null && (dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.l5h)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS16S0200000_2(dmtTextView, this, 220));
        }
        RecyclerView recyclerView = this.g;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        }
        RecyclerView recyclerView2 = this.g;
        if (recyclerView2 != null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                string = arguments.getString("chat_group_id");
            }
            final BaseRequestParam baseRequestParam = new BaseRequestParam();
            baseRequestParam.count(12);
            baseRequestParam.add("chat_group_id", string);
            C2180391AEw<AlbumInfo, ?, ?> c2180391AEwLIZ = new C1AE9(this, new FluentRepository<AlbumInfo, GetAlbumListResponse, BaseRequestParam>(baseRequestParam) { // from class: X.0G5U
                public final BaseRequestParam LIZ;
                public final InterestAlbumApi LIZIZ;
                public long LIZJ;
                public final C0G5V LIZLLL;

                {
                    Intrinsics.checkNotNullParameter(baseRequestParam, "requestParam");
                    this.LIZ = baseRequestParam;
                    InterestAlbumApi.LIZ.getClass();
                    this.LIZIZ = C411820Fyb.LIZ();
                    this.LIZLLL = new C0G5V();
                }

                @Override // com.bytedance.ies.fluent2.net.FluentRepository
                public final List<AlbumInfo> convert(GetAlbumListResponse getAlbumListResponse) {
                    List<AlbumInfo> albumList;
                    GetAlbumListResponse getAlbumListResponse2 = getAlbumListResponse;
                    if (getAlbumListResponse2 != null && (albumList = getAlbumListResponse2.getAlbumList()) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : albumList) {
                            if (this.LIZLLL.LIZ(((AlbumInfo) obj).getAlbumId())) {
                                arrayList.add(obj);
                            }
                        }
                        return arrayList;
                    }
                    return null;
                }

                @Override // com.bytedance.ies.fluent2.net.FluentRepository
                public final GetAlbumListResponse onRequest(RequestType type, BaseRequestParam baseRequestParam2) {
                    BaseRequestParam param = baseRequestParam2;
                    Intrinsics.checkNotNullParameter(type, "type");
                    Intrinsics.checkNotNullParameter(param, "param");
                    return this.LIZIZ.getAlbumList(param).get();
                }

                /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
                
                    if (r5.getHasMore() == false) goto L12;
                 */
                @Override // com.bytedance.ies.fluent2.net.FluentRepository
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final com.bytedance.ies.ugc.aweme.interest.album.list.repo.BaseRequestParam requestParam(com.bytedance.ies.fluent2.net.RequestType r4, com.bytedance.ies.ugc.aweme.interest.api.GetAlbumListResponse r5) {
                    /*
                        r3 = this;
                        com.bytedance.ies.ugc.aweme.interest.api.GetAlbumListResponse r5 = (com.bytedance.ies.ugc.aweme.interest.api.GetAlbumListResponse) r5
                        java.lang.String r0 = "type"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                        int[] r1 = X.C0G6X.LIZ
                        int r0 = r4.ordinal()
                        r1 = r1[r0]
                        r0 = 1
                        if (r1 == r0) goto L38
                        r0 = 2
                        r2 = 0
                        if (r1 != r0) goto L2a
                        if (r5 == 0) goto L2b
                        java.lang.Long r0 = r5.getOffset()
                        if (r0 == 0) goto L24
                        long r0 = r0.longValue()
                        r3.LIZJ = r0
                    L24:
                        boolean r0 = r5.getHasMore()
                        if (r0 != 0) goto L2b
                    L2a:
                        return r2
                    L2b:
                        com.bytedance.ies.ugc.aweme.interest.album.list.repo.BaseRequestParam r2 = r3.LIZ
                        long r0 = r3.LIZJ
                        r2.offset(r0)
                        r0 = 12
                        r2.count(r0)
                        return r2
                    L38:
                        r0 = 0
                        r3.LIZJ = r0
                        com.bytedance.ies.ugc.aweme.interest.album.list.repo.BaseRequestParam r2 = r3.LIZ
                        r2.offset(r0)
                        return r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0G5U.requestParam(com.bytedance.ies.fluent2.net.RequestType, java.lang.Object):java.lang.Object");
                }
            }).LIZ(new ALambdaS930S0100000_46(this, 29)).LIZ(recyclerView2);
            c2180391AEwLIZ.LIZJ().LIZLLL((Executor) FluentExecutors.LIZIZ.getValue()).LJI(new C1AFQ() { // from class: X.1AH1
                @Override // X.C1AFQ
                public final void update(Object obj) {
                    TextView textView;
                    Object objLJIILJJIL;
                    if (obj instanceof C1ADH) {
                        C2180391AEw<AlbumInfo, ?, ?> c2180391AEw = this.LIZ.j;
                        if (c2180391AEw != null) {
                            objLJIILJJIL = c2180391AEw.LJIILJJIL();
                        } else {
                            objLJIILJJIL = null;
                        }
                        Intrinsics.checkNotNull(objLJIILJJIL, "null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.interest.api.GetAlbumListResponse");
                        Long totalAlbumCount = ((GetAlbumListResponse) objLJIILJJIL).getTotalAlbumCount();
                        TextView textView2 = this.LIZ.h;
                        if (textView2 != null) {
                            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114efb);
                            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                            String str = String.format(strLJFF, Arrays.copyOf(new Object[]{totalAlbumCount}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            textView2.setText(str);
                        }
                        TextView textView3 = this.LIZ.h;
                        if (textView3 != null) {
                            ViewExtensionsKt.LJIIIIZZ(textView3);
                            return;
                        }
                        return;
                    }
                    if ((obj instanceof C1ADF) || (textView = this.LIZ.h) == null) {
                        return;
                    }
                    ViewExtensionsKt.makeGone(textView);
                }
            });
            this.j = c2180391AEwLIZ;
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d262c, viewGroup, false);
    }
}
