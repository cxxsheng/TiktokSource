package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.favorites.model.CompassInfo;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.TheaterScene;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cpR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031060cpR extends BaseAdapter<C1030960cpH> {
    public final C1031140cpZ A;
    public final Fragment x;
    public final Bundle y;
    public final String z;

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        List<T> mItems = this.mItems;
        Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
        C1030960cpH c1030960cpH = (C1030960cpH) CollectionsKt___CollectionsKt.getOrNull(mItems, i);
        if (c1030960cpH == null) {
            return -1;
        }
        int iLIZJ = c1030960cpH.LIZJ();
        if (iLIZJ != 0) {
            if (iLIZJ != 1) {
                return -1;
            }
            return 1002;
        }
        return 1001;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1001) {
            if (i != 1002) {
                int i2 = C1031090cpU.a;
                return C1031080cpT.LIZ(parent);
            }
            int i3 = C1069720dpn.o;
            Fragment fragment = this.x;
            Bundle bundle = this.y;
            C1031140cpZ c1031140cpZ = this.A;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d32fe, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1069720dpn(fragment, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, bundle, c1031140cpZ);
        }
        int i4 = C1031020cpN.f2823m;
        Fragment fragment2 = this.x;
        Intrinsics.checkNotNullParameter(fragment2, "fragment");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d32ff, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new C1031020cpN(fragment2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0179  */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r14, int r15) {
        /*
            Method dump skipped, instructions count: 657
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1031060cpR.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0cpZ] */
    public C1031060cpR(Bundle bundle, String eventType, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.x = fragment;
        this.y = bundle;
        this.z = eventType;
        this.A = new InterfaceC1031150cpa() { // from class: X.0cpZ
            @Override // X.InterfaceC1031150cpa
            public final void LIZ(Context context, CompassInfo info, boolean z) {
                String str;
                String aid;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(info, "info");
                Uri.Builder builderBuildUpon = Uri.parse("aweme://theater").buildUpon();
                builderBuildUpon.appendQueryParameter("enter_from", this.LIZ.z);
                ArrayList arrayList = new ArrayList();
                Collection<C1030960cpH> collection = this.LIZ.mItems;
                if (collection != null) {
                    for (C1030960cpH c1030960cpH : collection) {
                        CompassInfo compassInfoLIZ = c1030960cpH.LIZ();
                        String aid2 = null;
                        if (compassInfoLIZ != null) {
                            aid = compassInfoLIZ.getAid();
                        } else {
                            aid = null;
                        }
                        if (!TextUtils.isEmpty(aid)) {
                            CompassInfo compassInfoLIZ2 = c1030960cpH.LIZ();
                            if (compassInfoLIZ2 != null) {
                                aid2 = compassInfoLIZ2.getAid();
                            }
                            Intrinsics.checkNotNull(aid2);
                            arrayList.add(aid2);
                        }
                    }
                }
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                String aid3 = info.getAid();
                builderBuildUpon.appendQueryParameter("aweme_ids", strJoinToString$default);
                builderBuildUpon.appendQueryParameter("aweme_id", aid3);
                builderBuildUpon.appendQueryParameter("previous_page", "personal_collection_ysz_tab");
                if (z) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                builderBuildUpon.appendQueryParameter("forbid_load_more", str);
                builderBuildUpon.appendQueryParameter("enter_scene", String.valueOf(TheaterScene.UserProfileFavourite.getValue()));
                builderBuildUpon.appendQueryParameter("enter_type", "related_video_page");
                SmartRouter.buildRoute(context, builderBuildUpon.build().toString()).open();
            }
        };
    }
}
