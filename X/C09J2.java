package X;

import X.C09J1;
import Y.ACListenerS3S0400000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.dux.banner.BannerViewHolder;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.09J2, reason: invalid class name */
/* loaded from: classes45.dex */
public abstract class C09J2<D extends C09J1> extends BannerViewHolder {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f1322m = 0;
    public final Fragment h;
    public final C09HI i;
    public final C1689230tx0 j;
    public final View k;
    public D l;

    public void k2(D data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00fc  */
    @Override // com.bytedance.dux.banner.BannerViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSelect() {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C09J2.onSelect():void");
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, com.ss.android.ugc.aweme.lvideo.EntItemStruct] */
    @Override // com.bytedance.dux.banner.BannerViewHolder
    public void onBind(BannerData data) {
        D d;
        Intrinsics.checkNotNullParameter(data, "data");
        if ((data instanceof C09J1) && (d = (D) data) != null) {
            this.l = d;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = ((C09J1) data).getBlockItem();
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS3S0400000_4(itemView, objectRef, data, this, 15));
        }
    }

    public final void j2(String eventName, Map<String, String> extra) {
        int i;
        String groupIdForMob;
        String str;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(extra, "extra");
        D d = this.l;
        if (d == null) {
            return;
        }
        EntItemStruct blockItem = d.getBlockItem();
        int currentPosition = getCurrentPosition();
        int bannerItemSize = d.getBannerItemSize();
        if (bannerItemSize == 0) {
            i = 0;
        } else {
            i = (currentPosition + bannerItemSize) % bannerItemSize;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("rank", i + 1);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.i.g);
        eventMapBuilderNewBuilder.appendParam("previous_page", this.i.h);
        if (blockItem != null) {
            eventMapBuilderNewBuilder.appendParam("spu_type", C09IL.LIZJ(blockItem).getMobMsg());
            eventMapBuilderNewBuilder.appendParam("spu_id", C09IL.LIZ(blockItem));
            Aweme aweme = blockItem.getAweme();
            if (aweme == null || (groupIdForMob = aweme.getGroupIdForMob()) == null) {
                groupIdForMob = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", groupIdForMob);
            eventMapBuilderNewBuilder.appendParam("module", "focusmap_banner");
            eventMapBuilderNewBuilder.appendParam("payment_status", C09G0.LJFF(blockItem));
            if (Intrinsics.areEqual(blockItem.isAutoPlay(), Boolean.TRUE)) {
                str = UGCMonitor.TYPE_VIDEO;
            } else {
                str = "base";
            }
            eventMapBuilderNewBuilder.appendParam("show_type", str);
            C09G0.LIZIZ(eventMapBuilderNewBuilder, blockItem);
        }
        eventMapBuilderNewBuilder.appendParam(extra);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.LVTBaseBVHV2", "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.LVTBaseBVHV2", "mobV3Event", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C09J2(Fragment fragment, C09HI trackVM, C1689230tx0 bannerVM, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(trackVM, "trackVM");
        Intrinsics.checkNotNullParameter(bannerVM, "bannerVM");
        Intrinsics.checkNotNullParameter(view, "view");
        this.h = fragment;
        this.i = trackVM;
        this.j = bannerVM;
        this.k = view;
    }
}
