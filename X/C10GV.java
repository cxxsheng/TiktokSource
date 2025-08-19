package X;

import Y.ACListenerS26S0200000_13;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.OneShotPreDrawListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.experiment.ProfileCollectLargeFontModeExp;
import com.ss.android.ugc.aweme.favorites.ui.video.ActionsOnFavoritesVideos;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10GV, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10GV extends BaseAdapter<FavoritesFolderInfo> {
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        List<T> list = this.mItems;
        if (list == 0 || !((FavoritesFolderInfo) list.get(i)).isPrivate()) {
            return 1;
        }
        return 0;
    }

    public final void LLLLZIL(List<FavoritesFolderInfo> remoteData, boolean z) {
        Intrinsics.checkNotNullParameter(remoteData, "remoteData");
        if (z) {
            setData(CollectionsKt___CollectionsKt.toMutableList((Collection) remoteData));
            notifyDataSetChanged();
        } else {
            int size = this.mItems.size();
            this.mItems.addAll(remoteData);
            notifyItemRangeInserted(size, remoteData.size());
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context = null;
        if (i == 1) {
            if (viewGroup != null) {
                context = viewGroup.getContext();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3317, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C10GU(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        if (viewGroup != null) {
            context = viewGroup.getContext();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3319, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new C562800LvX(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C562800LvX c562800LvX;
        Boolean boolValueOf;
        String str;
        boolean z;
        String nickname = null;
        if (viewHolder instanceof C10GU) {
            C10GU c10gu = (C10GU) viewHolder;
            if (c10gu != null) {
                Object obj = this.mItems.get(i);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                FavoritesFolderInfo info = (FavoritesFolderInfo) obj;
                Intrinsics.checkNotNullParameter(info, "info");
                c10gu.g = info;
                if (StringUtilsKt.isNonNullOrEmpty(info.getLabelText())) {
                    DuxTextView duxTextView = c10gu.e;
                    if (duxTextView != null) {
                        duxTextView.setVisibility(0);
                    }
                    DuxTextView duxTextView2 = c10gu.e;
                    if (duxTextView2 != null) {
                        FavoritesFolderInfo favoritesFolderInfo = c10gu.g;
                        if (favoritesFolderInfo == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("folderInfo");
                            favoritesFolderInfo = null;
                        }
                        duxTextView2.setText(favoritesFolderInfo.getLabelText());
                    }
                } else {
                    DuxTextView duxTextView3 = c10gu.e;
                    if (duxTextView3 != null) {
                        duxTextView3.setVisibility(8);
                    }
                }
                DuxTextView duxTextView4 = c10gu.e;
                if (duxTextView4 != null) {
                    if (duxTextView4.getVisibility() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolValueOf = Boolean.valueOf(z);
                } else {
                    boolValueOf = null;
                }
                boolean zLIZIZ = C098S.LIZIZ(boolValueOf);
                FavoritesFolderInfo favoritesFolderInfo2 = c10gu.g;
                if (favoritesFolderInfo2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("folderInfo");
                    favoritesFolderInfo2 = null;
                }
                String strValueOf = String.valueOf(favoritesFolderInfo2.getId());
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("enter_from", "personal_homepage");
                eventMapBuilder.appendParam("tab_name", "follow");
                if (zLIZIZ) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                eventMapBuilder.appendParam("if_hint", str);
                eventMapBuilder.appendParam("index", String.valueOf(i));
                eventMapBuilder.appendParam("folder_id", strValueOf);
                FavoritesFolderInfo favoritesFolderInfo3 = c10gu.g;
                if (favoritesFolderInfo3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("folderInfo");
                    favoritesFolderInfo3 = null;
                }
                eventMapBuilder.appendParam("folder_name", favoritesFolderInfo3.getName());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_collection_item_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFollowedFolderInfoViewHolder", "com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFollowedFolderInfoViewHolder", "mobItemShow", "(ZILjava/lang/String;)V", "0");
                c10gu.i.i = info.getId();
                C10G5 c10g5 = c10gu.i;
                c10g5.h = 8;
                c10g5.a.setValue(ActionsOnFavoritesVideos.ACTION_NORMAL_DISPLAY);
                TextView textView = c10gu.b;
                if (textView != null) {
                    textView.setText(info.getName());
                }
                TextView textView2 = c10gu.c;
                if (textView2 != null) {
                    String str2 = String.format("%d", Arrays.copyOf(new Object[]{Integer.valueOf(info.getVideosCount())}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    textView2.setText(str2);
                }
                c10gu.i2();
                c10gu.h.sendRequest(1);
                c10gu.j = i;
                View view = c10gu.itemView;
                FavoritesFolderInfo favoritesFolderInfo4 = c10gu.g;
                if (favoritesFolderInfo4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("folderInfo");
                    favoritesFolderInfo4 = null;
                }
                int i2 = c10gu.j;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new C10GP(null, c10gu, i2, favoritesFolderInfo4, view));
                }
                TextView textView3 = c10gu.d;
                if (textView3 != null) {
                    String str3 = String.format("%s作品 · %s人关注", Arrays.copyOf(new Object[]{C1HGI.LIZIZ(info.getVideosCount()), C1HGI.LIZIZ(info.getFollowedCount())}, 2));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    textView3.setText(str3);
                }
                View view2 = c10gu.a;
                if (view2 != null) {
                    OneShotPreDrawListener.Companion.add(view2, new ALambdaS563S0200000_38(view2, c10gu, 33));
                    return;
                }
                return;
            }
            return;
        }
        if (!(viewHolder instanceof C562800LvX) || (c562800LvX = (C562800LvX) viewHolder) == null) {
            return;
        }
        Object obj2 = this.mItems.get(i);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        FavoritesFolderInfo info2 = (FavoritesFolderInfo) obj2;
        Intrinsics.checkNotNullParameter(info2, "info");
        c562800LvX.d = info2;
        View view3 = c562800LvX.itemView;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS26S0200000_13(c562800LvX, info2, 18));
        }
        TextView textView4 = c562800LvX.a;
        if (textView4 != null) {
            StringBuilder sb = StringBuilderCache.get();
            FavoritesFolderInfo favoritesFolderInfo5 = c562800LvX.d;
            if (favoritesFolderInfo5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("folderInfo");
                favoritesFolderInfo5 = null;
            }
            User userInfo = favoritesFolderInfo5.getUserInfo();
            if (userInfo != null) {
                nickname = userInfo.getNickname();
            }
            sb.append(nickname);
            sb.append(" 创建的收藏夹");
            textView4.setText(StringBuilderCache.release(sb));
        }
        TextView textView5 = c562800LvX.a;
        if (textView5 != null) {
            textView5.setVisibility(0);
        }
        if (!ProfileCollectLargeFontModeExp.LIZ()) {
            return;
        }
        TextView textView6 = c562800LvX.b;
        if (textView6 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            textView6.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(14));
        }
        TextView textView7 = c562800LvX.a;
        if (textView7 == null) {
            return;
        }
        ProfileLargeFontModeUtil.LIZ.getClass();
        textView7.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(13));
    }
}
