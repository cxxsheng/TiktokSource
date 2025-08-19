package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.fluent2.net.FluentRepository;
import com.bytedance.ies.fluent2.net.RequestType;
import com.bytedance.ies.ugc.aweme.interest.album.list.repo.BaseRequestParam;
import com.bytedance.ies.ugc.aweme.interest.api.ActivityInnerVideoResponse;
import com.bytedance.ies.ugc.aweme.interest.api.InterestAlbumApi;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.1AH0, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AH0 extends AmeBaseFragment {
    public RecyclerView c;
    public TextView d;
    public C2180391AEw<Aweme, ?, ?> e;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/interest/album/list/InterestAwemeFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InterestAwemeFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        final String str;
        C2180391AEw<Aweme, ?, ?> c2180391AEw;
        Aweme awemeLIZIZ;
        C2180391AEw<Aweme, ?, ?> c2180391AEw2;
        int iLJIIIZ;
        C2180391AEw<Aweme, ?, ?> c2180391AEw3;
        C1AF4<Aweme> c1af4BeginTransaction;
        Aweme aweme;
        Aweme awemeLIZIZ2;
        C2180391AEw<Aweme, ?, ?> c2180391AEw4;
        int iLJIIIZ2;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        RecyclerView.LayoutManager layoutManager = null;
        if (i != 2) {
            if (i == 21) {
                Object obj = event.LIZIZ;
                if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null) {
                    final String aid = aweme.getAid();
                    C2180391AEw<Aweme, ?, ?> c2180391AEw5 = this.e;
                    if (c2180391AEw5 != null && (awemeLIZIZ2 = c2180391AEw5.LIZIZ(new Function1<Aweme, Boolean>() { // from class: com.bytedance.ies.ugc.aweme.interest.album.list.InterestAwemeFragment$findAwemePosByAid$item$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(Aweme aweme2) {
                            Aweme it = aweme2;
                            Intrinsics.checkNotNullParameter(it, "it");
                            return Boolean.valueOf(TextUtils.equals(it.getAid(), aid));
                        }
                    })) != null && (c2180391AEw4 = this.e) != null && (iLJIIIZ2 = c2180391AEw4.LJIIIZ(awemeLIZIZ2)) > 0) {
                        RecyclerView recyclerView = this.c;
                        if (recyclerView != null) {
                            layoutManager = recyclerView.getLayoutManager();
                        }
                        if (layoutManager instanceof GridLayoutManager) {
                            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(iLJIIIZ2, 0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        Object obj2 = event.LIZIZ;
        if (!(obj2 instanceof String) || (str = (String) obj2) == null || (c2180391AEw = this.e) == null || (awemeLIZIZ = c2180391AEw.LIZIZ(new Function1<Aweme, Boolean>() { // from class: com.bytedance.ies.ugc.aweme.interest.album.list.InterestAwemeFragment$findAwemePosByAid$item$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Aweme aweme2) {
                Aweme it = aweme2;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(TextUtils.equals(it.getAid(), str));
            }
        })) == null || (c2180391AEw2 = this.e) == null || (iLJIIIZ = c2180391AEw2.LJIIIZ(awemeLIZIZ)) <= 0 || (c2180391AEw3 = this.e) == null || (c1af4BeginTransaction = c2180391AEw3.beginTransaction()) == null) {
            return;
        }
        c1af4BeginTransaction.delete(iLJIIIZ, 1);
        c1af4BeginTransaction.LIZJ(null);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l40);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_subtitle);
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        }
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(new C0NQ7(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 1.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        }
        RecyclerView recyclerView3 = this.c;
        if (recyclerView3 != null) {
            Bundle arguments = getArguments();
            String string2 = null;
            if (arguments != null) {
                string = arguments.getString("album_id");
            } else {
                string = null;
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                string2 = arguments2.getString("activity_id");
            }
            final BaseRequestParam baseRequestParam = new BaseRequestParam();
            baseRequestParam.count(9);
            baseRequestParam.add("album_id", string);
            baseRequestParam.add("activity_id", string2);
            this.e = new C1AE9(this, new FluentRepository<Aweme, ActivityInnerVideoResponse, BaseRequestParam>(baseRequestParam) { // from class: X.0G5T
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
                public final List<Aweme> convert(ActivityInnerVideoResponse activityInnerVideoResponse) {
                    List<Aweme> awemeList;
                    ActivityInnerVideoResponse activityInnerVideoResponse2 = activityInnerVideoResponse;
                    if (activityInnerVideoResponse2 != null && (awemeList = activityInnerVideoResponse2.getAwemeList()) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : awemeList) {
                            if (this.LIZLLL.LIZ(((Aweme) obj).getAid())) {
                                arrayList.add(obj);
                            }
                        }
                        return arrayList;
                    }
                    return null;
                }

                @Override // com.bytedance.ies.fluent2.net.FluentRepository
                public final ActivityInnerVideoResponse onRequest(RequestType type, BaseRequestParam baseRequestParam2) {
                    BaseRequestParam param = baseRequestParam2;
                    Intrinsics.checkNotNullParameter(type, "type");
                    Intrinsics.checkNotNullParameter(param, "param");
                    return this.LIZIZ.getActivityAwemeList(param).get();
                }

                /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
                
                    if (r5.getHasMore() == false) goto L9;
                 */
                @Override // com.bytedance.ies.fluent2.net.FluentRepository
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final com.bytedance.ies.ugc.aweme.interest.album.list.repo.BaseRequestParam requestParam(com.bytedance.ies.fluent2.net.RequestType r4, com.bytedance.ies.ugc.aweme.interest.api.ActivityInnerVideoResponse r5) {
                    /*
                        r3 = this;
                        com.bytedance.ies.ugc.aweme.interest.api.ActivityInnerVideoResponse r5 = (com.bytedance.ies.ugc.aweme.interest.api.ActivityInnerVideoResponse) r5
                        java.lang.String r0 = "type"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                        int[] r1 = X.C0G6Y.LIZ
                        int r0 = r4.ordinal()
                        r1 = r1[r0]
                        r0 = 1
                        if (r1 == r0) goto L32
                        r0 = 2
                        r2 = 0
                        if (r1 != r0) goto L24
                        if (r5 == 0) goto L25
                        long r0 = r5.getOffset()
                        r3.LIZJ = r0
                        boolean r0 = r5.getHasMore()
                        if (r0 != 0) goto L25
                    L24:
                        return r2
                    L25:
                        com.bytedance.ies.ugc.aweme.interest.album.list.repo.BaseRequestParam r2 = r3.LIZ
                        long r0 = r3.LIZJ
                        r2.offset(r0)
                        r0 = 12
                        r2.count(r0)
                        return r2
                    L32:
                        r0 = 0
                        r3.LIZJ = r0
                        com.bytedance.ies.ugc.aweme.interest.album.list.repo.BaseRequestParam r2 = r3.LIZ
                        r2.offset(r0)
                        return r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0G5T.requestParam(com.bytedance.ies.fluent2.net.RequestType, java.lang.Object):java.lang.Object");
                }
            }).LIZ(new ALambdaS930S0100000_46(this, 31)).LIZ(recyclerView3);
        }
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3533, viewGroup, false);
    }
}
