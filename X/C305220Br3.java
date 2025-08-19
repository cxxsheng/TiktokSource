package X;

import Y.ACListenerS43S0100000_6;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.official.feed.DLiveApi;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.0Br3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C305220Br3 extends C04YA {
    public static final /* synthetic */ int g = 0;
    public RecyclerView c;
    public LoadingStatusView d;
    public C310170Bz2 e;
    public final CompositeDisposable f = new CompositeDisposable();

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/official/feed/fragment/ActivityFeedFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ActivityFeedFragment";
    }

    @Override // X.C04YA, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a200";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f.clear();
        C310170Bz2 c310170Bz2 = this.e;
        if (c310170Bz2 != null) {
            ((C0XEP) c310170Bz2.b).LIZIZ(Room.class);
        }
    }

    public final void fetchData() {
        this.d.setVisibility(0);
        this.d.LIZLLL();
        C1713006gX.LIZLLL().getClass();
        Observable<R> map = ((DLiveApi) LiveClient.get().getService(DLiveApi.class)).feed().map(new AFunctionS440S0100000_6(this, 42));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.f.add(map.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6(this, 419), new AConsumerS94S0100000_6(this, 420)));
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wl3);
        this.c = recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        this.c.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0BLF
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect rect, View view2, RecyclerView recyclerView2, RecyclerView.State state) {
                int i;
                int iLIZ = (int) C1752906my.LIZ(view2.getContext(), 1.5f);
                if (view2.getVisibility() == 0) {
                    i = iLIZ;
                } else {
                    i = 0;
                }
                rect.set(iLIZ, i, iLIZ, iLIZ);
            }
        });
        LoadingStatusView loadingStatusView = (LoadingStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        this.d = loadingStatusView;
        C07IB c07ibLIZ = C07IB.LIZ(getContext());
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d4297, (ViewGroup) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS43S0100000_6(this, 639));
        c07ibLIZ.LIZLLL = viewInflate;
        c07ibLIZ.LIZIZ = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d41f4, (ViewGroup) null);
        loadingStatusView.setBuilder(c07ibLIZ);
        this.d.LIZLLL();
        this.d.setVisibility(0);
        fetchData();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3ba5, viewGroup, false);
    }
}
