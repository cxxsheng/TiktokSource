package X;

import android.net.Uri;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.following.hybrid.fansLike.FansLikeAwemeIdDataExtension;
import com.ss.android.ugc.aweme.following.hybrid.fansLike.FansLikeFeedParam;
import com.ss.android.ugc.aweme.following.hybrid.fansLike.FansLikeMobExtension;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0FWU, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FWU implements InterfaceC851030XJy {
    @Override // X.InterfaceC851030XJy
    public final void LIZ(Uri uri, DetailFeedRouter detailFeedRouter) {
        String str;
        Object obj;
        Object obj2;
        Object obj3;
        int i;
        boolean z;
        String str2;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(detailFeedRouter, "detailFeedRouter");
        HashMap mapLIZ = C596802Eh.LIZ(uri.getQueryParameter("feed_param_log_extra"));
        String queryParameter = uri.getQueryParameter("ids");
        String str3 = "";
        if (queryParameter == null) {
            queryParameter = "";
        }
        String queryParameter2 = uri.getQueryParameter("enter_from");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        if (mapLIZ == null || (str = (String) mapLIZ.get("group_id")) == null) {
            str = "";
        }
        final String queryParameter3 = uri.getQueryParameter("container_id");
        if (queryParameter3 == null) {
            queryParameter3 = "";
        }
        FansLikeFeedParam fansLikeFeedParam = new FansLikeFeedParam();
        fansLikeFeedParam.setAid(str);
        fansLikeFeedParam.setIds(queryParameter);
        fansLikeFeedParam.setEnterFrom(queryParameter2);
        if (mapLIZ != null && (str2 = (String) mapLIZ.get("fanstong_page_position")) != null) {
            str3 = str2;
        }
        fansLikeFeedParam.setFrom(str3);
        fansLikeFeedParam.setContainerId(queryParameter3);
        C0FWT c0fwt = new C0FWT();
        c0fwt.LIZ = str;
        List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) queryParameter, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        c0fwt.LIZIZ = listSplit$default;
        int iIndexOf = listSplit$default.indexOf(c0fwt.LIZ);
        if (iIndexOf == -1) {
            iIndexOf = 0;
        }
        int i2 = iIndexOf;
        int i3 = iIndexOf;
        while ((i2 - i3) + 1 < 12) {
            if (i3 > 0) {
                i3--;
                z = true;
            } else {
                z = false;
            }
            if (i2 < c0fwt.LIZIZ.size() - 1 && (i2 - i3) + 1 < 12) {
                i2++;
            } else if (!z) {
                break;
            }
        }
        int i4 = i2 + 1;
        List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c0fwt.LIZIZ.subList(i3, i4).toString());
        if (i3 > 0) {
            while (true) {
                int i5 = i3 - 12;
                if (i5 <= 0) {
                    break;
                }
                listMutableListOf.add(0, c0fwt.LIZIZ.subList(i5, i3).toString());
                i3 = i5;
            }
            listMutableListOf.add(0, c0fwt.LIZIZ.subList(0, i3).toString());
        }
        while (i4 < c0fwt.LIZIZ.size() - 1 && (i = i4 + 12) <= c0fwt.LIZIZ.size()) {
            listMutableListOf.add(c0fwt.LIZIZ.subList(i4, i).toString());
            i4 = i;
        }
        if (i4 < c0fwt.LIZIZ.size()) {
            List<String> list = c0fwt.LIZIZ;
            listMutableListOf.add(list.subList(i4, list.size()).toString());
        }
        c0fwt.LIZJ = listMutableListOf;
        int size = listMutableListOf.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (StringsKt__StringsKt.contains$default((CharSequence) c0fwt.LIZJ.get(i6), (CharSequence) c0fwt.LIZIZ.get(iIndexOf), false, 2, (Object) null)) {
                c0fwt.LJ = i6;
                c0fwt.LJFF = i6;
                c0fwt.LJI = i6;
            }
        }
        c0fwt.LIZLLL = queryParameter3;
        if (mapLIZ != null) {
            obj = mapLIZ.get("fanstong_page_position");
        } else {
            obj = null;
        }
        Intrinsics.checkNotNullParameter(String.valueOf(obj), "<set-?>");
        if (mapLIZ != null) {
            obj2 = mapLIZ.get("enter_play_method");
        } else {
            obj2 = null;
        }
        Intrinsics.checkNotNullParameter(String.valueOf(obj2), "<set-?>");
        if (mapLIZ != null) {
            obj3 = mapLIZ.get("group_id");
        } else {
            obj3 = null;
        }
        Intrinsics.checkNotNullParameter(String.valueOf(obj3), "<set-?>");
        C0FWS.LIZ.put(c0fwt.LIZLLL, c0fwt);
        detailFeedRouter.dataExtension(FansLikeAwemeIdDataExtension.class, null);
        detailFeedRouter.feedParam(fansLikeFeedParam);
        detailFeedRouter.mobExtension(FansLikeMobExtension.class);
        detailFeedRouter.listener(new IDetailFeedListener(queryParameter3) { // from class: X.0FWV
            public final String a;

            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void onExit() {
                IDetailFeedListener.DefaultImpls.onExit(this);
            }

            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void O1(DetailDataEvent detailDataEvent) {
                IDetailFeedListener.DefaultImpls.onDataChange(this, detailDataEvent);
            }

            {
                Intrinsics.checkNotNullParameter(queryParameter3, "containerId");
                this.a = queryParameter3;
            }

            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void LJIIJ(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                String containerId = this.a;
                Intrinsics.checkNotNullParameter(containerId, "containerId");
                C0FWS.LIZ.remove(containerId);
            }

            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void LJLIIL(Aweme aweme) {
                C0FWT c0fwt2;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                HashMap<String, C0FWT> map = C0FWS.LIZ;
                if (map.containsKey(this.a) && (c0fwt2 = map.get(this.a)) != null) {
                    String strValueOf = String.valueOf(aweme.getAid());
                    Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                    c0fwt2.LIZ = strValueOf;
                }
                String aid = aweme.getAid();
                if (aid != null) {
                    String containerId = this.a;
                    Intrinsics.checkNotNullParameter(containerId, "containerId");
                    map.containsKey(containerId);
                    if (map.get(containerId) != null) {
                        Event event = new Event("relation_fanstool_fans_like_watching_aweme", System.currentTimeMillis(), null);
                        event.setMapParams(MapsKt__MapsKt.mapOf(TuplesKt.to("containerId", containerId), TuplesKt.to("awemeId", aid)));
                        EventCenter.enqueueEvent(event);
                    }
                }
            }
        }, null);
    }
}
