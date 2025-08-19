package X;

import Y.ACListenerS18S0200000_4;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.162l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207524162l extends JediSimpleViewHolder<C05PK> {
    public final View a;
    public final InterfaceC207525162m b;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C207524162l(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = PoiCreateInstanceImpl.LJJJJIZL().LJJIZ(view, SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(TokenCert.Companion.with("bpea-poi_collect_list_item_view_holder_get_distance_from_cache")));
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(C05PK c05pk) {
        boolean z;
        Activity activity;
        Intent intent;
        String stringExtra;
        boolean z2;
        Activity activity2;
        Intent intent2;
        String stringExtra2;
        C05PK item = c05pk;
        Intrinsics.checkNotNullParameter(item, "item");
        Object obj = item.LIZIZ;
        if (obj instanceof C207527162o) {
            String str = "nearby";
            String str2 = "";
            if (((C207527162o) obj).LIZJ() == 1) {
                SimplePoiInfoStruct simplePoiInfoStructLJI = ((C207527162o) item.LIZIZ).LJI();
                if (simplePoiInfoStructLJI != null) {
                    this.b.LIZ(simplePoiInfoStructLJI);
                    Context context = this.itemView.getContext();
                    if ((context instanceof Activity) && (activity2 = (Activity) context) != null && (intent2 = activity2.getIntent()) != null && (stringExtra2 = intent2.getStringExtra("enter_from")) != null) {
                        str2 = stringExtra2;
                    }
                    String poiId = simplePoiInfoStructLJI.getPoiId();
                    if (((C05PK) getItem()).LIZ == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    String strLIZIZ = C1067770dme.LIZIZ(1);
                    EventMapBuilder eventMapBuilderLIZ = C1067770dme.LIZ("poi", "collection_poi");
                    eventMapBuilderLIZ.appendParam("poi_id", poiId);
                    if (!z2) {
                        str = "all";
                    }
                    eventMapBuilderLIZ.appendParam("sub_type", str);
                    eventMapBuilderLIZ.appendParam("previous_enter_from", str2);
                    eventMapBuilderLIZ.appendParam("enter_from", "collection_poi");
                    eventMapBuilderLIZ.appendParam("enter_method", "click_full_list");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(strLIZIZ, eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "onPoiItemAction", "(ILjava/lang/String;ZLjava/lang/String;)V", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS18S0200000_4(this, simplePoiInfoStructLJI, 129));
                    return;
                }
                return;
            }
            AnonymousClass1633 anonymousClass1633LJIIIZ = ((C207527162o) item.LIZIZ).LJIIIZ();
            if (anonymousClass1633LJIIIZ == null) {
                return;
            }
            this.b.LIZIZ(anonymousClass1633LJIIIZ);
            Context context2 = this.itemView.getContext();
            if ((context2 instanceof Activity) && (activity = (Activity) context2) != null && (intent = activity.getIntent()) != null && (stringExtra = intent.getStringExtra("enter_from")) != null) {
                str2 = stringExtra;
            }
            String strLIZIZ2 = anonymousClass1633LJIIIZ.LIZIZ();
            if (((C05PK) getItem()).LIZ == 0) {
                z = true;
            } else {
                z = false;
            }
            String strLJFF = anonymousClass1633LJIIIZ.LJFF();
            String strLJIIIIZZ = anonymousClass1633LJIIIZ.LJIIIIZZ();
            String strLIZIZ3 = C1067770dme.LIZIZ(1);
            EventMapBuilder eventMapBuilderLIZ2 = C1067770dme.LIZ("poi", "collection_poi");
            eventMapBuilderLIZ2.appendParam("poi_id", strLIZIZ2);
            if (!z) {
                str = "all";
            }
            eventMapBuilderLIZ2.appendParam("sub_type", str);
            eventMapBuilderLIZ2.appendParam("product_id", strLJFF);
            eventMapBuilderLIZ2.appendParam("supplier_id", strLJIIIIZZ);
            eventMapBuilderLIZ2.appendParam("previous_enter_from", str2);
            eventMapBuilderLIZ2.appendParam("enter_from", "collection_poi");
            eventMapBuilderLIZ2.appendParam("enter_method", "click_full_list");
            TrackerAttributionWrapper.mobClickHelperOnEventV3(strLIZIZ3, eventMapBuilderLIZ2.builder(), "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "onPoiSpuItemAction", "(ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS18S0200000_4(this, anonymousClass1633LJIIIZ, 130));
        }
    }
}
