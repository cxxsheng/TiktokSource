package X;

import Y.AConsumerS174S0000000_3;
import Y.AConsumerS91S0100000_3;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.recommenddialog.RecommendUserHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

/* renamed from: X.07PX, reason: invalid class name */
/* loaded from: classes34.dex */
public class C07PX extends C04YA {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f1251m = 0;
    public RecyclerView d;
    public HSImageView e;
    public C849740XEz f;
    public C2488309iI g;
    public DataCenter h;
    public TextView j;
    public Disposable l;
    public final CompositeDisposable c = new CompositeDisposable();
    public boolean k = true;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/official/feed/fragment/RecommendLiveFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RecommendLiveFragment";
    }

    @Override // X.C04YA, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a222";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ImageModel imageModel;
        super.onViewCreated(view, bundle);
        this.d = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wpk);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        this.e = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vm4);
        this.d.setLayoutManager(new LinearLayoutManager(getContext()));
        if (this.g == null) {
            return;
        }
        this.c.add(((IUserService) ServiceManager.getService(IUserService.class)).user().followStateChanged().subscribe(new AConsumerS91S0100000_3(this, 660), new AConsumerS174S0000000_3(31)));
        C2488309iI c2488309iI = this.g;
        if (c2488309iI != null) {
            int iIntValue = ((Integer) this.h.get("data_abs_bottom_to_video_height", (String) 0)).intValue();
            if (this.k) {
                ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
                layoutParams.height = C07PY.LIZ(this.g, iIntValue);
                layoutParams.width = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getView(), layoutParams);
            }
            this.j.setText(c2488309iI.c);
            HSImageView hSImageView = this.e;
            if (this.k) {
                imageModel = c2488309iI.d;
            } else {
                imageModel = c2488309iI.e;
            }
            ImageUtil.LJ(hSImageView, imageModel, 0);
        }
        DataCenter dataCenter = this.h;
        if (dataCenter != null) {
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_recommend_panel_show", C04SR.LIZ(dataCenter), Room.class);
        }
        this.c.add(RecommendUserHelper.LIZ(this.g).subscribe(new AConsumerS91S0100000_3(this, 659), new AConsumerS174S0000000_3(31)));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3bde, viewGroup, false);
    }
}
