package X;

import Y.AObserverS251S0100000_21;
import Y.AObserverS263S0100000_33;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.ml.video.format.abtest.LVideoFormatSchema;
import com.ss.android.ugc.aweme.ml.video.format.viewmodel.LVideoFormatViewModel;
import com.ss.android.ugc.aweme.ml.video.viewmodel.EpisodeMetaViewModel;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tpc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1684650tpc extends QPresenter {
    public Aweme a;
    public String b;
    public LVideoFormatViewModel c;

    public abstract void T();

    public abstract void V(String str, String str2);

    public abstract void W();

    public abstract long getCurrentPosition();

    public final HunterContainerView U() {
        return (HunterContainerView) getQuery().find(R.id.p_e_res_0x7f0a6c1a).view();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        U().destroy();
        W();
        this.b = null;
    }

    public final void Y(C952780anB c952780anB) {
        Map<String, String> mapEmptyMap;
        if (c952780anB.LIZJ != null && !C1693090u3E.LJII(this.a)) {
            this.b = c952780anB.LIZ;
            LVideoFormatViewModel lVideoFormatViewModel = this.c;
            if (lVideoFormatViewModel == null || (mapEmptyMap = lVideoFormatViewModel.a) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("init_data", MapsKt__MapsKt.hashMapOf(TuplesKt.to("metric", new JSONObject(mapEmptyMap)), TuplesKt.to("widget_list", c952780anB.LIZJ))));
            HunterContainerView hunterContainerViewU = U();
            Uri uri = Uri.parse((String) LVideoFormatSchema.LIZ.getValue());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            HunterContainerView.bind$default(hunterContainerViewU, uri, new HunterDynamicData(null, null, null, null, null, null, mapMutableMapOf, null, 959), null, null, 12, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        Aweme landscapeAweme;
        boolean z;
        final LVideoFormatViewModel lVideoFormatViewModelLIZ;
        QLiveData<C952780anB> qLiveData;
        C952780anB value;
        QLiveData<C952780anB> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        if (qModel instanceof InterfaceC1684670tpe) {
            landscapeAweme = ((InterfaceC1684670tpe) qModel).LIZ();
        } else if (!(qModel instanceof C0YX2)) {
            return;
        } else {
            landscapeAweme = ((C0YX2) qModel).getLandscapeAweme();
        }
        this.a = landscapeAweme;
        String str = this.b;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            this.b = null;
            U().destroy();
            LVideoFormatViewModel lVideoFormatViewModel = this.c;
            if (lVideoFormatViewModel != null && (qLiveData3 = lVideoFormatViewModel.b) != null) {
                qLiveData3.setValue(Boolean.FALSE);
            }
        }
        if (C1695730u7U.LJJIIZ(landscapeAweme)) {
            Fragment fragment = getQContext().getUiManager().getFragment();
            if (fragment != null && fragment.getActivity() != null && this.c == null && (lVideoFormatViewModelLIZ = LVideoFormatViewModel.Companion.LIZ(fragment)) != null) {
                this.c = lVideoFormatViewModelLIZ;
                EpisodeMetaViewModel episodeMetaViewModelLIZ = EpisodeMetaViewModel.Companion.LIZ(fragment);
                if (episodeMetaViewModelLIZ != null && (qLiveData2 = episodeMetaViewModelLIZ.b) != null) {
                    qLiveData2.observe(fragment, new AObserverS263S0100000_33(this, 0));
                }
                EpisodeMetaViewModel episodeMetaViewModelLIZ2 = EpisodeMetaViewModel.Companion.LIZ(fragment);
                if (episodeMetaViewModelLIZ2 != null && (qLiveData = episodeMetaViewModelLIZ2.b) != null && (value = qLiveData.getValue()) != null && Intrinsics.areEqual(value.LIZ, C1695730u7U.LJIJJLI(this.a))) {
                    Y(value);
                }
                U().registerListener("lvShowBizComponent", new JsEventSubscriber() { // from class: X.08vZ
                    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                        XReadableMap params = jsEvent.getParams();
                        if (params != null) {
                            if (params.getBoolean("show")) {
                                LVideoFormatViewModel lVideoFormatViewModel2 = this.a.c;
                                if (lVideoFormatViewModel2 != null && !lVideoFormatViewModel2.c) {
                                    lVideoFormatViewModel2.b.setValue(Boolean.TRUE);
                                    return;
                                }
                                return;
                            }
                            lVideoFormatViewModelLIZ.b.setValue(Boolean.FALSE);
                        }
                    }
                });
                U().registerListener("openFormatPanel", new JsEventSubscriber() { // from class: X.0tpd
                    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                        String string;
                        String string2;
                        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                        XReadableMap params = jsEvent.getParams();
                        if (params == null || (string = params.getString(MiPushMessage.KEY_TITLE)) == null) {
                            string = "";
                        }
                        XReadableMap params2 = jsEvent.getParams();
                        if (params2 != null && (string2 = params2.getString("link")) != null) {
                            this.a.V(string, string2);
                        }
                    }
                });
                lVideoFormatViewModelLIZ.b.observe(fragment, new AObserverS263S0100000_33(this, 1));
                lVideoFormatViewModelLIZ.d.observe(fragment, new AObserverS251S0100000_21(this, 0));
            }
            T();
            return;
        }
        W();
    }

    public final void X(Long l, String action) {
        long currentPosition;
        Intrinsics.checkNotNullParameter(action, "action");
        String str = this.b;
        if (str != null && str.length() != 0) {
            if (l != null) {
                currentPosition = l.longValue();
            } else {
                currentPosition = getCurrentPosition();
            }
            U().LJIIZILJ("lv_player_play_callback", FormatExtensionKtKt.toJSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("action", action), TuplesKt.to("value", String.valueOf(currentPosition)))));
        }
    }
}
