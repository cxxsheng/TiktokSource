package com.bytedance.android.livesdk.announcement;

import X.AnonymousClass1890;
import X.C071K;
import X.C0B5Q;
import X.C0WYZ;
import X.C0XF0;
import X.C1430760nE7;
import X.C1484260ocP;
import X.C1487900oiH;
import X.C1488300oiv;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C182A;
import X.C182D;
import X.C182G;
import X.C182W;
import X.C2359291HGy;
import X.C849740XEz;
import X.C945080aal;
import X.C950560ajb;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announce.AnnouncementTimeHelper;
import com.bytedance.android.livesdk.announce.AnnouncementVideo;
import com.bytedance.android.livesdk.announce.AnnouncementVideoList;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnnouncementSettingVideoDialog extends LiveDialogFragment {
    public static final C182A Companion = new C182A();
    public C0B5Q actionListener;
    public Disposable announcementActionDisposable;
    public AnnouncementInfo announcementInfo;
    public AnonymousClass1890 callback;
    public Integer enterFromType;
    public boolean isPostLink;
    public C849740XEz videoAdapter;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public boolean lightTheme = true;
    public Long calendarStartTime = -1L;
    public String enterFrom = "";
    public String enterFromMerge = "";
    public List<AnnouncementVideo> selectedList = new ArrayList();
    public Set<Long> dialogSelectedVideoItemIds = new LinkedHashSet();
    public final Lazy themeInfo$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 649));

    @JvmStatic
    public static final void open(Context context, boolean z, AnnouncementInfo announcementInfo, String str, Long l, C0B5Q c0b5q, AnonymousClass1890 anonymousClass1890, boolean z2, int i) {
        Companion.getClass();
        C182A.LIZ(context, z, announcementInfo, str, l, c0b5q, anonymousClass1890, z2, i);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final C1488300oiv getThemeInfo() {
        return (C1488300oiv) this.themeInfo$delegate.getValue();
    }

    private final void initViews() {
        _$_findCachedViewById(R.id._4cm_res_0x7f0ac513).setOverScrollMode(2);
        SSGridLayoutManager sSGridLayoutManager = new SSGridLayoutManager(getContext(), 3);
        ((RecyclerView) _$_findCachedViewById(R.id._4cm_res_0x7f0ac513)).setLayoutManager(sSGridLayoutManager);
        C849740XEz c849740XEz = new C849740XEz();
        final Set<Long> set = this.dialogSelectedVideoItemIds;
        final ALambdaS874S0100000_43 aLambdaS874S0100000_43 = new ALambdaS874S0100000_43(this, 52);
        c849740XEz.LLLLJI(AnnouncementVideo.class, new C0XF0<AnnouncementVideo, C182D>(set, aLambdaS874S0100000_43) { // from class: X.182B
            public final Set<Long> b;
            public final Function0<Unit> c;

            {
                Intrinsics.checkNotNullParameter(set, "selectedVideoItemIds");
                Intrinsics.checkNotNullParameter(aLambdaS874S0100000_43, "videoSelectChangeAction");
                this.b = set;
                this.c = aLambdaS874S0100000_43;
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, AnnouncementVideo announcementVideo) {
                String str;
                C182D holder = (C182D) viewHolder;
                AnnouncementVideo item = announcementVideo;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                holder.c = item;
                holder.b.setChecked(item.selected);
                List<String> list = item.coverUrls;
                if (list != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                    ImageLoader.LJIIJ(holder.a, str);
                }
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d41f7, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C182D(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this.c);
            }
        });
        c849740XEz.LLLLJI(String.class, new C0XF0<String, C0WYZ>() { // from class: X.0WYY
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder holder, String tips) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(tips, "tips");
                holder.getClass();
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d41f8, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0WYZ
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                    }
                };
            }
        });
        this.videoAdapter = c849740XEz;
        sSGridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.182F
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                C849740XEz c849740XEz2 = this.LIZ.videoAdapter;
                if (c849740XEz2 == null || i != c849740XEz2.getItemCount() - 1) {
                    return 1;
                }
                return 3;
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id._4cm_res_0x7f0ac513)).addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Sy
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                if (parent.getChildAdapterPosition(view) % 3 == 0) {
                    outRect.left = 0;
                    outRect.right = UtilityKotlinExtentionsKt.LJIIJ(2);
                } else if (parent.getChildAdapterPosition(view) % 3 == 1) {
                    outRect.left = UtilityKotlinExtentionsKt.LJIIJ(1);
                    outRect.right = UtilityKotlinExtentionsKt.LJIIJ(1);
                } else {
                    outRect.left = UtilityKotlinExtentionsKt.LJIIJ(2);
                    outRect.right = 0;
                }
                if (parent.getChildAdapterPosition(view) >= 3) {
                    outRect.top = UtilityKotlinExtentionsKt.LJIIJ(3);
                } else {
                    outRect.top = 0;
                }
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id._4cm_res_0x7f0ac513)).setAdapter(this.videoAdapter);
        new LinearLayoutManager(getContext()).setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.c_b), new ACListenerS80S0100000_43(this, 14));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.qce), new ACListenerS43S0100000_6(this, 228));
        _$_findCachedViewById(R.id.qco).setBackground(getThemeInfo().LIZ);
        ((TextView) _$_findCachedViewById(R.id._4cn_res_0x7f0ac514)).setTextColor(getThemeInfo().LIZIZ);
        ((TextView) _$_findCachedViewById(R.id.xp6)).setTextColor(getThemeInfo().LIZJ);
        ((ImageView) _$_findCachedViewById(R.id.qce)).setImageDrawable(getThemeInfo().LJII);
        _$_findCachedViewById(R.id.zon).setBackgroundColor(getThemeInfo().LIZLLL);
        ((TextView) _$_findCachedViewById(R.id.zon)).setTextColor(getThemeInfo().LJ);
        ((TextView) _$_findCachedViewById(R.id.r_k_res_0x7f0a78b6)).setTextColor(getThemeInfo().LIZJ);
    }

    public final void initData() {
        AnnouncementInfo announcementInfo = this.announcementInfo;
        if (announcementInfo != null) {
            Set<Long> set = this.dialogSelectedVideoItemIds;
            List<Long> selectedVideoItemIds = announcementInfo.selectedVideoItemIds;
            Intrinsics.checkNotNullExpressionValue(selectedVideoItemIds, "selectedVideoItemIds");
            set.addAll(selectedVideoItemIds);
            C950560ajb c950560ajb = C950560ajb.LIZ;
            if (c950560ajb.getValue().booleanValue()) {
                _$_findCachedViewById(R.id.zon).setVisibility(8);
            } else {
                Long l = this.calendarStartTime;
                if (l != null) {
                    ((TextView) _$_findCachedViewById(R.id.zon)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f118fb8, AnnouncementTimeHelper.LIZ.formatBanTime(l.longValue())));
                }
            }
            TextView textView = (TextView) _$_findCachedViewById(R.id.xp6);
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f118fb5, Integer.valueOf(this.dialogSelectedVideoItemIds.size())));
            }
            if (c950560ajb.getValue().booleanValue()) {
                AnnouncementApi announcementApi = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
                Long announcementId = announcementInfo.announcementId;
                Intrinsics.checkNotNullExpressionValue(announcementId, "announcementId");
                Observable<C1430760nE7<AnnouncementVideoList, Extra>> announcementVideoList = announcementApi.getAnnouncementVideoList(announcementId.longValue(), 1);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                announcementVideoList.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 271), 154), new AConsumerS130S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(82), 154));
                return;
            }
            AnnouncementApi announcementApi2 = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
            Long announcementId2 = announcementInfo.announcementId;
            Intrinsics.checkNotNullExpressionValue(announcementId2, "announcementId");
            Observable announcementVideoList$default = AnnouncementApi.CC.getAnnouncementVideoList$default(announcementApi2, announcementId2.longValue(), 0, 2, null);
            C1637570sbg c1637570sbg2 = RxUtil.LIZ;
            announcementVideoList$default.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 272), 154), new AConsumerS130S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(83), 154));
        }
    }

    public final void updateAnnounceInfoLinkVideos() {
        Long l;
        String str;
        int iIntValue;
        List<Long> listEmptyList;
        long jLongValue;
        List<Long> listEmptyList2;
        long jLongValue2;
        Long l2;
        Long l3;
        Integer num;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id: ");
        AnnouncementInfo announcementInfo = this.announcementInfo;
        C182W c182wGenerateDateInfo = null;
        if (announcementInfo != null) {
            l = announcementInfo.announcementId;
        } else {
            l = null;
        }
        sb.append(l);
        sb.append(", startTime: ");
        sb.append(this.calendarStartTime);
        boolean z = false;
        C1484260ocP.LIZLLL("AnnouncementSettingVideoDialog", StringBuilderCache.release(sb), false);
        AnnouncementInfo announcementInfo2 = this.announcementInfo;
        if (announcementInfo2 != null) {
            c182wGenerateDateInfo = announcementInfo2.generateDateInfo(announcementInfo2.scheduledTimeText);
        }
        AnnouncementInfo announcementInfo3 = this.announcementInfo;
        if (announcementInfo3 == null || (str = announcementInfo3.content) == null) {
            str = "";
        }
        int scheduledTime = AnnouncementTimeHelper.LIZ.getScheduledTime(c182wGenerateDateInfo);
        ArrayList arrayList = new ArrayList();
        AnnouncementInfo announcementInfo4 = this.announcementInfo;
        if (announcementInfo4 != null && (num = announcementInfo4.autoPublishSwitch) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        AnnouncementInfo announcementInfo5 = this.announcementInfo;
        if (announcementInfo5 != null) {
            z = announcementInfo5.groupSwitch;
        }
        if (announcementInfo5 == null || (listEmptyList = announcementInfo5.checkedGroupIdList) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        String strJoin = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, listEmptyList);
        AnnouncementInfo announcementInfo6 = this.announcementInfo;
        if (announcementInfo6 != null && (l3 = announcementInfo6.groupRemindTime) != null) {
            jLongValue = l3.longValue();
        } else {
            jLongValue = 0;
        }
        AnnouncementInfo announcementInfo7 = this.announcementInfo;
        if (announcementInfo7 == null || (listEmptyList2 = announcementInfo7.selectedVideoItemIds) == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        String strJoin2 = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, listEmptyList2);
        Disposable disposable = this.announcementActionDisposable;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        AnnouncementApi announcementApi = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
        String strJoin3 = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList);
        Intrinsics.checkNotNullExpressionValue(strJoin3, "join(...)");
        Intrinsics.checkNotNull(strJoin);
        Intrinsics.checkNotNull(strJoin2);
        AnnouncementInfo announcementInfo8 = this.announcementInfo;
        if (announcementInfo8 != null && (l2 = announcementInfo8.announcementId) != null) {
            jLongValue2 = l2.longValue();
        } else {
            jLongValue2 = 0;
        }
        Observable observableSubmitAnnouncementOpt$default = AnnouncementApi.CC.submitAnnouncementOpt$default(announcementApi, scheduledTime, 0, strJoin3, str, z, strJoin, jLongValue, iIntValue, true, strJoin2, 2, jLongValue2, 0L, null, MessageConstant.CommandId.COMMAND_BASE, null);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.announcementActionDisposable = observableSubmitAnnouncementOpt$default.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 273), 154), new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 274), 154));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bb7);
        setShouldUseNewPanel(true);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
    }

    @JvmStatic
    public static final void open(C182G config) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(config, "config");
        throw null;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Window window;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if (dialogOnCreateDialog != null && (window = dialogOnCreateDialog.getWindow()) != null) {
            window.requestFeature(1);
        }
        return dialogOnCreateDialog;
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        super.onActivityCreated(bundle);
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = C1621630sBy.LJIL() - C1621630sBy.LJJII();
            window.setAttributes(attributes);
            window.setSoftInputMode(32);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            C071K.LIZJ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    public final void handleSuccess(C1430760nE7<AnnouncementVideoList, Extra> it) {
        List<AnnouncementVideo> list;
        int i;
        Drawable drawable;
        boolean z;
        int iIntValue;
        Object obj;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(it, "it");
        AnnouncementVideoList announcementVideoList = it.data;
        String str = "related_annoucement";
        if (announcementVideoList == null) {
            _$_findCachedViewById(R.id.r_k_res_0x7f0a78b6).setVisibility(0);
            _$_findCachedViewById(R.id.c_b).setBackground(getThemeInfo().LJFF);
            ((TextView) _$_findCachedViewById(R.id.c_b)).setEnabled(false);
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            HashMap map = new HashMap();
            map.put("able_video_cnt", "0");
            if (this.isPostLink) {
                obj = "related_annoucement";
            } else {
                obj = "create_annoucement";
            }
            map.put("enter_from", obj);
            Integer num = this.enterFromType;
            if (num != null) {
                iIntValue2 = num.intValue();
            } else {
                iIntValue2 = 0;
            }
            C1487900oiH.LIZ(iIntValue2, map);
            iLiveLoggerLIZLLL.sendLog("livesdk_live_announce_setting_add_video_show", map, new Object[0]);
        }
        if (announcementVideoList != null && (list = announcementVideoList.videoList) != null) {
            for (AnnouncementVideo announcementVideo : list) {
                if (this.dialogSelectedVideoItemIds.contains(Long.valueOf(announcementVideo.itemId))) {
                    announcementVideo.selected = true;
                }
            }
            ArrayList arrayList = new ArrayList();
            List<AnnouncementVideo> videoList = announcementVideoList.videoList;
            Intrinsics.checkNotNullExpressionValue(videoList, "videoList");
            arrayList.addAll(videoList);
            if (CollectionsKt___CollectionsKt.firstOrNull((List) list) != null) {
                arrayList.add("");
            }
            C849740XEz c849740XEz = this.videoAdapter;
            if (c849740XEz != null) {
                c849740XEz.setItems(arrayList);
            }
            C849740XEz c849740XEz2 = this.videoAdapter;
            if (c849740XEz2 != null) {
                c849740XEz2.notifyDataSetChanged();
            }
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.r_k_res_0x7f0a78b6);
            if (!list.isEmpty()) {
                i = 8;
            } else {
                i = 0;
            }
            view_$_findCachedViewById.setVisibility(i);
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.c_b);
            if (!list.isEmpty()) {
                drawable = getThemeInfo().LJI;
            } else {
                drawable = getThemeInfo().LJFF;
            }
            view_$_findCachedViewById2.setBackground(drawable);
            TextView textView = (TextView) _$_findCachedViewById(R.id.c_b);
            if (!list.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            textView.setEnabled(z);
            ILiveLogger iLiveLoggerLIZLLL2 = C2359291HGy.LIZLLL();
            HashMap map2 = new HashMap();
            map2.put("able_video_cnt", String.valueOf(list.size()));
            if (!this.isPostLink) {
                str = "create_annoucement";
            }
            map2.put("enter_from", str);
            Integer num2 = this.enterFromType;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 0;
            }
            C1487900oiH.LIZ(iIntValue, map2);
            iLiveLoggerLIZLLL2.sendLog("livesdk_live_announce_setting_add_video_show", map2, new Object[0]);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.xp6);
        if (textView2 != null) {
            textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f118fb5, Integer.valueOf(this.dialogSelectedVideoItemIds.size())));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews();
        initData();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d392b, viewGroup, false);
    }
}
