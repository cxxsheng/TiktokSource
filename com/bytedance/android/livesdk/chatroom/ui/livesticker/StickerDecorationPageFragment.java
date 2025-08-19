package com.bytedance.android.livesdk.chatroom.ui.livesticker;

import X.C1480460oWH;
import X.C1634230sWI;
import X.C2359291HGy;
import X.C296730BdM;
import X.C296800BdT;
import X.InterfaceC918970Zue;
import Y.AConsumerS94S0100000_6;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class StickerDecorationPageFragment extends Fragment implements SceneInterface {
    public static final /* synthetic */ int k = 0;
    public DataCenter d;
    public C1480460oWH g;
    public C296730BdM h;
    public Disposable j;
    public Map<Integer, View> c = new LinkedHashMap();
    public StickerDecorationType e = StickerDecorationType.TEXT_STICKER;
    public String f = "";

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/ui/livesticker/StickerDecorationPageFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "StickerDecorationPageFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        String str;
        String str2;
        super.setUserVisibleHint(z);
        if (getUserVisibleHint()) {
            DataCenter dataCenter = this.d;
            String pageTitle = this.f;
            Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
            if (dataCenter != null && DataCenterExtensionsKt.isBroadcastAudio(dataCenter)) {
                str = "voice_live";
            } else {
                str = "video_live";
            }
            C2359291HGy.LIZLLL().sendLog("pm_live_prop_tab_change", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("event_page", "live_take_detail"), TuplesKt.to("tab", pageTitle), TuplesKt.to("live_type", str)), Room.class);
            if (this.e.getType() == StickerDecorationType.IMAGE_STICKER.getType()) {
                str2 = "picture_prop_tab_show";
            } else {
                str2 = "character_prop_tab_show";
            }
            C2359291HGy.LIZLLL().sendLog(str2, null, Room.class);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        List<RoomDecoration> arrayList;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.h = new C296730BdM(this.e);
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.c).get(Integer.valueOf(R.id.y3k));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view2 = getView();
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.y3k)) != null) {
                this.c.put(Integer.valueOf(R.id.y3k), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
        }
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.h);
        }
        if (this.e == StickerDecorationType.TEXT_STICKER) {
            C1480460oWH c1480460oWH = this.g;
            if (c1480460oWH == null || (arrayList = c1480460oWH.LJIIIIZZ()) == null) {
                arrayList = new ArrayList<>();
            }
        } else {
            C1480460oWH c1480460oWH2 = this.g;
            if (c1480460oWH2 == null || (arrayList = c1480460oWH2.LJI()) == null) {
                arrayList = new ArrayList<>();
            }
        }
        C296730BdM c296730BdM = this.h;
        if (c296730BdM != null) {
            ((ArrayList) c296730BdM.b).clear();
            ((ArrayList) c296730BdM.b).addAll(arrayList);
            c296730BdM.notifyDataSetChanged();
        }
        this.j = ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C296800BdT.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 555), 317));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (viewGroup == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d417e, viewGroup, false);
    }
}
