package X;

import Y.ACListenerS40S0100000_2;
import Y.AConsumerS115S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.MatchShareApi;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.vs.model.MatchShareParam;
import com.bytedance.android.livesdk.vs.model.PublishParam;
import com.bytedance.android.livesdk.vs.model.SearchPanelParam;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.match.CollectionItem;
import com.bytedance.android.livesdkapi.depend.model.match.CollectionResponseData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import io.reactivex.Observable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s62, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1617950s62 extends C1302750jte {
    public static final /* synthetic */ int h = 0;
    public MatchShareParam c = new MatchShareParam("", "", "", new ArrayList(), new VideoViewParams(0, 0, 0, 0.0f), null, null, 0, "", null, 0, new PublishParam("", "", 4, 0), "", new HashMap(), false, 0);
    public View d;
    public View e;
    public LiveVerticalViewPager f;
    public C1617960s63 g;

    @Override // X.C1302750jte, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/portrait/PortraitShareFragment";
    }

    @Override // X.C1302750jte, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PortraitShareFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1617960s63 c1617960s63 = this.g;
        if (c1617960s63 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectVideoAdapter");
            c1617960s63 = null;
        }
        Iterator it = ((LinkedHashMap) c1617960s63.f).entrySet().iterator();
        while (it.hasNext()) {
            C1618030s6A c1618030s6A = (C1618030s6A) ((Map.Entry) it.next()).getValue();
            SimpleMediaView simpleMediaView = c1618030s6A.LIZJ;
            if (simpleMediaView != null) {
                simpleMediaView.setAsyncRelease(true);
            }
            SimpleMediaView simpleMediaView2 = c1618030s6A.LIZJ;
            if (simpleMediaView2 != null) {
                simpleMediaView2.release();
            }
        }
    }

    @Override // X.C1302750jte, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C1617960s63 c1617960s63 = this.g;
        if (c1617960s63 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectVideoAdapter");
            c1617960s63 = null;
        }
        C1618030s6A c1618030s6A = (C1618030s6A) ((LinkedHashMap) c1617960s63.f).get(Integer.valueOf(c1617960s63.i));
        if (c1618030s6A != null) {
            c1618030s6A.LIZ(true);
        }
    }

    @Override // X.C1302750jte, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        C1617960s63 c1617960s63 = this.g;
        if (c1617960s63 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectVideoAdapter");
            c1617960s63 = null;
        }
        C1618030s6A c1618030s6A = (C1618030s6A) ((LinkedHashMap) c1617960s63.f).get(Integer.valueOf(c1617960s63.i));
        if (c1618030s6A != null) {
            c1618030s6A.LIZIZ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        if (C1618010s68.LIZ.getValue().booleanValue() || getArguments() == null) {
            return;
        }
        try {
            Type type = new TypeToken<MatchShareParam>() { // from class: X.0s60
            }.getType();
            Gson gson = GsonHelper.get();
            Bundle arguments = getArguments();
            if (arguments != null) {
                string = arguments.getString("MATCH_PARAMS");
            } else {
                string = null;
            }
            MatchShareParam matchShareParam = (MatchShareParam) gson.fromJson(string, type);
            if (matchShareParam != null) {
                this.c = matchShareParam;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.por.por5", "oc", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("match_live_share", e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws IllegalAccessException, IllegalArgumentException {
        String str;
        String string;
        Episode episode;
        String str2;
        IRoom room;
        SearchPanelParam searchPanelParam;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = this.d;
        List<CollectionItem> list = null;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._1hn_res_0x7f0ab2f3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (LiveVerticalViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view3 = this.d;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._1g6_res_0x7f0ab2de);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 478));
        Context context = getContext();
        if (context != null && (activity = getActivity()) != null) {
            LiveVerticalViewPager liveVerticalViewPager = this.f;
            if (liveVerticalViewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewList");
                liveVerticalViewPager = null;
            }
            this.g = new C1617960s63(activity, context, liveVerticalViewPager);
        }
        LiveVerticalViewPager liveVerticalViewPager2 = this.f;
        if (liveVerticalViewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewList");
            liveVerticalViewPager2 = null;
        }
        liveVerticalViewPager2.setOffscreenPageLimit(1);
        LiveVerticalViewPager liveVerticalViewPager3 = this.f;
        if (liveVerticalViewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewList");
            liveVerticalViewPager3 = null;
        }
        C1617960s63 c1617960s63 = this.g;
        if (c1617960s63 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectVideoAdapter");
            c1617960s63 = null;
        }
        liveVerticalViewPager3.setAdapter(c1617960s63);
        C1617960s63 c1617960s632 = this.g;
        if (c1617960s632 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectVideoAdapter");
            c1617960s632 = null;
        }
        MatchShareParam matchShareParam = this.c;
        if (matchShareParam != null) {
            c1617960s632.h = matchShareParam;
            c1617960s632.notifyDataSetChanged();
        } else {
            c1617960s632.getClass();
        }
        LiveVerticalViewPager liveVerticalViewPager4 = this.f;
        if (liveVerticalViewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewList");
            liveVerticalViewPager4 = null;
        }
        C1617960s63 c1617960s633 = this.g;
        if (c1617960s633 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectVideoAdapter");
            c1617960s633 = null;
        }
        MatchShareParam matchShareParam2 = this.c;
        if (matchShareParam2 != null) {
            str = matchShareParam2.b;
        } else {
            str = null;
        }
        List<CollectionItem> list2 = c1617960s633.h.d;
        int i = 0;
        if (list2 != null) {
            Iterator<T> it = list2.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (Intrinsics.areEqual(((CollectionItem) it.next()).getCollectionId(), str)) {
                    i = i2;
                    break;
                }
                i2++;
            }
        }
        liveVerticalViewPager4.setCurrentItem(i);
        MatchShareParam matchShareParam3 = this.c;
        if (matchShareParam3 != null && (searchPanelParam = matchShareParam3.j) != null) {
            list = searchPanelParam.b;
        }
        if (!CollectionUtils.isEmpty(list)) {
            MatchShareApi matchShareApi = (MatchShareApi) LiveClient.get().getService(MatchShareApi.class);
            MatchShareParam matchShareParam4 = this.c;
            String str3 = "";
            if (matchShareParam4 == null || (room = matchShareParam4.getRoom()) == null || (string = Long.valueOf(room.getRoomId()).toString()) == null) {
                string = "";
            }
            MatchShareParam matchShareParam5 = this.c;
            if (matchShareParam5 != null && (episode = matchShareParam5.g) != null && (str2 = episode.idStr) != null) {
                str3 = str2;
            }
            Observable<C941030aUE<CollectionResponseData>> collectionList = matchShareApi.getCollectionList(string, str3);
            if (collectionList != null) {
                collectionList.subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS916S0100000_32(this, 58), 8), new AConsumerS115S0100000_28((Function1) AFLambdaS356S0000000_4.get$arr$(73), 8));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4368, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
