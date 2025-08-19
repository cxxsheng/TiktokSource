package X;

import X.C1335620kkf;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS16S0201000_28;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.flashmob.FlashMobDetailAwemeItemHolder;
import com.ss.android.ugc.aweme.flashmob.FlashMobDetailCommonItemHolder;
import com.ss.android.ugc.aweme.flashmob.FlashMobDetailHeaderHolder;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobAwemeShowInfo;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailCommonData;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobItem;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobItemSubscriptInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.CurPlayVideoRecord;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.FlashMobAwemeLabel;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobMobHelper;
import com.ss.android.ugc.aweme.sticker.flash.detail.FlashMobDetailViewModel;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kkf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335620kkf extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final LifecycleOwner a;
    public final FlashMobDetailViewModel b;
    public final FlashMobInfoStruct c;
    public final FlashMobDetailCommonData d;
    public final InterfaceC1335730kkq e;
    public AbstractC1335630kkg f;
    public final ArrayList<FlashMobItem> g;
    public Function0<Unit> h;
    public Function1<? super Aweme, Unit> i;
    public Function1<? super String, Unit> j;
    public final boolean k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C1379605Lj f3227m;
    public final ArrayList<String> n;
    public boolean o;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        boolean z = this.l;
        if (!(!this.g.isEmpty())) {
            return z ? 1 : 0;
        }
        return (z ? 1 : 0) + this.g.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (getItemCount() == 0) {
            return 0;
        }
        if (i == 0) {
            if (getItemCount() != 1) {
                FlashMobItem flashMobItem = this.g.get(i);
                Intrinsics.checkNotNullExpressionValue(flashMobItem, "get(...)");
                if (flashMobItem.getAweme() != null) {
                    return 0;
                }
                return 3;
            }
            return 2;
        }
        if (i == getItemCount() - 1) {
            if (!this.l) {
                FlashMobItem flashMobItem2 = this.g.get(i);
                Intrinsics.checkNotNullExpressionValue(flashMobItem2, "get(...)");
                if (flashMobItem2.getAweme() != null) {
                    return 0;
                }
                return 3;
            }
            return 2;
        }
        FlashMobItem flashMobItem3 = this.g.get(i);
        Intrinsics.checkNotNullExpressionValue(flashMobItem3, "get(...)");
        if (flashMobItem3.getAweme() != null) {
            return 0;
        }
        return 3;
    }

    public final void LLLLIL(Aweme aweme, String str) {
        String uid;
        String str2;
        String strLIZ;
        String str3;
        Long lValueOf;
        String str4;
        String videoId = CurPlayVideoRecord.INSTANCE.getVideoId();
        User author = aweme.getAuthor();
        String activityMobJson = null;
        if (author != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        FlashMobDetailCommonData flashMobDetailCommonData = this.d;
        boolean zIsFromPublishCard = false;
        if (flashMobDetailCommonData != null && flashMobDetailCommonData.isFullPage()) {
            str2 = "flash_mob_detail_fullscreen";
        } else {
            str2 = "flash_mob_detail";
        }
        Integer numValueOf = Integer.valueOf(aweme.getAwemeType());
        User author2 = aweme.getAuthor();
        if (author2 != null) {
            strLIZ = C10YG.LIZ(author2);
        } else {
            strLIZ = null;
        }
        FlashMobInfoStruct flashMobInfoStruct = this.c;
        if (flashMobInfoStruct != null) {
            str3 = flashMobInfoStruct.text;
            lValueOf = Long.valueOf(flashMobInfoStruct.creatorUid);
        } else {
            str3 = null;
            lValueOf = null;
        }
        FlashMobInfoStruct flashMobInfoStruct2 = this.c;
        if (flashMobInfoStruct2 != null) {
            str4 = flashMobInfoStruct2.id;
        } else {
            str4 = null;
        }
        FlashMobDetailCommonData flashMobDetailCommonData2 = this.d;
        if (flashMobDetailCommonData2 != null) {
            zIsFromPublishCard = flashMobDetailCommonData2.isFromPublishCard();
        }
        FlashMobDetailCommonData flashMobDetailCommonData3 = this.d;
        if (flashMobDetailCommonData3 != null) {
            activityMobJson = flashMobDetailCommonData3.getActivityMobJson();
        }
        FlashMobMobHelper.LIZ(str, videoId, uid, str2, numValueOf, strLIZ, str3, lValueOf, str4, zIsFromPublishCard, activityMobJson, new ALambdaS501S0200000_28(this, aweme, 29));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    return new FlashMobDetailAwemeItemHolder(context);
                }
                Context context2 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                return new FlashMobDetailCommonItemHolder(context2);
            }
            Context context3 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            C1379605Lj c1379605Lj = new C1379605Lj(context3);
            this.f3227m = c1379605Lj;
            return c1379605Lj;
        }
        Context context4 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        return new FlashMobDetailHeaderHolder(context4, this.a, this.c, this.b, this.e);
    }

    public final void LLLLJI(C1379605Lj c1379605Lj, boolean z) {
        boolean z2 = this.o;
        c1379605Lj.c = z2;
        if (z2) {
            c1379605Lj.a.setPadding(0, UnitUtils.dp2px(12.0d), 0, UnitUtils.dp2px(100.0d));
        }
        AbstractC1335630kkg abstractC1335630kkg = this.f;
        if (!Intrinsics.areEqual(abstractC1335630kkg, C1335670kkk.LIZ)) {
            if (Intrinsics.areEqual(abstractC1335630kkg, C1335680kkl.LIZ)) {
                if (c1379605Lj.c) {
                    c1379605Lj.a.showLoading();
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(abstractC1335630kkg, C1335650kki.LIZ)) {
                ACListenerS16S0200000_2 aCListenerS16S0200000_2 = new ACListenerS16S0200000_2(c1379605Lj, this, 564);
                if (c1379605Lj.c) {
                    c1379605Lj.a.showError();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1379605Lj.b, aCListenerS16S0200000_2);
                return;
            }
            if (Intrinsics.areEqual(abstractC1335630kkg, C1335660kkj.LIZ)) {
                if (c1379605Lj.c) {
                    c1379605Lj.a.showLoading();
                }
                if (!z) {
                    return;
                }
                this.h.invoke();
                return;
            }
            if (Intrinsics.areEqual(abstractC1335630kkg, C1335700kkn.LIZ)) {
                if (!c1379605Lj.c) {
                    return;
                }
                c1379605Lj.a.showEmpty();
            } else {
                if (Intrinsics.areEqual(abstractC1335630kkg, C1335640kkh.LIZ)) {
                    if (!c1379605Lj.c) {
                        return;
                    }
                    c1379605Lj.a.showEmpty();
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Aweme aweme;
        UrlModel cover;
        int i2;
        String icon;
        int iLIZIZ;
        int iLIZIZ2;
        String labelText;
        String labelTextColor;
        String backgroundColor;
        String str;
        Map map;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int itemViewType = getItemViewType(i);
        if (itemViewType != 0) {
            if (itemViewType != 1) {
                if (itemViewType != 2) {
                    if (itemViewType != 3 || !(holder instanceof FlashMobDetailCommonItemHolder)) {
                        return;
                    }
                    FlashMobItem flashMobItem = this.g.get(i);
                    Intrinsics.checkNotNullExpressionValue(flashMobItem, "get(...)");
                    FlashMobItem flashMobItem2 = flashMobItem;
                    int source = flashMobItem2.getSource();
                    FlashMobAwemeShowInfo showInfo = flashMobItem2.getShowInfo();
                    if (showInfo == null) {
                        return;
                    }
                    FlashMobDetailCommonItemHolder flashMobDetailCommonItemHolder = (FlashMobDetailCommonItemHolder) holder;
                    ACListenerS16S0201000_28 aCListenerS16S0201000_28 = new ACListenerS16S0201000_28(showInfo, this, source, 1);
                    flashMobDetailCommonItemHolder.getClass();
                    String cover2 = showInfo.getCover();
                    if (cover2 != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(cover2);
                        lightenImageRequestBuilderLoad.resize(flashMobDetailCommonItemHolder.c.getWidth(), flashMobDetailCommonItemHolder.c.getHeight());
                        lightenImageRequestBuilderLoad.LJIIZILJ = (Drawable) flashMobDetailCommonItemHolder.d.getValue();
                        lightenImageRequestBuilderLoad.into(flashMobDetailCommonItemHolder.c);
                        lightenImageRequestBuilderLoad.display();
                    }
                    FlashMobItemSubscriptInfo subscriptInfo = showInfo.getSubscriptInfo();
                    if (subscriptInfo != null) {
                        icon = subscriptInfo.getIcon();
                    } else {
                        icon = null;
                    }
                    FlashMobItemSubscriptInfo subscriptInfo2 = showInfo.getSubscriptInfo();
                    if (subscriptInfo2 != null) {
                        iLIZIZ = C1501905na.LIZIZ(subscriptInfo2.getHeight());
                    } else {
                        iLIZIZ = 0;
                    }
                    FlashMobItemSubscriptInfo subscriptInfo3 = showInfo.getSubscriptInfo();
                    if (subscriptInfo3 != null) {
                        iLIZIZ2 = C1501905na.LIZIZ(subscriptInfo3.getWidth());
                    } else {
                        iLIZIZ2 = 0;
                    }
                    if (StringExtKt.isNotNullOrEmpty(icon) && iLIZIZ > 0 && iLIZIZ2 > 0) {
                        SmartImageView smartImageView = flashMobDetailCommonItemHolder.f;
                        if (smartImageView != null) {
                            IMExtKt.setHeight(smartImageView, iLIZIZ);
                            IndicatorExternalsKt.LIZ(smartImageView, iLIZIZ2);
                            smartImageView.setVisibility(0);
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load((Object) icon);
                            lightenImageRequestBuilderLoad2.into(smartImageView);
                            lightenImageRequestBuilderLoad2.display();
                        }
                    } else {
                        SmartImageView smartImageView2 = flashMobDetailCommonItemHolder.f;
                        if (smartImageView2 != null) {
                            smartImageView2.setVisibility(8);
                        }
                    }
                    FlashMobAwemeLabel labelInfo = showInfo.getLabelInfo();
                    if (labelInfo != null) {
                        labelText = labelInfo.getLabelText();
                    } else {
                        labelText = null;
                    }
                    FlashMobAwemeLabel labelInfo2 = showInfo.getLabelInfo();
                    if (labelInfo2 != null) {
                        labelTextColor = labelInfo2.getLabelTextColor();
                    } else {
                        labelTextColor = null;
                    }
                    FlashMobAwemeLabel labelInfo3 = showInfo.getLabelInfo();
                    if (labelInfo3 != null) {
                        backgroundColor = labelInfo3.getBackgroundColor();
                    } else {
                        backgroundColor = null;
                    }
                    if (StringExtKt.isNotNullOrEmpty(labelText) && StringExtKt.isNotNullOrEmpty(labelTextColor) && StringExtKt.isNotNullOrEmpty(backgroundColor)) {
                        DmtTextView dmtTextView = flashMobDetailCommonItemHolder.e;
                        if (dmtTextView != null) {
                            dmtTextView.setVisibility(0);
                            dmtTextView.setText(labelText);
                            try {
                                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(labelTextColor));
                                dmtTextView.setBackground(C836250WkW.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(backgroundColor), C1501905na.LIZIZ(4)));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fla1.fla39", "bi", "java/lang/Exception", ProfileManager.VERSION);
                                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                                dmtTextView.setBackground(C836250WkW.LIZ(-1, C1501905na.LIZIZ(4)));
                            }
                        }
                    } else {
                        DmtTextView dmtTextView2 = flashMobDetailCommonItemHolder.e;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setVisibility(8);
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(flashMobDetailCommonItemHolder.b, aCListenerS16S0201000_28);
                    String showId = showInfo.getShowId();
                    if (showId != null) {
                        ArrayList<String> arrayList = this.n;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(2);
                        sb.append('_');
                        sb.append(showId);
                        if (!arrayList.contains(StringBuilderCache.release(sb))) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
                            eventMapBuilderNewBuilder.appendParam("from_entrance", "aweme_challenge_anchor");
                            FlashMobInfoStruct flashMobInfoStruct = this.c;
                            if (flashMobInfoStruct != null) {
                                str = flashMobInfoStruct.id;
                            } else {
                                str = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("flash_mob_id", str);
                            eventMapBuilderNewBuilder.appendParam("source", source);
                            String mobExtra = showInfo.getMobExtra();
                            if (mobExtra != null) {
                                try {
                                    if (StringExtKt.isNotNullOrEmpty(mobExtra) && (map = (Map) GsonUtil.fromJson(mobExtra, new TypeToken<Map<String, ? extends String>>() { // from class: X.01nB
                                    }.getType())) != null) {
                                        for (Map.Entry entry : map.entrySet()) {
                                            try {
                                                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
                                            } catch (Exception e2) {
                                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fla1.fla5", "fla1mdetcomrvm", "java/lang/Exception", ProfileManager.VERSION);
                                                ToolsLogUtil.e(C1337950koQ.LIZIZ, Log.getStackTraceString(e2));
                                            }
                                        }
                                    }
                                } catch (Exception e3) {
                                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fla1.fla5", "fla1mdetcomrvm", "java/lang/Exception", ProfileManager.VERSION);
                                    ToolsLogUtil.e(C1337950koQ.LIZIZ, Log.getStackTraceString(e3));
                                }
                            }
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("flash_mob_item_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.flashmob.FlashMobDetailRVAdapter", "com.ss.android.ugc.aweme.flashmob.FlashMobDetailRVAdapter", "flashMobDetailCommonRVMob", "(ILcom/ss/android/ugc/aweme/flashmob/detail/FlashMobAwemeShowInfo;)V", "0");
                            ToolsLogUtil.d(C1337950koQ.LIZIZ, "flash_mob_item_show->" + FormatExtensionKtKt.toJSONString(eventMapBuilderNewBuilder));
                            ArrayList<String> arrayList2 = this.n;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(2);
                            sb2.append('_');
                            sb2.append(showId);
                            arrayList2.add(StringBuilderCache.release(sb2));
                            return;
                        }
                        return;
                    }
                    return;
                }
                if ((holder instanceof C1379605Lj) && this.l) {
                    LLLLJI((C1379605Lj) holder, true);
                    return;
                }
                return;
            }
            return;
        }
        if (!(holder instanceof FlashMobDetailAwemeItemHolder) || (aweme = this.g.get(i).getAweme()) == null) {
            return;
        }
        FlashMobDetailAwemeItemHolder flashMobDetailAwemeItemHolder = (FlashMobDetailAwemeItemHolder) holder;
        ACListenerS16S0200000_2 aCListenerS16S0200000_2 = new ACListenerS16S0200000_2(this, aweme, 563);
        flashMobDetailAwemeItemHolder.getClass();
        Video video = aweme.getVideo();
        if (video != null) {
            cover = video.getCover();
        } else {
            cover = null;
        }
        ImageView imageView = flashMobDetailAwemeItemHolder.g;
        if (imageView != null) {
            if (C21629519e6.LJJJIL(aweme) && PhotosService.LIZIZ.LJJIJL(imageView, aweme)) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            imageView.setVisibility(i2);
        }
        if (cover != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(C2227308hI.LIZ(cover));
            lightenImageRequestBuilderLoad3.resize(flashMobDetailAwemeItemHolder.c.getWidth(), flashMobDetailAwemeItemHolder.c.getHeight());
            lightenImageRequestBuilderLoad3.LJIIZILJ = (Drawable) flashMobDetailAwemeItemHolder.d.getValue();
            lightenImageRequestBuilderLoad3.into(flashMobDetailAwemeItemHolder.c);
            lightenImageRequestBuilderLoad3.display();
        }
        FlashMobAwemeLabel flashMobLabel = aweme.getFlashMobLabel();
        if (flashMobLabel != null && flashMobLabel.isCorrect()) {
            DmtTextView dmtTextView3 = flashMobDetailAwemeItemHolder.f;
            if (dmtTextView3 != null) {
                dmtTextView3.setVisibility(0);
                dmtTextView3.setText(flashMobLabel.getLabelText());
                try {
                    dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(flashMobLabel.getLabelTextColor()));
                    dmtTextView3.setBackground(C836250WkW.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(flashMobLabel.getBackgroundColor()), C1501905na.LIZIZ(4)));
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.fla1.fla38", "bi", "java/lang/Exception", ProfileManager.VERSION);
                    dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                    dmtTextView3.setBackground(C836250WkW.LIZ(-1, C1501905na.LIZIZ(4)));
                }
            }
        } else {
            DmtTextView dmtTextView4 = flashMobDetailAwemeItemHolder.f;
            if (dmtTextView4 != null) {
                dmtTextView4.setVisibility(8);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(flashMobDetailAwemeItemHolder.b, aCListenerS16S0200000_2);
        String aid = aweme.getAid();
        if (aid != null) {
            ArrayList<String> arrayList3 = this.n;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(1);
            sb3.append('_');
            sb3.append(aid);
            if (!arrayList3.contains(StringBuilderCache.release(sb3))) {
                LLLLIL(aweme, "detail_page_client_show");
                ArrayList<String> arrayList4 = this.n;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(1);
                sb4.append('_');
                sb4.append(aid);
                arrayList4.add(StringBuilderCache.release(sb4));
            }
        }
    }

    public C1335620kkf(LifecycleOwner lifecycleOwner, FlashMobDetailViewModel flashMobDetailViewModel, FlashMobInfoStruct flashMobInfoStruct, FlashMobDetailCommonData flashMobDetailCommonData, InterfaceC1335730kkq closeFlashMobDetailCallback) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(closeFlashMobDetailCallback, "closeFlashMobDetailCallback");
        this.a = lifecycleOwner;
        this.b = flashMobDetailViewModel;
        this.c = flashMobInfoStruct;
        this.d = flashMobDetailCommonData;
        this.e = closeFlashMobDetailCallback;
        this.f = C1335670kkk.LIZ;
        this.g = new ArrayList<>();
        this.h = AFLambdaS326S0000000_28.get$arr$(333);
        this.i = AFLambdaS365S0000000_12.get$arr$(276);
        this.j = AFLambdaS386S0000000_28.get$arr$(62);
        this.k = SettingsManager.getInstance().getBooleanValue("flash_mob_force_refresh_all", false);
        this.l = true;
        this.n = new ArrayList<>();
        if (flashMobDetailViewModel != null) {
            MutableLiveData<AbstractC1335630kkg> mutableLiveDataAl1 = flashMobDetailViewModel.al1();
            if (mutableLiveDataAl1 != null) {
                mutableLiveDataAl1.observe(lifecycleOwner, new C1308804xX(new ALambdaS912S0100000_28(this, 143)));
            }
            MutableLiveData<List<FlashMobItem>> mutableLiveDataYk1 = flashMobDetailViewModel.Yk1();
            if (mutableLiveDataYk1 != null) {
                mutableLiveDataYk1.observe(lifecycleOwner, new C1308804xX(new Function1<List<FlashMobItem>, Unit>() { // from class: com.ss.android.ugc.aweme.flashmob.FlashMobDetailRVAdapter$2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<FlashMobItem> list) {
                        List<FlashMobItem> list2 = list;
                        if (this.this$0.g.isEmpty()) {
                            this.this$0.g.addAll(list2);
                            this.this$0.notifyDataSetChanged();
                        } else {
                            Intrinsics.checkNotNull(list2);
                            if ((!list2.isEmpty()) && list2.size() < this.this$0.g.size()) {
                                this.this$0.g.removeAll(SetsKt___SetsKt.minus(CollectionsKt___CollectionsKt.toSet(this.this$0.g), (Iterable) CollectionsKt___CollectionsKt.toSet(list2)));
                                this.this$0.notifyDataSetChanged();
                            } else {
                                List listMinus = CollectionsKt___CollectionsKt.minus((Iterable) list2, (Iterable) CollectionsKt___CollectionsKt.toSet(this.this$0.g));
                                if (!listMinus.isEmpty()) {
                                    if (listMinus.size() + this.this$0.g.size() == list2.size()) {
                                        this.this$0.g.addAll(listMinus);
                                        C1335620kkf c1335620kkf = this.this$0;
                                        if (c1335620kkf.k) {
                                            c1335620kkf.notifyDataSetChanged();
                                        } else {
                                            c1335620kkf.getClass();
                                            C1335620kkf c1335620kkf2 = this.this$0;
                                            c1335620kkf2.notifyItemRangeInserted(c1335620kkf2.g.size() - listMinus.size(), listMinus.size());
                                            C1335620kkf c1335620kkf3 = this.this$0;
                                            if (c1335620kkf3.l) {
                                                c1335620kkf3.notifyItemChanged(c1335620kkf3.getItemCount() - 1);
                                            }
                                        }
                                    } else {
                                        ArrayList<FlashMobItem> arrayList = this.this$0.g;
                                        arrayList.clear();
                                        arrayList.addAll(list2);
                                        this.this$0.notifyDataSetChanged();
                                    }
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }));
            }
        }
    }
}
