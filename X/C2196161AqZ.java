package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.miniluna.idl.album.NetAlbum;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.musiccard.album.MusicCardAlbumFragment;
import com.ss.android.ugc.aweme.musiccard.basedialog.ItemUpdatePayLoad;
import com.ss.android.ugc.aweme.musiccard.basedialog.data.MusicCardExtensionDialogItemType;
import com.ss.android.ugc.aweme.musiccard.dailyplaylist.MusicCardDailyPlaylistFragment;
import com.ss.android.ugc.aweme.musiccard.dailyplaylist.MusicCardDailyPlaylistInfo;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.ui.DspLargeFontUtils;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1AqZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2196161AqZ extends BaseAdapter<C2195261Ap7> {
    public final C05C6 x;

    public C2196161AqZ(C05C6 interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.x = interaction;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        C2195261Ap7 c2195261Ap7;
        MusicCardExtensionDialogItemType musicCardExtensionDialogItemType;
        List<T> list = this.mItems;
        if (list != 0 && (c2195261Ap7 = (C2195261Ap7) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null && (musicCardExtensionDialogItemType = c2195261Ap7.LIZ) != null) {
            return musicCardExtensionDialogItemType.getValue();
        }
        return MusicCardExtensionDialogItemType.TYPE_EMPTY_V1_ITEM.getValue();
    }

    public final int LLLLZIL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        List<T> list = this.mItems;
        if (list != 0) {
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object objLIZ = ((C2195261Ap7) it.next()).LIZ();
                if ((objLIZ instanceof C2194731AoG) && Intrinsics.areEqual(((C2194731AoG) objLIZ).LIZ.getId(), id)) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        View itemView = viewHolderOnCreateFooterViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C05C6 c05c6 = this.x;
        if ((c05c6 instanceof MusicCardAlbumFragment) || (c05c6 instanceof MusicCardDailyPlaylistFragment)) {
            int iLIZLLL = C1900440zRf.LIZLLL(R.dimen.__res_0x7f070764);
            itemView.getLayoutParams().height = -2;
            itemView.setPadding(0, iLIZLLL, 0, iLIZLLL);
            List<View> listLIZ = ViewExtensionKt.LIZ(itemView);
            ArrayList arrayList = new ArrayList();
            for (View view : listLIZ) {
                if ((view instanceof TextView) && view != null) {
                    arrayList.add(view);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((View) it.next()).getLayoutParams().height = -2;
            }
        }
        Pair<DmtStatusView, TextView> statusViewForFooter = this.x.getStatusViewForFooter(viewGroup, LLLLIL(viewGroup));
        if (statusViewForFooter == null) {
            Intrinsics.checkNotNull(viewHolderOnCreateFooterViewHolder);
            return viewHolderOnCreateFooterViewHolder;
        }
        return new C1334180kiL(this, statusViewForFooter.getFirst(), statusViewForFooter.getSecond());
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == MusicCardExtensionDialogItemType.TYPE_DAILY_PLAYLIST_HEAD.getValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2432, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C2196221Aqf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        if (i == MusicCardExtensionDialogItemType.ITEM_DAILY_PLAYLIST_MUSIC.getValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2433, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new C2194371Ang(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.x);
        }
        if (i == MusicCardExtensionDialogItemType.ITEM_DAILY_PLAYLIST_MUSIC_IN_MINI.getValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d23e4, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
            return new C2194371Ang(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this.x);
        }
        if (i == MusicCardExtensionDialogItemType.TYPE_EMPTY_V1_ITEM.getValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2435, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflate(...)");
            return new C2196601ArH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, false);
        }
        if (i == MusicCardExtensionDialogItemType.TYPE_EMPTY_V2_ITEM.getValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2436, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "inflate(...)");
            return new C2196601ArH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, true);
        }
        if (i == MusicCardExtensionDialogItemType.TYPE_ALBUM_HEAD.getValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d242f, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, "inflate(...)");
            return new C2196471Ar4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, this.x);
        }
        if (i == MusicCardExtensionDialogItemType.ITEM_ALBUM_MUSIC.getValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2430, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, "inflate(...)");
            return new C2196211Aqe(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, this.x);
        }
        if (i == MusicCardExtensionDialogItemType.TYPE_LUNA_FAVOURITE_HEAD.getValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2438, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8, "inflate(...)");
            return new C2196481Ar5(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8, this.x);
        }
        if (i == MusicCardExtensionDialogItemType.TYPE_LISTEN_LATER_HEAD.getValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2437, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate9, "inflate(...)");
            return new C2196521Ar9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate9, this.x);
        }
        if (i == MusicCardExtensionDialogItemType.ITEM_PLAYLIST_MUSIC.getValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d243a, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate10, "inflate(...)");
            return new C2194291AnY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate10, this.x);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2435, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate11, "inflate(...)");
        return new C2196601ArH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate11, false);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Object objLIZ;
        String title;
        String str;
        long songCount;
        String nickname;
        boolean z;
        Integer numValueOf;
        User curUser;
        String strLIZIZ;
        DuxTextView duxTextView;
        Drawable drawableMutate;
        Drawable drawableMutate2;
        C2195261Ap7 c2195261Ap7 = (C2195261Ap7) this.mItems.get(i);
        Long lValueOf = null;
        if (c2195261Ap7 != null) {
            objLIZ = c2195261Ap7.LIZ();
        } else {
            objLIZ = null;
        }
        String str2 = "";
        boolean z2 = true;
        int i2 = 8;
        if ((viewHolder instanceof C2196221Aqf) && (objLIZ instanceof MusicCardDailyPlaylistInfo)) {
            C2196221Aqf c2196221Aqf = (C2196221Aqf) viewHolder;
            MusicCardDailyPlaylistInfo playlist = (MusicCardDailyPlaylistInfo) objLIZ;
            c2196221Aqf.getClass();
            Intrinsics.checkNotNullParameter(playlist, "playlist");
            DuxImageView duxImageView = c2196221Aqf.a;
            if (duxImageView != null) {
                Drawable drawableLJ = C1900440zRf.LJ(R.drawable.__res_0x7f080c4a);
                if (drawableLJ != null) {
                    int iLIZ = C963250b44.LIZ(playlist.c, "#CEEDDE");
                    DrawableCompat.wrap(drawableLJ);
                    drawableMutate2 = drawableLJ.mutate();
                    Intrinsics.checkNotNullExpressionValue(drawableMutate2, "mutate(...)");
                    DrawableCompat.setTint(drawableMutate2, iLIZ);
                } else {
                    drawableMutate2 = null;
                }
                duxImageView.setImageDrawable(drawableMutate2);
            }
            DuxTextView duxTextView2 = c2196221Aqf.b;
            if (duxTextView2 != null) {
                Drawable drawableLJ2 = C1900440zRf.LJ(R.drawable.__res_0x7f080c49);
                if (drawableLJ2 != null) {
                    int iLIZ2 = C963250b44.LIZ(playlist.d, "#02B55A");
                    DrawableCompat.wrap(drawableLJ2);
                    drawableMutate = drawableLJ2.mutate();
                    Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                    DrawableCompat.setTint(drawableMutate, iLIZ2);
                } else {
                    drawableMutate = null;
                }
                duxTextView2.setBackground(drawableMutate);
            }
            String str3 = playlist.e;
            if (str3.length() > 0) {
                DuxTextView duxTextView3 = c2196221Aqf.b;
                if (duxTextView3 != null) {
                    duxTextView3.setText(str3);
                }
                DuxTextView duxTextView4 = c2196221Aqf.b;
                if (duxTextView4 != null) {
                    duxTextView4.setVisibility(0);
                }
            } else {
                DuxTextView duxTextView5 = c2196221Aqf.b;
                if (duxTextView5 != null) {
                    duxTextView5.setVisibility(8);
                }
            }
            String str4 = playlist.f;
            if (str4 != null && (!StringsKt__StringsKt.isBlank(str4)) && (duxTextView = c2196221Aqf.d) != null) {
                duxTextView.setText(str4);
            }
            String strLJI = playlist.g;
            DuxTextView duxTextView6 = c2196221Aqf.c;
            if (duxTextView6 != null) {
                DuxFontHelper duxFontHelper = DuxFontHelper.INSTANCE;
                Context context = c2196221Aqf.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Typeface fontSync = duxFontHelper.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
                if (fontSync == null) {
                    fontSync = Typeface.DEFAULT;
                }
                duxTextView6.setTypeface(fontSync);
                duxTextView6.setTextSize(0, C1900440zRf.LIZLLL(R.dimen.__res_0x7f070870));
            }
            if (strLJI != null || ((curUser = AccountProxyService.userService().getCurUser()) != null && (strLIZIZ = UserNameUtils.LIZIZ(curUser, "")) != null && strLIZIZ.length() > 0 && (strLJI = C1900440zRf.LJI(R.string.__res_0x7f116813, strLIZIZ)) != null)) {
                int iLIZLLL = C1900440zRf.LIZLLL(R.dimen.__res_0x7f070870);
                if (c2196221Aqf.c == null) {
                    numValueOf = Integer.valueOf(iLIZLLL);
                } else {
                    int screenWidth = ScreenUtils.getScreenWidth(c2196221Aqf.itemView.getContext()) - (C1900440zRf.LIZLLL(R.dimen.__res_0x7f070871) * 2);
                    TextPaint paint = c2196221Aqf.c.getPaint();
                    int iLIZLLL2 = C1900440zRf.LIZLLL(R.dimen.__res_0x7f070872);
                    while (iLIZLLL > iLIZLLL2) {
                        c2196221Aqf.c.setTextSize(0, iLIZLLL);
                        if (paint.measureText(strLJI) <= screenWidth) {
                            numValueOf = Integer.valueOf(iLIZLLL);
                        } else {
                            iLIZLLL--;
                        }
                    }
                    c2196221Aqf.h2();
                }
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    DuxTextView duxTextView7 = c2196221Aqf.c;
                    if (duxTextView7 != null) {
                        duxTextView7.setTextSize(0, iIntValue);
                    }
                    DuxTextView duxTextView8 = c2196221Aqf.c;
                    if (duxTextView8 != null) {
                        duxTextView8.setText(strLJI);
                    }
                } else {
                    c2196221Aqf.h2();
                }
            } else {
                c2196221Aqf.h2();
            }
            ImageView imageView = c2196221Aqf.e;
            if (imageView != null) {
                Lazy lazy = DspLargeFontUtils.LIZ;
                DspLargeFontUtils.LIZIZ(imageView, null);
                return;
            }
            return;
        }
        if ((viewHolder instanceof C2194371Ang) && (objLIZ instanceof C2194731AoG)) {
            ((C2194371Ang) viewHolder).h2((C2194731AoG) objLIZ);
            return;
        }
        if ((viewHolder instanceof C2196601ArH) && (objLIZ instanceof Integer)) {
            C2196601ArH c2196601ArH = (C2196601ArH) viewHolder;
            int iIntValue2 = ((Number) objLIZ).intValue();
            DuxTextView duxTextView9 = c2196601ArH.b;
            if (duxTextView9 != null) {
                duxTextView9.setText(String.valueOf(iIntValue2));
            }
            if (!c2196601ArH.a) {
                return;
            }
            View view = c2196601ArH.c;
            if (view != null) {
                Lazy lazy2 = DspLargeFontUtils.LIZ;
                DspLargeFontUtils.LIZIZ(view, null);
            }
            View view2 = c2196601ArH.d;
            if (view2 == null) {
                return;
            }
            Lazy lazy3 = DspLargeFontUtils.LIZ;
            DspLargeFontUtils.LIZIZ(view2, null);
            return;
        }
        if ((viewHolder instanceof C2196471Ar4) && (objLIZ instanceof NetAlbum)) {
            C2196471Ar4 c2196471Ar4 = (C2196471Ar4) viewHolder;
            NetAlbum album = (NetAlbum) objLIZ;
            c2196471Ar4.getClass();
            Intrinsics.checkNotNullParameter(album, "album");
            RemoteImageView remoteImageView = c2196471Ar4.b;
            if (remoteImageView != null) {
                remoteImageView.setImageURI(album.getUrlCover().getFormatUri(new C2370051HjM()));
            }
            DuxTextView duxTextView10 = c2196471Ar4.e;
            if (duxTextView10 != null) {
                duxTextView10.setText(album.getName());
            }
            String allArtistName = album.getAllArtistName("/");
            DuxTextView duxTextView11 = c2196471Ar4.f;
            if (duxTextView11 != null) {
                duxTextView11.setText(allArtistName);
            }
            DuxTextView duxTextView12 = c2196471Ar4.f;
            if (duxTextView12 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView12, new ACListenerS4S0300000_2(duxTextView12, c2196471Ar4, album, 171));
            }
            String strValueOf = String.valueOf(RangesKt___RangesKt.coerceAtLeast(album.getCountTracks(), 0));
            DuxTextView duxTextView13 = c2196471Ar4.h;
            if (duxTextView13 != null) {
                duxTextView13.setText(C1900440zRf.LJI(R.string.__res_0x7f115fa2, strValueOf));
            }
            String str5 = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Long.valueOf(album.getReleaseDate() * 1000));
            DuxTextView duxTextView14 = c2196471Ar4.g;
            if (duxTextView14 != null) {
                duxTextView14.setText(str5);
            }
            RemoteImageView remoteImageView2 = c2196471Ar4.c;
            if (remoteImageView2 != null) {
                Lazy lazy4 = DspLargeFontUtils.LIZ;
                DspLargeFontUtils.LIZIZ(remoteImageView2, null);
            }
            View view3 = c2196471Ar4.d;
            if (view3 == null) {
                return;
            }
            Lazy lazy5 = DspLargeFontUtils.LIZ;
            DspLargeFontUtils.LIZIZ(view3, null);
            return;
        }
        if ((viewHolder instanceof C2196211Aqe) && (objLIZ instanceof C2196491Ar6)) {
            C2196211Aqe c2196211Aqe = (C2196211Aqe) viewHolder;
            C2196491Ar6 trackWrapper = (C2196491Ar6) objLIZ;
            c2196211Aqe.getClass();
            Intrinsics.checkNotNullParameter(trackWrapper, "trackWrapper");
            Track track = trackWrapper.LIZ;
            c2196211Aqe.itemView.setAlpha(1.0f);
            int status = track.getStatus();
            if (status != 10 && status != 20 && status != 30) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                c2196211Aqe.h2(trackWrapper.LIZIZ, track);
                c2196211Aqe.itemView.setAlpha(1.0f);
                View itemView = c2196211Aqe.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS4S0300000_2(itemView, c2196211Aqe, track, 172));
            } else {
                if (track.getStatus() != 20) {
                    z2 = false;
                }
                if (z2) {
                    c2196211Aqe.h2(trackWrapper.LIZIZ, track);
                    c2196211Aqe.itemView.setAlpha(0.34f);
                    View itemView2 = c2196211Aqe.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView2, new ACListenerS16S0200000_2(itemView2, c2196211Aqe, 1227));
                } else {
                    c2196211Aqe.itemView.setAlpha(0.34f);
                    DuxTextView duxTextView15 = c2196211Aqe.c;
                    if (duxTextView15 != null) {
                        duxTextView15.setText("");
                    }
                    DuxTextView duxTextView16 = c2196211Aqe.e;
                    if (duxTextView16 != null) {
                        duxTextView16.setText(C1900440zRf.LJFF(R.string.__res_0x7f116085));
                    }
                }
            }
            DuxImageView duxImageView2 = c2196211Aqe.d;
            if (duxImageView2 == null) {
                return;
            }
            Lazy lazy6 = DspLargeFontUtils.LIZ;
            DspLargeFontUtils.LIZIZ(duxImageView2, null);
            return;
        }
        if ((viewHolder instanceof C2196481Ar5) && (objLIZ instanceof SongListInfo)) {
            C2196481Ar5 c2196481Ar5 = (C2196481Ar5) viewHolder;
            SongListInfo playlist2 = (SongListInfo) objLIZ;
            c2196481Ar5.getClass();
            Intrinsics.checkNotNullParameter(playlist2, "playlist");
            RemoteImageView remoteImageView3 = c2196481Ar5.b;
            List<String> urlList = playlist2.getPicUrl().getUrlList();
            if (urlList == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
                str = "";
            }
            remoteImageView3.setImageURI(str);
            DuxTextView duxTextView17 = c2196481Ar5.c;
            String title2 = playlist2.getTitle();
            if (title2 == null) {
                title2 = "";
            }
            duxTextView17.setText(title2);
            DuxTextView duxTextView18 = c2196481Ar5.d;
            SongListOwnerInfo ownerInfo = playlist2.getOwnerInfo();
            if (ownerInfo != null && (nickname = ownerInfo.getNickname()) != null) {
                str2 = nickname;
            }
            duxTextView18.setText(str2);
            if (playlist2.getNeedInsertSongCount()) {
                songCount = playlist2.getSongCount() + 1;
            } else {
                songCount = playlist2.getSongCount();
            }
            DuxTextView duxTextView19 = c2196481Ar5.g;
            if (duxTextView19 != null) {
                duxTextView19.setText(C1900440zRf.LJI(R.string.__res_0x7f11607f, Long.valueOf(songCount)));
            }
            long collectedCount = playlist2.getCollectedCount();
            DuxTextView duxTextView20 = c2196481Ar5.e;
            if (duxTextView20 != null) {
                if (collectedCount > 0) {
                    i2 = 0;
                }
                duxTextView20.setVisibility(i2);
            }
            DuxTextView duxTextView21 = c2196481Ar5.e;
            if (duxTextView21 != null) {
                duxTextView21.setText(C1900440zRf.LJI(R.string.__res_0x7f1156ee, C1HGL.LIZ(collectedCount)));
            }
            View view4 = c2196481Ar5.f;
            if (view4 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS16S0200000_2(view4, c2196481Ar5, 820));
            return;
        }
        if ((viewHolder instanceof C2196521Ar9) && (objLIZ instanceof C2195831Aq2)) {
            C2196521Ar9 c2196521Ar9 = (C2196521Ar9) viewHolder;
            C2195831Aq2 headData = (C2195831Aq2) objLIZ;
            c2196521Ar9.getClass();
            Intrinsics.checkNotNullParameter(headData, "headData");
            DuxTextView duxTextView22 = c2196521Ar9.b;
            if (duxTextView22 != null) {
                DuxFontHelper duxFontHelper2 = DuxFontHelper.INSTANCE;
                Context context2 = c2196521Ar9.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                Typeface fontSync2 = duxFontHelper2.getFontSync(context2, "DouyinSansBold.otf", "dux_typeface");
                if (fontSync2 == null) {
                    fontSync2 = Typeface.DEFAULT;
                }
                duxTextView22.setTypeface(fontSync2);
            }
            if (StringExtKt.isNotNullOrEmpty(headData.LIZIZ) && StringExtKt.isNotNullOrEmpty(headData.LIZJ)) {
                if (c2196521Ar9.e != null) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(c2196521Ar9.b.getViewTreeObserver(), c2196521Ar9.e);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mus4.lis21.vie.mus115", "bipla5i", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                DuxTextView tvTitle = c2196521Ar9.b;
                Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
                String str6 = headData.LIZJ;
                String str7 = headData.LIZIZ;
                if (str7 != null) {
                    str2 = str7;
                }
                c2196521Ar9.e = C1077100e1h.LIZ(tvTitle, str6, str2, 26, 24, 32);
            } else {
                DuxTextView duxTextView23 = c2196521Ar9.b;
                SongListInfo songListInfo = headData.LIZ;
                if (songListInfo != null && (title = songListInfo.getTitle()) != null) {
                    str2 = title;
                }
                duxTextView23.setText(str2);
            }
            DuxTextView duxTextView24 = c2196521Ar9.d;
            if (duxTextView24 != null) {
                Object[] objArr = new Object[1];
                SongListInfo songListInfo2 = headData.LIZ;
                if (songListInfo2 != null) {
                    lValueOf = Long.valueOf(songListInfo2.getSongCount());
                }
                objArr[0] = lValueOf;
                duxTextView24.setText(C1900440zRf.LJI(R.string.__res_0x7f11607f, objArr));
            }
            View view5 = c2196521Ar9.c;
            if (view5 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS16S0200000_2(view5, c2196521Ar9, 819));
            return;
        }
        if (!(viewHolder instanceof C2194291AnY) || !(objLIZ instanceof C2194731AoG)) {
            return;
        }
        ((C2194291AnY) viewHolder).h2((C2194731AoG) objLIZ);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Object objLIZ;
        ItemUpdatePayLoad itemUpdatePayLoad;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (getItemViewType(i) == Integer.MIN_VALUE) {
            onBindFooterViewHolder(holder);
            return;
        }
        if (payloads.isEmpty()) {
            onBindBasicViewHolder(holder, i);
            return;
        }
        C2195261Ap7 c2195261Ap7 = (C2195261Ap7) this.mItems.get(i);
        if (c2195261Ap7 != null) {
            objLIZ = c2195261Ap7.LIZ();
        } else {
            objLIZ = null;
        }
        for (Object obj : payloads) {
            if ((holder instanceof C2194371Ang) && (objLIZ instanceof C2194731AoG)) {
                C2194371Ang c2194371Ang = (C2194371Ang) holder;
                C2194731AoG dataSourceWrapper = (C2194731AoG) objLIZ;
                if (obj instanceof ItemUpdatePayLoad) {
                    itemUpdatePayLoad = (ItemUpdatePayLoad) obj;
                } else {
                    itemUpdatePayLoad = null;
                }
                c2194371Ang.getClass();
                Intrinsics.checkNotNullParameter(dataSourceWrapper, "dataSourceWrapper");
                if (itemUpdatePayLoad != null && C1363640lTr.LIZ[itemUpdatePayLoad.ordinal()] == 1) {
                    PlaybackState playbackState = dataSourceWrapper.LIZJ;
                    if (playbackState != null) {
                        c2194371Ang.j2(playbackState);
                    }
                } else {
                    c2194371Ang.h2(dataSourceWrapper);
                }
            }
        }
    }
}
