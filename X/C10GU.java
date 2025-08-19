package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10GU, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10GU extends RecyclerView.ViewHolder implements C0XH9<Aweme> {
    public final View a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final DuxTextView e;
    public final Context f;
    public FavoritesFolderInfo g;
    public final BaseListPresenter<AbstractC1023460cdB<Aweme, List<Aweme>>> h;
    public final C10G5 i;
    public int j;

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<Aweme> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<Aweme> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
    }

    @Override // X.C0XH9
    public final void showLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        i2();
    }

    public final void i2() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.naw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        j2((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nax);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        j2((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nay);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        j2((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.naz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        j2((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10GU(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ezy);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_0_res_0x7f0ab7b8);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_x_res_0x7f0ab7b5);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_w_res_0x7f0ab7b4);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xkx);
        this.f = itemView.getContext();
        BaseListPresenter<AbstractC1023460cdB<Aweme, List<Aweme>>> baseListPresenter = new BaseListPresenter<>();
        this.h = baseListPresenter;
        C10G5 c10g5 = new C10G5();
        this.i = c10g5;
        this.j = -1;
        baseListPresenter.LJJ(this);
        baseListPresenter.bindModel(c10g5);
    }

    public final void j2(SmartImageView smartImageView, Aweme aweme) {
        FavoritesFolderInfo favoritesFolderInfo = this.g;
        UrlModel cover = null;
        if (favoritesFolderInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folderInfo");
            favoritesFolderInfo = null;
        }
        int i = this.j;
        if (smartImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new C10GP(aweme, this, i, favoritesFolderInfo, smartImageView));
        }
        if (aweme == null) {
            smartImageView.setActualImageResource(android.R.color.transparent);
            return;
        }
        Video video = aweme.getVideo();
        if (video != null) {
            cover = video.getCover();
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
        lightenImageRequestBuilderLoad.placeholder(R.color.BGInput);
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<Aweme> list, boolean z) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRefreshResult() list size: ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        if (list != null) {
            Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, 0);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.naw);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            j2((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, aweme);
            Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, 1);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nax);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            j2((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, aweme2);
            Aweme aweme3 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, 2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nay);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            j2((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, aweme3);
            Aweme aweme4 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, 3);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.naz);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            j2((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, aweme4);
        }
    }

    public final void h2(int i, String str, String str2, boolean z) {
        String str3;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilder.appendParam("tab_name", "follow");
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        eventMapBuilder.appendParam("if_hint", str3);
        eventMapBuilder.appendParam("index", String.valueOf(i));
        eventMapBuilder.appendParam("folder_id", str);
        eventMapBuilder.appendParam("click_position", str2);
        FavoritesFolderInfo favoritesFolderInfo = this.g;
        if (favoritesFolderInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folderInfo");
            favoritesFolderInfo = null;
        }
        eventMapBuilder.appendParam("folder_name", String.valueOf(favoritesFolderInfo.getName()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_collection_item_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFollowedFolderInfoViewHolder", "com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFollowedFolderInfoViewHolder", "mobItemClick", "(ZILjava/lang/String;Ljava/lang/String;)V", "0");
    }
}
